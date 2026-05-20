/*
 * Copyright 2012 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.pushfusion.androidtestapp;

import static com.pushfusion.androidtestapp.CommonUtilities.SERVER_URL;
import static com.pushfusion.androidtestapp.CommonUtilities.TAG;
import static com.pushfusion.androidtestapp.CommonUtilities.displayMessage;

import com.pushfusion.androidtestapp.gcm.GCMRegistrar;
import com.pushfusion.androidtestapp.gcm.GPSTracker;
import com.pushfusion.androidtestapp.R;

import android.content.Context;
import android.util.Log;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

/**
 * Helper class used to communicate with the demo server.
 */
public final class ServerUtilities {

    private static final int MAX_ATTEMPTS = 5;
    private static final int BACKOFF_MILLI_SECONDS = 2000;
    private static final Random random = new Random();

    /**
     * Register this account/device pair within the server.
     *
     */
    static void register(final Context context, final String regId) {
        Log.i(TAG, "registering device (regId = " + regId + ")");
        
        String serverUrl = SERVER_URL + "/rest/device/registerandroiddevice/?";
        //Get Device and OS Information
        String deviceBoard = android.os.Build.BOARD; 					//The name of the underlying board, like "goldfish".
        String deviceBootloader = android.os.Build.BOOTLOADER; 			//The system bootloader version number.
        String deviceBrand = android.os.Build.BRAND;					//The consumer-visible brand with which the product/hardware will be associated, if any.
        String deviceCpuabi1 = android.os.Build.CPU_ABI;				//The name of the instruction set (CPU type + ABI convention) of native code.
        String deviceCpuabi2 = android.os.Build.CPU_ABI2;				//The name of the second instruction set (CPU type + ABI convention) of native code.
        String deviceIndustrialDesign = android.os.Build.DEVICE;		//The name of the industrial design.
        String deviceDisplay = android.os.Build.DISPLAY;				//A build ID string meant for displaying to the user 
        String deviceFingerprint = android.os.Build.FINGERPRINT;		//A string that uniquely identifies this build.
        String deviceHardware = android.os.Build.HARDWARE;				//The name of the hardware (from the kernel command line or /proc).
        String deviceHost = android.os.Build.HOST; 						//
        String deviceId = android.os.Build.ID;							//Either a changelist number, or a label like "M4-rc20".
        String deviceManufacturer = android.os.Build.MANUFACTURER;		//The manufacturer of the product/hardware.
        String deviceModel = android.os.Build.MODEL;					//The end-user-visible name for the end product.
        String deviceProduct = android.os.Build.PRODUCT;				//The name of the overall product.
        String deviceRadioVersion = android.os.Build.getRadioVersion();	//The radio firmware version number. Blank if Radio not active
        String deviceSerial = android.os.Build.SERIAL;					//A hardware serial number, if available.
        String deviceTags = android.os.Build.TAGS;						//Comma-separated tags describing the build, like "unsigned,debug".
        String deviceType = android.os.Build.TYPE; 						//The type of build, like "user" or "eng".
        String deviceUser = android.os.Build.USER;						//User
        String osVersion = System.getProperty("os.version") + "(" + android.os.Build.VERSION.INCREMENTAL + ")"; // OS Version
        String osApiLevel = android.os.Build.VERSION.SDK;				// OS API Level
       
        //Display Information on App Screen
        displayMessage(context, 
			"Device Board: " + deviceBoard + "\n"
			+ "Device Bootloader: " + deviceBootloader + "\n"        		
			+ "Device Brand: " + deviceBrand + "\n"
			+ "Device CPU ABI 1: " + deviceCpuabi1 + "\n"
			+ "Device CPU ABI 2: " + deviceCpuabi2 + "\n"
			+ "Device Industrial Design: " + deviceIndustrialDesign + "\n"
			+ "Device Display: " + deviceDisplay + "\n"
			+ "Device Fingerprint: " + deviceFingerprint + "\n"
			+ "Device Hardware: " + deviceHardware + "\n"
			+ "Device Host: " + deviceHost + "\n"
			+ "Device ID: " + deviceId + "\n"
			+ "Device Manufacturer: " + deviceManufacturer + "\n"
			+ "Device Model: " + deviceModel + "\n"
			+ "Device Product: " + deviceProduct + "\n"
			+ "Device Radio Version: " + deviceRadioVersion + "\n"
			+ "Device Serial: " + deviceSerial + "\n"
			+ "Device Tags: " + deviceTags + "\n"
			+ "Device Type: " + deviceType + "\n"
			+ "Device User: " + deviceUser + "\n"
			+ "OS Version: " + osVersion + "\n"
			+ "OS APILevel: " + osApiLevel + "\n"
        		);

        //Map with params
        Map<String, String> params = new HashMap<String, String>();
        // SECURITY: Replace CHANGE_ME values with actual credentials before running this app locally.
        // Do NOT commit real credentials to source control.
        params.put("j_username", "CHANGE_ME");
        params.put("j_password", "CHANGE_ME");
        params.put("appId", "CHANGE_ME");
        params.put("registrationId", regId);
        params.put("board", deviceBoard);
        params.put("bootloader", deviceBootloader);
        params.put("brand", deviceBrand);
        params.put("cpuabi1", deviceCpuabi1);
        params.put("cpuabi2", deviceCpuabi2);
        params.put("industrialDesign", deviceIndustrialDesign);
        params.put("display", deviceDisplay);
        params.put("fingerprint", deviceFingerprint);
        params.put("hardware", deviceHardware);
        params.put("host", deviceHost);
        params.put("id", deviceId);
        params.put("manufacturer", deviceManufacturer);
        params.put("model", deviceModel);
        params.put("pProduct", deviceProduct);
        params.put("radioVersion", deviceRadioVersion);
        params.put("serial", deviceSerial);
        params.put("tags", deviceTags);
        params.put("type", deviceType);
        params.put("deviceUser", deviceUser);
        params.put("osVersion", osVersion);
        params.put("osApiLevel", osApiLevel);
        long backoff = BACKOFF_MILLI_SECONDS + random.nextInt(1000);
        
        // Once GCM returns a registration id, we need to register it in the
        // demo server. As the server might be down, we will retry it a couple
        // times.
        for (int i = 1; i <= MAX_ATTEMPTS; i++) {
            Log.d(TAG, "Attempt #" + i + " to register");
            try {
                displayMessage(context, context.getString(
                        R.string.server_registering, i, MAX_ATTEMPTS));
                post(serverUrl, params);
                GCMRegistrar.setRegisteredOnServer(context, true);
                String message = context.getString(R.string.server_registered);
                CommonUtilities.displayMessage(context, message);
                return;
            } catch (IOException e) {
                // Here we are simplifying and retrying on any error; in a real
                // application, it should retry only on unrecoverable errors
                // (like HTTP error code 503).
                Log.e(TAG, "Failed to register on attempt " + i + ":" + e);
                if (i == MAX_ATTEMPTS) {
                    break;
                }
                try {
                    Log.d(TAG, "Sleeping for " + backoff + " ms before retry");
                    Thread.sleep(backoff);
                } catch (InterruptedException e1) {
                    // Activity finished before we complete - exit.
                    Log.d(TAG, "Thread interrupted: abort remaining retries!");
                    Thread.currentThread().interrupt();
                    return;
                }
                // increase backoff exponentially
                backoff *= 2;
            } finally{
            	setGeolocation(context, regId);
            }
        }
        String message = context.getString(R.string.server_register_error,
                MAX_ATTEMPTS);
        CommonUtilities.displayMessage(context, message);
    }

    /**
     * Unregister this account/device pair within the server.
     */
    
    static void unregister(final Context context, final String regId) {
        Log.i(TAG, "unregistering device (regId = " + regId + ")");
        String serverUrl = SERVER_URL + "/unregister";
        Map<String, String> params = new HashMap<String, String>();
        params.put("regId", regId);
        try {
            post(serverUrl, params);
            GCMRegistrar.setRegisteredOnServer(context, false);
            String message = context.getString(R.string.server_unregistered);
            CommonUtilities.displayMessage(context, message);
        } catch (IOException e) {
            // At this point the device is unregistered from GCM, but still
            // registered in the server.
            // We could try to unregister again, but it is not necessary:
            // if the server tries to send a message to the device, it will get
            // a "NotRegistered" error message and should unregister the device.
            String message = context.getString(R.string.server_unregister_error,
                    e.getMessage());
            CommonUtilities.displayMessage(context, message);
        }
    }
    static void setGeolocation(final Context context, final String regId){
        // Interface for Geolocation
        String serverUrl = SERVER_URL + "/rest/device/updateandroidgeolocation/?";
           	
    	// GPSTracker class
        GPSTracker gps;        
        gps = new GPSTracker(context);

        String latitude = null;
        String longitude = null;
        
        // check if GPS enabled    
        if(gps.canGetLocation()){
             
        	latitude = String.valueOf(gps.getLatitude());
            longitude = String.valueOf(gps.getLongitude());
             
            // \n is for new line
            displayMessage(context, "Your Location is - \nLat: " + latitude + "\nLong: " + longitude);   
        }else{
            // can't get location
            // GPS or Network is not enabled
            // Ask user to enable GPS/network in settings
            gps.showSettingsAlert();
        }

       // Set values to access Geolocation update
       Map<String, String> params = new HashMap<String, String>();
       // SECURITY: Replace CHANGE_ME values with actual credentials before running this app locally.
       params.put("j_username", "CHANGE_ME");
       params.put("j_password", "CHANGE_ME");   
        
       //find and set device Serial
       String deviceSerial = android.os.Build.SERIAL;					//A hardware serial number, if available.
       params.put("serial", deviceSerial);
        
       // Set Geolocation values
       params.put("longitude", longitude);
       params.put("latitude", latitude);         
       
       try {
		post(serverUrl, params);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    }
    /**
     * Issue a POST request to the server.
     *
     * @param endpoint POST address.
     * @param params request parameters.
     *
     * @throws IOException propagated from POST.
     */
    private static void post(String endpoint, Map<String, String> params)
            throws IOException {
        
        StringBuilder bodyBuilder = new StringBuilder();
        Iterator<Entry<String, String>> iterator = params.entrySet().iterator();
        // constructs the POST body using the parameters
        while (iterator.hasNext()) {
            Entry<String, String> param = iterator.next();
            bodyBuilder.append(param.getKey()).append('=')
                    .append(param.getValue());
            if (iterator.hasNext()) {
                bodyBuilder.append('&');
            }
        }
        String body = bodyBuilder.toString();
        URL url;
        try {
            url = new URL(endpoint + body);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("invalid url: " + endpoint);
        }
        Log.v(TAG, "Posting '" + body + "' to " + url);
        byte[] bytes = body.getBytes();
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setUseCaches(false);
            conn.setFixedLengthStreamingMode(bytes.length);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type",
                    "application/x-www-form-urlencoded;charset=UTF-8");
            // post the request
            OutputStream out = conn.getOutputStream();
            out.write(bytes);
            out.close();

            // handle the response
            int status = conn.getResponseCode();
            if (status != 200) {
              throw new IOException("Post failed with error code " + status);
            }
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
      }
}
