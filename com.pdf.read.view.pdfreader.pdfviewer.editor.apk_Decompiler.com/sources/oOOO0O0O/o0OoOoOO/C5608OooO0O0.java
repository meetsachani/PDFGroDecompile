package oOOO0O0O.o0oOOOoo;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: oOOO0O0O.o0oOOOoo.OooO0O0  reason: case insensitive filesystem */
public abstract class C5608OooO0O0 {
    private static final Set zza = new HashSet(Arrays.asList(new String[]{"app_update", "review"}));
    private static final Set zzb = new HashSet(Arrays.asList(new String[]{"native", "unity"}));
    private static final Map zzc = new HashMap();
    private static final C5612OooO0o0 zzd = new C5612OooO0o0("PlayCoreVersion");

    public static synchronized Map HISPj7KHQ7() {
        Map map;
        synchronized (C5608OooO0O0.class) {
            try {
                Map map2 = zzc;
                if (!map2.containsKey("app_update")) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("java", 11004);
                    map2.put("app_update", hashMap);
                }
                map = (Map) map2.get("app_update");
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }
}
