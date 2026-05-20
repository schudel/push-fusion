<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sf" uri="http://www.springframework.org/tags/form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title><s:message code="users.title"/></title>
	<link type="text/css" href="<c:url value='/resources/css/users.css' />" rel="stylesheet" />
	<link type="text/css" href="<c:url value='/resources/css/basicmodal.css' />" rel="stylesheet" media="screen" />
 	<script src="<c:url value='/resources/js/libs/jquery.tools.min.js' />" ></script>
 	<script src="<c:url value='/resources/js/libs/jquery.dataTables.min.js' />" ></script>
 	<script src="<c:url value='/resources/js/users.js' />" ></script>
	<script type="text/JavaScript">
	    $(function() {	        
	     	// setup ul.tabs to work as tabs for each div directly under div.panes
			$("ul.tabs").tabs("div.panes > div");
	    });
	    
	    $(document).ready(function(){
	    	$('#users').dataTable();
	    	$('#roles').dataTable();
	    });
    </script>
    <script type="text/javascript" src="<c:url value='/resources/js/libs/jquery.simplemodal.js' />"></script>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="users.title"/><i class="fa fa-users"></i></h1>						
		</header>
		<article id="main_article">
			<!-- Modal dialogs -->
			<div id="user-modal-content" class="clear_field modal-content">
				<h2 id="userdetailstitle"><s:message code="users.userdetails.title.add"/></h2>
				<sf:form commandName="user" id="userDetails">
					<div class="divleft">
						<sf:input id="uuid" type="hidden" path="uuid" />
						<input id="originalPassword" type="hidden" />
						<p>
							<label for="firstname"><s:message code="users.firstname"/></label> 
							<sf:input id="firstname" type="text" path="firstname" />
						</p>
						<p>
							<label for="username"><s:message code="users.username"/></label> 
							<sf:input id="username" type="text" path="username" />
							<i class="fa fa-asterisk fa-lg"></i>
						</p>
						<p>
							<label for="password"><s:message code="users.password"/></label> 
							<sf:input id="password" type="password" path="password" />
							<i class="fa fa-asterisk fa-lg"></i>
						</p>
					</div>
					<div class="divright">
						<p>
							<label for="lastname"><s:message code="users.lastname"/></label> 
							<sf:input id="lastname" type="text" path="lastname" />
						</p>
						<p>
							<label for="email"><s:message code="users.email"/></label> 
							<sf:input id="email" type="text" path="email" />
							<i class="fa fa-asterisk fa-lg"></i>
						</p>
						<p>
							<label for="password2"><s:message code="users.password2"/></label> 
							<input id="password2" type="password" />
							<i class="fa fa-asterisk fa-lg"></i>
						</p>								
					</div>
					<div id="responseDiv">
						<button type="button" onclick="saveUser()"><i class="fa fa-save fa-lg"></i><s:message code="users.savebutton"/></button>
						<div id="responseMessage"></div>
					</div>
				</sf:form>
			</div>
			<div id="roles-modal-content" class="clear_field modal-content">
				<h2><s:message code="users.roles.title"/></h2>
				<div id="rolesDiv">
					<input id="uuid" type="hidden" />
					<ul>
					<c:forEach var="role" items="${roles}" varStatus="roleStatus">
						<li><label for="${role.uuid}"><input type="checkbox" name="${role.uuid}" id="${role.uuid}"><c:out value="${role.name}"/> - <c:out value="${role.description}"/></label></li>
					</c:forEach>
					</ul>
				</div>
				<div id="responseDiv">
					<button type="button" onclick="saveRoles()"><i class="fa fa-save fa-lg"></i><s:message code="users.roles.savebutton"/></button>
				</div>
			</div>
			
			<div id="role-modal-content" class="clear_field modal-content">
				<h2 id="roledetailstitle"><s:message code="users.roledetails.title.add"/></h2>
				<sf:form commandName="role" id="roleDetails">
					<sf:input id="uuid" type="hidden" path="uuid" />
					<p>
						<label for="name"><s:message code="roles.name"/></label> 
						<sf:input id="name" type="text" path="name" />
						<i class="fa fa-asterisk fa-lg"></i>
					</p>
					<p>
						<label for="description"><s:message code="roles.description"/></label> 
						<sf:input id="description" type="text" path="description" />
						<i class="fa fa-asterisk fa-lg"></i>
					</p>										
					<div id="responseDiv">
						<button type="button" onclick="saveRole()"><i class="fa fa-save fa-lg"></i><s:message code="roles.savebutton"/></button>
						<div id="responseMessage"></div>
					</div>
				</sf:form>
			</div>	
			<div id="permissions-modal-content" class="clear_field modal-content">
				<h2><s:message code="users.permissions.title"/></h2>
				<div id="permissionsDiv">
					<input id="uuid" type="hidden" />
					<ul>
					<c:forEach var="permission" items="${permissions}" varStatus="permissionStatus">
						<li><label for="${permission.uuid}"><input type="checkbox" name="${permission.uuid}" id="${permission.uuid}"><c:out value="${permission.name}"/> - <c:out value="${permission.description}"/></label></li>
					</c:forEach>
					</ul>
				</div>
				<div id="responseDiv">
					<button type="button" onclick="savePermissions()"><i class="fa fa-save fa-lg"></i><s:message code="users.permissions.savebutton"/></button>
				</div>
			</div>
			
			<!-- Tabs -->
			<ul class="tabs">
				<li><a href="#"><i class="fa fa-users"></i><s:message code="users.users.title"/></a></li>
				<li><a href="#"><i class="fa fa-shield"></i><s:message code="users.rolespermissions.title"/></a></li>
			</ul>
			<!-- tab "panes" -->
			<div class="panes">
				<div id="datatable">	
					<div id="users-modal">
						<sec:authorize access="hasRole('ADD_USER')"><a onclick="showUser('<s:message code="users.userdetails.title.add"/>');" class="button"><i class="fa fa-plus fa-lg"></i><s:message code="users.addbutton"/></a></sec:authorize>
					</div>
					<table id="users" class="display">	
						<thead>
					    	<tr>
					    	<!-- 	<th><s:message code="users.enabled"/></th>  -->
					    		<th><s:message code="users.username"/></th>
					    		<th><s:message code="users.firstname"/></th>
					    		<th><s:message code="users.lastname"/></th>
					    		<th><s:message code="users.email"/></th>	
					    		<th><s:message code="users.modified"/></th>
					    	 	<sec:authorize access="hasRole('ASSIGN_ROLES')"><th><s:message code="users.roles"/></th></sec:authorize>
					    		<sec:authorize access="hasAnyRole('EDIT_USER','DELETE_USER')"><th></th></sec:authorize>
					    	</tr>
					  	</thead>	
						<tbody>
						<c:forEach var="user" items="${users}" varStatus="userStatus">	
							<tr>
							<!-- 	<td>
									<span class="msg_wrap">
										<input type="checkbox" <c:if test="${user.enabled}">checked</c:if> disabled="disabled" />
									</span>
								</td> -->
								<td>
									<span class="msg_wrap">
										<c:out value="${user.username}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${user.firstname}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${user.lastname}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${user.email}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${user.modified}" />
									</span>
								</td>
								<sec:authorize access="hasRole('ASSIGN_ROLES')">
							 	<td>
									<div id="roles-modal"><button onclick="showRoles('${user.uuid}', '<c:forEach var="role" items="${user.roles}" varStatus="roleStatus"><c:out value="${role.uuid}" />,</c:forEach>')"><i class="fa fa-user-md fa-lg"></i><s:message code="users.rolesbutton"/></button></div>
								</td>
								</sec:authorize>
								<sec:authorize access="hasAnyRole('EDIT_USER','DELETE_USER')">
								<td class="last_td">
									<sec:authorize access="hasRole('EDIT_USER')"><button onclick="editUser('${user.uuid}', '${user.firstname}', '${user.lastname}', '${user.email}', '${user.username}', '${user.password}', '<s:message code="users.userdetails.title.edit"/>');"><i class="fa fa-edit fa-lg"></i><s:message code="users.editbutton"/></button></sec:authorize>
									<sec:authorize access="hasRole('DELETE_USER')">
									<div id="delete-modal-${user.uuid}" style="display:inline;"><button onclick="confirmDelete('${user.uuid}')" id="delete"><i class="fa fa-trash-o fa-lg"></i><s:message code="users.deletebutton"/></button></div>
									<div id="delete-modal-content-${user.uuid}" class="clear_field modal-content">
										<p><span><s:message code="delete.user.confirm.message"/></span></p>
										<div>
											<button id="confirmDelete" onclick="deleteUser('${user.uuid}');"><i class="fa fa-trash-o fa-lg"></i><s:message code="delete.confirm.confirmdelete"/></button>
											<button id="cancelDelete" onclick="closeModal()"><i class="fa fa-times fa-lg"></i><s:message code="delete.confirm.canceldelete"/></button>
										</div>
									</div>
									</sec:authorize>
								</td>
								</sec:authorize>
							</tr>
						</c:forEach>
						</tbody>			
					</table>
				</div>
				<div id="datatable">
					<div id="roles-modal">
						<sec:authorize access="hasRole('ADD_ROLE')"><a onclick="showRole('<s:message code="users.roledetails.title.add"/>');" class="button"><i class="fa fa-plus fa-lg"></i><s:message code="roles.addbutton"/></a></sec:authorize>
					</div>
					<table id="roles" class="display">	
						<thead>
					    	<tr>
					    		<th><s:message code="roles.name"/></th>
					    		<th><s:message code="roles.description"/></th>
					    		<th><s:message code="roles.modified"/></th>
					    		<sec:authorize access="hasRole('ASSIGN_PERMISSIONS')"><th><s:message code="roles.permissions"/></th></sec:authorize>
					    		<sec:authorize access="hasAnyRole('EDIT_ROLE','DELETE_ROLE')"><th></th></sec:authorize>
					    	</tr>
					  	</thead>	
						<tbody>
						<c:forEach var="role" items="${roles}" varStatus="roleStatus">	
							<tr>
								<td>
									<span class="msg_wrap">
										<c:out value="${role.name}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${role.description}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${role.modified}" />
									</span>
								</td>
								<sec:authorize access="hasRole('ASSIGN_PERMISSIONS')">
								<td>
									<div id="permissions-modal"><button onclick="showPermissions('${role.uuid}', '<c:forEach var="permission" items="${role.permissions}" varStatus="permissionStatus"><c:out value="${permission.uuid}" />,</c:forEach>')"><i class="fa fa-shield fa-lg"></i><s:message code="users.permissionsbutton"/></button></div>
								</td>
								</sec:authorize>
								<sec:authorize access="hasAnyRole('EDIT_ROLE','DELETE_ROLE')">
								<td class="last_td">
									<sec:authorize access="hasRole('EDIT_ROLE')"><button onclick="editRole('${role.uuid}', '${role.name}', '${role.description}', '<s:message code="users.roledetails.title.edit"/>');"><i class="fa fa-edit fa-lg"></i><s:message code="roles.editbutton"/></button></sec:authorize>
									<sec:authorize access="hasRole('DELETE_ROLE')">
									<div id="delete-modal-${role.uuid}" style="display:inline;"><button onclick="confirmDelete('${role.uuid}')" id="delete"><i class="fa fa-trash-o fa-lg"></i><s:message code="roles.deletebutton"/></button></div>
									<div id="delete-modal-content-${role.uuid}" class="clear_field modal-content">
										<p><span><s:message code="delete.role.confirm.message"/></span></p>
										<div>
											<button id="confirmDelete" onclick="deleteRole('${role.uuid}');"><i class="fa fa-trash-o fa-lg"></i><s:message code="delete.confirm.confirmdelete"/></button>
											<button id="cancelDelete" onclick="closeModal()"><i class="fa fa-times fa-lg"></i><s:message code="delete.confirm.canceldelete"/></button>
										</div>
									</div>
									</sec:authorize>
								</td>
								</sec:authorize>
							</tr>
						</c:forEach>
						</tbody>			
					</table>
				</div>
			</div>	
		</article>
	</section>
</jsp:attribute>
</t:layout>
