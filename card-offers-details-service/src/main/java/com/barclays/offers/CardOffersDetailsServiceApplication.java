package com.barclays.offers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.client.RestTemplate;

import com.barclays.offers.model.OffersResponse;

@SpringBootApplication
@EnableCaching
public class CardOffersDetailsServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CardOffersDetailsServiceApplication.class, args);
	}

	@Bean
	public RestTemplate restTemplate() 
	{
		return new RestTemplate();
	}
	
//	@Bean
//	public RedisTemplate<String, OffersResponse> redisTemplate(){
//		
//		RedisTemplate<String, OffersResponse> template = new RedisTemplate<String, OffersResponse>();
//		
//		template.setConnectionFactory(redisConnectionFactory());
//		
//		return template;
//	}
//
//	@Bean
//	public RedisConnectionFactory redisConnectionFactory() {
//         
//		return new LettuceConnectionFactory() ;
//	}
	

}
