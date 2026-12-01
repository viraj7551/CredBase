
# Problem Statement 	&#x1f30b;

Today users are getting engaged to infinite number of sites whether it may be related to profession, social, entertainment.
In order to access service user has to get register themselves, Remembering credentials for infinite site has become difficult for user so they keep common credentials to all sites which can be more dangerous from security point of view. Thereafter to manage credentials user can use credbase platform.

# Problem Solution  &#x1F50D; 
- CreadBase is an application which will help you to generate, store and access the credentials whenever you need.
- CredBase rich features such as to generate password, add credentials to local database and fetch the credentials from local database, credential hide & preview, remove credential from local database. Credbase will definitely address to the issue which user's are facing in above problem statement.

# Application Features &#10024; 

- Sign-in
- Sign-up
- Reset Password
     - Verify Email
     - Reset Password
- Generate Password
- Add Credentials
- Remove Credential
- Credentials List
- Session Tracking
- Validate Form Input
- Web & Mobile screen Responsive

# Technologies Used &#x1F680;
- HTML 5
- CSS
- JavaScript
- Java
- JDK 1.8
- Servlet
- JSP
- Apache Tomcat 9.0.93
- MYSQL
- JDBC
- Git Hub


# Steps to Setup Environment 	&#127942;

1. SQL Database setup
   - Download and Install MySQL Installer
     Note: During Installation keep username as "root" and password as per requirement. (according we have to update password into each Servlet file)

      Follow below sql queries:
      - create database credbase;
      - use credbase;
      - create table user_profile_info(user_id int primary key auto_increment,firstname varchar(10) Not Null, lastname varchar(10) not null, username varchar(10) not null, email varchar(30) not null);
      - create table user_password_info(password_id int primary key auto_increment, new_password varchar(15) not null, confirm_password varchar(15) not null, user_id int);
      - alter table user_password_info add constraint foreign key(user_id) references user_profile_info(user_id);
        
      - create table credentials(sitename varchar(20) NOT NULL, username varchar(20) NOT NULL, credential1 varchar(15) NOT NULL,
        userId varchar(10));
      - alter table credentials add constraint Foreign Key (user_id) references user_profile_info(user_id);

2. Clone the project into local workspace
     - git clone https://github.com/viraj7551/CredBase
3. Install Apache Tomcat Server 9.0

4. Open Project workspace into eclipse

5. Configure Apache Tomcat Server into project workspace
     - Window > Preferences > filter and select server > select runtime environment > add Apache tomcat server 9.0 > browse and select server root directory
       > click on apply
       
6. window where there is console and many other options below, select server tab, configure admin and http port

7. Run jsp file with server


# Application Snaps

1. Sign in page

<img src="./images/login.png">

2. Sign up page

<img src="./images/register.png">

3. verify Email page

<img src="./images/verifyEmail.png">

4. reset password page

<img src="./images/resetPassword.png">

5. generate password page

<img src="./images/generate password.png">

6. add credential page

<img src="./images/add credential.png">

7. credential list

<img src="./images/credential list1.png">

<img src="./images/credential list2.png">

<img src="./images/credential list3.png">
