package com.korit.study.ch14_2;

import java.time.LocalDateTime;

public class TodoRegisterDto {
    String content;
    User user;

    public TodoRegisterDto(String content, User user) {
        this.content = content;
        this.user = user;
    }

    @Override
    public String toString() {
        return "TodoRegisterDto{" +
                "content='" + content + '\'' +
                ", user=" + user +
                '}';
    }

    Todo toTodo(){
        return new Todo(0,content,user, LocalDateTime.now());
    }
}
