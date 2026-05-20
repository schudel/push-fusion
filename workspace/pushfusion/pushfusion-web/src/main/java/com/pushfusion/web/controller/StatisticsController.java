package com.pushfusion.web.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.google.code.geocoder.Geocoder;
import com.google.code.geocoder.GeocoderRequestBuilder;
import com.google.code.geocoder.model.GeocodeResponse;
import com.google.code.geocoder.model.GeocoderRequest;
import com.google.code.geocoder.model.LatLng;
import com.google.visualization.datasource.base.TypeMismatchException;
import com.google.visualization.datasource.datatable.ColumnDescription;
import com.google.visualization.datasource.datatable.DataTable;
import com.google.visualization.datasource.datatable.value.ValueType;
import com.google.visualization.datasource.render.JsonRenderer;
import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.device.DeviceType;
import com.pushfusion.core.domain.notification.Notification;
import com.pushfusion.core.service.app.AppService;
import com.pushfusion.core.service.device.DeviceService;
import com.pushfusion.core.service.notification.NotificationService;
/**
 * Handles requests for the application home page.
 */
@Controller
public class StatisticsController {
	final Logger logger = LoggerFactory.getLogger(StatisticsController.class);
	
	@Autowired
	DeviceService deviceService;
	
	@Autowired
	AppService appService;
	
	@Autowired
	NotificationService notificationService;
   
	@PreAuthorize("hasRole('READ_STATISTICS')")
    @RequestMapping(value = "/statistics", method=RequestMethod.GET)
    public String getStatistics(Model model) {
    	return "statistics";
    }

	@PreAuthorize("hasRole('READ_STATISTICS')")
	@RequestMapping(value = "/statistics/pushesperweekchartmodel", method = RequestMethod.GET)
	@ResponseBody
	public String getPushesPerWeek(HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<Notification> notifications = notificationService.findByEnabledState(true);
		DateTime now = DateTime.now();
		
		Map<Integer, Map<String, Integer>> amountPerDay = new HashMap<Integer, Map<String, Integer>>();
		List<String> apps = new ArrayList<String>();

		for(int i = 0; i < notifications.size(); i++) {
			Notification notification = notifications.get(i);
			DateTime sent = notification.getCreated();
			if(sent.isAfter(now.minusDays(7))) {
				int day = sent.getDayOfWeek();
				String appName = notification.getApp().getName();
				if(!apps.contains(appName)) {
					apps.add(appName);
				}
				if(!amountPerDay.containsKey(day)) {
					Map<String, Integer> amountPerApp = new HashMap<String, Integer>();
					amountPerApp.put(appName, 1);
					amountPerDay.put(day, amountPerApp);
				}
				else {
					if(!amountPerDay.get(day).containsKey(appName)) {
						amountPerDay.get(day).put(appName, 1);
					}
					else {
						int amount = amountPerDay.get(day).get(appName);
						amountPerDay.get(day).put(appName, amount + 1);
					}
				}
			}
		}
		
		// Sort and fill up datasource
		String[] daysOfWeekString = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
		Map<Integer, Map<String, Integer>> sortedAmountPerDay = new LinkedHashMap<Integer, Map<String,Integer>>();
		int startDay = now.getDayOfWeek()+1;
		for(int i = 0; i < daysOfWeekString.length; i++) {
			if(startDay > 7){
				startDay = 1;
			}
			if(amountPerDay.containsKey(startDay)) {
				Map<String, Integer> emptyAmountPerApp = new TreeMap<String, Integer>();
				for(int j = 0; j < apps.size(); j++) {
					if(amountPerDay.get(startDay).containsKey(apps.get(j))) {
						emptyAmountPerApp.put(apps.get(j), amountPerDay.get(startDay).get(apps.get(j)));
					}
					else {
						emptyAmountPerApp.put(apps.get(j), 0);
					}
				}
				sortedAmountPerDay.put(startDay, emptyAmountPerApp);
			}
			else {
				Map<String, Integer> emptyAmountPerApp = new TreeMap<String, Integer>();
				for(int j = 0; j < apps.size(); j++) {
					emptyAmountPerApp.put(apps.get(j), 0);
				}
				sortedAmountPerDay.put(startDay, emptyAmountPerApp);
			}
			startDay++;
		}
		
		// Create a data table
		DataTable data = new DataTable();
		ArrayList<ColumnDescription> cd = new ArrayList<ColumnDescription>();
		cd.add(new ColumnDescription("Days", ValueType.TEXT, "Days"));
		Collections.sort(apps);
        for(String app: apps){
        	cd.add(new ColumnDescription(app, ValueType.NUMBER, app));
        }
        data.addColumns(cd);
		
		// Fill the data table.
		try {
			Set<Integer> sortedDays = sortedAmountPerDay.keySet();
			for(Integer day: sortedDays){
				Map<String, Integer> amountPerApp = sortedAmountPerDay.get(day);
				List<Object> objects = new ArrayList<Object>();
				objects.add(daysOfWeekString[day-1]);
				for (Map.Entry<String, ?> entry : amountPerApp.entrySet()){
					objects.add(entry.getValue());
				}
				data.addRowFromValues(objects.toArray());
			}
		} 
		catch (TypeMismatchException e) {
		  logger.error("Invalid type! " + e);
		}
		return JsonRenderer.renderDataTable(data, true, true).toString();
	}	

	@PreAuthorize("hasRole('READ_STATISTICS')")
	@RequestMapping(value = "/statistics/pushespermonthchartmodel", method = RequestMethod.GET)
	@ResponseBody
	public String getPushesPerMonth(HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<Notification> notifications = notificationService.findByEnabledState(true);
		DateTime now = DateTime.now();
		
		Map<Integer, Map<String, Integer>> amountPerWeek = new HashMap<Integer, Map<String, Integer>>();
		List<String> apps = new ArrayList<String>();

		for(int i = 0; i < notifications.size(); i++) {
			Notification notification = notifications.get(i);
			DateTime sent = notification.getCreated();
			if(sent.isAfter(now.minusWeeks(4))) {
				int week = sent.getWeekOfWeekyear();
				String appName = notification.getApp().getName();
				if(!apps.contains(appName)) {
					apps.add(appName);
				}
				if(!amountPerWeek.containsKey(week)) {
					Map<String, Integer> amountPerApp = new HashMap<String, Integer>();
					amountPerApp.put(appName, 1);
					amountPerWeek.put(week, amountPerApp);
				}
				else {
					if(!amountPerWeek.get(week).containsKey(appName)) {
						amountPerWeek.get(week).put(appName, 1);
					}
					else {
						int amount = amountPerWeek.get(week).get(appName);
						amountPerWeek.get(week).put(appName, amount + 1);
					}
				}
			}
		}
		
		// Sort and fill up datasource
		String[] daysOfWeekString = {"Week " + (now.getWeekOfWeekyear()-3), "Week " + (now.getWeekOfWeekyear()-2), "Week " + (now.getWeekOfWeekyear()-1), "Week " + now.getWeekOfWeekyear()};
		Map<String, Map<String, Integer>> sortedAmountPerWeek = new LinkedHashMap<String, Map<String,Integer>>();
		int startWeek = now.getWeekOfWeekyear()-3;
		for(int i = 0; i < daysOfWeekString.length; i++) {
			if(amountPerWeek.containsKey(startWeek)) {
				Map<String, Integer> emptyAmountPerApp = new TreeMap<String, Integer>();
				for(int j = 0; j < apps.size(); j++) {
					if(amountPerWeek.get(startWeek).containsKey(apps.get(j))) {
						emptyAmountPerApp.put(apps.get(j), amountPerWeek.get(startWeek).get(apps.get(j)));
					}
					else {
						emptyAmountPerApp.put(apps.get(j), 0);
					}
				}
				sortedAmountPerWeek.put(daysOfWeekString[i], emptyAmountPerApp);
			}
			else {
				Map<String, Integer> emptyAmountPerApp = new TreeMap<String, Integer>();
				for(int j = 0; j < apps.size(); j++) {
					emptyAmountPerApp.put(apps.get(j), 0);
				}
				sortedAmountPerWeek.put(daysOfWeekString[i], emptyAmountPerApp);
			}
			startWeek++;
		}
		
		// Create a data table
		DataTable data = new DataTable();
		ArrayList<ColumnDescription> cd = new ArrayList<ColumnDescription>();
		cd.add(new ColumnDescription("Weeks", ValueType.TEXT, "Weeks"));
		Collections.sort(apps);
        for(String app: apps){
        	cd.add(new ColumnDescription(app, ValueType.NUMBER, app));
        }
        data.addColumns(cd);
		
		// Fill the data table.
		try {
			Set<String> sortedWeeks = sortedAmountPerWeek.keySet();
			for(String week: sortedWeeks){
				Map<String, Integer> amountPerApp = sortedAmountPerWeek.get(week);
				List<Object> objects = new ArrayList<Object>();
				objects.add(week);
				for (Map.Entry<String, ?> entry : amountPerApp.entrySet()){
					objects.add(entry.getValue());
				}
				data.addRowFromValues(objects.toArray());
			}
		} 
		catch (TypeMismatchException e) {
		  logger.error("Invalid type! " + e);
		}
		return JsonRenderer.renderDataTable(data, true, true).toString();
	}		

	@PreAuthorize("hasRole('READ_STATISTICS')")
	@RequestMapping(value = "/statistics/pushesperyearchartmodel", method = RequestMethod.GET)
	@ResponseBody
	public String getPushesPerYear(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// Get the Pushes this Year
		List<Notification> notifications = notificationService.findByEnabledState(true);
		DateTime now = DateTime.now();
		
		Map<Integer, Map<String, Integer>> amountPerMonth = new HashMap<Integer, Map<String, Integer>>();
		List<String> apps = new ArrayList<String>();

		for(int i = 0; i < notifications.size(); i++) {
			Notification notification = notifications.get(i);
			DateTime sent = notification.getCreated();
			if(sent.isAfter(now.minusMonths(12))) {
				int month = sent.getMonthOfYear();
				String appName = notification.getApp().getName();
				if(!apps.contains(appName)) {
					apps.add(appName);
				}
				if(!amountPerMonth.containsKey(month)) {
					Map<String, Integer> amountPerApp = new HashMap<String, Integer>();
					amountPerApp.put(appName, 1);
					amountPerMonth.put(month, amountPerApp);
				}
				else {
					if(!amountPerMonth.get(month).containsKey(appName)) {
						amountPerMonth.get(month).put(appName, 1);
					}
					else {
						int amount = amountPerMonth.get(month).get(appName);
						amountPerMonth.get(month).put(appName, amount + 1);
					}
				}
			}
		}
		
		// Sort and fill up datasource
		String[] monthsOfYearString = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
		Map<Integer, Map<String, Integer>> sortedAmountPerMonth = new LinkedHashMap<Integer, Map<String,Integer>>();
		int startMonth = now.getMonthOfYear()+1;
		for(int i = 0; i < monthsOfYearString.length; i++) {
			if(startMonth > 12){
				startMonth = 1;
			}
			if(amountPerMonth.containsKey(startMonth)) {
				Map<String, Integer> emptyAmountPerApp = new TreeMap<String, Integer>();
				for(int j = 0; j < apps.size(); j++) {
					if(amountPerMonth.get(startMonth).containsKey(apps.get(j))) {
						emptyAmountPerApp.put(apps.get(j), amountPerMonth.get(startMonth).get(apps.get(j)));
					}
					else {
						emptyAmountPerApp.put(apps.get(j), 0);
					}
				}
				sortedAmountPerMonth.put(startMonth, emptyAmountPerApp);
			}
			else {
				Map<String, Integer> emptyAmountPerApp = new TreeMap<String, Integer>();
				for(int j = 0; j < apps.size(); j++) {
					emptyAmountPerApp.put(apps.get(j), 0);
				}
				sortedAmountPerMonth.put(startMonth, emptyAmountPerApp);
			}
			startMonth++;
		}
		
		// Create a data table
		DataTable data = new DataTable();
		ArrayList<ColumnDescription> cd = new ArrayList<ColumnDescription>();
		cd.add(new ColumnDescription("Months", ValueType.TEXT, "Months"));
		Collections.sort(apps);
        for(String app: apps){
        	cd.add(new ColumnDescription(app, ValueType.NUMBER, app));
        }
        data.addColumns(cd);
		
		// Fill the data table.
		try {
			Set<Integer> sortedDays = sortedAmountPerMonth.keySet();
			for(Integer day: sortedDays){
				Map<String, Integer> amountPerApp = sortedAmountPerMonth.get(day);
				List<Object> objects = new ArrayList<Object>();
				objects.add(monthsOfYearString[day-1]);
				for (Map.Entry<String, ?> entry : amountPerApp.entrySet()){
					objects.add(entry.getValue());
				}
				data.addRowFromValues(objects.toArray());
			}
		} 
		catch (TypeMismatchException e) {
		  logger.error("Invalid type! " + e);
		}
		return JsonRenderer.renderDataTable(data, true, true).toString();
	}		
	
	@PreAuthorize("hasRole('READ_STATISTICS')")
	@RequestMapping(value = "/statistics/mobileospusheschartmodel", method = RequestMethod.GET)
	@ResponseBody
	public String getMobileOsPushes(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// Create a data table
		DataTable data = new DataTable();
		ArrayList<ColumnDescription> cd = new ArrayList<ColumnDescription>();
		cd.add(new ColumnDescription("Plattform", ValueType.TEXT, "iOS"));
		cd.add(new ColumnDescription("Sent Pushes", ValueType.NUMBER, "Sent Pushes"));
		data.addColumns(cd);
		
		// Fill the data table.
		try {
			data.addRowFromValues("iOS", notificationService.countEnabledStateAndiOSPlattform(true));
			data.addRowFromValues("Abdroid", notificationService.countEnabledStateAndAndroidPlattform(true));
			data.addRowFromValues("Windows Phone", notificationService.countEnabledStateAndWindowsPhonePlattform(true));
		} 
		catch (TypeMismatchException e) {
		  logger.error("Invalid type! " + e);
		}
		return JsonRenderer.renderDataTable(data, true, true).toString();
	}		

	@PreAuthorize("hasRole('READ_STATISTICS')")
	@RequestMapping(value = "/statistics/appspusheschartmodel", method = RequestMethod.GET)
	@ResponseBody
	public String getAppsPerPushes(HttpServletRequest request, HttpServletResponse response) throws Exception {

		List<Notification> notifications = notificationService.findByEnabledState(true);
		Map<String, Integer> amountOfPushsPerApp = new HashMap<String, Integer>();
		for(int i = 0; i < notifications.size(); i++) {
			Notification notification = notifications.get(i);
			String appName = notification.getApp().getName();
			if(!amountOfPushsPerApp.containsKey(appName)) {
				amountOfPushsPerApp.put(appName, 1);
			}
			else {
				int amount = amountOfPushsPerApp.get(appName);
				amountOfPushsPerApp.put(appName, amount + 1);
			}
		}
		
		// Create a data table
		DataTable data = new DataTable();
		ArrayList<ColumnDescription> cd = new ArrayList<ColumnDescription>();
		cd.add(new ColumnDescription("Apps", ValueType.TEXT, "Apps"));
		cd.add(new ColumnDescription("Pushs", ValueType.NUMBER, "Pushs"));
		data.addColumns(cd);
		
		// Fill the data table.
		try {
			Set<String> appNames = amountOfPushsPerApp.keySet();
			for(String appName: appNames){
				data.addRowFromValues(appName, amountOfPushsPerApp.get(appName));
			}
		} 
		catch (TypeMismatchException e) {
		  logger.error("Invalid type! " + e);
		}
		return JsonRenderer.renderDataTable(data, true, true).toString();
	}	
	
	@PreAuthorize("hasRole('READ_STATISTICS')")
	@RequestMapping(value = "/statistics/appsdeviceschartmodel", method = RequestMethod.GET)
	@ResponseBody
	public String getAppsPerDevices(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// Create a data table
		DataTable data = new DataTable();
		ArrayList<ColumnDescription> cd = new ArrayList<ColumnDescription>();
		cd.add(new ColumnDescription("Apps", ValueType.TEXT, "Apps"));
		cd.add(new ColumnDescription("iOs Devices", ValueType.NUMBER, "iOs Devices"));
		cd.add(new ColumnDescription("Android Devices", ValueType.NUMBER, "Android Devices"));
		cd.add(new ColumnDescription("WindowsPhone Devices", ValueType.NUMBER, "WindowsPhone Devices"));
		data.addColumns(cd);
		
		// Fill the data table.
		try {
			List<App> apps = appService.findByEnabledState(true);
			for(int i = 0; i < apps.size(); i++) {
				App app = apps.get(i);
				List<AbstractDevice> devices = deviceService.findEnabledByApp(app);
				int iOsCount = 0;
				int androidCount = 0;
				int windowsPhoneCount = 0;
				for(int j = 0; j < devices.size(); j++) {
					AbstractDevice device = devices.get(j);
					if(device.getDeviceType() == DeviceType.IOS_DEVICE) {
						iOsCount++;
					}
					else if(device.getDeviceType() == DeviceType.ANDROID_DEVICE) {
						androidCount++;
					}
					else if(device.getDeviceType() == DeviceType.WINDOWS_DEVICE) {
						windowsPhoneCount++;
					}
				}
				/*
				 * did not work
				int iOsCount = (int)deviceService.countEnabledByAppAndDeviceType(app.getUuid(), DeviceType.IOS_DEVICE);
				int androidCount = (int)deviceService.countEnabledByAppAndDeviceType(app.getUuid(), DeviceType.ANDROID_DEVICE);
				int windowsPhoneCount = (int)deviceService.countEnabledByAppAndDeviceType(app.getUuid(), DeviceType.WINDOWS_DEVICE);
				*/
				data.addRowFromValues(app.getName(), iOsCount, androidCount, windowsPhoneCount);
				
			}
		} 
		catch (TypeMismatchException e) {
		  logger.error("Invalid type! " + e);
		}
		return JsonRenderer.renderDataTable(data, true, true).toString();
	}		
	
	@PreAuthorize("hasRole('READ_STATISTICS')")
	@RequestMapping(value = "/statistics/devicesplatformchartmodel", method = RequestMethod.GET)
	@ResponseBody
	public String getDevicesPlatformChartModel(HttpServletRequest request, HttpServletResponse response) throws Exception {
		long noIosDevices =  deviceService.countByDeviceTypeAndEnabled(DeviceType.IOS_DEVICE);
		long noAndroidDevices = deviceService.countByDeviceTypeAndEnabled(DeviceType.ANDROID_DEVICE);
		long noWindowsPhoneDevices = deviceService.countByDeviceTypeAndEnabled(DeviceType.WINDOWS_DEVICE);
		// Create a data table
		DataTable data = new DataTable();
		ArrayList<ColumnDescription> cd = new ArrayList<ColumnDescription>();
		cd.add(new ColumnDescription("Device Platforms", ValueType.TEXT, ""));
		cd.add(new ColumnDescription("Number of Devices", ValueType.NUMBER, ""));
		data.addColumns(cd);
		
		// Fill the data table.
		try {
			data.addRowFromValues("iOS", noIosDevices);
			data.addRowFromValues("Android", noAndroidDevices);
			data.addRowFromValues("Windows Phone", noWindowsPhoneDevices);
		} 
		catch (TypeMismatchException e) {
		  logger.error("Invalid type! " + e);
		}
		return JsonRenderer.renderDataTable(data, true, true).toString();
	}
	
	@PreAuthorize("hasRole('READ_STATISTICS')")
	@RequestMapping(value = "/statistics/devicesgeochartmodel", method = RequestMethod.GET)
	@ResponseBody
	public String getDevicesGeoChartModel(HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<AbstractDevice> devices = deviceService.findByEnabledState(true);
		// Create a data table
		DataTable data = new DataTable();
		ArrayList<ColumnDescription> cd = new ArrayList<ColumnDescription>();
		cd.add(new ColumnDescription("Country", ValueType.TEXT, "Country"));
		cd.add(new ColumnDescription("Devices", ValueType.NUMBER, "Devices"));
		data.addColumns(cd);
		// Load Countries from long and lat
		Map<String, Integer> countries = new HashMap<String, Integer>();
		for(int i = 0; i < devices.size(); i++){
			AbstractDevice device = devices.get(i);
			if(device.getLatitude() != 0.0 && device.getLongitude() != 0.0) {
				final Geocoder geocoder = new Geocoder();
				GeocoderRequest geocoderRequest = new GeocoderRequestBuilder().setLocation(
						new LatLng(new BigDecimal(device.getLatitude()), new BigDecimal(device.getLongitude()))).getGeocoderRequest();
				GeocodeResponse geocoderResponse = geocoder.geocode(geocoderRequest);
				String address = geocoderResponse.getResults().get(0).getFormattedAddress();
				logger.debug("Adress:" + address);
				String[] split = address.split(",");
				String country = split[split.length - 1];
				if(countries.get(country) == null) {
					countries.put(country, 1);
				}
				else {
					int counter = countries.get(country) + 1;
					countries.put(country, counter);
				}
				
				/*
				GeocoderResult result = geocoderResponse.getResults().get(0);
				for(int k = 0; k < result.getAddressComponents().size(); k++){
					GeocoderAddressComponent geoAddressComponent = result.getAddressComponents().get(k);
					if(geoAddressComponent.getTypes().contains("administrative_area_level_1")) {
						String areaLevel1 = geoAddressComponent.getLongName();
						break;
					}
					else if(geoAddressComponent.getTypes().contains("country")) {
						if(countries.get(geoAddressComponent.getLongName()) == null) {
							countries.put(geoAddressComponent.getLongName(), 0);
						}
						else {
							int counter = countries.get(geoAddressComponent.getLongName()) + 1;
							countries.put(geoAddressComponent.getLongName(), counter);
						}
						break;
					}
				}
				*/
			}
		}
		Set<String> keys = countries.keySet();
        for(String country: keys){
        	int amount =  countries.get(country);
        	// Fill the data table.
    		try {
    			data.addRowFromValues(country, amount);
    		} 
    		catch (TypeMismatchException e) {
    		  logger.error("Invalid type! " + e);
    		}
        }
		return JsonRenderer.renderDataTable(data, true, true).toString();
	}
}
