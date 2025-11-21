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
@AllArgsConstructor
@ToString
@NoArgsConstructor
@Entity
@Table(name = "groupcount")
public class GroupCount {
    @Id
    @Column(name ="num")
    private int num;
    @Column(name="number")
    private long number;
    @Column(name = "gnumber")
    private int gnumber;
    @Column(name = "permission")
    private int permission;
    @Column(name = "state")
    private int state;
}
