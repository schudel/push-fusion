//
//  Memory.m
//  TiBTiX
//
//  Created by Andreas Aeschlimann on 30/07/12.
//  Copyright (c) 2012 Andreas Aeschlimann. All rights reserved.
//

#import "Memory.h"

@implementation Memory

// Get internal variable (ARRAY)
+ (NSObject *)get: (NSString *)var {
    
    NSUserDefaults *variable = [NSUserDefaults standardUserDefaults];
    NSArray *realArray = [variable objectForKey:var];
    return realArray;
    
}

// Write internal variable (ARRAY)
+ (void)write: (NSString *)var withValue:(NSObject *)val {
    
    NSUserDefaults *variable = [NSUserDefaults standardUserDefaults];
    [variable setObject:val forKey:var];
    [variable synchronize];
    
}

@end
