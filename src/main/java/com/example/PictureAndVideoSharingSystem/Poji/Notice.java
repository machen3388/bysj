package com.example.PictureAndVideoSharingSystem.Poji;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
@ToString
@Table(name = "notice")
public class Notice {
    @Id
    @Column(name = "num")
    private int num;

    @Column(name = "email")
    private String email;
    @Column(name = "verificationcode")
    private String VerificationCode;

    @Column(name = "code")
    private int code;

    @Column(name = "time")
    private Date time;

    @Column(name = "content")
    private String content;
}
