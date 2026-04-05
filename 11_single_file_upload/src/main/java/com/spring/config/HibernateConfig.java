package com.spring.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariDataSource;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableTransactionManagement
@ComponentScan("com.spring")
public class HibernateConfig {
	@Bean
	public DataSource getDataSource() {
		HikariDataSource hds = new HikariDataSource();
		hds.setJdbcUrl("jdbc:mysql://localhost:3306/ajax");
		hds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		hds.setUsername("root");
		hds.setPassword("root");
		
		return hds;
	}
	
	@Bean
	public LocalContainerEntityManagerFactoryBean getEntityManager(DataSource ds) {
		LocalContainerEntityManagerFactoryBean lcem =  new LocalContainerEntityManagerFactoryBean();
		lcem.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
		lcem.setDataSource(ds);
		lcem.setPackagesToScan("com.spring.entity");
		
		Properties p = new Properties();
		p.put("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect");
		p.put("hibernate.show_sql","true");
		p.put("hibernate.format_sql","true");
		p.put("hibernate.hbm2ddl.auto","update");
		
		lcem.setJpaProperties(p);
		
		return lcem;
	}
	
	@Bean
	public JpaTransactionManager transaction(EntityManagerFactory emf) {
		return new JpaTransactionManager(emf);
	}
}
