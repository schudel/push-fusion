<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title>Devices</title>
	<script type="text/javascript" src="https://maps.googleapis.com/maps/api/js?sensor=false"></script>
    <script src="<c:url value='/resources/js/libs/jquery.tools.min.js' />" ></script>
    <script src="<c:url value='/resources/js/libs/jquery.dataTables.min.js' />" ></script>
	<script type="text/JavaScript">	
	    $(document).ready(function(){
	    	$('#iosdevices').dataTable( {
	    		"aaSorting": [[ 1, "desc" ]]
	    	});
	    	$('#anroiddevices').dataTable( {
	    		"aaSorting": [[ 1, "desc" ]]
	    	});
	    	$('#windowsphonedevices').dataTable( {
	    		"aaSorting": [[ 1, "desc" ]]
	    	});
	    });
	    
	    $(function() {	        
	     	// setup ul.tabs to work as tabs for each div directly under div.panes
			$("ul.tabs").tabs("div.panes > div");
	    });
	    
	    function initialise() {
			mapOptions = {
				zoom: 8, // The initial zoom level when your map loads (0-20)
				//minZoom: 6, // Minimum zoom level allowed (0-20)
				//maxZoom: 20, // Maximum soom level allowed (0-20)
				zoomControl:true, // Set to true if using zoomControlOptions below, or false to remove all zoom controls.
				zoomControlOptions: {
	  				style:google.maps.ZoomControlStyle.DEFAULT // Change to SMALL to force just the + and - buttons.
				},
				//center: myLatlng, // Centre the Map to our coordinates variable
				mapTypeId: google.maps.MapTypeId.ROADMAP, // Set the type of Map
				scrollwheel: true, // Disable Mouse Scroll zooming (Essential for responsive sites!)
				// All of the below are set to true by default, so simply remove if set to true:
				panControl:true, // Set to false to disable
				mapTypeControl:true, // Disable Map/Satellite switch
				scaleControl:true, // Set to false to hide scale
				streetViewControl:true, // Set to disable to hide street view
				overviewMapControl:true, // Set to false to remove overview control
				rotateControl:true // Set to false to disable rotate control
		  	};
			map = new google.maps.Map(document.getElementById('map-canvas'), mapOptions); // Render our map within the empty div
			var image_ios = new google.maps.MarkerImage("http://pushfusion.com/pushfusion-web/resources/images/apple.png", null, null, null, new google.maps.Size(40,52)); // Create a variable for our marker image.
			var image_android = new google.maps.MarkerImage("http://pushfusion.com/pushfusion-web/resources/images/android.png", null, null, null, new google.maps.Size(40,52));
			var image_windowsphone = new google.maps.MarkerImage("http://pushfusion.com/pushfusion-web/resources/images/windows.png", null, null, null, new google.maps.Size(40,52));
			var coordinateString = document.getElementById('coordinates').value;
			var coordinates = coordinateString.split(":");
	
			var infowindow = new google.maps.InfoWindow(); 
			var marker, i;
			var bounds = new google.maps.LatLngBounds();
	
			for (i = 0; i < coordinates.length; i++) { 
				var coordinate = coordinates[i].split(",");
				var lat = coordinate[1];
				var lon = coordinate[2];
				var type = coordinate[3];
				var image;
				if(type=="IOS_DEVICE"){
					image = image_ios;
				}
				else if(type=="ANDROID_DEVICE"){
					image = image_android;
				}
				else if(type=="WINDOWS_DEVICE"){
					image = image_windowsphone;
				}
				var pos = new google.maps.LatLng(lat, lon);
				bounds.extend(pos);
				marker = new google.maps.Marker({
					position: pos,
					icon:image,
					map: map
				});
				google.maps.event.addListener(marker, 'click', (function(marker, i) {
					return function() {
						var coord = coordinates[i].split(",");
						infowindow.setContent("<h3>"+coord[0]+"</h3>");
						infowindow.open(map, marker);
					};
				})(marker, i));
			}
			map.fitBounds(bounds);
		}
		google.maps.event.addDomListener(window, 'load', initialise); // Execute our 'initialise' function once the page has loaded. 
    </script>
	
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="devices.title"/><i class="fa fa-tablet fa-lg right"></i></h1>
		</header>
		<article id="main_article">
			<ul class="tabs">
				<sec:authorize access="hasRole('READ_DEVICE_GEOLOCATION')"><li><a href="#"><i class="fa fa-map-marker"></i><s:message code="devices.geolocation.title"/></a></li></sec:authorize>
				<li><a href="#"><i class="fa fa-apple"></i><s:message code="devices.iosdevices.title"/></a></li>
				<li><a href="#"><i class="fa fa-android"></i><s:message code="devices.androiddevices.title"/></a></li>
				<li><a href="#"><i class="fa fa-windows"></i><s:message code="devices.windowsphonedevices.title"/></a></li>
			</ul>
			<!-- tab "panes" -->
			<div class="panes">
				<sec:authorize access="hasRole('READ_DEVICE_GEOLOCATION')">
				<div id="datatable">
					<div id="map-canvas" style="height:400px;"></div>
					<input type="hidden" id=coordinates value="<c:out value="${coordinates}" />" />
				</div>
				</sec:authorize>
				<div id="datatable">
					<div id="iosdevice-modal">
						<sec:authorize access="hasRole('ADD_DEVICE')"><a onclick="" class="button"><i class="fa fa-plus fa-lg"></i><s:message code="devices.addbutton"/></a></sec:authorize>
					</div>
					<table cellpadding="0" cellspacing="0" border="0" class="display" id="iosdevices">
						<thead>
					    	<tr>
					    		<!-- <th><s:message code="devices.table.column.enabled"/></th> -->
					    		<th><s:message code="devices.table.column.modified"/></th>
					    		<th><s:message code="devices.table.column.app"/></th>
					    		<th><s:message code="devices.table.column.longitude"/></th>
					    		<th><s:message code="devices.table.column.latitude"/></th>
				<!-- 	    		<th><s:message code="devices.table.column.devicetoken"/></th>  -->
					    		<th><s:message code="devices.table.column.uniqueidentifier"/></th>
					    		<th><s:message code="devices.table.column.name"/></th>
					    		<th><s:message code="devices.table.column.model"/></th>
					    		<th><s:message code="devices.table.column.systemversion"/></th>
					    		<sec:authorize access="hasAnyRole('EDIT_DEVICE','DELETE_DEVICE')"><th></th></sec:authorize>
					    	</tr>
					  	</thead>	
						<tbody>
						<c:forEach var="iosDevice" items="${iosDevices}" varStatus="iosDevicesStatus">	
							<tr>
							<!-- 	<td>
									<input type="checkbox" <c:if test="${iosDevice.enabled}">checked</c:if> disabled="disabled" />
								</td>  -->
								<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.modified}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.app.name}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.longitude}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.latitude}" />
									</span>
								</td>
				<!--				<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.deviceToken}" />
									</span>
								</td>  -->
								<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.uniqueIdentifier}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.name}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.model}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${iosDevice.systemVersion}" />
									</span>
								</td>
								<sec:authorize access="hasAnyRole('EDIT_DEVICE','DELETE_DEVICE')">
								<td>
									<sec:authorize access="hasRole('EDIT_DEVICE')"><a class="button" href=""><i class="fa fa-edit fa-lg"></i><s:message code="devices.table.editbutton"/></a></sec:authorize>
									<sec:authorize access="hasRole('DELETE_DEVICE')"><a class="button" href="#"><i class="fa fa-trash-o fa-lg"></i><s:message code="devices.table.deletebutton"/></a></sec:authorize>
								</td>
								</sec:authorize>
							</tr>
						</c:forEach>
						</tbody>			
					</table>			
				</div>
				<div id="datatable">
					<div id="androiddevice-modal">
						<sec:authorize access="hasRole('ADD_DEVICE')"><a onclick="" class="button"><i class="fa fa-plus fa-lg"></i><s:message code="devices.addbutton"/></a></sec:authorize>
					</div>
					<table cellpadding="0" cellspacing="0" border="0" class="display" id="anroiddevices">
						<thead>
					    	<tr>
					    <!-- 		<th><s:message code="devices.table.column.enabled"/></th> -->
					    		<th><s:message code="devices.table.column.modified"/></th>
					    		<th><s:message code="devices.table.column.app"/></th>
					    		<th><s:message code="devices.table.column.longitude"/></th>
					    		<th><s:message code="devices.table.column.latitude"/></th>
					    <!-- 		<th><s:message code="devices.table.column.registrationid"/></th>  -->
					    		<th><s:message code="devices.table.column.name"/></th>
					    		<th><s:message code="devices.table.column.model"/></th>
					    		<th><s:message code="devices.table.column.display"/></th>
					    		<th><s:message code="devices.table.column.osversion"/></th>
					    		<sec:authorize access="hasAnyRole('EDIT_DEVICE','DELETE_DEVICE')"><th></th></sec:authorize>
					    	</tr>
					  	</thead>	
						<tbody>
						<c:forEach var="androidDevice" items="${androidDevices}" varStatus="androidDevicesStatus">	
							<tr>
							<!-- 	<td>
									<input type="checkbox" <c:if test="${androidDevice.enabled}">checked</c:if> disabled="disabled" />
								</td>-->
								<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.modified}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.app.name}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.longitude}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.latitude}" />
									</span>
								</td>
						<!--		<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.registrationId}" />
									</span>
								</td>-->
								<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.host}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.model}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.display}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${androidDevice.osVersion}" />
									</span>
								</td>
								<sec:authorize access="hasAnyRole('EDIT_DEVICE','DELETE_DEVICE')">
								<td>
									<sec:authorize access="hasRole('EDIT_DEVICE')"><a class="button" href=""><i class="fa fa-edit fa-lg"></i><s:message code="devices.table.editbutton"/></a></sec:authorize>
									<sec:authorize access="hasRole('DELETE_DEVICE')"><a class="button" href="#"><i class="fa fa-trash-o fa-lg"></i><s:message code="devices.table.deletebutton"/></a></sec:authorize>
								</td>
								</sec:authorize>
							</tr>
						</c:forEach>
						</tbody>			
					</table>			
				</div>			
				<div id="datatable">
					<div id="windowsphonedevice-modal">
						<sec:authorize access="hasRole('ADD_DEVICE')"><a onclick="" class="button"><i class="fa fa-plus fa-lg"></i><s:message code="devices.addbutton"/></a></sec:authorize>
					</div>
					<table cellpadding="0" cellspacing="0" border="0" class="display" id="windowsphonedevices">
						<thead>
					    	<tr>
					    <!-- 		<th><s:message code="devices.table.column.enabled"/></th> -->
					    		<th><s:message code="devices.table.column.modified"/></th>
					    		<th><s:message code="devices.table.column.app"/></th>
					    		<th><s:message code="devices.table.column.longitude"/></th>
					    		<th><s:message code="devices.table.column.latitude"/></th>
					 <!--    		<th><s:message code="devices.table.column.pushchanneluri"/></th>  -->
					    		<th><s:message code="devices.table.column.manufacturer"/></th>
					    		<th><s:message code="devices.table.column.name"/></th>
					    		<th><s:message code="devices.table.column.uniqueidentifier"/></th>
					    		<th><s:message code="devices.table.column.firmwareversion"/></th>
					    		<th><s:message code="devices.table.column.hardwareversion"/></th>
					    		<th><s:message code="devices.table.column.totalmemory"/></th>
					    		<sec:authorize access="hasAnyRole('EDIT_DEVICE','DELETE_DEVICE')"><th></th></sec:authorize>
					    	</tr>
					  	</thead>	
						<tbody>
						<c:forEach var="windowsPhoneDevice" items="${windowsPhoneDevices}" varStatus="windowsPhoneDevicesStatus">	
							<tr>
							<!-- 	<td>
									<input type="checkbox" <c:if test="${windowsPhoneDevice.enabled}">checked</c:if> disabled="disabled" />
								</td>  -->
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.modified}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.app.name}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.longitude}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.latitude}" />
									</span>
								</td>
						<!-- 		<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.pushChannelUri}" />
									</span>
								</td> -->
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.manufacturer}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.deviceName}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.uniqueIdentifier}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.firmwareVersion}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.hardwareVersion}" />
									</span>
								</td>
								<td>
									<span class="msg_wrap">
										<c:out value="${windowsPhoneDevice.totalMemory}" />
									</span>
								</td>
								<sec:authorize access="hasAnyRole('EDIT_DEVICE','DELETE_DEVICE')">
								<td>
									<sec:authorize access="hasRole('EDIT_DEVICE')"><a class="button" href=""><i class="fa fa-edit fa-lg"></i><s:message code="devices.table.editbutton"/></a></sec:authorize>
									<sec:authorize access="hasRole('DELETE_DEVICE')"><a class="button" href="#"><i class="fa fa-trash-o fa-lg"></i><s:message code="devices.table.deletebutton"/></a></sec:authorize>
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
