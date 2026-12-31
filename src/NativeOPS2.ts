import { TurboModuleRegistry, type TurboModule } from 'react-native';

// Codegen reads this spec to generate the native TurboModule specs
// (NativeOPS2Spec / NativeOPS2SpecJSI) that ios/OPS2.mm and OPS2Module.java
// implement, so it has to match the native methods exactly.
export interface Spec extends TurboModule {
  install(): boolean;
}

// `get` rather than `getEnforcing`: index.tsx reports a missing module itself,
// and only when the JSI bindings aren't installed yet.
export default TurboModuleRegistry.get<Spec>('OPS2');
