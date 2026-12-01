package com.example.myapplication1;

import java.util.ArrayList;
import java.util.List;

public class UserStaticInfo {
    public final static String POSITION = "position";

    public static List<User> users = new ArrayList<>();

    public UserStaticInfo() {
        if (users.size() == 0)
            AddUsersInList();
    }

    private void AddUsersInList() {
        users.add(new User("Иван Петров", "Сдаю сессию, не беспокоить", 19, 1));
        users.add(new User("Анна Смирнова", "Гуляю с собакой", 22, 2));
        users.add(new User("Дмитрий Козлов", "На работе до 18:00", 27, 0));
        users.add(new User("Мария Новикова", "Люблю кофе и книги", 24, 1));
        users.add(new User("Алексей Волков", "Играю в футбол", 21, 2));
        users.add(new User("Екатерина Лебедева", "В отпуске до конца месяца", 30, 0));
        users.add(new User("Сергей Морозов", "Учу Java", 20, 1));
        users.add(new User("Ольга Соколова", "Готовлю ужин", 35, 2));
        users.add(new User("Никита Орлов", "Нет настроения", 18, 0));
        users.add(new User("Полина Зайцева", "Рисую, пишите позже", 23, 1));
        users.add(new User("Артём Фёдоров", "Еду в метро", 26, 2));
        users.add(new User("Виктория Попова", "Всем привет!", 29, 1));
    }
}