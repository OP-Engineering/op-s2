#import "OPS2.h"
#import "bindings.h"
#import <OPS2Spec/OPS2Spec.h>
#import <React/RCTLog.h>
#import <ReactCommon/RCTTurboModuleWithJSIBindings.h>
#import <jsi/jsi.h>

// OPS2 is a TurboModule (rather than a legacy RCTBridgeModule) so React Native
// can still create it once its legacy module interop is removed
// (RCT_REMOVE_LEGACY_MODULE_INTEROP): codegenConfig.ios.modulesProvider in
// package.json maps the module to this class, and getTurboModule: returns the
// codegen'd JSI spec. RN hands us the runtime and call invoker through
// installJSIBindingsWithRuntime:callInvoker:, which replaces reaching into
// the bridge proxy for them.
@interface OPS2 () <NativeOPS2Spec, RCTTurboModuleWithJSIBindings> {
  // Set by installJSIBindingsWithRuntime:callInvoker:, which RN calls on the
  // JS thread right after creating this module and before JS can call any of
  // its methods. Both outlive this module instance.
  facebook::jsi::Runtime *_runtime;
  std::shared_ptr<facebook::react::CallInvoker> _callInvoker;
}
@end

@implementation OPS2

RCT_EXPORT_MODULE()

- (void)installJSIBindingsWithRuntime:(facebook::jsi::Runtime &)runtime
                          callInvoker:
                              (const std::shared_ptr<facebook::react::CallInvoker>
                                   &)callInvoker {
  _runtime = &runtime;
  _callInvoker = callInvoker;
}

- (NSNumber *)install {
  if (_runtime == nullptr) {
    RCTLogError(@"[OP-S2] install() was called before React Native installed "
                @"the module into its JS runtime");
    return @false;
  }

  ops2::install(*_runtime, _callInvoker);

  return @true;
}

- (std::shared_ptr<facebook::react::TurboModule>)getTurboModule:
    (const facebook::react::ObjCTurboModule::InitParams &)params {
  return std::make_shared<facebook::react::NativeOPS2SpecJSI>(params);
}

@end
