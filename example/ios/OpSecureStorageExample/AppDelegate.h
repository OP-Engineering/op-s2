#import <React/RCTDefaultReactNativeFactoryDelegate.h>
#import <React/RCTReactNativeFactory.h>
#import <UIKit/UIKit.h>

@interface AppDelegate : UIResponder <UIApplicationDelegate>

@property(nonatomic, strong) UIWindow *window;
@property(nonatomic, strong, readonly) RCTReactNativeFactory *reactNativeFactory;

@end

// Named in Info.plist's UIApplicationSceneManifest. Apps built with the iOS 27
// SDK don't launch without the UIScene life cycle.
@interface SceneDelegate : UIResponder <UIWindowSceneDelegate>

@property(nonatomic, strong) UIWindow *window;

@end

@interface ReactNativeDelegate : RCTDefaultReactNativeFactoryDelegate

@end
