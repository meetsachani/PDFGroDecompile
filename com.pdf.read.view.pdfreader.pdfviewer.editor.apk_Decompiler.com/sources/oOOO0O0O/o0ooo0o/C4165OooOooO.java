package oOOO0O0O.o0OOo0O;

import java.util.HashSet;

/* renamed from: oOOO0O0O.o0OOo0O.OooOooO  reason: case insensitive filesystem */
public abstract class C4165OooOooO {
    private static final HashSet<String> registeredModules = new HashSet<>();
    private static String registeredModulesString = "goog.exo.core";

    public static synchronized void HISPj7KHQ7(String str) {
        synchronized (C4165OooOooO.class) {
            if (registeredModules.add(str)) {
                registeredModulesString += ", " + str;
            }
        }
    }

    public static synchronized String Wja3o2vx62() {
        String str;
        synchronized (C4165OooOooO.class) {
            str = registeredModulesString;
        }
        return str;
    }
}
