package com.pushfusion.core.service.app;

import java.util.Date;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestExecutionListeners;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.support.DependencyInjectionTestExecutionListener;
import org.springframework.test.context.transaction.TransactionalTestExecutionListener;
import org.springframework.transaction.annotation.Transactional;

import com.github.springtestdbunit.DbUnitTestExecutionListener;
import com.github.springtestdbunit.annotation.DatabaseSetup;
import com.pushfusion.core.domain.app.AndroidAppConfiguration;
import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.app.IosAppConfiguration;
import com.pushfusion.core.domain.app.WindowsPhoneAppConfiguration;
import com.pushfusion.core.repository.app.IosAppConfigurationRepository;
import com.pushfusion.core.service.app.AndroidAppConfigurationService;
import com.pushfusion.core.service.app.AppService;
import com.pushfusion.core.service.app.WindowsPhoneAppConfigurationService;
/*
@Transactional
@ContextConfiguration(locations = { 
  "/pushfusion-context.xml",
  "/test-properties.xml"})
@RunWith(SpringJUnit4ClassRunner.class)
@TestExecutionListeners({ DependencyInjectionTestExecutionListener.class,
  TransactionalTestExecutionListener.class,
  DbUnitTestExecutionListener.class })
@DatabaseSetup("/db-export.xml")*/
public class AppServiceJpaTest {
  @Autowired
  AppService appService;
  @Autowired
  IosAppConfigurationRepository iosAppConfigurationRepository;
  @Autowired
  AndroidAppConfigurationService androidAppConfigurationService;
  @Autowired
  WindowsPhoneAppConfigurationService windowsPhoneAppConfigurationService;
 /* 
  @Test
  public void testSaveApp() {
	App app = new App();
	app.setName("MyFirstApp");
	app.setDescription("The First App!");
	app.setModified(new Date());
	IosAppConfiguration iosAppConfiguration = new IosAppConfiguration();
	iosAppConfiguration.setP12Production("TestProductionString");
	iosAppConfiguration.setP12ProductionPassword("TestProductionPassword");
	iosAppConfiguration.setP12Sandbox("TestSandboxString");
	iosAppConfiguration.setP12SandboxPassword("TestSandboxPassword");
	app.setiOsAppConfiguration(iosAppConfiguration);
	AndroidAppConfiguration androidAppConfiguration = new AndroidAppConfiguration();
	androidAppConfiguration.setAppId("TestgoogleAppId");
	app.setAndroidAppConfiguration(androidAppConfiguration);
	WindowsPhoneAppConfiguration windowsPhoneAppConfiguration = new WindowsPhoneAppConfiguration();
	windowsPhoneAppConfiguration.setPushChannelName("TestPushChannelName");
	app.setWindowsAppConfiguration(windowsPhoneAppConfiguration);
    Assert.assertNotNull("empty pk", app.getUuid());
    iosAppConfiguration = iosAppConfigurationRepository.save(iosAppConfiguration);
    androidAppConfiguration = androidAppConfigurationService.save(androidAppConfiguration);
    windowsPhoneAppConfiguration = windowsPhoneAppConfigurationService.save(windowsPhoneAppConfiguration);
    app = appService.save(app);
    Assert.assertNotNull("generated pk", app.getUuid());
  }*/
}
