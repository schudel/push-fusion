//
//  AppDelegate.m
//  pushfusion-iOSTestApp
//
//  Created by Benjamin Schudel on 22.03.14.
//  Copyright (c) 2014 Benjamin Schudel. All rights reserved.
//

#import "AppDelegate.h"
#import "ConnectionHelper.h"
#import "Memory.h"
#import "Constants.h"

@implementation AppDelegate

- (BOOL)application:(UIApplication *)application didFinishLaunchingWithOptions:(NSDictionary *)launchOptions
{
    // Override point for customization after application launch.
    // Let the device know we want to receive push notifications
	[[UIApplication sharedApplication] registerForRemoteNotificationTypes:
     (UIRemoteNotificationTypeBadge | UIRemoteNotificationTypeSound | UIRemoteNotificationTypeAlert)];
    return YES;
}
							
- (void)applicationWillResignActive:(UIApplication *)application
{
    // Sent when the application is about to move from active to inactive state. This can occur for certain types of temporary interruptions (such as an incoming phone call or SMS message) or when the user quits the application and it begins the transition to the background state.
    // Use this method to pause ongoing tasks, disable timers, and throttle down OpenGL ES frame rates. Games should use this method to pause the game.
}

- (void)applicationDidEnterBackground:(UIApplication *)application
{
    // Use this method to release shared resources, save user data, invalidate timers, and store enough application state information to restore your application to its current state in case it is terminated later. 
    // If your application supports background execution, this method is called instead of applicationWillTerminate: when the user quits.
}

- (void)applicationWillEnterForeground:(UIApplication *)application
{
    // Called as part of the transition from the background to the inactive state; here you can undo many of the changes made on entering the background.
}

- (void)applicationDidBecomeActive:(UIApplication *)application
{
    // Restart any tasks that were paused (or not yet started) while the application was inactive. If the application was previously in the background, optionally refresh the user interface.
    // Clear application badge when app launches
	application.applicationIconBadgeNumber = 0;
}

- (void)applicationWillTerminate:(UIApplication *)application
{
    // Called when the application is about to terminate. Save data if appropriate. See also applicationDidEnterBackground:.
}

- (void)application:(UIApplication*)application didRegisterForRemoteNotificationsWithDeviceToken:(NSData*)devToken
{
    if ([ConnectionHelper getNetworkStatus] != NoConnection){
        // Get the users Device Model, Display Name, Unique ID, Token & Version Number
        UIDevice *dev = [UIDevice currentDevice];
        NSString* uniqueIdentifier = dev.identifierForVendor.UUIDString;
        [Memory write:[Constants DeviceUniqueIdentifier] withValue:uniqueIdentifier];
        [Memory write:[Constants DeviceName] withValue:dev.name];
        [Memory write:[Constants DeviceModel] withValue:dev.model];
        [Memory write:[Constants DeviceSystemVersion] withValue:dev.systemVersion];
        
        // Prepare the Device Token for Registration (remove spaces and < >)
        NSString *deviceToken = [[[[devToken description]
                                   stringByReplacingOccurrencesOfString:@"<"withString:@""]
                                  stringByReplacingOccurrencesOfString:@">" withString:@""]
                                 stringByReplacingOccurrencesOfString: @" " withString: @""];
        [Memory write:[Constants DeviceToken] withValue:deviceToken];
        NSLog(@"My token is: %@", deviceToken);
        
        // Registrate device to push-server
        NSString *appId = [Constants AppId];
        NSString *url = [Constants PushNotificationURL];
        NSString *httpBody = [NSString stringWithFormat:@"j_username=%@&j_password=%@&appId=%@&uniqueIdentifier=%@&name=%@&model=%@&systemVersion=%@&deviceToken=%@&enabled=true", [Constants Username], [Constants Password], appId, uniqueIdentifier, dev.name, dev.model, dev.systemVersion, deviceToken];
        
        [self createHttpConnection:url atHttpBody:httpBody atHttpMethod:@"POST"];
        
        // Register LocationManager
        locationManager = [[CLLocationManager alloc] init];
        [locationManager setDelegate:self];
        [locationManager startUpdatingLocation];
    }
}

- (void)application:(UIApplication*)application didFailToRegisterForRemoteNotificationsWithError:(NSError*)error
{
	NSLog(@"Failed to get token, error: %@", error);
}

- (void)application:(UIApplication *)application didReceiveRemoteNotification:(NSDictionary *)userInfo
{
    UIApplicationState state = [application applicationState];
    if (state == UIApplicationStateActive)
    {
        [Memory write:[Constants NotificationAppState] withValue:@"active"];
    }
    else
    {
        [Memory write:[Constants NotificationAppState] withValue:@"inactive"];
    }
    application.applicationIconBadgeNumber = 0;
    NSDictionary *notification = [userInfo objectForKey:@"aps"];
    NSString *message = [notification objectForKey:@"alert"];
    [Memory write:[Constants UserInfo] withValue:message];
    [[NSNotificationCenter defaultCenter] postNotificationName:@"didReceiveRemoteNotification" object:self userInfo:userInfo];
}

- (void)createHttpConnection:(NSString*)url atHttpBody:(NSString*)httpBody atHttpMethod:(NSString*)httpMethod {
    if (httpMethod == nil) httpMethod = @"POST";
    // Create the request.
    NSMutableURLRequest *request = [NSMutableURLRequest requestWithURL:[NSURL URLWithString:url] cachePolicy:NSURLRequestUseProtocolCachePolicy timeoutInterval:15];
    NSData *body = [httpBody dataUsingEncoding:NSASCIIStringEncoding allowLossyConversion:YES];
    NSString *bodyLength = [NSString stringWithFormat:@"%d", [httpBody length]];
    [request setHTTPMethod:httpMethod];
    [request setValue:bodyLength forHTTPHeaderField:@"Content-Length"];
    [request setValue:@"application/x-www-form-urlencoded" forHTTPHeaderField:@"Content-Type"];
    [request setHTTPBody:body];
    // Create url connection and fire request
    [[UIApplication sharedApplication] setNetworkActivityIndicatorVisible:YES];
    connection = [[NSURLConnection alloc] initWithRequest:request delegate:self];
}

#pragma mark NSURLConnection Delegate Methods

- (void)connection:(NSURLConnection *)connection didReceiveResponse:(NSURLResponse *)response {
    // A response has been received, this is where we initialize the instance var you created
    // so that we can append data to it in the didReceiveData method
    // Furthermore, this method is called each time there is a redirect so reinitializing it
    // also serves to clear it
    responseData = [[NSMutableData alloc] init];
}

- (void)connection:(NSURLConnection *)connection didReceiveData:(NSData *)data {
    // Append the new data to the instance variable you declared
    [responseData appendData:data];
    [[UIApplication sharedApplication] setNetworkActivityIndicatorVisible:NO];
}

- (NSCachedURLResponse *)connection:(NSURLConnection *)connection willCacheResponse:(NSCachedURLResponse*)cachedResponse {
    // Return nil to indicate not necessary to store a cached response for this connection
    return nil;
}

- (void)connectionDidFinishLoading:(NSURLConnection *)connection {
    // The request is complete and data has been received
    // You can parse the stuff in your instance variable now
    NSLog([[NSString alloc] initWithData:responseData encoding:NSASCIIStringEncoding]);
}

- (void)connection:(NSURLConnection *)connection didFailWithError:(NSError *)error {
    // The request has failed for some reason!
    // Check the error var
    NSLog([NSString stringWithFormat:@"Connetcion error: %@", error]);
    [[UIApplication sharedApplication] setNetworkActivityIndicatorVisible:NO];
}

#pragma mark - CLLocationManagerDelegate

- (void)locationManager:(CLLocationManager *)manager didFailWithError:(NSError *)error
{
    NSLog(@"didFailWithError: %@", error);
    UIAlertView *errorAlert = [[UIAlertView alloc]
                               initWithTitle:@"Error" message:@"Failed to Get Your Location" delegate:nil cancelButtonTitle:@"OK" otherButtonTitles:nil];
    [errorAlert show];
}

- (void)locationManager:(CLLocationManager *)manager didUpdateToLocation:(CLLocation *)newLocation fromLocation:(CLLocation *)oldLocation
{
    NSLog(@"didUpdateToLocation: %@", newLocation);
    CLLocation *currentLocation = newLocation;
    if (currentLocation != nil) {
        NSString *url = [Constants GeoLocationURL];
        NSString *httpBody = [NSString stringWithFormat:@"j_username=%@&j_password=%@&uniqueIdentifier=%@&longitude=%f&latitude=%f", [Constants Username], [Constants Password], [Memory get:[Constants DeviceUniqueIdentifier]], currentLocation.coordinate.longitude, currentLocation.coordinate.latitude];
        [self createHttpConnection:url atHttpBody:httpBody atHttpMethod:@"POST"];
    }
    // Stop Location Manager
    [locationManager stopUpdatingLocation];
}

- (void)locationManager:(CLLocationManager *)manager didUpdateLocations:(NSArray *)locations
{
    CLLocation *currentLocation = [locations lastObject];
    if (currentLocation != nil) {
        NSString *url = [Constants GeoLocationURL];
        NSString *httpBody = [NSString stringWithFormat:@"j_username=%@&j_password=%@&uniqueIdentifier=%@&longitude=%f&latitude=%f", [Constants Username], [Constants Password], [Memory get:[Constants DeviceUniqueIdentifier]], currentLocation.coordinate.longitude, currentLocation.coordinate.latitude];
        [self createHttpConnection:url atHttpBody:httpBody atHttpMethod:@"POST"];
    }
    // Stop Location Manager
    [locationManager stopUpdatingLocation];
}

@end
