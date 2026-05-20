package com.pushfusion.web.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pushfusion.core.domain.app.AndroidAppConfiguration;
import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.app.IosAppConfiguration;
import com.pushfusion.core.domain.app.WindowsPhoneAppConfiguration;
import com.pushfusion.core.service.app.AndroidAppConfigurationService;
import com.pushfusion.core.service.app.AppService;
import com.pushfusion.core.service.app.IosAppConfigurationService;
import com.pushfusion.core.service.app.WindowsPhoneAppConfigurationService;
/**
 * Handles requests for the application home page.
 */
@Controller
public class AppsController {
	final Logger logger = LoggerFactory.getLogger(AppsController.class);
 
	@Autowired
	AppService appService;
	@Autowired
	IosAppConfigurationService iosAppConfigurationService;
	@Autowired
	AndroidAppConfigurationService androidAppConfigurationService;
	@Autowired
	WindowsPhoneAppConfigurationService windowsPhoneAppConfigurationService;
  
	@PreAuthorize("hasRole('READ_APPS')")
    @RequestMapping(value = "/apps", method=RequestMethod.GET)
    public String getApps(Model model) {
    	model.addAttribute("app", new App());
    	model.addAttribute("apps", appService.findByEnabledState(true));
    	return "apps";
    }

    @PreAuthorize("hasRole('READ_APPS')")
	@RequestMapping(value = "/apps/get", method = RequestMethod.POST)
	public @ResponseBody App getApp(@RequestParam(value = "uuid") String uuid) {
		return appService.findOne(uuid);
	}
	
    @PreAuthorize("hasRole('READ_APPS')")
	@RequestMapping(value = "/apps/{uuid}", method = RequestMethod.GET)
	public @ResponseBody App getApp(@PathVariable String uuid, HttpServletRequest request, HttpServletResponse response) throws Exception {
		return appService.findOne(uuid);
	}

	@PreAuthorize("hasRole('ADD_APP')")
	@RequestMapping(value = "/apps/save", method = RequestMethod.POST)
	@ResponseBody
	public void saveApp(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = null;
		if(request.getParameter("uuid") != null && request.getParameter("uuid").length() > 0) {
			app = appService.findOne(request.getParameter("uuid"));
		}
		if(app == null){
			app = new App();
		}
		app.setEnabled(true);
		app.setModified(DateTime.now());
		app.setName(request.getParameter("name"));
		app.setDescription(request.getParameter("description"));
		app.setImage(request.getParameter("image"));
		appService.save(app);
	}

	@PreAuthorize("hasRole('DELETE_APP')")
	@RequestMapping(value = "/apps/delete", method = RequestMethod.POST)
	@ResponseBody
	public void deleteApp(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = appService.findOne(request.getParameter("uuid"));
		appService.deleteWithDependencies(app);
	}
	
	@PreAuthorize("hasRole('ARCHIVE_APP')")
	@RequestMapping(value = "/apps/archive", method = RequestMethod.POST)
	@ResponseBody
	public void archiveApp(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = appService.findOne(request.getParameter("uuid"));
		appService.setArchived(app, true);
	}
	
	@PreAuthorize("hasRole('ADD_APP')")
	@RequestMapping(value = "/apps/saveiosconf", method = RequestMethod.POST)
	@ResponseBody
	public void saveIosConf(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = null;
		// Get App
		if(request.getParameter("uuid") != null && request.getParameter("uuid").length() > 0) {
			app = appService.findOne(request.getParameter("uuid"));
		}
		if(app == null){
			return;
		}
		// iOS Conf
		IosAppConfiguration appConf = app.getiOsAppConfiguration();
		if(appConf == null){
			appConf = new IosAppConfiguration();
		}
		appConf.setModified(DateTime.now());
		appConf.setP12Sandbox(request.getParameter("iOsAppConfiguration.p12Sandbox"));
		appConf.setP12SandboxPassword(request.getParameter("iOsAppConfiguration.p12SandboxPassword"));
		appConf.setP12Production(request.getParameter("iOsAppConfiguration.p12Production"));
		appConf.setP12ProductionPassword(request.getParameter("iOsAppConfiguration.p12ProductionPassword"));
		app.setiOsAppConfiguration(appConf);
		iosAppConfigurationService.save(appConf);
		appService.save(app);
	}
	
	@PreAuthorize("hasRole('ADD_APP')")
	@RequestMapping(value = "/apps/saveandroidconf", method = RequestMethod.POST)
	@ResponseBody
	public void saveAndroidConf(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = null;
		// Get App
		if(request.getParameter("uuid") != null && request.getParameter("uuid").length() > 0) {
			app = appService.findOne(request.getParameter("uuid"));
		}
		if(app == null){
			return;
		}
		// Android Conf
		AndroidAppConfiguration appConf = app.getAndroidAppConfiguration();
		if(appConf == null){
			appConf = new AndroidAppConfiguration();
		}
		appConf.setModified(DateTime.now());
		appConf.setSenderId(request.getParameter("androidAppConfiguration.senderId"));
		app.setAndroidAppConfiguration(appConf);
		androidAppConfigurationService.save(appConf);
		appService.save(app);
	}
	
	@PreAuthorize("hasRole('ADD_APP')")
	@RequestMapping(value = "/apps/savewindowsphoneconf", method = RequestMethod.POST)
	@ResponseBody
	public void saveWindowsPhoneConf(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = null;
		// Get App
		if(request.getParameter("uuid") != null && request.getParameter("uuid").length() > 0) {
			app = appService.findOne(request.getParameter("uuid"));
		}
		if(app == null){
			return;
		}
		// Android Conf
		WindowsPhoneAppConfiguration appConf = app.getWindowsPhoneAppConfiguration();
		if(appConf == null){
			appConf = new WindowsPhoneAppConfiguration();
		}
		appConf.setModified(DateTime.now());
		appConf.setPushChannelName(request.getParameter("windowsPhoneAppConfiguration.pushChannelName"));
		app.setWindowsPhoneAppConfiguration(appConf);
		windowsPhoneAppConfigurationService.save(appConf);
		appService.save(app);
	}
	
	@PreAuthorize("hasRole('DELETE_APP')")
	@RequestMapping(value = "/apps/deleteiosconf", method = RequestMethod.POST)
	@ResponseBody
	public void deleteIosConf(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = appService.findOne(request.getParameter("uuid"));
		if(app == null){
			return;
		}
		IosAppConfiguration appConf = app.getiOsAppConfiguration();
		if(appConf == null){
			return;
		}
		app.setiOsAppConfiguration(null);
		appService.save(app);
		iosAppConfigurationService.delete(appConf);
	}
	
	@PreAuthorize("hasRole('DELETE_APP')")
	@RequestMapping(value = "/apps/deleteandroidconf", method = RequestMethod.POST)
	@ResponseBody
	public void deleteAndroidConf(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = appService.findOne(request.getParameter("uuid"));
		if(app == null){
			return;
		}
		AndroidAppConfiguration appConf = app.getAndroidAppConfiguration();
		if(appConf == null){
			return;
		}
		app.setAndroidAppConfiguration(null);
		appService.save(app);
		androidAppConfigurationService.delete(appConf);
	}
	
	@PreAuthorize("hasRole('DELETE_APP')")
	@RequestMapping(value = "/apps/deletewindowsphoneconf", method = RequestMethod.POST)
	@ResponseBody
	public void deleteWindowsPhoneConf(HttpServletRequest request, HttpServletResponse response) throws Exception {
		App app = appService.findOne(request.getParameter("uuid"));
		if(app == null){
			return;
		}
		WindowsPhoneAppConfiguration appConf = app.getWindowsPhoneAppConfiguration();
		if(appConf == null){
			return;
		}
		app.setWindowsPhoneAppConfiguration(null);
		appService.save(app);
		windowsPhoneAppConfigurationService.delete(appConf);
	}
}
