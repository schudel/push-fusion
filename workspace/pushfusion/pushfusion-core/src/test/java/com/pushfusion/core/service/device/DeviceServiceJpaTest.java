package com.pushfusion.core.service.device;

import java.util.List;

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
import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.device.AndroidDevice;
import com.pushfusion.core.domain.device.DeviceType;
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
public class DeviceServiceJpaTest {
/*	@Autowired
	DeviceService deviceService;
  
	@Test
	public void testSaveAndroidDevice() {
		AndroidDevice androidDevice = new AndroidDevice();
		List<AbstractDevice>devices =deviceService.findByDeviceType(DeviceType.IOS_DEVICE);
		Assert.assertEquals("num devices", 1, devices.size());
	}*/
}
