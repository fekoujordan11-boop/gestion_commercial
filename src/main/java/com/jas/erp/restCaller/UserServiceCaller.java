package com.jas.erp.restCaller;

import com.jas.erp.config.UserEntity;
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

    private final RestTemplate restTemplate;

    public UserEntity getUserByUsernameResttemplate(){
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        HttpEntity<UserEntity> userHttpEntity = new HttpEntity<>(headers);
        return restTemplate.exchange("http://localhost:8091/currentUser/profile?username", HttpMethod.GET, userHttpEntity, UserEntity.class).getBody();
    }

}
