//
//  ViewController.m
//  pushfusion-iOSTestApp
//
//  Created by Benjamin Schudel on 22.03.14.
//  Copyright (c) 2014 Benjamin Schudel. All rights reserved.
//

#import "ViewController.h"
#import "Memory.h"
#import "Constants.h"

@interface ViewController ()

@end

@implementation ViewController

@synthesize textView;

- (void)viewDidLoad
{
    [super viewDidLoad];
	// Do any additional setup after loading the view, typically from a nib.

    NSString* message = [Memory get:[Constants UserInfo]];
    if (message != nil && [message length] > 0) {
        self.textView.text = [NSString stringWithFormat:@"\n\nPush Message:\n%@", message];
        //[Memory write:[Constants UserInfo] withValue:@""];
    }
    else {
        self.textView.text = @"\n\nPush Message:\n";
    }
}

- (void)didReceiveMemoryWarning
{
    [super didReceiveMemoryWarning];
    // Dispose of any resources that can be recreated.
}

@end
