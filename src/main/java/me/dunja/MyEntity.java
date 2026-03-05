package me.dunja;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "my_entity")
public class MyEntity extends PanacheEntity {

    public String field;

}