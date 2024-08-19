package com.jas.erp.base.controller;

import com.jas.erp.base.model.UserEntity;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;

@Service
@AllArgsConstructor
@Slf4j

public class UserServiceCaller {

    private static String authToken;
    private final RestTemplate restTemplate;

    public UserEntity getUserByUsernameRestTemplate(String email){
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.set("Authorization", "Bearer " + authToken);
        HttpEntity<UserEntity> userHttpEntity = new HttpEntity<>(headers);
        return restTemplate.exchange("http://localhost:8091/user/currentUser?email="+email, HttpMethod.GET, userHttpEntity, UserEntity.class).getBody();
    }


//
//    public UserResponse getUserByUsernameRestTemplate(String email) {
//        HttpHeaders headers = new HttpHeaders();
//        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
//        BearerTokenAuthenticationToken authentication = (BearerTokenAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
//        headers.add("Authorization", "Bearer "+ authentication.getToken());
//
//        HttpEntity<UserResponse> userHttpEntity = new HttpEntity<>(headers);
//
//        return restTemplate.exchange(
//                "http://localhost:8091/user/currentUser?email=" + email,
//                HttpMethod.GET,
//                userHttpEntity,
//                UserResponse.class
//        ).getBody();
//    }


//    public UserResponse getUserByUsernameRestTemplate(String email, String jwtToken){
//        HttpHeaders headers = new HttpHeaders();
//        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
//        headers.set("Authorization", "Bearer " + jwtToken);
//        HttpEntity<UserResponse> userHttpEntity = new HttpEntity<>(headers);
//        String url = "http://localhost:8091/user/currentUser?email=" + email;
//        return restTemplate.exchange(url, HttpMethod.GET, userHttpEntity, UserResponse.class).getBody();
//    }
}
