package com.cloud.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cloud.system.domain.SysUser;

public interface SysUserService extends IService<SysUser> {

    SysUser getUserByUsername(String username);

    boolean registerUser(SysUser user);
}
