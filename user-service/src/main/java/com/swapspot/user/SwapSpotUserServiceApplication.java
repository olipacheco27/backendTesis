package com.swapspot.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@ComponentScan({"com.swapspot.user.infrastructure.rest.controller"})
//@ComponentScan({"com.swapspot.user.infrastructure.mapper"})
//@EntityScan("com.swapspot.user")
//@EnableJpaRepositories("com.swapspot.user")
public class SwapSpotUserServiceApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(SwapSpotUserServiceApplication.class, args);
	}

}
