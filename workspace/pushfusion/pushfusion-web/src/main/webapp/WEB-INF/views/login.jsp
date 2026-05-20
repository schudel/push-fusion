<%@ page language="java" contentType="text/html; charset=US-ASCII"
    pageEncoding="US-ASCII"%>
<!DOCTYPE html>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>

<html>
<head>
  	<title>PushFusion Push Notification Service</title>
<!-- Meta Tags -->
	<meta charset="UTF-8" />
	<meta name="keywords" content="Push Notification Service, Mobile Notifications, Notification Webservice, Mobile Applications, Push Notification Server" />
	<meta name="description" content="PushFusion is a webbased application to fortify application developers with an easy-to-install, -use and -enhance webservice for push notifications" />
	<meta name="author" content="PushFusion: Jason Angelakos, Jonathan Kunz, Benjamin Schudel" />
<!-- Meta Tags END-->
<!-- Favicon -->
	<link rel="shortcut-icon" type="image/x-icon" href="<c:url value='/resources/images/favicon.ico' />" />		
	<link rel="shortcut-icon" type="image/x-icon" href="<c:url value='/resources/images/favicon.png' />" />	
<!-- Styles -->
	<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/form.css' />" />	
	<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/login.css' />" />	
<!-- Font Awesome -->	
	<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/font-awesome.min.css' />" />
<!-- Webfonts -->
	<link href='http://fonts.googleapis.com/css?family=Ubuntu' rel='stylesheet' type='text/css' />

<!-- Google analytics -->
	<script>
	  (function(i,s,o,g,r,a,m){i['GoogleAnalyticsObject']=r;i[r]=i[r]||function(){
	  (i[r].q=i[r].q||[]).push(arguments)},i[r].l=1*new Date();a=s.createElement(o),
	  m=s.getElementsByTagName(o)[0];a.async=1;a.src=g;m.parentNode.insertBefore(a,m)
	  })(window,document,'script','//www.google-analytics.com/analytics.js','ga');
	
	  ga('create', 'UA-52382308-1', 'auto');
	  ga('send', 'pageview');
	</script>
</head>
<body onload='document.f.j_username.focus();'>
	<div class="logindescription">
	<h1><i class="fa fa-info-o"></i><s:message code="login.desctitle"/></h1>
	<p><s:message code="login.desctext"/></p>
	</div>

	<div id="login">
		<form name='f' action='/pushfusion-web/j_spring_security_check' method='post'>
			<fieldset>
				<legend><s:message code="login.title"/></legend>
				<p>
					<i class="fa fa-user fa-fw fa-lg"></i>
					<input id="username" type="text" name="j_username" value=""/>
				</p>
				<p>
					<i class="fa fa-key fa-fw fa-lg"></i>
					<input id="password" type="password" name="j_password"/>
				</p>
			</fieldset>
			<fieldset>
				<p class="fa-wrapper">
					<input type="submit" value="&#xf13e;  <s:message code="login.loginbutton"/>" name="submit" />
					<input id="remember" type="checkbox" name="_spring_security_remember_me" />
					<label for="remember"><s:message code="login.rememberme"/></label>
				</p>
				<c:if test="${isError}">
					<p><span id="errorMessage"><c:out value="${errorMessage}" /></span></p>
				</c:if>
			</fieldset>
		</form>
	</div>

	<div class="loginfeatures">
		<div class="featurebox"><h3><i class="fa fa-send"></i><s:message code="login.send.title" /></h3>
			<p><s:message code="login.send.text" /></p>
		</div>
		<div class="featurebox"><h3><i class="fa fa-envelope-o"></i><s:message code="login.pushes.title" /></h3>
			<p><s:message code="login.pushes.text" /></p>
		</div>
		<div class="featurebox"><h3><i class="fa fa-bar-chart-o"></i><s:message code="login.statistics.title" /></h3>
			<p><s:message code="login.statistics.text" /></p>		
		</div>
		<div class="featurebox"><h3><i class="fa fa-th-large"></i><s:message code="login.apps.title" /></h3>
			<p><s:message code="login.apps.text" /></p>		
		</div>
		<div class="featurebox"><h3><i class="fa fa-tablet fa-lg"></i><s:message code="login.devices.title" /></h3>
			<p><s:message code="login.devices.text" /></p>		
		</div>
		<div class="featurebox"><h3><i class="fa fa-users"></i><s:message code="login.users.title" /></h3>
			<p><s:message code="login.users.text" /></p>		
		</div>
	</div>
	<div class="contactfooter">
		<p><s:message code="login.footertext" /></p>
	</div>
	<div class="loginlang">
		<!-- <h1><s:message code="footer.languages"/></h1> -->
		<c:choose>
		    <c:when test='${pageContext.response.locale == "de"}'>
				<a class="button light" href="?lang=en"><i class="fa fa-flag-o"></i>en</a>
				<a class="button activebtn" href="?lang=de"><i class="fa fa-flag"></i>de</a>
		    </c:when>
		    <c:otherwise>
				<a class="button activebtn" href="?lang=en"><i class="fa fa-flag"></i>en</a>
				<a class="button light" href="?lang=de"><i class="fa fa-flag-o"></i>de</a>
			</c:otherwise>
		</c:choose>				
	</div>
</body>
</html>
