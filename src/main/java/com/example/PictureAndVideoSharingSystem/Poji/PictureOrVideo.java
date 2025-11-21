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
@Table(name = "pictureorvideo")
public class PictureOrVideo {
    @Id
    @Column(name ="pnumber")
    private int pnumber;
    @Column(name ="number")
    private long number;
    @Column(name ="gnumber")
    private int gnumber;
    @Column(name ="nature")
    private int nature;//性质，1代表图片 2代表录像
    @Column(name ="time")
    private Date time;
    @Column(name ="paddress")
    private String paddress;
    @Column(name ="state")
    private int state;//状态，0代表删除，1代表存在
}
