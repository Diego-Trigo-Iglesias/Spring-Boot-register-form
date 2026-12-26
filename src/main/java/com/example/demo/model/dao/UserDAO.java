package com.example.demo.model.dao;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.example.demo.model.entity.UsersEntity;

/** Usuarios en memoria, compartidos por todas las peticiones: se pierden al reiniciar. */
@Repository
public class UserDAO {

    private final List<UsersEntity> users = new CopyOnWriteArrayList<>();
    private final AtomicLong nextCode = new AtomicLong(1);

    public void addUser(UsersEntity user) {
        user.setCode(nextCode.getAndIncrement());
        users.add(user);
    }

    public List<UsersEntity> getUsers() {
        return List.copyOf(users);
    }

    /** Filtra por dirección exacta, sin distinguir mayúsculas de minúsculas. */
    public List<UsersEntity> getUsersByDirection(String direction) {
        if (direction == null) {
            return List.of();
        }
        return users.stream()
                .filter(user -> direction.equalsIgnoreCase(user.getDirection()))
                .toList();
    }
}
