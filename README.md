# plateforme_trackerz

## Créer la DB Postgres (trackerz)

```sql
-- Création de la table des utilisateurs
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
);

-- Création de la table des étudiants
CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    firstname VARCHAR(100) NOT NULL,
    name VARCHAR(100) NOT NULL,
    age INTEGER CHECK (age >= 0),
    grade VARCHAR(10),
    average INT(10)
);

```

## 🧪 Lancer les tests unitaires + clean (Maven) + Jacoco

```bash
    mvn clean test -e
```

```bash
    mvn jacoco:report
```

```bash
    target/site/jacoco/index.html
```
