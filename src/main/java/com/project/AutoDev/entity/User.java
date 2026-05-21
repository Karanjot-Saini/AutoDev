package com.project.AutoDev.entity;


import io.micrometer.common.lang.NonNullFields;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;


@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
public class User {

    Long id;
    String email;
    String passwordHash;
    String name;
    String avatarURL;
    Instant createdAt;
    Instant updatedAt;
    Instant deletedAt;



}
