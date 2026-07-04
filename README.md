# Apache Ignite 3 Subscriber Application

This project is a lightweight Java application demonstrating how to connect to an **Apache Ignite 3** cluster using the **Thin Client**. The project simulates a telecom subscriber usage scenario where dummy subscribers are created, updated with random data/SMS/call usage, and then fetched from the In-Memory Data Grid using ANSI SQL operations.

## Architecture & Technologies
* **Apache Ignite 3:** In-Memory Data Grid and distributed SQL database.
* **Java 17 & Maven:** Core application backend.
* **Ignite Thin Client:** Used for lightweight communication with the cluster over port `10800` without joining the cluster topology.
* **Docker & Docker Compose:** Used to spin up the Ignite 3 node and automatically initialize the cluster.

## Prerequisites
* Docker and Docker Compose installed
* Java 17 installed
* Maven installed

## Project Structure
* `docker-compose.yml`: Spins up the Ignite 3 node and handles automatic cluster initialization.
* `pom.xml`: Minimal configuration containing only the Ignite 3 Thin Client dependency.
* `Subscriber.java`: POJO representing the subscriber entity.
* `IgniteApp.java`: The main executable class containing the business logic (DDL and DML SQL queries).

## How to Run

### 1. Start the Ignite Cluster
Before running the Java application, the Ignite node must be up and the cluster must be initialized. The provided `docker-compose.yml` handles both.

Run the following command in the project root:
```bash
docker-compose up -d
```
*Note: Wait a few seconds for the `ignite-init` service to complete the cluster initialization. The thin client will reject connections until the cluster is fully initialized.*

### 2. Run the Java Application
Once the Ignite node is ready, you can run the application directly via Maven:

```bash
mvn clean compile exec:java -Dexec.mainClass="com.example.ignite.IgniteApp"
```

*(Alternatively, you can import the project into your IDE and run the `IgniteApp` class directly.)*

## What the Application Does
1. Connects to `127.0.0.1:10800` via the Thin Client.
2. Executes a `CREATE TABLE` query if the `Subscriber` table doesn't exist.
3. Clears the table data via a `DELETE` query to ensure idempotency.
4. Inserts 5 dummy subscribers (`CUST-1` to `CUST-5`) with `0` initial usage.
5. Generates random data, SMS, and call usage values and applies them via an `UPDATE` query.
6. Retrieves the updated records using a `SELECT` query and prints the final state to the console.
