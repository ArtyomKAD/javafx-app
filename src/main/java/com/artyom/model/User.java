package com.artyom.model;

import java.sql.Timestamp;

public record User(
    int id,
    String name,
    String email,
    String passwordHash,
    Timestamp created_at,
    boolean status,
    int role_id
) {
}