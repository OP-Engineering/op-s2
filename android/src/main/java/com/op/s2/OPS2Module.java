package com.op.s2;

import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;

// A TurboModule (it extends the codegen'd NativeOPS2Spec, and OPS2Package
// declares it as one) rather than a legacy native module, so React Native still
// creates it once its legacy module interop is removed.
public class OPS2Module extends NativeOPS2Spec {
  public static final String NAME = NativeOPS2Spec.NAME;

  private final OPS2Bridge bridge;

  public OPS2Module(ReactApplicationContext reactContext) {
    super(reactContext);
    bridge = new OPS2Bridge(reactContext);
  }

  @Override
  public boolean install() {
    try {
      System.loadLibrary("op-s2");
      bridge.install(getReactApplicationContext());
      return true;
    } catch (Exception exception) {
      Log.e(NAME, "Failed to install JSI Bindings!", exception);
      return false;
    }
  }
}
