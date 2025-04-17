**Name:** _________________________________________________________                **ZCode:** _________________________________________________________                **Date:** _________________________________________________________

# CS506 Practical SP25 - Instructions

### Notes

- Make sure any practice/previous repos have been deleted from GitLab (do this before arriving)
- Before the exams begins open postman on the workstation and ensure that it will run

### GitLab

1. Log into computer
2. Open browser and log into GitLab
3. Create a personal access token (PAT) with an expiration of 1 day


4. Navigate to your practical GitLab group


5. Create a new blank project named `mypracticalrepo`


6. Create a new issue with the title: `As a student in CS506 I would like to complete the practical exam`


7. Create a new branch named `iss1_practical`


8. Log into the VM
   
9. Clone the repo and switch into the new branch
	
10. Obtain the provided starter code from https://git.doit.wisc.edu/cdis/cs/courses/cs506/practical-starter

### Docker

1. Create a Dockerfile (`Dockerfile`) to build the sample java app (some parts are missing in the starter code)

2. Create a Docker Compose file (`compose.yml`) to run the application (some parts are missing in the starter code).

### MySQL & APIs

1. Create a java file (`Main.java`) to run the sample application (some parts are missing in the starter code)

2. Run the compose application
  
3. Show that containers are running and then save a copy of the output to a file (`containers.log`)

4. Check the compose logs and then save a copy of the output to a file (`compose.log`)

5. Update and feed the contents of the create table file (`create.sql`) into MySQL client in the `db` container

   | name       | type         | details                        |
   | ---------- | ------------ | ------------------------------ |
   | id         | INT          | Primary key and auto increment |
   | name       | VARCHAR(100) | Not null                       |
   | email      | VARCHAR(255) | Not null and unique            |
   | created_at | TIMESTAMP    | Defaults to current timestamp  |

6. Execute an interactive MySQL client in the `db` container and show tables


7. Show that the table was created using PhpMyAdmin and add some sample data
	| name | email     |
	| ---- | --------- |
	| AJ   | aj@ex.com |
	| BS   | bs@ex.com |
	| CB   | cb@ex.com |

​	You should be able to show this screen to the evaluator

8. Retrieve the same sample data using postman and the sample java application. Save a copy of the output to `postman.log`.

​	You should be able to show postman and the log file to the evaluator

9. Clean up your containers by running `docker compose down -v`
10. Show that your containers are down and save it to a file: `docker container ls > clean.log`

### Committing & Merging

1. Add the `clean.log`, `create.sql`, `Dockerfile`, `compose.yml`, `Main.java`, `compose.log`, `containers.log`, and `postman.log` file changes to git staging. Show that only those files are added and save a copy of that to a file (`git.log`).

2. Add the `git.log` file to staging

3. Commit your code and write a commit message: `Finished implementing the practical features.`

4. Push your changes

5. In GitLab, create a merge request using your branch

6. Link the issue and mark it as closed by filling in the MR description


7. Review the code and leave a comment on line 5 of the Dockerfile saying "looks good"


8. Merge the changes
8. **LOG OUT OF THE WORKSTATION**

10. Celebrate (or despair)
