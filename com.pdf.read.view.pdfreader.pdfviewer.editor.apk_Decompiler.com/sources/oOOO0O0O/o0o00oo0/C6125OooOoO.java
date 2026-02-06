package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5696OooOOoo;

/* renamed from: oOOO0O0O.o0o00oo0.OooOoO  reason: case insensitive filesystem */
public final class C6125OooOoO {
    private static final C6126OooOoO0 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final C6126OooOoO0 LITE_SCHEMA = new C5696OooOOoo();

    public static C6126OooOoO0 full() {
        C6126OooOoO0 oooOoO0 = FULL_SCHEMA;
        if (oooOoO0 != null) {
            return oooOoO0;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static C6126OooOoO0 lite() {
        return LITE_SCHEMA;
    }

    private static C6126OooOoO0 loadSchemaForFullRuntime() {
        try {
            return (C6126OooOoO0) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
            return null;
        }
    }
}
