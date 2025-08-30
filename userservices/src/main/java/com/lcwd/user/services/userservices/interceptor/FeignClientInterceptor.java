package com.lcwd.user.services.userservices.interceptor;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizeRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.stereotype.Component;

import feign.RequestTemplate;

@Configuration
@Component
public class FeignClientInterceptor {
    

    private OAuth2AuthorizedClientManager manager;

    public void apply(RequestTemplate temp){
       String token = manager.authorize(OAuth2AuthorizeRequest.withClientRegistrationId("my-client-internal").principal("client").build()).getAccessToken().getTokenValue();

        temp.header("Authorization", "Bearer"+token);
        
    }

    
}
