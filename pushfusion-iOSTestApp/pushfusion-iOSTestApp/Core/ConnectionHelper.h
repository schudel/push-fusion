//
//  ConnectionHelper.h
//  TiBTiX
//
//  Created by Administrator on 17.12.13.
//  Copyright (c) 2013 Nexirius GmbH. All rights reserved.
//

#import <Foundation/Foundation.h>

typedef enum
{
    NoConnection = 0,
    WiFiConnected,
    WWANConnected
} NetworkStatus;

@interface ConnectionHelper : NSObject

+ (NSDictionary*)parseJsonToDictionary:(NSMutableData*)data;
+ (NetworkStatus) getNetworkStatus;

@end
