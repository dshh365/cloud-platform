package com.cloud.api.system.feign;

import com.cloud.common.core.domain.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(contextId = "remoteUserService", value = "cloud-system")
public interface RemoteUserService {

    @GetMapping("/user/info/{username}")
    R<?> getUserInfoByUsername(@PathVariable("username") String username);

    @GetMapping("/user/{userId}")
    R<?> getUserByUserId(@PathVariable("userId") Long userId);

    @PostMapping("/user/register")
    R<?> registerUser(@RequestBody SysUserDto sysUserDto);
}
