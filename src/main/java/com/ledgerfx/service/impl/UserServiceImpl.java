package com.ledgerfx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ledgerfx.domain.User;
import com.ledgerfx.mapper.UserMapper;
import com.ledgerfx.model.LoginDTO;
import com.ledgerfx.model.RegisterDTO;
import com.ledgerfx.service.IUserService;
import com.ledgerfx.util.SecurityUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    private User currentUser;

    @Override
    public User register(RegisterDTO registerDTO) {
        // 验证参数
        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            throw new RuntimeException("两次输入的密码不一致");
        }

        // 检查用户名是否已存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", registerDTO.getUserName());
        if (baseMapper.selectCount(queryWrapper) > 0) {
            throw new RuntimeException("用户名已存在");
        }

        // 创建用户
        User user = new User();
        user.setUserName(registerDTO.getUserName());
        // 加密密码
        user.setPassword(SecurityUtil.encryptPassword(registerDTO.getPassword()));

        baseMapper.insert(user);
        log.info("用户注册成功: {}", registerDTO.getUserName());
        return user;
    }

    @Override
    public User login(LoginDTO loginDTO) {
        User user = this.lambdaQuery()
                .eq(User::getUserName, loginDTO.getUserName())
                .one();

        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 验证密码
        if (!SecurityUtil.checkPassword(loginDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        this.currentUser = user;
        log.info("用户登录成功: {}", loginDTO.getUserName());
        return user;
    }

    @Override
    public void logout() {
        this.currentUser = null;
    }

    @Override
    public User getCurrentUser() {
        return currentUser;
    }

}
