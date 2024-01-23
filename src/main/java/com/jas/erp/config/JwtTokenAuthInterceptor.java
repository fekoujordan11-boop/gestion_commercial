//package com.jas.erp.config;
//
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpRequest;
//import org.springframework.http.client.ClientHttpRequestExecution;
//import org.springframework.http.client.ClientHttpRequestInterceptor;
//import org.springframework.http.client.ClientHttpResponse;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//
//
//@Component
//public class JwtTokenAuthInterceptor implements ClientHttpRequestInterceptor {
//
////
////    private String getBearerTokenFromSecurityContext() {
////        JwtAuthenticationToken tokenValue = ((JwtAuthenticationToken)SecurityContextHolder.getContext().getAuthentication());
////        return tokenValue.getToken().getTokenValue();
////    }
//
//    @Override
//    public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
//        HttpHeaders headers = request.getHeaders();
//        if (!headers.containsKey(HttpHeaders.AUTHORIZATION)) {
//            headers.setBearerAuth(getBearerTokenFromSecurityContext());
//        }
//        return execution.execute(request, body);
//    }
//
//
//
//}
