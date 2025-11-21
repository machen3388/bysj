package com.example.PictureAndVideoSharingSystem.Poji;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import jakarta.persistence.Table;

@Data
@Entity
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name="user")
public class User {
    @Id
    @Column(name="number")
    private long number;
    @Column(name ="nickname")
    private String nickname;
    @Column(name= "name")
    private String name;
    @Column(name ="password")
    private String password;
    @Column(name ="contact")
    private String contact;
    @Column(name ="email")
    private String email;
    @Column(name ="sex")
    private String sex;
    @Column(name ="age")
    private int age;

}
