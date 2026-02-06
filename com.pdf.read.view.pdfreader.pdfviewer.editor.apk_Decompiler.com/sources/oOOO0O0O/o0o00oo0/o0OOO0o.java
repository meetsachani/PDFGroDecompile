package oOOO0O0O.o0o00oo0;

public final class o0OOO0o {
    private static final o0ooOOo FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final o0ooOOo LITE_SCHEMA = new C6189o0ooOoO();

    public static o0ooOOo full() {
        return FULL_SCHEMA;
    }

    public static o0ooOOo lite() {
        return LITE_SCHEMA;
    }

    private static o0ooOOo loadSchemaForFullRuntime() {
        try {
            return (o0ooOOo) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
            return null;
        }
    }
}
