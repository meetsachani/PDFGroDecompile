package oOOO0O0O.o00O000;

import java.util.HashSet;

/* renamed from: oOOO0O0O.o00O000.OooOooO  reason: case insensitive filesystem */
public abstract class C1883OooOooO {
    private static final HashSet<String> registeredModules = new HashSet<>();
    private static String registeredModulesString = "media3.common";

    public static synchronized void HISPj7KHQ7(String str) {
        synchronized (C1883OooOooO.class) {
            if (registeredModules.add(str)) {
                registeredModulesString += ", " + str;
            }
        }
    }

    public static synchronized String Wja3o2vx62() {
        String str;
        synchronized (C1883OooOooO.class) {
            str = registeredModulesString;
        }
        return str;
    }
}
