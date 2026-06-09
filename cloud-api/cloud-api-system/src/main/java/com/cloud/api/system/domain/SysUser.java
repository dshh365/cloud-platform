package com.cloud.api.system.domain;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class SysUser implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long userId;
    private Long tenantId;
    private String username;
    private String nickname;
    private String email;
    private String phone;
    private String sex;
    private String avatar;
    private String password;
    private Integer status;
    private String delFlag;
    private LocalDateTime createTime;
}
