{
"collection": {
"info": {
"_postman_id": "d3edeefd-c5d1-41f3-bab3-89c6dcb96b9b",
"name": "Test_Prog_1",
"schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json",
"updatedAt": "2025-10-14T09:57:43.000Z",
"createdAt": "2025-10-07T10:03:21.000Z",
"lastUpdatedBy": "48386626",
"uid": "48386626-d3edeefd-c5d1-41f3-bab3-89c6dcb96b9b"
},
"item": [
{
"name": "Prenotazione corse autobus",
"item": [
{
"name": "Auth & Setup (Accesso Pubblico)",
"item": [
{
"name": "Registra USER",
"id": "c9401948-7bbc-4e40-a323-982f6e992aad",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"method": "POST",
"header": [],
"body": {
"mode": "raw",
"raw": "{\r\n  \"name\": \"Figaro\",\r\n  \"email\": \"nuovo.figaro@test.it\",\r\n  \"password\": \"SuperSecurePass123!\",\r\n  \"roles\": [\"USER\"],\r\n  \"credit\": 500.00\r\n}",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/register",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"register"
]
}
},
"response": [],
"uid": "48386626-c9401948-7bbc-4e40-a323-982f6e992aad"
},
{
"name": "Registra ADMIN",
"id": "bc2e538d-3096-4727-bde1-d597a9b481c2",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"method": "POST",
"header": [],
"body": {
"mode": "raw",
"raw": "{\r\n  \"name\": \"Admin Uno\",\r\n  \"email\": \"nuovo.admin@test.it\",\r\n  \"password\": \"SuperSecurePass123!\",\r\n  \"roles\": [\"ADMIN\"],\r\n  \"credit\": 500.00\r\n}",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/register",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"register"
]
}
},
"response": [],
"uid": "48386626-bc2e538d-3096-4727-bde1-d597a9b481c2"
},
{
"name": "Login USER",
"id": "4da9957c-42ef-42af-93cc-ce1cda31e78a",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "noauth"
},
"method": "POST",
"header": [],
"body": {
"mode": "raw",
"raw": "{\r\n  \"email\": \"nuovo.figaro@test.it\",\r\n  \"password\": \"SuperSecurePass123!\"\r\n}",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/login",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"login"
]
}
},
"response": [],
"uid": "48386626-4da9957c-42ef-42af-93cc-ce1cda31e78a"
},
{
"name": "Login ADMIN",
"id": "77729f06-14dd-4ac4-8809-db08a093cea0",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"method": "POST",
"header": [],
"body": {
"mode": "raw",
"raw": "{\r\n  \"email\": \"nuovo.admin@test.it\",\r\n  \"password\": \"SuperSecurePass123!\"\r\n}",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/login",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"login"
]
}
},
"response": [],
"uid": "48386626-77729f06-14dd-4ac4-8809-db08a093cea0"
}
],
"id": "bdd01e2c-97d4-4450-995b-d69f8d5ca260",
"uid": "48386626-bdd01e2c-97d4-4450-995b-d69f8d5ca260"
},
{
"name": "User Actions (USER/ADMIN)",
"item": [
{
"name": "Ottieni i miei Dati",
"id": "49d28f8d-2956-4908-a6ed-1874a43e4fc9",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5hZG1pbkB0ZXN0Lml0IiwiaWF0IjoxNzYwNDM0OTk1LCJleHAiOjE3NjA0Mzg1OTV9.VqDGa56sH-as37IwDytJp1OZpzVCYwSujn189SqWIg72dM8I7IzYX4oxT50yondFzZtyXkAs-jDjcvGveFoUNA",
"type": "string"
}
]
},
"method": "GET",
"header": [],
"url": {
"raw": "http://localhost:8080/me",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"me"
]
}
},
"response": [],
"uid": "48386626-49d28f8d-2956-4908-a6ed-1874a43e4fc9"
},
{
"name": "Ricarica Credito (+20)",
"id": "02ed19cd-e09d-40e2-992d-b810ca35dd2e",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5maWdhcm9AdGVzdC5pdCIsImlhdCI6MTc2MDQzNDk4MywiZXhwIjoxNzYwNDM4NTgzfQ.-Om05tqWL8HDMO0R1p2fHBQXCrRhn8gSadnk896A5NodDUXMGMSFKS0Vnkrw6J-l9Ar_iuSW4cmgIG4GTi3S1A",
"type": "string"
}
]
},
"method": "PATCH",
"header": [],
"body": {
"mode": "raw",
"raw": "{ \"amount\": 20 }",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/me/credit/toup",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"me",
"credit",
"toup"
]
}
},
"response": [],
"uid": "48386626-02ed19cd-e09d-40e2-992d-b810ca35dd2e"
},
{
"name": "Prova Ricarica Negativa",
"id": "8bc6f419-6a0b-4545-8911-33585f658635",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5maWdhcm9AdGVzdC5pdCIsImlhdCI6MTc2MDQzNDk4MywiZXhwIjoxNzYwNDM4NTgzfQ.-Om05tqWL8HDMO0R1p2fHBQXCrRhn8gSadnk896A5NodDUXMGMSFKS0Vnkrw6J-l9Ar_iuSW4cmgIG4GTi3S1A",
"type": "string"
}
]
},
"method": "PATCH",
"header": [],
"body": {
"mode": "raw",
"raw": "{ \"amount\": 0 }",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/me/credit/toup",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"me",
"credit",
"toup"
]
}
},
"response": [],
"uid": "48386626-8bc6f419-6a0b-4545-8911-33585f658635"
},
{
"name": "Dati senza Token (401)",
"id": "32e04982-5c17-46f9-8ada-a8f5b2c600de",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"method": "GET",
"header": [],
"body": {
"mode": "raw",
"raw": "{ \"amount\": 20 }",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/me",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"me"
]
}
},
"response": [],
"uid": "48386626-32e04982-5c17-46f9-8ada-a8f5b2c600de"
}
],
"id": "9ab51807-6539-4d82-8111-075136719c88",
"uid": "48386626-9ab51807-6539-4d82-8111-075136719c88"
},
{
"name": "Trip Management (ADMIN Only)",
"item": [
{
"name": "Crea Corsa 1 (ADMIN)",
"id": "7c794591-7ab9-4a87-bfb0-0d092e907b4e",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5hZG1pbkB0ZXN0Lml0IiwiaWF0IjoxNzYwNDM0OTk1LCJleHAiOjE3NjA0Mzg1OTV9.VqDGa56sH-as37IwDytJp1OZpzVCYwSujn189SqWIg72dM8I7IzYX4oxT50yondFzZtyXkAs-jDjcvGveFoUNA",
"type": "string"
}
]
},
"method": "POST",
"header": [],
"body": {
"mode": "raw",
"raw": "{\r\n  \"origin\": \"Catania\",\r\n  \"destination\": \"Palermo\",\r\n  \"departureTime\": \"2025-11-01T09:30:00\",\r\n  \"price\": 19.90\r\n}",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/trips",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"trips"
]
}
},
"response": [],
"uid": "48386626-7c794591-7ab9-4a87-bfb0-0d092e907b4e"
},
{
"name": "Crea Corsa 2 (ADMIN)",
"id": "fcbf12f3-97df-4a84-873a-c2fb38bce642",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5hZG1pbkB0ZXN0Lml0IiwiaWF0IjoxNzYwNDM0OTk1LCJleHAiOjE3NjA0Mzg1OTV9.VqDGa56sH-as37IwDytJp1OZpzVCYwSujn189SqWIg72dM8I7IzYX4oxT50yondFzZtyXkAs-jDjcvGveFoUNA",
"type": "string"
}
]
},
"method": "POST",
"header": [],
"body": {
"mode": "raw",
"raw": "{\r\n  \"origin\": \"Palermo\",\r\n  \"destination\": \"Catania\",\r\n  \"departureTime\": \"2025-11-01T18:45:00\",\r\n  \"price\": 22.50\r\n}",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/trips",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"trips"
]
}
},
"response": [],
"uid": "48386626-fcbf12f3-97df-4a84-873a-c2fb38bce642"
},
{
"name": "Prova Crea Corsa (USER)",
"id": "01f458d4-8622-429a-9e6f-f7fd7b57409c",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5maWdhcm9AdGVzdC5pdCIsImlhdCI6MTc2MDQzNDk4MywiZXhwIjoxNzYwNDM4NTgzfQ.-Om05tqWL8HDMO0R1p2fHBQXCrRhn8gSadnk896A5NodDUXMGMSFKS0Vnkrw6J-l9Ar_iuSW4cmgIG4GTi3S1A",
"type": "string"
}
]
},
"method": "POST",
"header": [],
"body": {
"mode": "raw",
"raw": "{\r\n  \"origin\": \"Roma\",\r\n  \"destination\": \"Catania\",\r\n  \"departureTime\": \"2025-11-01T18:45:00\",\r\n  \"price\": 22.50\r\n}",
"options": {
"raw": {
"language": "json"
}
}
},
"url": {
"raw": "http://localhost:8080/trips",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"trips"
]
}
},
"response": [],
"uid": "48386626-01f458d4-8622-429a-9e6f-f7fd7b57409c"
},
{
"name": "Elenca Corse (Pubblico)",
"id": "267dce49-c1b9-42a2-a007-646cd986712e",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"method": "GET",
"header": [],
"url": {
"raw": "http://localhost:8080/trips?origin=Catania&destination=Palermo",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"trips"
],
"query": [
{
"key": "origin",
"value": "Catania"
},
{
"key": "destination",
"value": "Palermo"
}
]
}
},
"response": [],
"uid": "48386626-267dce49-c1b9-42a2-a007-646cd986712e"
},
{
"name": "Elenca con Filtro",
"id": "af54a1b2-aac3-4d3a-a72b-caa2ebec8b6a",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"method": "GET",
"header": [],
"url": {
"raw": "http://localhost:8080/trips?origin=Palermo&destination=Catania",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"trips"
],
"query": [
{
"key": "origin",
"value": "Palermo"
},
{
"key": "destination",
"value": "Catania"
}
]
}
},
"response": [],
"uid": "48386626-af54a1b2-aac3-4d3a-a72b-caa2ebec8b6a"
}
],
"id": "fd1cfcf8-df64-4795-9801-14d853531357",
"uid": "48386626-fd1cfcf8-df64-4795-9801-14d853531357"
},
{
"name": "Business Logic (Buy Trip)",
"item": [
{
"name": "Acquisto Riuscito",
"id": "73d5e98e-0f78-410a-a767-2cbcea645d12",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5maWdhcm9AdGVzdC5pdCIsImlhdCI6MTc2MDQzNDk4MywiZXhwIjoxNzYwNDM4NTgzfQ.-Om05tqWL8HDMO0R1p2fHBQXCrRhn8gSadnk896A5NodDUXMGMSFKS0Vnkrw6J-l9Ar_iuSW4cmgIG4GTi3S1A",
"type": "string"
}
]
},
"method": "POST",
"header": [],
"url": {
"raw": "http://localhost:8080/trips/1/buy",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"trips",
"1",
"buy"
]
}
},
"response": [],
"uid": "48386626-73d5e98e-0f78-410a-a767-2cbcea645d12"
},
{
"name": "Acquisto Fallito (422)",
"id": "903950cf-d34d-487f-85ea-2942183fc76d",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5maWdhcm9AdGVzdC5pdCIsImlhdCI6MTc2MDQzNDk4MywiZXhwIjoxNzYwNDM4NTgzfQ.-Om05tqWL8HDMO0R1p2fHBQXCrRhn8gSadnk896A5NodDUXMGMSFKS0Vnkrw6J-l9Ar_iuSW4cmgIG4GTi3S1A",
"type": "string"
}
]
},
"method": "POST",
"header": [],
"url": {
"raw": "http://localhost:8080/trips/5/buy",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"trips",
"5",
"buy"
]
}
},
"response": [],
"uid": "48386626-903950cf-d34d-487f-85ea-2942183fc76d"
},
{
"name": "Verifica Saldo Finale",
"id": "abeb0896-40d5-4b91-b93c-3f7b818a966f",
"protocolProfileBehavior": {
"disableBodyPruning": true
},
"request": {
"auth": {
"type": "bearer",
"bearer": [
{
"key": "token",
"value": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJudW92by5maWdhcm9AdGVzdC5pdCIsImlhdCI6MTc2MDQzNDk4MywiZXhwIjoxNzYwNDM4NTgzfQ.-Om05tqWL8HDMO0R1p2fHBQXCrRhn8gSadnk896A5NodDUXMGMSFKS0Vnkrw6J-l9Ar_iuSW4cmgIG4GTi3S1A",
"type": "string"
}
]
},
"method": "GET",
"header": [],
"url": {
"raw": "http://localhost:8080/me",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"me"
]
}
},
"response": [],
"uid": "48386626-abeb0896-40d5-4b91-b93c-3f7b818a966f"
}
],
"id": "7ad0a533-32bc-47db-9555-a8443b595cda",
"uid": "48386626-7ad0a533-32bc-47db-9555-a8443b595cda"
}
],
"id": "d3b4b5c3-d77b-409e-b5cd-5ca0b5c7f33f",
"uid": "48386626-d3b4b5c3-d77b-409e-b5cd-5ca0b5c7f33f"
}
]
}
}