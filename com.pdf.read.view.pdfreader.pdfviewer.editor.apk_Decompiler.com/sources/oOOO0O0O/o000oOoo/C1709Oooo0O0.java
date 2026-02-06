package oOOO0O0O.o000oOoo;

/* renamed from: oOOO0O0O.o000oOoo.Oooo0O0  reason: case insensitive filesystem */
public abstract class C1709Oooo0O0 {
    private static final C1708Oooo00o FULL_SCHEMA;
    private static final C1708Oooo00o LITE_SCHEMA = new Object();

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, oOOO0O0O.o000oOoo.Oooo00o] */
    static {
        int i = C1726Ooooo0o.HISPj7KHQ7;
        C1708Oooo00o oooo00o = null;
        try {
            oooo00o = (C1708Oooo00o) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
        }
        FULL_SCHEMA = oooo00o;
    }

    public static C1708Oooo00o HISPj7KHQ7() {
        return FULL_SCHEMA;
    }

    public static C1708Oooo00o Wja3o2vx62() {
        return LITE_SCHEMA;
    }
}
