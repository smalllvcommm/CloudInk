package com.cloudink.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cloudink.backend.entity.SysUser;

public interface IUserService extends IService<SysUser> {

    SysUser findSysUserByName(String username);

    boolean register(SysUser user);
}