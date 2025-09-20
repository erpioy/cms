package com.demo.service;

import com.demo.pojo.User;

/**
 * @author erpi
 * @since 2025/8/31 11:06
 */
public interface UserService {
    // 根据用户名查询
    User findByUserName(String username);
    // 进行注册
    void register(String username, String password);

    // 个人信息更新
    void update(User user);

    // 修改头像
    void updateAvatar(String avatarUrl);

    // 更新密码
    void updatePwd(String newPwd);
}
