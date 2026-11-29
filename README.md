# depence — Expense tracker

A small expense-tracking web application built with Java Servlets and JSP (Jakarta EE). The interface is in French.

## Features

- **Add an expense**: date, description, amount and category
- **See all expenses** with the running total and count
- **Filter by category** (Alimentation, Transport, Logement, Loisirs, Santé, Autre)
- **Delete** an expense, with a confirmation prompt

Expenses are kept in memory, so they are lost when the server restarts.

## Tech stack

- Java 17, Jakarta Servlet 6 / JSP 3.1
- Maven (WAR packaging), also importable as an Eclipse Dynamic Web Project
- Apache Tomcat 10.1+
- Vanilla JavaScript for the current-month label and form checks

## Run locally

```bash
mvn package
cp target/depence.war $CATALINA_HOME/webapps/
$CATALINA_HOME/bin/startup.sh
```

Then open http://localhost:8080/depence/.

In Eclipse: **Import → Existing Projects into Workspace**, then **Run on Server** with Tomcat 10.1.

## Routes

| Route | Method | Description |
|---|---|---|
| `/liste` | GET | All expenses and total |
| `/ajouter` | POST | Create an expense |
| `/filtrer?categorie=` | GET | Expenses in one category, with its total |
| `/supprimer?id=` | GET | Delete an expense |

## Project structure

```
src/main/java/modele/depense.java          expense model
src/main/java/dao/DepenseRepository.java   in-memory storage and totals
src/main/java/servlet/                     one servlet per route
src/main/webapp/index.jsp                  main view
src/main/webapp/app.js, style.css          front-end
```
