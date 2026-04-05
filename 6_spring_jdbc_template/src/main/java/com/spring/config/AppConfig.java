package com.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan("com.spring")
public class AppConfig{
	
	@Bean
	public DriverManagerDataSource getDS() {
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUsername("root");
		ds.setUrl("jdbc:mysql://localhost:3306/ajax");
		ds.setPassword("root");  
		return ds;
	}
	
	@Bean
	public JdbcTemplate getJdbcTemplate(DriverManagerDataSource ds) {
		return new JdbcTemplate(ds);
	}
}