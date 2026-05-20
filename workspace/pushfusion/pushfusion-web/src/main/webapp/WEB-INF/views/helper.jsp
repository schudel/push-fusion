<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title>Push Notifications - Helper</title>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="helper.title"/><i class="fa fa-wrench"></i></h1>	
		</header>
		<article id="main_article">
			<fieldset>
				<legend><c:out value="${title}" /></legend>
				<p><c:out value="${message}" /></p>
			</fieldset>
		</article>
	</section>
</jsp:attribute>
</t:layout>