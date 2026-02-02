package com.ledgerfx.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ledgerfx.domain.User;
import com.ledgerfx.model.LoginDTO;
import com.ledgerfx.model.RegisterDTO;

public interface IUserService extends IService<User> {

    User register(RegisterDTO registerDTO);

    User login(LoginDTO loginDTO);

    void logout();

    User getCurrentUser();
}
