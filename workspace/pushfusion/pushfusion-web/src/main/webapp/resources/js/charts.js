function initCharts() {
	// Init Core Package
	google.load("visualization", "1", {packages:["corechart"]});
	// Pushes Line Charts
	google.setOnLoadCallback(drawPushesWeekLineChart);
	google.setOnLoadCallback(drawPushesMonthLineChart);
	google.setOnLoadCallback(drawPushesYearLineChart);
	// Mobile Pushes Pie Chart
	google.setOnLoadCallback(drawMobilePushesPieChart);
 	// Apps Pushes Bar Chart
  	google.setOnLoadCallback(drawAppsPushesBarChartAjax);
 	// Apps Devices Bar Chart
  	google.setOnLoadCallback(drawAppsDevicesBarChartAjax);
  	// Device OS Pie Chart
	google.setOnLoadCallback(drawDevicesPlatformChartAjax);
	// Devices Geo Chart
	google.load('visualization', '1', {'packages': ['geochart']});
 	google.setOnLoadCallback(drawDevicesGeoChartAjax);

}
// Pushes Week Chart
function drawPushesWeekLineChart() {
	var url = document.URL + "/pushesperweekchartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);
    /*var data = google.visualization.arrayToDataTable([
      ['Year', 'Sales', 'Expenses'],
      ['2004',  1000,      400],
      ['2005',  1170,      460],
      ['2006',  660,       1120],
      ['2007',  1030,      540]
    ]);*/

    var options = {
      title: 'Sent Pushes this week',
  	  width: 1155,
	  height: 360
    };

    var chart = new google.visualization.LineChart(document.getElementById('week-linechart'));
    chart.draw(data, options);
}
//Pushes Month Chart
function drawPushesMonthLineChart() {
	var url = document.URL + "/pushespermonthchartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);
    /*var data = google.visualization.arrayToDataTable([
      ['Year', 'Sales', 'Expenses'],
      ['2004',  1000,      400],
      ['2005',  1170,      460],
      ['2006',  660,       1120],
      ['2007',  1030,      540]
    ]);*/

    var options = {
      title: 'Sent Pushes the last 4 Weeks',
  	  width: 1155,
	  height: 360
    };

    var chart = new google.visualization.LineChart(document.getElementById('month-linechart'));
    chart.draw(data, options);
}
//Pushes Year Chart
function drawPushesYearLineChart() {
	var url = document.URL + "/pushesperyearchartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);
    /*var data = google.visualization.arrayToDataTable([
      ['Year', 'Sales', 'Expenses'],
      ['2004',  1000,      400],
      ['2005',  1170,      460],
      ['2006',  660,       1120],
      ['2007',  1030,      540]
    ]);*/

    var options = {
      title: 'Sent Pushes this year',
  	  width: 1155,
	  height: 360
    };

    var chart = new google.visualization.LineChart(document.getElementById('year-linechart'));
    chart.draw(data, options);
}
// Mobile Pushes Pie Chart
function drawMobilePushesPieChart() {
	var url = document.URL + "/mobileospusheschartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);
	/*var data = google.visualization.arrayToDataTable([
	  ['Task', 'Hours per Day'],
      ['Work',     11],
      ['Eat',      2],
      ['Commute',  2],
      ['Watch TV', 2],
      ['Sleep',    7]
    ]);*/

    var options = {
    	title: 'Sent pushes per Mobile OS',
    	width: 550,
    	height: 240
    };

    var chart = new google.visualization.PieChart(document.getElementById('mobile-pushes-piechart'));
    chart.draw(data, options);
}

// Draw Apps per Pushes Bar Chart
function drawAppsPushesBarChartAjax() {
	var url = document.URL + "/appspusheschartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);

    // Instantiate and draw our chart, passing in some options.
    var chart = new google.visualization.BarChart(document.getElementById('apps-pushes-barchart'));
    var options = {
        title: 'Pushes per App',  	  
        width: 1155,
  	    height: 360
    };
    chart.draw(data, options);
}

//Draw Apps per Devices Bar Chart
function drawAppsDevicesBarChartAjax() {
	var url = document.URL + "/appsdeviceschartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);

    // Instantiate and draw our chart, passing in some options.
    var chart = new google.visualization.BarChart(document.getElementById('apps-devices-barchart'));
    var options = {
            title: 'Devices per App',  	  
            width: 1155,
      	    height: 360
    };
    chart.draw(data, options);
}

// Devices OS Pie Chart
function drawDevicesPlatformChartAjax() {
	var url = document.URL + "/devicesplatformchartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);

    // Instantiate and draw our chart, passing in some options.
    var chart = new google.visualization.PieChart(document.getElementById('devices-os-piechart'));
    var options = {
        	title: 'Devices OS overview',
        	width: 350,
        	height: 220
    };
    chart.draw(data, options);
}

// Draw Devices Geochart
function drawDevicesGeoChartAjax() {
	var url = document.URL + "/devicesgeochartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);

    // Instantiate and draw our chart, passing in some options.
    var chart = new google.visualization.GeoChart(document.getElementById('devices-geochart'));
    var options = {
        	title: 'Countries with Devices',
        	width: 750,
        	height: 480
    };
    chart.draw(data, options);
}
/*
function drawPieChart() {
	var data = google.visualization.arrayToDataTable([
	  ['Task', 'Hours per Day'],
      ['Work',     11],
      ['Eat',      2],
      ['Commute',  2],
      ['Watch TV', 2],
      ['Sleep',    7]
    ]);

    var options = {
    	title: 'My Daily Activities'
    };

    var chart = new google.visualization.PieChart(document.getElementById('piechart'));
    chart.draw(data, options);
}

function drawBarChart() {
    var data = google.visualization.arrayToDataTable([
      ['Year', 'Sales', 'Expenses'],
      ['2004',  1000,      400],
      ['2005',  1170,      460],
      ['2006',  660,       1120],
      ['2007',  1030,      540]
    ]);

    var options = {
      title: 'Company Performance',
      vAxis: {title: 'Year',  titleTextStyle: {color: 'red'}}
    };

    var chart = new google.visualization.BarChart(document.getElementById('barchart'));
    chart.draw(data, options);
}

function drawColumnChart() {
    var data = google.visualization.arrayToDataTable([
      ['Year', 'Sales', 'Expenses'],
      ['2004',  1000,      400],
      ['2005',  1170,      460],
      ['2006',  660,       1120],
      ['2007',  1030,      540]
    ]);

    var options = {
      title: 'Company Performance',
      hAxis: {title: 'Year', titleTextStyle: {color: 'red'}}
    };

    var chart = new google.visualization.ColumnChart(document.getElementById('columnchart'));
    chart.draw(data, options);
}

function drawLineChart() {
    var data = google.visualization.arrayToDataTable([
      ['Year', 'Sales', 'Expenses'],
      ['2004',  1000,      400],
      ['2005',  1170,      460],
      ['2006',  660,       1120],
      ['2007',  1030,      540]
    ]);

    var options = {
      title: 'Company Performance'
    };

    var chart = new google.visualization.LineChart(document.getElementById('linechart'));
    chart.draw(data, options);
}

function drawRegionsMap() {
    var data = google.visualization.arrayToDataTable([
      ['Country', 'Popularity'],
      ['Germany', 200],
      ['United States', 300],
      ['Brazil', 400],
      ['Canada', 500],
      ['France', 600],
      ['RU', 700]
    ]);

    var options = {};

    var chart = new google.visualization.GeoChart(document.getElementById('geochart'));
    chart.draw(data, options);
}

function drawGaugeChart() {
    var data = google.visualization.arrayToDataTable([
      ['Label', 'Value'],
      ['Memory', 80],
      ['CPU', 55],
      ['Network', 68]
    ]);

    var options = {
      width: 400, height: 120,
      redFrom: 90, redTo: 100,
      yellowFrom:75, yellowTo: 90,
      minorTicks: 5
    };

    var chart = new google.visualization.Gauge(document.getElementById('gaugechart'));
    chart.draw(data, options);
}
*/