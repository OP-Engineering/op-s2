package com.op.s2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;

import java.util.Collections;

// Declares OPS2Module as a TurboModule, so React Native creates it without its
// legacy module interop.
public class OPS2Package extends BaseReactPackage {
  @Nullable
  @Override
  public NativeModule getModule(@NonNull String name, @NonNull ReactApplicationContext reactContext) {
    return OPS2Module.NAME.equals(name) ? new OPS2Module(reactContext) : null;
  }

  @NonNull
  @Override
  public ReactModuleInfoProvider getReactModuleInfoProvider() {
    return () -> Collections.singletonMap(
        OPS2Module.NAME,
        new ReactModuleInfo(
            OPS2Module.NAME, // name
            OPS2Module.NAME, // className
            false, // canOverrideExistingModule
            false, // needsEagerInit
            false, // isCxxModule
            true // isTurboModule
        ));
  }
}
