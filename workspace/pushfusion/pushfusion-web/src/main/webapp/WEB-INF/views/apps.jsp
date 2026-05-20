<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="sf" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/apps.css' />" />   
	<link type="text/css" href="<c:url value='/resources/css/basicmodal.css' />" rel="stylesheet" media="screen" />
    <script src="<c:url value='/resources/js/libs/jquery.dataTables.min.js' />" ></script>
    <script src="<c:url value='/resources/js/apps.js' />" ></script>
    <script>
	    $(document).ready(function(){
	    	$('#apps').dataTable();
	    });
    </script>

	<!-- Javascripts Modal -->
	<script type="text/javascript" src="<c:url value='/resources/js/libs/jquery.simplemodal.js' />"></script>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="apps.title"/><i class="fa fa-th-large right"></i></h1>
			<div id="basic-modal-content" class="clear_field modal-content">
				<h2 id="appdetailstitle"><s:message code="appdetails.title.addapp"/></h2>
				<sf:form commandName="app" method="post" enctype="multipart/form-data">
					<table>
						<tr>
							<td>
								<label for="image"><s:message code="apps.image"/></label>
							</td>
							<td>
								<label for="image"><s:message code="apps.thumb"/></label>
							</td>

						</tr>
						<tr>
							<td>
								<sec:authorize access="hasRole('UPLOAD_FILES')"><sf:input id="file" type="file" placeholder="file" path="image" /><button type="button" value="Upload" onclick="uploadImageData()" ><i class="fa fa-upload fa-lg"></i><s:message code="apps.uploadbutton"/></button></sec:authorize>
							</td>
							<td>
								<div class="uploadInfo" id="imageUpResult"></div>
							</td>
						</tr>
					</table>
				</sf:form>	
				<!--<s:url var="formUrl" value="/apps/save" />-->
				<sf:form commandName="app" id="mainelements" > <!-- action="${formUrl}" -->
					<sf:input id="uuid" type="hidden" placeholder="uuid" path="uuid" />
					<sf:input id="imageData" value="" path="image" type="hidden" />
					<table>
						<tr>
							<td>
								<label for="name"><s:message code="apps.name"/></label> 
							</td>
							<td>
								<label for="description"><s:message code="apps.description"/></label> 
							</td>
						</tr>
						<tr>
							<td>
								<sf:input id="name" type="text" placeholder="name" path="name" /> 
							</td>
							<td>
								<sf:input id="description" type="text" placeholder="description" path="description" />
							</td>
						</tr>
						<tr>
							<td>
								<button type="button" onclick="saveMainApp()"><i class="fa fa-save fa-lg"></i><s:message code="apps.savebutton"/></button>
							</td>
							<td colspan="2">
								<p><span id="responseMessage"></span></p>
							</td>
						</tr>
					</table>
				</sf:form>		
			</div>
			<div id="iosconfig-modal-content" class="clear_field modal-content">
				<h2><s:message code="appdetails.title.iosconfigurations"/></h2>
				<sf:form commandName="app" method="post" encrypt="multipart/form-data">
					<table>
						<tr>
							<td>
								<label for="p12Production"><s:message code="apps.iosappconfiguration.p12production"/></label> 
							</td>
							<td>
								<label for="p12Sandbox"><s:message code="apps.iosappconfiguration.p12sandbox"/></label> 
							</td>
						</tr>
						<tr>
							<td>
								<sec:authorize access="hasRole('UPLOAD_FILES')"><sf:input id="p12Production" type="file" placeholder="p12Production" path="iOsAppConfiguration.p12Production" /><button type="button" value="Upload" onclick="uploadP12Data()" ><i class="fa fa-upload fa-lg"></i><s:message code="apps.uploadbutton"/></button></sec:authorize><div  class="uploadInfo" id="p12UpResult"></div>
							</td>
							<td>
								<sec:authorize access="hasRole('UPLOAD_FILES')"><sf:input id="p12Sandbox" type="file" placeholder="p12Sandbox" path="iOsAppConfiguration.p12Sandbox" /><button type="button" value="Upload" onclick="uploadP12SandboxData()" ><i class="fa fa-upload fa-lg"></i><s:message code="apps.uploadbutton"/></button></sec:authorize><div  class="uploadInfo" id="sandboxUpResult"></div>
							</td>
						</tr>
					</table>
				</sf:form>
				<sf:form commandName="app" id="iOsAppConfiguration">
					<sf:input type="hidden" id="p12Data" value="" path="iOsAppConfiguration.p12Production" />
					<sf:input type="hidden" id="p12SandboxData" value="" path="iOsAppConfiguration.p12Sandbox"/>
					<sf:input id="uuid" type="hidden" placeholder="uuid" path="uuid" />
					<table>
						<tr>
							<td>
								<label for="p12ProductionPassword"><s:message code="apps.iosappconfiguration.p12productionpassword"/></label> 
							</td>
							<td>
								<label for="p12SandboxPassword"><s:message code="apps.iosappconfiguration.p12sandboxpassword"/></label> 
							</td>
						</tr>
						<tr>
							<td>
								<sf:input id="p12ProductionPassword" type="password" placeholder="p12ProductionPassword" path="iOsAppConfiguration.p12ProductionPassword" />
							</td>
							<td>
								<sf:input id="p12SandboxPassword" type="password" placeholder="p12SandboxPassword" path="iOsAppConfiguration.p12SandboxPassword" />
							</td>
						</tr>
						<tr>
							<td>
								<sec:authorize access="hasRole('EDIT_IOSDEVICECONFIG')"><button type="button" onclick="saveIosConf()"><i class="fa fa-save fa-lg"></i><s:message code="apps.savebutton"/></button></sec:authorize>
								<sec:authorize access="hasRole('DELETE_IOSDEVICECONFIG')"><button type="button" onclick="deleteIosConf()"><i class="fa fa-trash-o fa-lg"></i><s:message code="apps.deletebutton"/></button></sec:authorize>
							</td>
							<td>
								<div id="confValidation"></div>
							</td>
						</tr>
					</table>								
				</sf:form>
			</div>	
			<div id="androidconfig-modal-content" class="clear_field modal-content">
				<h2><s:message code="appdetails.title.androidconfigurations"/></h2>
				<sf:form commandName="app" id="androidAppConfiguration">
					<sf:input id="uuid" type="hidden" placeholder="uuid" path="uuid" />
					<table>
						<tr>
							<td>
								<label for="senderId"><s:message code="apps.androidappconfiguration.googlesenderid"/></label> 
							</td>
						</tr>
						<tr>
							<td>
								<sf:input id="senderId" type="text" placeholder="senderId" path="androidAppConfiguration.senderId" />
							</td>
						</tr>
						<tr>
							<td>
								<sec:authorize access="hasRole('EDIT_ANDROIDDEVICECONFIG')"><button type="button" onclick="saveAndroidConf()"><i class="fa fa-save fa-lg"></i><s:message code="apps.savebutton"/></button></sec:authorize>
								<sec:authorize access="hasRole('DELETE_ANDROIDDEVICECONFIG')"><button type="button" onclick="deleteAndroidConf()"><i class="fa fa-trash-o fa-lg"></i><s:message code="apps.deletebutton"/></button></sec:authorize>
							</td>
						</tr>
					</table>								
				</sf:form>
			</div>
			<div id="windowsphoneconfig-modal-content" class="clear_field modal-content">
				<h2><s:message code="appdetails.title.windowsphoneconfigurations"/></h2>
				<sf:form commandName="app" id="windowsPhoneAppConfiguration">
					<sf:input id="uuid" type="hidden" placeholder="uuid" path="uuid" />
					<table>
						<tr>
							<td>
								<label for="pushChannelName"><s:message code="apps.windowsphoneappconfiguration.channelname"/></label> 
							</td>
						</tr>
						<tr>
							<td>
								<sf:input id="pushChannelName" type="text" placeholder="pushChannelName" path="windowsPhoneAppConfiguration.pushChannelName" />
							</td>
						</tr>
						<tr>
							<td>
								<sec:authorize access="hasRole('EDIT_WINDOWSPHONEDEVICECONFIG')"><button type="button" onclick="saveWindowsPhoneConf()"><i class="fa fa-save fa-lg"></i><s:message code="apps.savebutton"/></button></sec:authorize>
								<sec:authorize access="hasRole('DELETE_WINDOWSPHONEDEVICECONFIG')"><button type="button" onclick="deleteWindowsPhoneConf()"><i class="fa fa-trash-o fa-lg"></i><s:message code="apps.deletebutton"/></button></sec:authorize>
							</td>
						</tr>
					</table>								
				</sf:form>
			</div>	
				<!-- preload the images -->
				<div style="display:none">
				<c:forEach var="app" items="${apps}" varStatus="appStatus">	
					<img src="data:image/png;base64, <c:out value='${app.image}' />" alt="" />
				</c:forEach>
				</div>
		</header>
		<article id="main_article">
			<fieldset>
				<div id="basic-modal">
					<sec:authorize access="hasRole('ADD_APP')"><a onclick="clearAppDetails('<s:message code="appdetails.title.addapp"/>');" class="button"><i class="fa fa-plus fa-lg"></i><s:message code="apps.addbutton"/></a></sec:authorize>
				</div>
				<div class="datatable_style" id="datatable">	
					<table id="apps" class="display">	
						<thead>
					    	<tr>
					    		<th><s:message code="apps.name"/></th>
					    		<th><s:message code="apps.description"/></th>
					    		<sec:authorize access="hasAnyRole('READ_WINDOWSPHONEDEVICECONFIG','READ_ANDROIDDEVICECONFIG', 'READ_IOSDEVICECONFIG')"><th></th></sec:authorize>
					    		<sec:authorize access="hasAnyRole('EDIT_APP','DELETE_APP')"><th></th></sec:authorize>
					    	</tr>
					  	</thead>	
						<tbody>
						<c:forEach var="app" items="${apps}" varStatus="appStatus">	
							<tr>
								<td class="first_td">
									<span><b><c:out value="${app.name}" /></b></span>
									<c:if test="${not empty app.image && app.image != ''}">
										<img class="thumbLogo" src="data:image/png;base64, <c:out value='${app.image}' />" title="${app.name}-Icon" />
									</c:if>
									<c:if test="${empty app.image || app.image == ''}">
										<img src="<c:url value='/resources/images/fusion_app.png' />" title="Standard-App-Icon" />
									</c:if>														
								</td>
								<td>
									<em><c:out value="${app.description}" /></em>
									<div id="uuid">
										<span><b><s:message code="apps.appid" />: </b></span>
										<span><c:out value="${app.uuid}" /></span>
									</div>	
								</td>
								<sec:authorize access="hasAnyRole('READ_WINDOWSPHONEDEVICECONFIG','READ_ANDROIDDEVICECONFIG', 'READ_IOSDEVICECONFIG')">
								<td>
									<sec:authorize access="hasRole('READ_IOSDEVICECONFIG')">
									<c:choose>
									    <c:when test="${!empty app.iOsAppConfiguration}">
									    	<div class="confButton" id="iosconfig-modal"><button onclick="setiosConfigValues('${app.uuid}', '${app.iOsAppConfiguration.uuid}', '${app.iOsAppConfiguration.p12Sandbox}', '${app.iOsAppConfiguration.p12Production}', '${app.iOsAppConfiguration.p12SandboxPassword}', '${app.iOsAppConfiguration.p12ProductionPassword}')"><i class="fa fa-apple fa-lg"></i><s:message code="apps.iosconfig.available"/></button></div>
									    </c:when>
									    <c:otherwise>
									        <div class="confButton" id="iosconfig-modal"><button onclick="setiosConfigValues('${app.uuid}', '${app.iOsAppConfiguration.uuid}', '${app.iOsAppConfiguration.p12Sandbox}', '${app.iOsAppConfiguration.p12Production}', '${app.iOsAppConfiguration.p12SandboxPassword}', '${app.iOsAppConfiguration.p12ProductionPassword}')"><i class="fa fa-apple fa-lg"></i><s:message code="apps.iosconfig.notavailable"/></button></div>
									    </c:otherwise>
									</c:choose>
									</sec:authorize>
									<sec:authorize access="hasRole('READ_ANDROIDDEVICECONFIG')">
									<c:choose>
									    <c:when test="${!empty app.androidAppConfiguration}">
									    	<div class="confButton" id="androidconfig-modal"><button onclick="setAndroidConfigValues('${app.uuid}', '${app.androidAppConfiguration.uuid}', '${app.androidAppConfiguration.senderId}')"><i class="fa fa-android fa-lg"></i><s:message code="apps.androidconfig.available"/></button></div>
									    </c:when>
									    <c:otherwise>
									        <div class="confButton" id="androidconfig-modal"><button onclick="setAndroidConfigValues('${app.uuid}', '${app.androidAppConfiguration.uuid}', '${app.androidAppConfiguration.senderId}')"><i class="fa fa-android fa-lg"></i><s:message code="apps.androidconfig.notavailable"/></button></div>
									    </c:otherwise>
									</c:choose>
									</sec:authorize>
									<sec:authorize access="hasRole('READ_WINDOWSPHONEDEVICECONFIG')">
									<c:choose>
									    <c:when test="${!empty app.windowsPhoneAppConfiguration}">
									    	<div class="confButton" id="windowsphoneconfig-modal"><button onclick="setWindowsPhoneConfigValues('${app.uuid}', '${app.windowsPhoneAppConfiguration.uuid}', '${app.windowsPhoneAppConfiguration.pushChannelName}')"><i class="fa fa-windows fa-lg"></i><s:message code="apps.windowsphoneconfig.available"/></button></div>
									    </c:when>
									    <c:otherwise>
									        <div class="confButton" id="windowsphoneconfig-modal"><button onclick="setWindowsPhoneConfigValues('${app.uuid}', '${app.windowsPhoneAppConfiguration.uuid}', '${app.windowsPhoneAppConfiguration.pushChannelName}')"><i class="fa fa-windows fa-lg"></i><s:message code="apps.windowsphoneconfig.notavailable"/></button></div>
									    </c:otherwise>
									</c:choose>
									</sec:authorize>
								</td>
								</sec:authorize>
								<sec:authorize access="hasAnyRole('EDIT_APP','DELETE_APP')">
								<td class="last_td">
									<sec:authorize access="hasRole('EDIT_APP')"><button onclick="setAppValues('${app.uuid}', '${app.name}', '${app.description}', '${app.image}', '<s:message code="appdetails.title.editapp"/>');"><i class="fa fa-edit fa-lg"></i><s:message code="apps.editbutton"/></button></sec:authorize>
									<sec:authorize access="hasRole('DELETE_APP')">
										<div id="delete-modal-${app.uuid}"><button onclick="confirmDelete('${app.uuid}')" id="delete"><i class="fa fa-trash-o fa-lg"></i><s:message code="apps.deletebutton"/></button></div>
										<div id="delete-modal-content-${app.uuid}" class="clear_field modal-content">
											<p><span><s:message code="delete.app.confirm.message"/></span></p>
											<div>
												<button id="confirmDelete" onclick="deleteApp('${app.uuid}')"><i class="fa fa-trash-o fa-lg"></i><s:message code="delete.confirm.confirmdelete"/></button>
												<button id="confirmArchive" onclick="archiveApp('${app.uuid}')"><i class="fa fa-archive fa-lg"></i><s:message code="delete.confirm.confirmarchive"/></button>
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
			</fieldset>	
		</article>
	</section>
</jsp:attribute>
</t:layout>
