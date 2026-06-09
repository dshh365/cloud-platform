package com.cloud.api.system.domain;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class SysUserDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long userId;
    private String username;
    private String nickname;
    private String phone;
    private String email;
    private String sex;
    private String avatar;
    private Integer status;
    private Long tenantId;
}
