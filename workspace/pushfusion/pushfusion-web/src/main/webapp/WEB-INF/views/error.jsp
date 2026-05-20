<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title>Error</title>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="error.title"/><i class="fa fa-warning"></i></h1>					
		</header>
		<article id="main_article" style="background-color:white;">
			<c:if test="${not empty errCode}">
				<h1>${errCode} : System Errors</h1>
			</c:if>
			<br />
			<c:if test="${empty errCode}">
				<h1>${errCode}</h1>
			</c:if>
			<br />
			<c:if test="${not empty errMsg}">
				<span style="color:red;">${errMsg}</span>
			</c:if>
			<br />
			<c:if test="${not empty errCause}">
				<span>${errCause}</span>
			</c:if>
			<br />
			<c:if test="${not empty errStackTrace}">
				<span>${errStackTrace}</span>
			</c:if>
		</article>
	</section>
</jsp:attribute>
</t:layout>
