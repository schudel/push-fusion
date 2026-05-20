<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="sf" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title><s:message code="send.title"/></title>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="send.title"/><i class="fa fa-send"></i></h1>				
		</header>
		<article id="main_article">
			<div id="container">
				<s:url var="formUrl" value="/sendpush" />
				<sf:form action="${formUrl}" commandName="notification" method="post">
					<fieldset>
						<legend><s:message code="send.fieldset.title"/></legend>
						<table>
							<tr>
								<td>
									<label for="app"><s:message code="send.fieldset.app"/>: </label> 
								</td>
								<td colspan="2">
									<label for="platform"><s:message code="send.fieldset.platforms"/>: </label> 
								</td>
								<td>
									<label for="sandbox"><s:message code="send.fieldset.scope"/>: </label> 
								</td>
							<tr>
								<td>
									<sf:select path="app"> 
										<sf:options items="${apps}" itemValue="uuid" itemLabel="name" />
									</sf:select>
								</td>
								<td colspan="2">
									<sf:checkbox path="iosDevicesEnabled" value="iOS" /><i class="fa fa-apple fa-lg" title="iOS"></i>
									<sf:checkbox path="androidDevicesEnabled" value="Android" /><i class="fa fa-android fa-lg" title="Android"></i>
									<sf:checkbox path="windowsPhoneDevicesEnabled" value="WindowsPhone" /><i class="fa fa-windows fa-lg" title="WindowsPhone"></i>
								</td>
								<td>
									<sf:checkbox path="sandbox" value="Sandbox" label="Sandbox" />
								</td>
							</tr>
						</table>
					</fieldset>
					<fieldset>
						<legend><s:message code="send.fieldset.msg"/></legend>
						<p>
							<label for="title"><s:message code="send.fieldset.messagetitle"/>: </label> 
							<sf:input path="title" type="text" />
						</p>
						<p>
							<label for="message"><s:message code="send.fieldset.message"/>: </label> 
							<sf:textarea path="message" />
						</p>
						<p>
							<button type="submit"><i class="fa fa-send fa-lg"></i><s:message code="send.fieldset.sendbutton"/></button>
						</p>							
					</fieldset>
				</sf:form>
			</div>
		</article>
	</section>
</jsp:attribute>
</t:layout>
