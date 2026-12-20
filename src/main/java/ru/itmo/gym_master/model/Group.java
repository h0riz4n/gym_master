package ru.itmo.gym_master.model;

import ru.itmo.gym_master.model.enums.Age;

public class Group {
    //название группы
    private String title;

    //тип (взрослая или детская)
    private Age age;

    //длительность (в минутах)
    private int duration;

    public Group(String title, Age age, int duration) {
        this.title = title;
        this.age = age;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public Age getAge() {
        return age;
    }

    public int getDuration() {
        return duration;
    }
}