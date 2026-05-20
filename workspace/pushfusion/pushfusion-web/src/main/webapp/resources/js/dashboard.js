function initCharts() {
	// Init Core Package
	google.load("visualization", "1", {packages:["corechart"]});
	// Mobile Pushes Pie Chart
	google.setOnLoadCallback(drawMobilePushesPieChart);
}
// Mobile Pushes Pie Chart
function drawMobilePushesPieChart() {
	var url = document.URL + "statistics/mobileospusheschartmodel";
    var jsonData = $.ajax({
        url: url,
        dataType:"json",
        async: false
        }).responseText;
    // Create our data table out of JSON data loaded from server.
    var data = new google.visualization.DataTable(jsonData);
    var options = {
    	title: 'Sent pushes per Mobile OS',
    	width: 340,
    	height: 225
    };

    var chart = new google.visualization.PieChart(document.getElementById('mobile-pushes-piechart'));
    chart.draw(data, options);
}
