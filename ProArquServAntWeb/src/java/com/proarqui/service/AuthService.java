package com.proarqui.service;
import com.proarqui.dto.AuthResult;
import com.proarqui.dto.LoginRequest;
import com.proarqui.dto.RegisterRequest;
/**
 * @author Wilson
 */
public interface AuthService {

    AuthResult register(RegisterRequest request);

    AuthResult login(LoginRequest request);
}