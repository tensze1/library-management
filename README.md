# Library Management System

Library Management System is a web-based application designed to manage library data such as books and related records. The application provides a backend server implemented with Node.js and Express and uses a MySQL database for persistent storage.

The system demonstrates a basic implementation of a library management module with database connectivity, server-side routing, and a simple client interface.

## Features

Management of library records
Communication with a MySQL database
Server-side API built with Express.js
Client-side interaction using JavaScript
Basic web interface for managing data

## Technology Stack

Backend
Node.js
Express.js

Database
MySQL

Frontend
HTML
CSS
JavaScript

## Project Structure

```text id="u3rxer"
library-management
│
├── server.js
├── db.js
├── package.json
├── script.js
├── style.css
├── routes
├── public
└── database.sql
```

## Installation

Clone the repository:

```bash id="mkqz74"
git clone https://github.com/tensze1/library-management.git
```

Navigate to the project directory:

```bash id="rhnk3e"
cd library-management
```

Install project dependencies:

```bash id="oj0ah5"
npm install
```

## Database Setup

Create a MySQL database and import the provided SQL schema file.

Example database configuration in `db.js`:

```javascript id="6j9g5o"
host: "localhost"
user: "root"
password: "your_password"
database: "library_db"
```

## Running the Application

Start the server using the following command:

```bash id="4w56q2"
node server.js
```

After starting the server, the application will run locally and can be accessed through a web browser.

## Usage

The system allows users to interact with library records through the web interface. Data is stored in a MySQL database and accessed through the backend server.

## Purpose of the Project

The project was created to demonstrate the following concepts:

Node.js server-side development
Express.js routing
Integration with a relational database
Basic web application architecture

## License

This project is available under the MIT License.

## Author

GitHub: https://github.com/tensze1
