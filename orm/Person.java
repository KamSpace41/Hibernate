package com.example.orm;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true) // Добавил вместе как в статье https://habr.com/ru/companies/haulmont/articles/836018/
@Entity
@Table(name = "persons")
public class Person implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @ToString.Include
    private Long id;

    @NotBlank(message = "Имя не может быть пустым")
    @Column(name = "name", nullable = false)
    @ToString.Include
    private String name;

    @NotBlank(message = "Фамилия не может быть пустой")
    @Column(name = "surname", nullable = false)
    @ToString.Include
    private String surname;

    @NotNull(message = "Возраст должен быть указан")
    @Min(value = 0, message = "Возраст не может быть отрицательным")
    @Max(value = 150, message = "Возраст не может превышать 150 лет")
    @Column(name = "age", nullable = false)
    @ToString.Include
    private Integer age;

    @NotBlank(message = "Номер телефона не может быть пустым")
    @Column(name = "phone_number", nullable = false, unique = true)
    @ToString.Include
    private String phoneNumber;

    @NotBlank(message = "Город не может быть пустым")
    @Column(name = "city_of_living", nullable = false)
    @ToString.Include
    private String cityOfLiving;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(id, person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
