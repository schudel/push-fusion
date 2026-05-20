//
//  Memory.h
//  TiBTiX
//
//  Created by Andreas Aeschlimann on 30/07/12.
//  Copyright (c) 2012 Andreas Aeschlimann. All rights reserved.
//

#import <Foundation/Foundation.h>

@interface Memory : NSObject

+ (NSObject *)get: (NSString *)var;
+ (void)write: (NSString *)var withValue:(NSObject *)val;

@end
