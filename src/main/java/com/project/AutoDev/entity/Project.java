package com.project.AutoDev.entity;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
public class Project {

    Long id;
     String name;

     User owner;
     Boolean isPlus=false;
     Instant createdAt;
     Instant deletedAt;
     Instant updatedAt;

}
