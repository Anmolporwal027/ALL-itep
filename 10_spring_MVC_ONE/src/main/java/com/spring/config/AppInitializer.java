package com.spring.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

//work as a web.xml that creates dispatcherServlet
public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer{
	/*
	 Ye root application context ke liye hota hai
		Usually yahan aata hai:
		Service
		DAO
		Hibernate
		Security config 
	  */
	
	@Override
	public Class<?>[] getRootConfigClasses(){
		return new Class<?>[] {HibernateConfig.class};
	}
	
	@Override
	public Class<?>[] getServletConfigClasses() {
		return new Class<?>[] {AppConfig.class};
	}
	
	@Override
	public String[] getServletMappings() {
		return new String[] {"/"};
	}
}