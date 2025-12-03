<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>StudentEval Documentation</title>
    <!-- Load Tailwind CSS -->
    <script src="https://cdn.tailwindcss.com"></script>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;700&display=swap" rel="stylesheet">
    <style>
        body {
            font-family: 'Inter', sans-serif;
            background-color: #f7f9fb;
        }
        .code-block {
            background-color: #1e293b; /* Slate-800 */
            color: #f0fdf4; /* Green-50 */
            padding: 1rem;
            border-radius: 0.5rem;
            overflow-x: auto;
            font-family: monospace;
            white-space: pre-wrap;
            word-break: break-all;
        }
        .card {
            box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -2px rgba(0, 0, 0, 0.06);
        }
    </style>
</head>
<body class="p-4 md:p-8">

    <div class="max-w-4xl mx-auto">
        <!-- Header Section -->
        <header class="mb-8 p-6 bg-white rounded-xl shadow-lg border-t-4 border-indigo-600">
            <h1 class="text-3xl font-bold text-gray-900 mb-2 flex items-center">
                <span class="text-indigo-600 text-4xl mr-3">🎓</span> Student Evaluation Platform
            </h1>
            <p class="text-lg text-gray-600">
                This repository contains the backend and deployment configuration for the Student Evaluation Platform, a Spring Boot application designed to manage course enrollment, professor assignments, and student evaluation submissions.
            </p>
            <p class="text-md text-gray-500 mt-2">
                The application is containerized using Docker Compose for easy setup and uses MySQL for persistence, managed with Flyway for database migration.
            </p>
        </header>

        <!-- Technologies Used -->
        <section id="technologies" class="mb-8 card bg-white p-6 rounded-xl">
            <h2 class="text-2xl font-semibold text-gray-800 mb-4 flex items-center">
                Technologies Used
            </h2>
            <p class="text-gray-700 mb-4">
                The Student Evaluation Platform is built using modern Java and containerization tools:
            </p>
            <ul class="space-y-2 list-none pl-0">
                <li class="bg-indigo-50 p-3 rounded-lg flex items-start">
                    <span class="font-bold w-40 text-indigo-700">Backend Framework:</span> 
                    <span class="flex-1 text-gray-700">**Spring Boot** (Java 17+) for rapid, production-ready RESTful services.</span>
                </li>
                <li class="bg-indigo-50 p-3 rounded-lg flex items-start">
                    <span class="font-bold w-40 text-indigo-700">Containerization:</span> 
                    <span class="flex-1 text-gray-700">**Docker** and **Docker Compose** for defining and running the multi-container application stack.</span>
                </li>
                <li class="bg-indigo-50 p-3 rounded-lg flex items-start">
                    <span class="font-bold w-40 text-indigo-700">Database:</span> 
                    <span class="flex-1 text-gray-700">**MySQL 8.0** for robust relational data persistence.</span>
                </li>
                <li class="bg-indigo-50 p-3 rounded-lg flex items-start">
                    <span class="font-bold w-40 text-indigo-700">Database Migration:</span> 
                    <span class="flex-1 text-gray-700">**Flyway** for version-controlling the database schema.</span>
                </li>
                <li class="bg-indigo-50 p-3 rounded-lg flex items-start">
                    <span class="font-bold w-40 text-indigo-700">Build Tool:</span> 
                    <span class="flex-1 text-gray-700">**Maven 3.9** for dependency management and project building.</span>
                </li>
                <li class="bg-indigo-50 p-3 rounded-lg flex items-start">
                    <span class="font-bold w-40 text-indigo-700">Templating:</span> 
                    <span class="flex-1 text-gray-700">**Thymeleaf** for server-side rendering of web pages.</span>
                </li>
            </ul>
        </section>

        <!-- Quick Start -->
        <section id="quick-start" class="mb-8 card bg-white p-6 rounded-xl">
            <h2 class="text-2xl font-semibold text-gray-800 mb-4 flex items-center">
                Quick Start (Docker Compose)
            </h2>
            <p class="text-gray-700 mb-6">
                The fastest way to get the entire application stack (MySQL database and Spring Boot application) running is by using Docker Compose.
            </p>

            <h3 class="text-xl font-medium text-gray-700 mb-3">Prerequisites</h3>
            <ul class="list-disc list-inside space-y-2 mb-6 ml-4">
                <li><strong class="text-gray-800">Docker:</strong> Ensure Docker Desktop (or Docker Engine) is installed and running on your system.</li>
                <li><strong class="text-gray-800">Git:</strong> Basic knowledge of Git for cloning the repository.</li>
            </ul>

            <h3 class="text-xl font-medium text-gray-700 mb-3">Setup Steps</h3>
            <div class="space-y-6">
                <!-- Step 1 -->
                <div>
                    <h4 class="font-semibold text-lg text-indigo-600 mb-1">1. Clone the Repository:</h4>
                    <div class="code-block">
                        git clone [YOUR_REPOSITORY_URL]
                        cd StudentEval
                    </div>
                </div>

                <!-- Step 2 -->
                <div>
                    <h4 class="font-semibold text-lg text-indigo-600 mb-1">2. Build and Run the Services:</h4>
                    <p class="text-gray-700 mb-2">
                        Run the following command in the project root directory. The <code class="text-yellow-300">--build</code> flag is necessary to compile the Java application and create the Docker image for the first time.
                    </p>
                    <div class="code-block">
                        docker compose up --build
                    </div>
                    <p class="text-sm text-gray-500 mt-2 italic">
                        The build process may take a few minutes initially as it downloads base images (Maven/OpenJDK) and resolves Spring Boot dependencies.
                    </p>
                </div>

                <!-- Step 3 -->
                <div>
                    <h4 class="font-semibold text-lg text-indigo-600 mb-1">3. Access the Application:</h4>
                    <p class="text-gray-700 mb-2">Once the logs settle and you see "Started StudentEvalApplication," the application is ready.</p>
                    <ul class="list-disc list-inside ml-4 space-y-1 text-gray-700">
                        <li><strong>Frontend Access (Browser):</strong> Open your browser and navigate to: <code class="bg-gray-100 p-1 rounded">http://localhost:8080</code></li>
                        <li><strong>MySQL Database:</strong> Accessible externally at <code class="bg-gray-100 p-1 rounded">localhost:3306</code> (for tooling like DBeaver or MySQL Workbench).</li>
                    </ul>
                </div>

                <!-- Step 4 -->
                <div>
                    <h4 class="font-semibold text-lg text-indigo-600 mb-1">4. Stopping the Services:</h4>
                    <p class="text-gray-700 mb-1">To stop and remove the containers, networks, and volumes (but preserving the database data):</p>
                    <div class="code-block mb-3">
                        docker compose down
                    </div>
                    <p class="text-gray-700 mb-1">To stop and remove all data (containers, networks, and the <code class="text-yellow-300">db-data</code> volume):</p>
                    <div class="code-block">
                        docker compose down -v
                    </div>
                </div>
            </div>
        </section>

        <!-- Configuration Details -->
        <section id="config" class="mb-8 card bg-white p-6 rounded-xl">
            <h2 class="text-2xl font-semibold text-gray-800 mb-4 flex items-center">
                Configuration Details
            </h2>
            <p class="text-gray-700 mb-6">
                The core of the application's environment is defined in three files: <code class="bg-gray-100 p-1 rounded">docker-compose.yml</code>, <code class="bg-gray-100 p-1 rounded">application.yml</code>, and <code class="bg-gray-100 p-1 rounded">Dockerfile</code>.
            </p>

            <h3 class="text-xl font-medium text-gray-700 mb-3">docker-compose.yml</h3>
            <p class="text-gray-700 mb-3">Defines the two main services and their communication:</p>
            <div class="overflow-x-auto mb-6">
                <table class="w-full text-sm text-left text-gray-500 rounded-lg overflow-hidden">
                    <thead class="text-xs text-gray-700 uppercase bg-gray-50">
                        <tr>
                            <th scope="col" class="px-6 py-3">Service</th>
                            <th scope="col" class="px-6 py-3">Image/Source</th>
                            <th scope="col" class="px-6 py-3">Description</th>
                            <th scope="col" class="px-6 py-3">Ports</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr class="bg-white border-b">
                            <td class="px-6 py-4 font-medium text-gray-900 whitespace-nowrap">db</td>
                            <td class="px-6 py-4">mysql:8.0</td>
                            <td class="px-6 py-4">The MySQL database server.</td>
                            <td class="px-6 py-4">3306:3306</td>
                        </tr>
                        <tr class="bg-white">
                            <td class="px-6 py-4 font-medium text-gray-900 whitespace-nowrap">student-eval-application</td>
                            <td class="px-6 py-4">(Built from Dockerfile)</td>
                            <td class="px-6 py-4">The Spring Boot backend.</td>
                            <td class="px-6 py-4">8080:8080</td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <h3 class="text-xl font-medium text-gray-700 mb-3">application.yml (Database Connection)</h3>
            <p class="text-gray-700 mb-2">The application uses Docker's internal networking for service resolution.</p>
            <div class="code-block mb-4">
                spring:
                  datasource:
                    # Uses the service name 'db' as the hostname
                    url: jdbc:mysql://db:3306/studentevaldb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
                    username: springuser
                    password: springpass
            </div>
            <p class="text-sm text-gray-600 italic">
                The parameter <code class="bg-gray-100 p-1 rounded">allowPublicKeyRetrieval=true</code> is critical for newer MySQL 8 Docker images to resolve authentication issues with the Java JDBC driver.
            </p>

            <h3 class="text-xl font-medium text-gray-700 mt-6 mb-3">Dockerfile (Optimized Build)</h3>
            <p class="text-gray-700 mb-2">The application uses a **multi-stage build** for an optimized and small final image size.</p>

            <h4 class="font-semibold text-lg text-indigo-600 mb-1">Build Strategy:</h4>
            <ul class="list-disc list-inside ml-4 space-y-2 text-gray-700">
                <li>The `build` stage uses <code class="bg-gray-100 p-1 rounded">maven:3.9.6-eclipse-temurin-17</code> to compile the code.</li>
                <li>Dependencies are downloaded first (<code class="bg-gray-100 p-1 rounded">mvn dependency:go-offline</code>) and cached. If only source code changes, this expensive step is skipped, making subsequent rebuilds very fast.</li>
                <li>The final stage uses the lightweight **JRE** image (<code class="bg-gray-100 p-1 rounded">eclipse-temurin:17-jre-focal</code>) to minimize the final container size and attack surface.</li>
            </ul>
        </section>

        <!-- Development -->
        <section id="development" class="mb-8 card bg-white p-6 rounded-xl">
            <h2 class="text-2xl font-semibold text-gray-800 mb-4 flex items-center">
             Development
            </h2>

            <h3 class="text-xl font-medium text-gray-700 mb-3">Running the Application Locally (Without Docker)</h3>
            <p class="text-gray-700 mb-4">
                If you prefer to run the application directly from your IDE:
            </p>
            <ol class="list-decimal list-inside ml-4 space-y-3 text-gray-700">
                <li><strong class="text-gray-800">Start MySQL:</strong> Use <code class="bg-gray-100 p-1 rounded">docker compose up db</code> to run only the database container.</li>
                <li><strong class="text-gray-800">Update Config:</strong> Ensure your local <code class="bg-gray-100 p-1 rounded">application.yml</code> points to <code class="bg-gray-100 p-1 rounded">localhost:3306</code> (or whatever host your Docker daemon exposes) instead of <code class="bg-gray-100 p-1 rounded">db:3306</code>.</li>
                <li><strong class="text-gray-800">Run:</strong> Execute the `main` method in <code class="bg-gray-100 p-1 rounded">StudentEvalApplication.java</code>.</li>
            </ol>

            <h3 class="text-xl font-medium text-gray-700 mt-6 mb-3">Database Migrations (Flyway)</h3>
            <p class="text-gray-700 mb-4">
                All schema changes should be managed through **Flyway**. Migration files are expected to be placed in <code class="bg-gray-100 p-1 rounded">src/main/resources/db/migration/</code> and follow the standard naming convention (e.g., <code class="bg-gray-100 p-1 rounded">V1__init_schema.sql</code>).
            </p>
            <p class="text-gray-700">
                On startup, Flyway will automatically apply any pending migrations to the <code class="bg-gray-100 p-1 rounded">studentevaldb</code> database.
            </p>
        </section>

        <!-- Footer -->
        <footer class="mt-10 pt-4 text-center text-sm text-gray-500 border-t">
            Generated Documentation for StudentEval Platform.
        </footer>
    </div>

</body>
</html>
