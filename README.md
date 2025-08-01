# Main-Api for DUHD

When you are **a new developer**, please read and follow the instructions to run the application and test it. 

The following technologies use this application:
- Java Framework: Spring Boot 3.5.3
- Java Version: 24
- MySql: 8.0 and above
- Maven
- Reactive Programming for Java
- Test: Unit test & Integration test

# Set up code

After you have done "git clone" from the repository, you will see the **setup.sh** file which was added to copy the **.env.example** to the **.env** file.

The .env file is for your local configuration when you work with the code based. You don't need to **commit** it to the remote repository.

Please follow the following commands to set up your development.

> 1. chmod +x setup.sh
> 2. ./setup.sh

You will see the .env file and you can enter your local configuration settings.

# Test and Run Application

You can test and run the application using the following commands.

## Local Environment
Before running the application, you need to install the necessary dependencies. If you have already installed those previously, you can build the application and run it as **dev**. 

#### Run Application
**Install dependencies:**
> Command: **mvn clean install**

**Build the application:**
> Command: **mvn clean package**

**Run the application:**
> Command: **mvn spring-boot:run -Dspring-boot.run.profiles=dev**

#### Run Test Cases
**Run only unit tests:**
> Command: **mvn test**

**Run only integration tests:**
> Command: **mvn verify -DskipUnitTests**

** Run both Unit and Integration tests:**
> Command: **mvn verify**

** Run specified test cases**
> Command:
>  **mvn test -Dtest=BuildingTypeRepositoryUnitTest**
>  **mvn verify -Dit.test=BuildingTypeRepositoryIT**

