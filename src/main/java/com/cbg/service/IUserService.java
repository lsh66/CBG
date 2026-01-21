package com.cbg.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cbg.dto.LoginFormDTO;
import com.cbg.dto.Result;
import com.cbg.entity.User;

import javax.servlet.http.HttpSession;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IUserService extends IService<User> {

    Result sendCode(String phone, HttpSession session);

    Result login(LoginFormDTO loginForm, HttpSession session);

    Result sign();

    Result signCount();
}
