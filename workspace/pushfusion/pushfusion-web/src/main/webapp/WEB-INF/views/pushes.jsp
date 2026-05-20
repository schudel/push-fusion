<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title>Push Notifications</title>
    <script src="<c:url value='/resources/js/libs/jquery.dataTables.min.js' />" ></script>
    <script>
	    $(document).ready(function(){
	    	$('#notifications').dataTable( {
	    		"aaSorting": [[ 3, "desc" ]]
	    	});
	    });
    </script>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="pushes.title"/><i class="fa fa-envelope"></i></h1>	
		</header>
		<article id="main_article">
			<fieldset>
				<div id="datatable">
					<table cellpadding="0" cellspacing="0" border="0" class="display" id="notifications">
						<thead>
					    	<tr>
					    		<th><s:message code="pushes.table.column.app"/></th>
					    		<th><s:message code="pushes.table.column.title"/></th>
					    		<th><s:message code="pushes.table.column.message"/></th>
					    		<th><s:message code="pushes.table.column.sent"/></th>
					    		<th><i class="fa fa-apple fa-lg" title="iOS"></i></th>
					    		<th><i class="fa fa-android fa-lg" title="Android"></i></th>
					    		<th><i class="fa fa-windows fa-lg" title="WindowsPhone"></i></th>
					    		<th><s:message code="pushes.table.column.sandbox"/></th>
					    		<sec:authorize access="hasRole('SEND_PUSH')"><th></th></sec:authorize>
					    	</tr>
					  	</thead>	
						<tbody>
						<c:forEach var="notification" items="${notifications}" varStatus="notificationStatus">	
							<tr>
								<td>
									<c:out value="${notification.app.name}" />
								</td>
								<td>
									<c:out value="${notification.title}" />
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${notification.message}" />
									</span>
								</td>
								<td>
									<c:out value="${notification.created}" />
								</td>
								<td>
									<input type="checkbox" <c:if test="${notification.iosDevicesEnabled}">checked</c:if> disabled="disabled" />
								</td>
								<td>
									<input type="checkbox" <c:if test="${notification.androidDevicesEnabled}">checked</c:if> disabled="disabled" />
								</td>
								<td>
									<input type="checkbox" <c:if test="${notification.windowsPhoneDevicesEnabled}">checked</c:if> disabled="disabled" />
								</td>
								<td>
									<input type="checkbox" <c:if test="${notification.sandbox}">checked</c:if> disabled="disabled" />
								</td>
								<sec:authorize access="hasRole('SEND_PUSH')">
								<td>
									<a class="button" href="<c:url value="/send?appuuid=${notification.app.uuid}&iosenabled=${notification.iosDevicesEnabled}&androidenabled=${notification.androidDevicesEnabled}&windowsphoneenabled=${notification.windowsPhoneDevicesEnabled}&scope=${notification.sandbox}&title=${notification.title}&message=${notification.message}" />"><i class="fa fa-send fa-lg"></i><s:message code="pushes.table.sendagain"/></a>
								</td>
								</sec:authorize>
							</tr>
						</c:forEach>
						</tbody>			
					</table>			
				</div>
			</fieldset>
		</article>
	</section>
</jsp:attribute>
</t:layout>
