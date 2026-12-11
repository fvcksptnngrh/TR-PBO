package com.rentcar.service;
import com.rentcar.dao.UserDao; import com.rentcar.model.User;
public class AuthService { private final UserDao dao=new UserDao(); public User login(String u,String p)throws Exception{return dao.login(u,p).orElseThrow(()->new IllegalArgumentException("Username atau password salah."));} }
