package com.example.PictureAndVideoSharingSystem.Service;


import com.example.PictureAndVideoSharingSystem.Mapper.AdminMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    @Resource
    private AdminMapper adminMapper;

}
