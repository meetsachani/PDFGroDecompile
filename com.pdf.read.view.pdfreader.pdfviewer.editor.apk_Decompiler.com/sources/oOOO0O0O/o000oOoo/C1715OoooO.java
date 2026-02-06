package oOOO0O0O.o000oOoo;

/* renamed from: oOOO0O0O.o000oOoo.OoooO  reason: case insensitive filesystem */
public abstract class C1715OoooO {
    private static final C1716OoooO0 FULL_SCHEMA;
    private static final C1716OoooO0 LITE_SCHEMA = new Object();

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, oOOO0O0O.o000oOoo.OoooO0] */
    static {
        int i = C1726Ooooo0o.HISPj7KHQ7;
        C1716OoooO0 ooooO0 = null;
        try {
            ooooO0 = (C1716OoooO0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
        }
        FULL_SCHEMA = ooooO0;
    }

    public static C1716OoooO0 HISPj7KHQ7() {
        return FULL_SCHEMA;
    }

    public static C1716OoooO0 Wja3o2vx62() {
        return LITE_SCHEMA;
    }
}
