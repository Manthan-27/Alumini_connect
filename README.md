Alumni Search Web Application
Project Overview

This is a Spring Boot web application that allows users to search for alumni profiles from a specified educational institution. Users can input the university name, current designation, and an optional pass-out year. The application stores alumni data in a PostgreSQL database.

Note: The LinkedIn data scraping using PhantomBuster could not be fully implemented due to limitations in available Phantoms and API access.

Features Implemented

Add Alumni Data: Users can create new alumni entries via REST API.

Search Alumni: Users can search for alumni by university, role, and pass-out year.

View All Alumni: Endpoint to retrieve all saved alumni from the database.

Database Integration: PostgreSQL is used to persist alumni data.

Validation: Basic input validation using Spring Boot and Jakarta Validation.

Technical Stack

Backend: Java, Spring Boot, Spring Data JPA

Database: PostgreSQL

API Layer: REST endpoints

Build Tool: Maven

API Endpoints

POST /api/alumni/search – Search for alumni by filters.

GET /api/alumni/all – Retrieve all alumni data.

POST /api/alumni – Add a new alumni entry manually.

Sample POST Request for adding an alumni:

{
  "name": "Manthan Shetty",
  "currentRole": "Aspiring Full Stack Developer",
  "university": "XYZ University",
  "location": "Bangalore",
  "linkedinHeadline": "Aspiring Full Stack Developer | Java | Spring Boot",
  "passoutYear": 2025
}

Limitations

PhantomBuster Integration Not Implemented: Due to free-tier limitations and lack of a dedicated “Alumni Search” Phantom, automatic LinkedIn alumni scraping is not available.

Manual Data Entry Required: Currently, users must manually input alumni data to store in the database.

Scaling Limitations: Free PhantomBuster accounts have strict limits on number of profiles processed per day.

How to Run

Clone the repository:

git clone <repository-url>


Configure PostgreSQL database in application.properties.

Build and run the application:

mvn spring-boot:run


Use Postman or any REST client to interact with endpoints.
