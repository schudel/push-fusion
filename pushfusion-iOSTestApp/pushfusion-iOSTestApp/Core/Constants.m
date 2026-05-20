//
//  Constants.m
//  TiBTiX
//
//  Created by Administrator on 31.05.13.
//  Copyright (c) 2013 Nexirius GmbH. All rights reserved.
//

#import "Constants.h"

static NSString* deviceUniqueIdentifier = @"DeviceUniqueIdentifier";
static NSString* deviceToken = @"DeviceToken";
static NSString* deviceName = @"DeviceName";
static NSString* deviceModel = @"DeviceModel";
static NSString* deviceSystemVersion = @"DeviceSystemVersion";
static NSString* pushNotificationURL = @"http://www.pushfusion.com/pushfusion-web/rest/device/registeriosdevice";
static NSString* geoLocationURL = @"http://www.pushfusion.com/pushfusion-web/rest/device/updateiosgeolocation";
// SECURITY: Replace CHANGE_ME values with actual configuration before running this app locally.
// Do NOT commit real credentials, UUIDs, or server URLs to source control.
static NSString* appId = @"CHANGE_ME";
static NSString* userInfo = @"UserInfo";
static NSString* notificationAppState = @"NotificationAppState";
static NSString* username = @"CHANGE_ME";
static NSString* password = @"CHANGE_ME";

@implementation Constants

+ (NSString*) DeviceUniqueIdentifier { return deviceUniqueIdentifier; }
+ (NSString*) DeviceToken { return deviceToken; }
+ (NSString*) DeviceName { return deviceName; }
+ (NSString*) DeviceModel { return deviceModel; }
+ (NSString*) DeviceSystemVersion { return deviceSystemVersion; }
+ (NSString*) PushNotificationURL { return pushNotificationURL; }
+ (NSString*) GeoLocationURL { return geoLocationURL; }
+ (NSString*) AppId { return appId; }
+ (NSString*) UserInfo { return userInfo; }
+ (NSString*) NotificationAppState { return notificationAppState; }
+ (NSString*) Username { return username; }
+ (NSString*) Password { return password; }

@end
