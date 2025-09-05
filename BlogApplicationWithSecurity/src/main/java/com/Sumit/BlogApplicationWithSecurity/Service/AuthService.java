package com.Sumit.BlogApplicationWithSecurity.Service;

import com.Sumit.BlogApplicationWithSecurity.DTOS.LoginReq;
import com.Sumit.BlogApplicationWithSecurity.DTOS.LoginResponse;
import com.Sumit.BlogApplicationWithSecurity.DTOS.OTPReq;
import com.Sumit.BlogApplicationWithSecurity.DTOS.SignUpReq;
import com.Sumit.BlogApplicationWithSecurity.Exception.OTPExpiredException;
import com.Sumit.BlogApplicationWithSecurity.Exception.OTPInvalidException;
import com.Sumit.BlogApplicationWithSecurity.Exception.UserAlreadyRegisteredException;
import com.Sumit.BlogApplicationWithSecurity.Exception.UserNotFoundException;
import com.Sumit.BlogApplicationWithSecurity.JWT.JWTService;
import com.Sumit.BlogApplicationWithSecurity.Model.CustomUserDetails;
import com.Sumit.BlogApplicationWithSecurity.Model.Users;
import com.Sumit.BlogApplicationWithSecurity.Repository.AuthRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    AuthRepo repo;
    @Autowired
    BCryptPasswordEncoder encoder;
    @Autowired
    OtpService otpService;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JWTService jService;

    public String generateOTP(){
        SecureRandom random = new SecureRandom();
        int otp = random.nextInt(900000) + 100000;
        return String.valueOf(otp);
    }

    public void signUp( SignUpReq req) {
        if(repo.findByEmail(req.getEmail()).isPresent()){
            Users user = repo.findByEmail(req.getEmail()).orElseThrow(()->new UserNotFoundException("User not registered"));
            if(user.getIsActive() == false){
                if(req.getFirstName() != null && !req.getFirstName().isEmpty()){
                    user.setFirstName(req.getFirstName());
                }
                if(req.getLastName() != null && !req.getLastName().isEmpty()){
                    user.setLastName(req.getLastName());
                }
                if(req.getPassword() != null && !req.getPassword().isEmpty()){
                    if(req.getPassword().equals( req.getConfirmPassword())){
                        user.setPassword(encoder.encode(req.getPassword()));
                        user.setConfirmPassword(encoder.encode(req.getPassword()));
                    }
                }
                String OTP = generateOTP();
                user.setOTP(OTP);
                user.setOtpGeneratedAt(LocalDateTime.now());
                repo.save(user);
                otpService.sendOTP(req.getEmail(),OTP);
            }else{
                throw new UserAlreadyRegisteredException("User already registered and verified");
            }
        }else{
            Users u = new Users();
            u.setFirstName(req.getFirstName());
            u.setLastName(req.getLastName());
            u.setEmail(req.getEmail());
            if(req.getPassword().equals(req.getConfirmPassword())){
                u.setPassword(encoder.encode(req.getPassword()));
                u.setConfirmPassword(encoder.encode(req.getConfirmPassword()));
            }
            String OTP = generateOTP();
            u.setOTP(OTP);
            u.setOtpGeneratedAt(LocalDateTime.now());
            repo.save(u);
            otpService.sendOTP(req.getEmail(),OTP);
        }
    }


    public void verifyOTP( OTPReq req) {
        Users user = repo.findByEmail(req.getEmail()).orElseThrow(()-> new UserNotFoundException("User not found , Please register first"));
        if(!user.getOtpGeneratedAt().isBefore(LocalDateTime.now().minusMinutes(10))){
            if(String.valueOf(req.getOTP()).equals(user.getOTP())){
            user.setIsActive(true);
            user.setOTP(null);
            repo.save(user);
            }else{
                throw new OTPInvalidException("OTP is Invalid");
            }
        }else{
            throw new OTPExpiredException("OTP is expired");
        }
    }


    public LoginResponse login(@Valid LoginReq req) {
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(),req.getPassword()));
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        String token = jService.createToken(user);
        LoginResponse obj = new LoginResponse();
        obj.setEmail(user.getEmail());
        obj.setToken(token);
        return obj;
    }
}
