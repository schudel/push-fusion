<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sf" uri="http://www.springframework.org/tags/form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/users.css' />" />  
	<title><s:message code="profile.title"/></title>
	<script src="<c:url value='/resources/js/users.js' />" ></script>
	<script type="text/JavaScript">
		$(document).ready(function(){
	    	$('#profileDetails #password').val('');
	    });
    </script>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="profile.title"/><i class="fa fa-gear"></i></h1>						
		</header>
		<article id="main_article">
			<fieldset id="">
				<h2><s:message code="profile.userdata" /></h2>
				<sf:form commandName="user" id="profileDetails">
					<sf:input id="uuid" type="hidden" path="uuid" />
					<div id="profile">	
						<p><label><s:message code="profile.firstname" /></label><sf:input type="text" value='${user.firstname}' path="firstname"/></p>
						<p><label><s:message code="profile.username" /></label><sf:input type="text" readonly="true" value='${user.username}' path="username"/><i class="fa fa-asterisk fa-lg"></i></p>		
						<p><label><s:message code="profile.newpwd" /></label><sf:input type="password" id="password" path="password" /><i class="fa fa-asterisk fa-lg"></i></p>	
						<sec:authorize access="hasRole('EDIT_PROFILE')"><button type="button" onclick="saveProfile();"><i class="fa fa-save fa-lg"></i><s:message code="profile.savebutton"/></button></sec:authorize>
						<div id="responseMessage"></div>	
					</div>
					<div id="profile_pwd">	
						<p><label><s:message code="profile.lastname" /></label><sf:input type="text" value='${user.lastname}' path="lastname"/></p>	
						<p><label><s:message code="profile.email" /></label><sf:input type="text" value='${user.email}' path="email"/><i class="fa fa-asterisk fa-lg"></i></p>
						<p><label><s:message code="profile.repeatpwd" /></label><input type="password" id="password2" /><i class="fa fa-asterisk fa-lg"></i></p>			
					</div>
				</sf:form>
			</fieldset>	
		</article>
	</section>
</jsp:attribute>
</t:layout>
