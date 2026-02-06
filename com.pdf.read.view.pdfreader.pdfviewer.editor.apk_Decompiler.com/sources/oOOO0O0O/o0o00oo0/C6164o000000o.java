package oOOO0O0O.o0o00oo0;

/* renamed from: oOOO0O0O.o0o00oo0.o000000o  reason: case insensitive filesystem */
public final class C6164o000000o {
    private static final o000000 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final o000000 LITE_SCHEMA = new o000000O();

    public static o000000 full() {
        return FULL_SCHEMA;
    }

    public static o000000 lite() {
        return LITE_SCHEMA;
    }

    private static o000000 loadSchemaForFullRuntime() {
        try {
            return (o000000) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
            return null;
        }
    }
}
