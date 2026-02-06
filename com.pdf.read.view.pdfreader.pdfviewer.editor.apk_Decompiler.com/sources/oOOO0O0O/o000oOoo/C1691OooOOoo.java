package oOOO0O0O.o000oOoo;

/* renamed from: oOOO0O0O.o000oOoo.OooOOoo  reason: case insensitive filesystem */
public abstract class C1691OooOOoo {
    private static final C1690OooOOo0 FULL_SCHEMA;
    private static final C1690OooOOo0 LITE_SCHEMA = new Object();

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o000oOoo.OooOOo0, java.lang.Object] */
    static {
        int i = C1726Ooooo0o.HISPj7KHQ7;
        C1690OooOOo0 oooOOo0 = null;
        try {
            oooOOo0 = (C1690OooOOo0) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
        }
        FULL_SCHEMA = oooOOo0;
    }

    public static C1690OooOOo0 HISPj7KHQ7() {
        C1690OooOOo0 oooOOo0 = FULL_SCHEMA;
        if (oooOOo0 != null) {
            return oooOOo0;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static C1690OooOOo0 Wja3o2vx62() {
        return LITE_SCHEMA;
    }
}
