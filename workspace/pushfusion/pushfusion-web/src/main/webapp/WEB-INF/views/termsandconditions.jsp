<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title>Terms and Conditions</title>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="termsandconditions.title"/><i class="fa fa-file-text"></i></h1>							
		</header>
		<article id="main_article">
			<br />
		</article>
	</section>
</jsp:attribute>
</t:layout>
