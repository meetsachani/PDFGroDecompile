package oOOO0O0O.ooOOoOoO;

/* renamed from: oOOO0O0O.ooOOoOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9993HISPj7KHQ7 {
    private static final C9994Wja3o2vx62 URI_ESCAPER = new C9995eyd3OXAZgV("-_.*", true);
    private static final C9994Wja3o2vx62 URI_PATH_ESCAPER = new C9995eyd3OXAZgV("-_.!~*'()@:$&,;=", false);
    private static final C9994Wja3o2vx62 URI_QUERY_STRING_ESCAPER = new C9995eyd3OXAZgV("-_.!~*'()@:$,;/?:", false);
    private static final C9994Wja3o2vx62 URI_RESERVED_ESCAPER = new C9995eyd3OXAZgV("-_.!~*'()@:$&,;=+/?", false);
    private static final C9994Wja3o2vx62 URI_USERINFO_ESCAPER = new C9995eyd3OXAZgV("-_.!~*'():$&,;=", false);

    public static String HISPj7KHQ7(String str) {
        return URI_ESCAPER.HISPj7KHQ7(str);
    }

    public static String Wja3o2vx62(String str) {
        return URI_PATH_ESCAPER.HISPj7KHQ7(str);
    }
}
