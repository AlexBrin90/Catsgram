package ru.yandex.practicum.catsgram.model;

import lombok.Data;

import java.time.Instant;

@Data
public class User {

    private Long id; //уникальный идентификатор пользователя
    private String username; //имя пользователя
    private String email; //электронная почта пользователя
    private String password; //пароль пользователя
    private Instant registrationDate; //дата и время регистрации
}
