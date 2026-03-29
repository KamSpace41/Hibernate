package com.example.orm;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "persons")
public class Person implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Имя не может быть пустым")
    @Column(name = "name", nullable = false)
    private String name;

    @NotBlank(message = "Фамилия не может быть пустой")
    @Column(name = "surname", nullable = false)
    private String surname;

    @NotNull(message = "Возраст должен быть указан")
    @Min(value = 0, message = "Возраст не может быть отрицательным")
    @Max(value = 150, message = "Возраст не может превышать 150 лет")
    @Column(name = "age", nullable = false)
    private Integer age;

    @NotBlank(message = "Номер телефона не может быть пустым")
    @Column(name = "phone_number", nullable = false, unique = true)
    private String phoneNumber;

    @NotBlank(message = "Город не может быть пустым")
    @Column(name = "city_of_living", nullable = false)
    private String cityOfLiving;
}
