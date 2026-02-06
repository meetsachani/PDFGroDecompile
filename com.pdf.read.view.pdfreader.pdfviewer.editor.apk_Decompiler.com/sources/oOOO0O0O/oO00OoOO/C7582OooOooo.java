package oOOO0O0O.oO00ooOo;

import java.util.List;

/* renamed from: oOOO0O0O.oO00ooOo.OooOooo  reason: case insensitive filesystem */
public abstract class C7582OooOooo {
    private static List<C7557OooO0o> clientInterceptors;
    private static boolean isGlobalInterceptorsTracersGet;
    private static boolean isGlobalInterceptorsTracersSet;
    private static List<Object> serverInterceptors;
    private static List<Object> serverStreamTracerFactories;

    public static synchronized List HISPj7KHQ7() {
        List<C7557OooO0o> list;
        synchronized (C7582OooOooo.class) {
            isGlobalInterceptorsTracersGet = true;
            list = clientInterceptors;
        }
        return list;
    }
}
