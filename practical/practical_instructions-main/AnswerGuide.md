# CS506 Practical SP25 - Full Instructions

### Notes

- Make sure any practice/previous repos have been deleted from GitLab (do this before arriving)

### Running Locally

These instructions are made for running the Practical on the CSL VMs which you will do during the actual Practical. To practice (recommended) you'll need to run this locally so as to not cause any hijinks when someone is using the VMs for the actual Practical.

We've included some notes on what you'll need to do differently when running locally that will look like this:
>**_Running Locally:_** alternate instructions

For those working on a Windows computer, you will want to use WSL or Git Bash. This is because the tutorial will be run on a Linux machine, so you will want to familiarize yourself with Linux tools such as vi. 

### IMPORTANT Do Before the Practical

Currently, your instance of the VM does not have a copy of Postman which you will need for the Practical. Tragically, downloading Postman takes a hot-minute which is bad for a timed exam like the Practical. Luckily, the benevolent Professor Swanson has allowed you to download Postman beforehand. Below are the instructions for doing so. <span style="color:red"> 
If you do not do this before the Practical, it will be sad.
</span>

1. Login to your normal CSL VM that you use for the class
	- The way the CSL VMs are setup means that if you install Postman on one VM, it will be available on all instances you use.
2. Download the compressed version of Postman with the following command
	- It will download a directory called `linux_64`

```shell
wget https://dl.pstmn.io/download/latest/linux_64
```

3. Extract Postman with the following command

```shell
tar -xvf linux_64
```

When you use Postman for the Practical, there is no need to login to your Postman account, so you can click on `Continue without an account`

![](images/postman-login.png)

### GitLab

1. Log into computer
2. Open browser and log into GitLab
3. [Create a personal access token (PAT) with an expiration of 1 day](https://canvas.wisc.edu/courses/447936/modules/items/8219951)

   - The above link is for a general PAT for the class. Be sure to make some adjustments for the practical PAT
	   - Give it an expiration of 1 day (by default, tokens are given an expiration of 1 month)
	   - Name it something relevant to the practical (e.g. pat-practical)
	- Save a copy of it in a notepad

![pat image](images/pat.png)

4. Navigate to your practical GitLab group located within the [Practical parent group](https://git.doit.wisc.edu/cdis/cs/courses/cs506/sp2025/practical): https://git.doit.wisc.edu/cdis/cs/courses/cs506/sp2025/practical/<GITLAB_NAME>

![practical location](images/practical-location.png)

5. Create a new blank project named `mypracticalrepo`

![](images/practical-branch.png)

6. Create a new issue with the title: `As a student in CS506 I would like to complete the practical exam`

![issue images](images/practical-issue.png)

7. Create a new branch named `iss1_practical`

![practical-branch](images/practical-makebranch.png)

8. Log into the VM

   ```shell
   ssh <cs_login>@<vm_address>
   ```
   
   >**_Running Locally:_** don't `ssh` into the VM and instead just clone into a local directory

9. Clone the repo and switch into the new branch
	- To get the URL, you can either copy and paste it from the top or you can go to `Code > Clone with HTTPS`. Regardless, make sure you are using the HTTPS version.
	 ![](images/git-http.png)

   ```shell
   git clone https://URL_HERE.git
   cd mypracticalrepo
   git checkout iss1_practical
   ```

10. Obtain the provided starter code from https://git.doit.wisc.edu/cdis/cs/courses/cs506/practical-starter

    The easiest way is to clone it into another directory and copy the files into your current directory:

    ```shell
    git clone https://git.doit.wisc.edu/cdis/cs/courses/cs506/practical-starter.git ~/starter
    cp ~/starter/Starter_Files/* .
    ```

### Docker

1. Create a Dockerfile (`Dockerfile`) to build the sample java app (some parts are missing in the starter code)

   ```dockerfile
   # Use an OpenJDK base image
   FROM openjdk:17-jdk-slim

   # Set the working directory in the container
   WORKDIR /app

   # Copy your Java source file into the container
   COPY Main.java /app/Main.java

   # Add MySQL JDBC driver
   ADD https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar /app/mysql-connector-java.jar

   # Download and add the org.json library
   ADD https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar /app/json.jar

   # Compile the .java file
   RUN javac -cp .:/app/mysql-connector-java.jar:/app/json.jar Main.java

   # Run the compiled Java application
   ENTRYPOINT ["java", "-cp", ".:/app/mysql-connector-java.jar:/app/json.jar", "Main"]
   ```

2. Create a Docker Compose file (`compose.yml`) to run the application (some parts are missing in the starter code).

   ```yaml
   services:
     db:
       image: mysql:8.0
       restart: always
       environment:
         MYSQL_DATABASE: practical_db
         MYSQL_ROOT_PASSWORD: your_zcode  # Fill this in
         MYSQL_ROOT_HOST: "%"
       ports:
         - "3306:3306"
       volumes:
         - db_data:/var/lib/mysql
   
     phpmyadmin:
       image: phpmyadmin:latest
       restart: always
       environment:
         PMA_HOST: db
         PMA_USER: root
         PMA_PASSWORD: your_zcode  # Fill this in
       ports:
         - "8080:80"
       depends_on:
         - db
   
     java_app:
       restart: always
       build: .
       depends_on:
         - db
       ports:
         - "8081:8080"
       environment:
         DB_HOST: db
         DB_PORT: 3306
         DB_NAME: practical_db
         DB_USER: root
         DB_PASSWORD: your_zcode  # Fill this in
   
   volumes:
     db_data:
   ```

### MySQL & APIs

1. Create a java file (`Main.java`) to run the sample application (some parts are missing in the starter code)

   ```java
   import com.sun.net.httpserver.HttpExchange;
   import com.sun.net.httpserver.HttpHandler;
   import com.sun.net.httpserver.HttpServer;

   import java.io.IOException;
   import java.io.OutputStream;
   import java.net.InetSocketAddress;
   import java.sql.Connection;
   import java.sql.DriverManager;
   import java.sql.ResultSet;
   import java.sql.SQLException;
   import java.sql.Statement;
   import org.json.JSONArray;
   import org.json.JSONObject;

   public class Main {

       public static void main(String[] args) {
           // JDBC URL, username, and password of MySQL server
           String host = System.getenv("DB_HOST");
           String port = System.getenv("DB_PORT");
           String dbName = System.getenv("DB_NAME");
           String user = System.getenv("DB_USER");
           String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName;

           try {
               // Create an HTTP server that listens on port 8080
               HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

               // Create a context for `/database` URI
               server.createContext("/database", new HttpHandler() {
                   @Override
                   public void handle(HttpExchange exchange) throws IOException {
                       // Handle HTTP GET method
                       if ("GET".equals(exchange.getRequestMethod())) {

                           // Get the password from the "DB-Password" header
                           String password = exchange.getRequestHeaders().getFirst("ZCode");

                           if (password == null || password.isEmpty()) {
                               // Respond with 401 (Unauthorized) if the ZCode header is missing
                               String response = "Unauthorized: Missing ZCode header.";
                               exchange.getResponseHeaders().set("Content-Type", "text/plain");
                               exchange.sendResponseHeaders(401, response.getBytes().length);
                               OutputStream os = exchange.getResponseBody();
                               os.write(response.getBytes());
                               os.close();
                               return;
                           }

                           try (Connection connection = DriverManager.getConnection(url, user, password)) {
                               JSONArray result = getDatabaseState(connection);

                               // Send response with the database state in JSON format
                               String jsonResponse = result.toString();
                               exchange.getResponseHeaders().set("Content-Type", "application/json");
                               exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);

                               // Write the response body
                               OutputStream os = exchange.getResponseBody();
                               os.write(jsonResponse.getBytes());
                               os.close();
                           } catch (SQLException e) {
                               e.printStackTrace();
                               // Respond with 500 if the password does not authenticate the user
                               String response = "Unauthorized: ZCode is incorrect.";
                               exchange.getResponseHeaders().set("Content-Type", "text/plain");
                               exchange.sendResponseHeaders(500, response.getBytes().length);
                               OutputStream os = exchange.getResponseBody();
                               os.write(response.getBytes());
                               os.close();
                           }
                       } else {
                           // Respond with 405 Method Not Allowed for unsupported HTTP methods
                           exchange.sendResponseHeaders(405, -1);
                       }
                   }
               });

               // Start the server
               server.setExecutor(null);
               System.out.println("Server is listening...");
               server.start();
           } catch (IOException e) {
               e.printStackTrace();
           }
       }

       /**
        * Retrieves the state of the database (example query).
        *
        * @param connection The database connection object.
        * @return A JSONArray representing the state of the database table.
        */
       private static JSONArray getDatabaseState(Connection connection) {
           JSONArray jsonArray = new JSONArray();

           try (Statement statement = connection.createStatement()) {
               String query = "SELECT * FROM example_table";
               ResultSet resultSet = statement.executeQuery(query);

               while (resultSet.next()) {
                   JSONObject jsonObject = new JSONObject();
                   jsonObject.put("id", resultSet.getInt("id"));
                   jsonObject.put("name", resultSet.getString("name"));
                   jsonObject.put("email", resultSet.getString("email"));
                   jsonObject.put("created_at", resultSet.getTimestamp("created_at").toString());
                   jsonArray.put(jsonObject);
               }
           } catch (SQLException e) {
               e.printStackTrace();
           }

           return jsonArray;
       }
   }

   ```

   ![practical-file](images/practical-files.png)

2. Run the compose application

   ```shell
   docker compose up -d
   ```
  
   >**_Running Locally:_** before running this command, you'll want to open the Docker app on your computer. If you are using WSL, you'll need to go to `settings > General` and make sure the box for `Use the WSL 2 based engine` is checked ![](images/docker-wsl.png)

3. Show that containers are running and then save a copy of the output to a file (`containers.log`)

   ```sh
   docker container ls
   docker container ls > containers.log
   ```

   ![practical-container-log](images/practical-container-log.png)

4. Check the compose logs and then save a copy of the output to a file (`compose.log`)

   ```shell
   docker compose logs
   docker compose logs > compose.log
   ```
![practical-compose-logs](images/practical-compose.png)

Note: Image cropped for space restrictions

5. Update and feed the contents of the create table file (`create.sql`) into MySQL client in the `db` container

   | name       | type         | details                        |
   | ---------- | ------------ | ------------------------------ |
   | id         | INT          | Primary key and auto increment |
   | name       | VARCHAR(100) | Not null                       |
   | email      | VARCHAR(255) | Not null and unique            |
   | created_at | TIMESTAMP    | Defaults to current timestamp  |

   ```shell
   docker compose exec -T db mysql -u root -pyour_zcode < create.sql
   # mysql: [Warning] Using a password on the command line interface can be insecure.
   ```


<span style="color:red">
WARNING: make sure you replace your_zcode with your actual zcode (e.g. if your zcode is z000000 you'd use -pz000000)
</span>

<span style="color:red">
Also, only run the line before the # (docker ... create.sql). The [Warning] is something that you should get after running the command
</span>


   ```sql
   # FILE: create.sql

   USE practical_db;

   CREATE TABLE example_table (
       id INT AUTO_INCREMENT PRIMARY KEY,
       name VARCHAR(100) NOT NULL,
       email VARCHAR(255) UNIQUE NOT NULL,
       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
   );
   ```

6. Execute an interactive MySQL client in the `db` container and show tables

   ```shell
   docker compose exec -it db mysql -u root -pyour_zcode
   ```

<span style="color:red">
Again replace your_zcode with your actual zcode
</span>

   ```sql
   USE practical_db;
   SHOW TABLES;

   exit
   ```

![practical-table](images/practical-table.png)

7. Show that the table was created using PhpMyAdmin and add some sample data
	- To get to PhpMyAdmin, open a browser and go to `<vm_address>:8080` 
	
	>**_Running Locally:_**  replace `<vm_address>` with `localhost` 
	
	- To add data, navigate to your table by going to `practical_db > example_table` on the left hand bar
		 ![](images/php-navigation.png)
		
	- Then to run your SQL statements, click on your preferred method of editing the SQL box
		
		- Note: A better way of doing this is clicking on the "SQL" tab at the top. There you do not have to include a select statement since you are not editing the query used for browsing the database.
		
		![](images/php-edit.png)
   	
   - Input the below SQL statements into the editor and click Go
     ![](images/php-sql.png)
     - If you do not include the `SELECT` statement at the end, you can view your updated table by clicking on `example_table` on the left pane or click `Browse` at the top of the page 
   
	| name | email     |
   | ---- | --------- |
   | AJ   | aj@ex.com |
   | BS   | bs@ex.com |
   | CB   | cb@ex.com |
   
   ```sql
	INSERT INTO example_table (name, email)
   VALUES
	    ('AJ', 'aj@ex.com'),
	    ('BS', 'bs@ex.com'),
	    ('CB', 'cb@ex.com');
	
	```
	You should be able to show this screen to the evaluator:

![practical-phpadmin](images/practical-phpadmin.png)

8. Retrieve the same sample data using postman and the sample java application. Save a copy of the output to `postman.log`.
	- Retrieving data
		- In postman, send a GET call to our database point at `http://<vm_address>/database`
		   >**_Running Locally:_**  replace `<vm_address>` with `localhost` 
		   
			![](images/postman-call.png)
		- You'll get the following error in the response body saying you're missing a ZCode header. This is because our code requires us to provide a password (your ZCode) to access this endpoint. 
			![](images/postman-error.png)
		- To fix this, go to the `Headers` tab underneath where you input the GET call
			![](images/postman-header.png)
		- And create a new Key-Value pair by entering `ZCode` into the `Key` cell and `your_zcode` into the `Value` cell
			- Note: you need to input `ZCode` with the same capitalization as we've shown
			- Note: use your actual zcode instead of your_zcode
			![](images/postman-password.png)
		- Now send your GET call again and you should be able to see the table you created
			![images/practical-postman](images/practical-postman.png)
	- Saving your logs
		- Copy your output to `postman.log` and save it to your practical directory

You should be able to show postman and the log file to the evaluator (with or without the newlines):

![practical-postman-log](images/practical-postman-log.png)

9. Clean up your containers by running `docker compose down -v`
10. Show that your containers are down and save it to a file: `docker container ls > clean.log`


### Committing & Merging

1. Add the `clean.log`, `create.sql`, `Dockerfile`, `compose.yml`, `Main.java`, `compose.log`, `containers.log`, and `postman.log` file changes to git staging. Show that only those files are added and save a copy of that to a file (`git.log`).

   ```shell
   git add clean.log Dockerfile compose.yml Main.java compose.log containers.log postman.log create.sql
   git status
   git status > git.log
   ```

   ![practical-git-add](images/practical-gitstatus.png)

2. Add the `git.log` file to staging

   ```sh
   git add git.log
   ```

3. Commit your code and write a commit message: `Finished implementing the practical features.`

   ```shell
   git commit -m "Finished implementing the practical features."
   ```
![practical-git-commit](images/practical-git-commit.png)

4. Push your changes

   ```
   git push
   ```
![practical-git-push](images/practical-push.png)

5. In GitLab, create a merge request using your branch

6. Link the issue and mark it as closed by filling in the MR description

   ```
   Closes #1
   ```

![practical-MR](images/practical-MR.png)

7. Review the code and leave a comment on line 5 of the Dockerfile saying "looks good"

![practical-MR-comment](images/practical-MR-comment.png)

8. Merge the changes

![practical-merge](images/practical-merged.png)

9. **LOG OUT OF THE WORKSTATION**

   **_Running Locally:_** You don't need to log out of your own computer

10. Celebrate (or despair)

![practical-celebrate](images/practical-celebrate.png)