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
@Table(name="usergroup")
public class UserGroup {
    @Id
    @Column(name = "gnumber")
    private int gnumber;
    @Column(name = "number")
    private long number;
    @Column(name = "gname")
    private String gname;
    @Column(name = "invitation")
    private String invitation;
    @Column(name ="status")
    private int status;
}
