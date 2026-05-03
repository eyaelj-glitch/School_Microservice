# 🏫 School Microservice

\---

## 📋 Description

Microservice REST développé avec Spring Boot et Spring Data JPA pour la gestion d'une école (étudiants, instructeurs, cours, départements).

\---

## 🛠️ Technologies

* Java 21
* Spring Boot 4.0.6
* Spring Data JPA / Hibernate
* PostgreSQL
* Lombok
* Maven

\---

## 🏗️ Architecture

```
src/main/java/edu/isgb/school/
├── entities/        → Classes JPA (School, Student, Instructor, Course, Department, Address)
├── repositories/    → Interfaces Spring Data JPA
├── service/         → Logique métier (SchoolService)
└── controller/      → REST API (TestSchoolController)
```

\---

## 🗄️ Base de données

* SGBD : PostgreSQL
* Database : schooldb
* Port : 5432

\---

## 🔗 Relations JPA

|Relation|Type|Direction|
|-|-|-|
|School → Department|OneToMany|Bidirectionnel|
|School → Student|OneToMany|Bidirectionnel|
|School → Instructor|OneToMany|Bidirectionnel|
|Student → Address|OneToOne|Unidirectionnel|
|Instructor ↔ Course|ManyToMany|Bidirectionnel|

\---

## 🚀 Lancer le projet

1. Créer la base de données PostgreSQL : `schooldb`
2. Configurer `application.properties` :

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/schooldb
spring.datasource.username=postgres
spring.datasource.password=votre\_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

3. Lancer `SchoolApplication.java`
4. API disponible sur : `http://localhost:8080/api`

\---

## 📡 Endpoints REST

|Method|URL|Description|
|-|-|-|
|POST|/api/schools|Créer une école|
|GET|/api/schools/{id}|Récupérer une école par id|
|POST|/api/students?schoolId={id}|Créer un étudiant|
|GET|/api/students|Lister tous les étudiants|
|POST|/api/instructors|Créer un instructeur|
|GET|/api/instructors?name={name}|Chercher instructeur par nom|
|GET|/api/instructors/{id}|Récupérer un instructeur par id|
|GET|/api/instructors/{id}/courses|Lister les cours d'un instructeur|
|POST|/api/instructors/{id}/courses|Ajouter un cours à un instructeur|
|GET|/api/courses/{id}|Récupérer un cours par id|



