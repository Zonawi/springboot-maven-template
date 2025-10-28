package com.app.business.website.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.app.business.website.common.Result;
import com.app.business.website.entity.Users;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    /**
     * 登录。
     *
     * @param users
     */
    @PostMapping("/login")
    public Result<Void> login(@RequestBody Users users) {
        StpUtil.login(users.getId());
        return Result.ok();
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        StpUtil.logout();
        return Result.ok();
    }
}
