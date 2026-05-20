<!DOCTYPE html>
<%@ tag%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ attribute name="head" fragment="true"%>
<%@ attribute name="body" fragment="true"%>

<html lang="en" ng-app>
	<head>
		<title><s:message code="head.title"/></title>
	<!-- Meta Tags -->
		<meta charset="UTF-8" />
		<meta name="keywords" content="Push Notification Service, Mobile Notifications, Notification Webservice, Mobile Applications, Push Notification Server" />
		<meta name="description" content="PushFusion is a webbased application to fortify application developers with an easy-to-install, -use and -enhance webservice for push notifications" />
		<meta name="author" content="PushFusion: Jason Angelakos, Jonathan Kunz, Benjamin Schudel" />
		<meta name="viewport" content="width=1220" />
	<!-- Meta Tags END-->
	<!-- Favicon -->
		<link rel="shortcut icon" type="image/x-icon" href="<c:url value='/resources/images/favicon.ico' />" />		
		<link rel="shortcut icon" type="image/x-icon" href="<c:url value='/resources/images/favicon.png' />" />	
	<!-- Styles -->
		<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/layout.css' />" />
		<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/style.css' />" />	
		<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/content.css' />" />
		<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/form.css' />" />	
		<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/menu.css' />" />	
		<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/tabs.css' />" />
		<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/table.css' />" />
				
	<!-- Styles END-->	
	<!-- Font Awesome -->	
		<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/font-awesome.min.css' />" />
	<!--[if gte IE 9]>
	  <style type="text/css">
		.gradient {
		   filter: none;
		}
	  </style>
	<![endif]-->	
	<!-- Webfonts -->
		<link href='http://fonts.googleapis.com/css?family=Ubuntu' rel='stylesheet' type='text/css'>
	<!-- Webfonts END -->
	<!-- Plugins -->
		<script src="<c:url value='/resources/js/libs/angular.min.js' />" ></script>
		<script src="<c:url value='/resources/js/libs/jquery-2.1.0.min.js' />" ></script>
		<script type="text/javascript">
			$(function(){
			    var url = window.location.pathname, 
			        urlRegExp = new RegExp(url.replace(/\/$/,'') + "$"); // create regexp to match current url pathname and remove trailing slash if present as it could collide with the link in navigation in case trailing slash wasn't present there
		        // now grab every link from the navigation
		        $('#main_navi ul li a').each(function(){
		            // and test its normalized href against the url pathname regexp
		            if(urlRegExp.test(this.href.replace(/\/$/,''))){
		                $(this).parent().addClass('active');
		            }
		        });
			});
		</script>
	<!-- Plugins END -->
		<jsp:invoke fragment="head"></jsp:invoke>
		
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
	<body>
	<!-- Header -->
		<div class="header_wrapper">
			<header id="main_header">

				<span id="citing"><s:message code="header.title"/></span>
				<c:url value="/j_spring_security_logout" var="logoutUrl" />
				<span id="logout"><a href="${logoutUrl}" ><i class="fa fa-lock"></i><s:message code="menu.logout"/></a></span>
				<sec:authorize access="hasRole('READ_PROFILE')"><span id="profile"><a href="<c:url value='/profile' />"><i class="fa fa-gear"></i><s:message code="profile.title"/></a></span></sec:authorize>
				<span id="log"><i class="fa fa-user"></i> <b><sec:authentication property="principal"/>: </b></span>
				<a href="<c:url value='/' />" title="PushFusion Logotype"><img id="logo" src="<c:url value='/resources/images/pushfusion_logo.png' />" alt="PushFusion Logotype"></a>
				<nav id="main_navi">
					<ul>
						<sec:authorize access="hasRole('READ_DASHBOARD')"><li id="home"><a href="<c:url value='/' />" title="Dashboard"><s:message code="menu.home"/></a></li></sec:authorize>
						<sec:authorize access="hasRole('SEND_PUSH')"><li><a href="<c:url value='/send' />" title="Send"><s:message code="menu.send"/></a></li></sec:authorize>
						<sec:authorize access="hasRole('READ_PUSH')"><li><a href="<c:url value='/pushes' />" title="Pushes"><s:message code="menu.pushes"/></a></li></sec:authorize>
						<sec:authorize access="hasRole('READ_STATISTICS')"><li><a href="<c:url value='/statistics' />" title="Statistics"><s:message code="menu.stats"/></a></li></sec:authorize>
						<sec:authorize access="hasRole('READ_APPS')"><li><a href="<c:url value='/apps' />" title="Apps"><s:message code="menu.apps"/></a></li></sec:authorize>
						<sec:authorize access="hasRole('READ_DEVICES')"><li><a href="<c:url value='/devices' />" title="Devices"><s:message code="menu.devices"/></a></li></sec:authorize>
						<sec:authorize access="hasRole('READ_USERS')"><li><a href="<c:url value='/users' />" title="Users"><s:message code="menu.users"/></a></li></sec:authorize>
					</ul>
				</nav>
			</header>
		</div>
	<!-- Header END -->
	<!-- Maincontent -->
		<div class="content_wrapper">
			<jsp:invoke fragment="body"></jsp:invoke>
			<%-- <jsp:doBody /> --%>
		</div>
	<!-- Maincontent END -->
	<!-- Footer -->
		<div class="footer_wrapper">
			<footer id="main_footer">
				<div class="left">
					<!-- <h1><s:message code="footer.links.title"/></h1> -->
					<ul id="links">
						<li><a href="<c:url value='/guides' />"><i class="fa fa-fw fa-info"></i><s:message code="footer.links.guides"/></a></li>
						<li><a href="<c:url value='/faq' />"><i class="fa fa-fw fa-question"></i><s:message code="footer.links.faq"/></a></li>
						<li><a href="<c:url value='/privacypolicy' />"><i class="fa fa-fw fa-globe"></i><s:message code="footer.links.privacypolicy"/></a></li>
						<li><a href="<c:url value='/termsandconditions' />"><i class="fa fa-fw fa-file-text"></i><s:message code="footer.links.termsandconditions"/></a></li>
					</ul>
				</div>
				<div class="right">
					<!-- <h1><s:message code="footer.languages"/></h1> -->
					<c:choose>
					    <c:when test="${pageContext.response.locale == 'de'}">
							<a class="button light" href="?lang=en"><i class="fa fa-flag-o"></i>en</a>
							<a class="button activebtn" href="?lang=de"><i class="fa fa-flag"></i>de</a>
					    </c:when>
					    <c:otherwise>
							<a class="button activebtn" href="?lang=en"><i class="fa fa-flag"></i>en</a>
							<a class="button light" href="?lang=de"><i class="fa fa-flag-o"></i>de</a>
						</c:otherwise>
					</c:choose>				
				</div>
			</footer>
		</div>
	<!-- Footer END -->
	</body>
</html>