package com.cdac.Springmvc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan(basePackages="com.cdac.Springmvc")
public class Appconfig {
	 @Bean
	    public ViewResolver getResolver() {

	        InternalResourceViewResolver resolver =
	                new InternalResourceViewResolver();

	        resolver.setPrefix("/WEB-INF/views/");
	        resolver.setSuffix(".jsp");

	        return resolver;
	    }
}
