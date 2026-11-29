КПП. Лабораторна 10, варіант 1. Система обліку студентів.
Потрібні JDK 21, Maven і JavaFX 21.0.5 (залежність pom.xml).

Збирання: mvn clean package
Запуск справжнього GUI: mvn javafx:run
Перевірка ядра без GUI: java -Dfile.encoding=UTF-8 -cp target/classes kpp.student.HeadlessDemo

Модель: Student(id,name,age,group). Вік > 0; ім'я і група непорожні.
Дані in-memory зникають після запуску нового DAO/процесу — це вимога етапу 10.
TableView і CRUD звертаються до StudentService, який залежить від StudentDAO.

Для справжніх автоматизованих JavaFX-перевірок після запуску toolkit:
kpp.student.Main.createScene() повертає ту саму Scene, що використовується start().
CSS IDs: studentTable, nameField, ageField, groupField, addButton, updateButton,
deleteButton, clearButton, refreshButton, statusLabel. Розмір: 1040x680.

Сценарій CRUD: заповнити три поля → Додати; вибрати рядок → змінити поля →
Редагувати; вибрати рядок → Видалити. Listener вибору заповнює форму.
Вік 0, від'ємний або нецілий і порожні текстові поля відхиляються без зміни DAO.

stdout.txt — фактичний вивід HeadlessDemo (перевірка in-memory ядра).
Цей файл не видається за знімок IntelliJ IDEA чи JavaFX. Справжні знімки сцени
та знімки IntelliJ оформлюються окремо відповідно до методичних вказівок.
