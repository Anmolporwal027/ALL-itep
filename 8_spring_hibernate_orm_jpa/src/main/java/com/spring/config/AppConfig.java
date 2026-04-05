package com.spring.config;


import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.LocalEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariDataSource;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@ComponentScan("com.spring")
@EnableTransactionManagement
public class AppConfig{
	@Bean
	public DataSource getDataSource() {
		HikariDataSource hds = new HikariDataSource();
		hds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		hds.setJdbcUrl("jdbc:mysql://localhost:3306/ajax");
		hds.setUsername("root");
		hds.setPassword("root");
		return hds;
	}
	
	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource ds) {
		LocalContainerEntityManagerFactoryBean lcem = new LocalContainerEntityManagerFactoryBean();
		lcem.setDataSource(ds);
		lcem.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
		lcem.setPackagesToScan("com.spring.model");
		
		Properties p = new Properties();
		p.put("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect");
		p.put("hibernate.hbm2ddl.auto","update");
		p.put("hibernate.show_sql","true");
		p.put("hibernate.format_sql","true");
		
		lcem.setJpaProperties(p);
		return lcem;
	}
	
	@Bean
	public PlatformTransactionManager getTransaction(EntityManagerFactory lcem) {
		return new JpaTransactionManager(lcem);
	}
	
}