GitHub Access Report

Overview



GitHub Access Report is a Spring Boot application that generates a report showing which users have access to which repositories in a GitHub organization.

It fetches repository and collaborator information using the GitHub REST API and displays the results through a REST endpoint and a simple web form.

Features



Fetch repositories from a GitHub organization



Retrieve collaborators for each repository



Generate a user-to-repositories access report



REST API endpoint for report generation



Simple HTML form to query the report



Built using Spring Boot



Technologies Used



Java 17



Spring Boot



Maven



GitHub REST API



HTML + JavaScript







&#x09;src/main/java/com/sai/github\_access\_report │ ├── controller → REST controllers ├── service → Business logic ├── client → GitHub API calls └── model → Data models

src/main/resources │ ├── static/index.html └── application.properties



API Endpoint

Generate Access Report



GET /api/access-report

http://localhost:8080/api/access-report?username=BhargavSai29\&startDate=2023-01-01\&endDate=2026-12-31

{

&#x20; "BhargavSai29": \[

&#x20;   "repo1",

&#x20;   "repo2"

&#x20; ]

}



Running the Application



Clone the repository:



git clone https://github.com/yourusername/github-access-report.git



Navigate to the project folder:



cd github-access-report



Run the application:



mvnw spring-boot:run



Open browser:



http://localhost:8080



Configuration



Update application.properties:



github.token=YOUR\_GITHUB\_TOKEN

github.org=YOUR\_ORG\_OR\_USERNAME

Author



Sai

