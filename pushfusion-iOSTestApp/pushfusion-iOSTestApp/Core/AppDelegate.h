//
//  AppDelegate.h
//  pushfusion-iOSTestApp
//
//  Created by Benjamin Schudel on 22.03.14.
//  Copyright (c) 2014 Benjamin Schudel. All rights reserved.
//

#import <UIKit/UIKit.h>
#import <CoreLocation/CoreLocation.h>

@interface AppDelegate : UIResponder <UIApplicationDelegate, NSURLConnectionDelegate, CLLocationManagerDelegate>{
    NSMutableData *responseData;
    NSURLConnection *connection;
    CLLocationManager *locationManager;
}

@property (strong, nonatomic) UIWindow *window;


@end
