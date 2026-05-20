<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sf" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title><s:message code="dashboard.title"/></title>
	<script type="text/javascript" src="https://www.google.com/jsapi"></script>
	<script src="<c:url value='/resources/js/dashboard.js' />" ></script>
	<script type="text/javascript">
		initCharts();
    </script>
</jsp:attribute>

<jsp:attribute name="body">
	<section class="grid">
		<header>
			<h1><s:message code="dashboard.title"/><i class="fa fa-th"></i></h1>
		</header>
		<article>
			<header>
				<h2><a href="<c:url value='/send'/>"><s:message code="dashboard.send.title"/><i class="fa fa-send fa-lg right"></i></a></h2>
			</header>
			<div class="module">
				<sec:authorize access="hasRole('SEND_PUSH')">
				<s:url var="formUrl" value="/send?title=${dashboardModel.title}&message=${dashboardModel.title}" />
				<sf:form action="${formUrl}" commandName="dashboardModel" method="get">
					<label for="title"><s:message code="send.fieldset.messagetitle"/>: </label> 
					<sf:input path="title" type="text" />
					<label for="message"><s:message code="send.fieldset.message"/>: </label> 
					<sf:textarea id="dashboard_msg" path="message" />
					<button type="submit"><i class="fa fa-send fa-lg"></i><s:message code="send.fieldset.sendbutton"/></button>
				</sf:form>
				</sec:authorize>
				<sec:authorize access="!hasRole('SEND_PUSH')">
					<p><s:message code="dashboard.nopermission"/></p>
				</sec:authorize>
			</div>
			<footer>

			</footer>
		</article>
		<article>
			<header>
				<h2><a href="<c:url value='/pushes'/>"><s:message code="dashboard.pushes.title"/><i class="fa fa-envelope fa-lg right"></i></a></h2>
			</header>
			<div class="module">
				<sec:authorize access="hasRole('READ_PUSH')">
				<br />
				<table>
					<tr>
						<td><s:message code="dashboard.pushes.numberofsentnotifications"/>: </td>
						<td><b>${dashboardModel.numberOfSentNotifications}</b></td>
					</tr>
					<tr>
						<td><s:message code="dashboard.pushes.numberOfSentiOSNotifications"/>: </td>
						<td><b>${dashboardModel.numberOfSentiOSNotifications}</b></td>
					</tr>
					<tr>
						<td><s:message code="dashboard.pushes.numberOfSentAndroidNotifications"/>: </td>
						<td><b>${dashboardModel.numberOfSentAndroidNotifications}</b></td>
					</tr>
					<tr>
						<td><s:message code="dashboard.pushes.numberOfSentWindowsPhoneNotifications"/>: </td>
						<td><b>${dashboardModel.numberOfSentWindowsPhoneNotifications}</b></td>
					</tr>
				</table>
				</sec:authorize>
				<sec:authorize access="!hasRole('READ_PUSH')">
					<p><s:message code="dashboard.nopermission"/></p>
				</sec:authorize>
			</div>
			<footer>
			</footer>
		</article>
		<article class="third">
			<header>
				<h2><a href="<c:url value='/statistics'/>"><s:message code="dashboard.statistics.title"/><i class="fa fa-bar-chart-o fa-lg right"></i></a></h2>
			</header>
			<div class="module">
				<sec:authorize access="hasRole('READ_STATISTICS')">
					<div id="mobile-pushes-piechart" class="chart"></div>
				</sec:authorize>
				<sec:authorize access="!hasRole('READ_STATISTICS')">
					<p><s:message code="dashboard.nopermission"/></p>
				</sec:authorize>
			</div>
			<footer>
			</footer>
		</article>
		<article>
			<header>
				<h2><a href="<c:url value='/apps'/>"><s:message code="dashboard.apps.title"/><i class="fa fa-th-large right"></i></a></h2>
			</header>
			<div class="module">
				<sec:authorize access="hasRole('READ_APPS')">
				<br />
				<table>
					<tr>
						<td><s:message code="dashboard.apps.numberofapps"/>: </td>
						<td><b>${dashboardModel.numberOfApps}</b></td>
					</tr>
				</table>
				<ul>
				<c:forEach var="app" items="${dashboardModel.apps}" varStatus="appStatus">	
					<li><img width="25px" id="appthumb" src="data:image/png;base64,${app.image}"/><span>${app.name}</span></li>
				</c:forEach>
				</ul>
				</sec:authorize>
				<sec:authorize access="!hasRole('READ_APPS')">
					<p><s:message code="dashboard.nopermission"/></p>
				</sec:authorize>
			</div>
			<footer>
			</footer>
		</article>
		<article>
			<header>
				<h2><a href="<c:url value='/devices'/>"><s:message code="dashboard.devices.title"/><i class="fa fa-tablet fa-lg right"></i></a></h2>
			</header>
			<div class="module">
				<sec:authorize access="hasRole('READ_DEVICES')">
				<br />
				<table>
					<tr>
						<td><s:message code="dashboard.devices.numberofiosdevices"/>: </td>
						<td><b>${dashboardModel.numberOfIosDevices}</b></td>
					</tr>
					<tr>
						<td><s:message code="dashboard.devices.numberofandroiddevices"/>: </td>
						<td><b>${dashboardModel.numberOfAndroidDevices}</b></td>
					</tr>
					<tr>
						<td><s:message code="dashboard.devices.numberofwindowsphonedevices"/>: </td>
						<td><b>${dashboardModel.numberOfWindowsPhoneDevices}</b></td>
					</tr>
				</table>
				</sec:authorize>
				<sec:authorize access="!hasRole('READ_DEVICES')">
					<p><s:message code="dashboard.nopermission"/></p>
				</sec:authorize>
			</div>
			<footer>
			</footer>
		</article>
		<article class="third">
			<header>
				<h2><a href="<c:url value='/users'/>"><s:message code="dashboard.users.title"/><i class="fa fa-group fa-lg right"></i></a></h2>
			</header>
			<div class="module">
				<sec:authorize access="hasRole('READ_USERS')">
				<br />
				<table>
					<tr>
						<td><s:message code="dashboard.users.numberofusers"/>: </td>
						<td><b>${dashboardModel.numberOfUsers}</b></td>
					</tr>
					<tr>
						<td><s:message code="dashboard.roles.numberofroles"/>: </td>
						<td><b>${dashboardModel.numberOfRoles}</b></td>
					</tr>
					<tr>
						<td><s:message code="dashboard.permissions.numberofpermissions"/>: </td>
						<td><b>${dashboardModel.numberOfPermissions}</b></td>
					</tr>
				</table>
				</sec:authorize>
				<sec:authorize access="!hasRole('READ_USERS')">
					<p><s:message code="dashboard.nopermission"/></p>
				</sec:authorize>
			</div>
			<footer>
			</footer>
		</article>
	</section>
</jsp:attribute>
</t:layout>
