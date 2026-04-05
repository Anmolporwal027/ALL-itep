<%@page import="dto.City"%>
<%@page import="java.util.List"%>
<%@page import="dao.CityDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    String stateIdStr = request.getParameter("stateId");
	System.out.println(stateIdStr);
    if (stateIdStr != null && !stateIdStr.isEmpty()) {
        int stateid = Integer.parseInt(stateIdStr);
        CityDao cityDao = new CityDao();
        List<City> list = cityDao.getCityList(stateid);
%>
        <option value="">Select City</option>
<%
        for(City city : list) {
%>
        <option value="<%=city.getCityid()%>"><%=city.getCityName()%></option>
<%      
        } 
    } 
%>