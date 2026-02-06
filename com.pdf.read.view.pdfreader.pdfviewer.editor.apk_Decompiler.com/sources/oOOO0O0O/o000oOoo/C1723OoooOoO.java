package oOOO0O0O.o000oOoo;

/* renamed from: oOOO0O0O.o000oOoo.OoooOoO  reason: case insensitive filesystem */
public abstract class C1723OoooOoO {
    private static final C1721OoooOOo FULL_SCHEMA;
    private static final C1721OoooOOo LITE_SCHEMA = new Object();

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, oOOO0O0O.o000oOoo.OoooOOo] */
    static {
        int i = C1726Ooooo0o.HISPj7KHQ7;
        C1721OoooOOo ooooOOo = null;
        try {
            ooooOOo = (C1721OoooOOo) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
        }
        FULL_SCHEMA = ooooOOo;
    }

    public static C1721OoooOOo HISPj7KHQ7() {
        return FULL_SCHEMA;
    }

    public static C1721OoooOOo Wja3o2vx62() {
        return LITE_SCHEMA;
    }
}
