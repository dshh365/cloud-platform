package com.cloud.system.controller;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cloud.api.system.domain.SysUserDto;
import com.cloud.common.core.domain.R;
import com.cloud.common.core.exception.BusinessException;
import com.cloud.common.log.annotation.Log;
import com.cloud.system.domain.SysUser;
import com.cloud.system.service.SysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/user")
@Tag(name = "用户管理")
public class SysUserController {

    @Resource
    private SysUserService sysUserService;

    @GetMapping("/list")
    @Operation(summary = "用户列表")
    @Log(title = "用户管理", description = "查询用户列表")
    public R<Page<SysUser>> list(@RequestParam(defaultValue = "1") int page,
                                  @RequestParam(defaultValue = "20") int size) {
        Page<SysUser> pageResult = sysUserService.page(new Page<>(page, size));
        return R.ok(pageResult);
    }

    @GetMapping("/info/{username}")
    @Operation(summary = "根据用户名获取用户")
    public R<Map<String, Object>> getUserInfoByUsername(@PathVariable("username") String username) {
        SysUser user = sysUserService.getUserByUsername(username);
        if (user == null) {
            return R.fail("用户不存在");
        }
        Map<String, Object> userMap = BeanUtil.beanToMap(user);
        return R.ok(userMap);
    }

    @GetMapping("/{userId}")
    @Operation(summary = "根据ID获取用户")
    public R<SysUser> getUserByUserId(@PathVariable("userId") Long userId) {
        SysUser user = sysUserService.getById(userId);
        if (user == null) {
            return R.fail("用户不存在");
        }
        return R.ok(user);
    }

    @PostMapping("/register")
    @Operation(summary = "注册用户")
    @Log(title = "用户管理", description = "注册新用户")
    public R<Void> registerUser(@RequestBody SysUserDto sysUserDto) {
        SysUser user = new SysUser();
        BeanUtil.copyProperties(sysUserDto, user);
        sysUserService.registerUser(user);
        return R.ok();
    }

    @PutMapping
    @Operation(summary = "更新用户")
    @Log(title = "用户管理", description = "更新用户信息")
    public R<Void> updateUser(@RequestBody SysUser user) {
        if (sysUserService.updateById(user)) {
            return R.ok();
        }
        return R.fail("更新失败");
    }

    @DeleteMapping("/{userId}")
    @Operation(summary = "删除用户")
    @Log(title = "用户管理", description = "删除用户")
    public R<Void> deleteUser(@PathVariable("userId") Long userId) {
        if (sysUserService.removeById(userId)) {
            return R.ok();
        }
        return R.fail("删除失败");
    }
}
