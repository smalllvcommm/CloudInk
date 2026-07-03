package com.cloudink.backend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cloudink.backend.entity.SysUser;
import com.cloudink.backend.mapper.SysUserMapper;
import com.cloudink.backend.service.IUserService;
import jakarta.annotation.Resource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements IUserService {

    @Resource
    PasswordEncoder passwordEncoder;

    @Override
    public SysUser findSysUserByName(String username) {
        return getBaseMapper().findByUsername(username);
    }

    @Override
    public boolean register(SysUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole((byte) 1);
        user.setStatus((byte) 1);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        return save(user);
    }
}