//
//  ConnectionHelper.m
//  TiBTiX
//
//  Created by Administrator on 17.12.13.
//  Copyright (c) 2013 Nexirius GmbH. All rights reserved.
//

#import "ConnectionHelper.h"
#import <SystemConfiguration/SystemConfiguration.h>
#import <netinet/in.h>
#import <netinet6/in6.h>

@implementation ConnectionHelper

+ (NSDictionary*)parseJsonToDictionary:(NSMutableData*)data
{
    NSError *jsonParsingError = nil;
    NSArray* object = [NSJSONSerialization JSONObjectWithData:data options:0 error:&jsonParsingError];
    if (jsonParsingError) {
        NSLog(@"JSON ERROR: %@", [jsonParsingError localizedDescription]);
    } else {
        NSDictionary *dictionary = (NSDictionary *)object;
        if(dictionary)
        {
            return dictionary;
        }
    }
    return nil;
}

+ (NetworkStatus) getNetworkStatus
{
    struct sockaddr_in nullAddress;
    
    bzero(&nullAddress, sizeof(nullAddress));
    nullAddress.sin_len = sizeof(nullAddress);
    nullAddress.sin_family = AF_INET;
    
    SCNetworkReachabilityRef ref = SCNetworkReachabilityCreateWithAddress(kCFAllocatorDefault, (const struct sockaddr*) &nullAddress);
    
    SCNetworkReachabilityFlags flags;
    SCNetworkReachabilityGetFlags(ref, &flags);
    
    if (!(flags & kSCNetworkReachabilityFlagsReachable))
        return NoConnection;
    
    if (!(flags & kSCNetworkReachabilityFlagsConnectionRequired))
        return WiFiConnected;
    
    if (((flags & kSCNetworkReachabilityFlagsConnectionOnDemand) ||
         (flags & kSCNetworkReachabilityFlagsConnectionOnTraffic)) &&
        !(flags & kSCNetworkReachabilityFlagsInterventionRequired))
        return WiFiConnected;
    
    if ((flags & kSCNetworkReachabilityFlagsIsWWAN) == kSCNetworkReachabilityFlagsIsWWAN)
        return WWANConnected;
    
    return NoConnection;
}

@end
