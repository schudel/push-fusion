<%@ taglib prefix="t" tagdir="/WEB-INF/tags/"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags" %>
<%@ page session="false" %>

<t:layout>
<jsp:attribute name="head">
	<title>Statistics</title>
	<link rel="stylesheet" type="text/css" href="<c:url value='/resources/css/statistics.css' />" />  
	<script type="text/javascript" src="https://www.google.com/jsapi"></script>
	<script src="<c:url value='/resources/js/charts.js' />" ></script>
	<script src="<c:url value='/resources/js/libs/jquery.tools.min.js' />" ></script>
    <script src="<c:url value='/resources/js/libs/jquery.dataTables.min.js' />" ></script>
	<script type="text/javascript">
	    $(function() {	        
	     	// setup ul.tabs to work as tabs for each div directly under div.panes
			$("ul.tabs").tabs("div.panes > div");
	    });
	    // Initialize Charts
		initCharts();	 
    </script>
</jsp:attribute>

<jsp:attribute name="body">
	<section id="main_section">
		<header>
			<h1><s:message code="statistics.title"/><i class="fa fa-bar-chart-o"></i></h1>							
		</header>
		<article id="main_article">
		<!-- 
			<span>
				<button onclick="initCharts();">Refresh</button>
			</span>
		 -->
		 <!-- Stats Tabs -->
		 	<ul class="tabs">
				<li><a href="#"><i class="fa fa-send"></i><s:message code="stats.pushes.title"/></a></li>		 	
				<li><a href="#"><i class="fa fa-apple"></i><i class="fa fa-android"></i><i class="fa fa-windows"></i><s:message code="stats.topmobile.title"/></a></li>
				<li><a href="#"><i class="fa fa-th-large"></i><s:message code="stats.topapps.title"/></a></li>	
				<li><a href="#"><i class="fa fa-tablet fa-lg"></i><s:message code="stats.devices.title"/></a></li>
			</ul>
			<div class="panes" id="statistics">
				<div>
					<fieldset>
						<legend><s:message code="stats.pushesweek.title"/></legend>
						<div id="week-linechart" class="chart"></div>
					</fieldset>	
					<fieldset>
						<legend><s:message code="stats.pushesmonth.title"/></legend>
						<div id="month-linechart" class="chart"></div>
					</fieldset>	
					<fieldset>
						<legend><s:message code="stats.pushesyear.title"/></legend>
						<div id="year-linechart" class="chart"></div>
					</fieldset>						
				</div>
				<div>
					<fieldset class="divleft">
						<legend><s:message code="stats.pushesplatform.title"/></legend>
						<div id="mobile-pushes-piechart" class="chart"></div>
					</fieldset>		
				</div>
				<div>
					<fieldset class="divleft">
						<legend><s:message code="stats.appspushes.title"/></legend>
						<div id="apps-pushes-barchart" class="chart"></div>
					</fieldset>		
					<fieldset class="divright">
						<legend><s:message code="stats.appsdevices.title"/></legend>
						<div id="apps-devices-barchart" class="chart"></div>
					</fieldset>			
				</div> 
				<div>
					<fieldset class="divleft">
						<legend><s:message code="stats.devicesplatform.title"/></legend>
						<div id="devices-os-piechart" class="chart"></div>
					</fieldset>	
					<fieldset class="divright">
						<legend><s:message code="stats.devicesgeo.title"/></legend>
						<div id="devices-geochart" class="chart"></div>
					</fieldset>			
				</div>
			</div>
		</article>
	</section>
</jsp:attribute>
</t:layout>
