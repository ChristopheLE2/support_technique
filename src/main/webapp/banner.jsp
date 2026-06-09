<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:useBean id="techSupportBean" type="com.example.bean.TechSupportBean" scope="session" />

<h1>Bienvenue, <%= techSupportBean.getPrenom() %> <%= techSupportBean.getNom() %>!</h1>
