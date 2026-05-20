package com.pushfusion.web.formatter;

import java.text.ParseException;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.service.app.AppService;

@Component
public class AppFormatter implements Formatter<App> {
	@Autowired
	AppService appService;

	@Override
	public String print(App app, Locale local) {
		return app.getUuid();
	}
	
	@Override
	public App parse(String uuid, Locale locale) throws ParseException {
		return appService.findOne(uuid);
	}
}