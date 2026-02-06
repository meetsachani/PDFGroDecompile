package com.inmobi.media;

import android.os.Message;
import com.inmobi.commons.core.configs.Config;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class I2 {
    public static void a() {
        if (!K2.c.getAndSet(true)) {
            C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
            b();
            a("root", Kb.b(), (J2) null);
        }
    }

    public static void b() {
        ArrayList arrayList = new ArrayList();
        M2 m2 = (M2) K2.f.getValue();
        m2.getClass();
        Iterator it2 = OooOO0.o00000o0(R1.a(m2, (String) null, (String[]) null, (String) null, (String) null, (String) null, (Integer) null, 63)).iterator();
        while (it2.hasNext()) {
            Config config = (Config) it2.next();
            ConcurrentHashMap concurrentHashMap = K2.e;
            C8255OooO0o0.OooOOO0(config, "<this>");
            HashMap hashMap = C6084y3.a;
            Config config2 = (Config) concurrentHashMap.put(C6084y3.b(config.getAccountId$media_release(), config.getType()), config);
            if (config2 == null || config2.getLastUpdateTimeStamp() != config.getLastUpdateTimeStamp()) {
                arrayList.add(C6084y3.b(config.getAccountId$media_release(), config.getType()));
            }
        }
        ((E2) K2.f4371b.getValue()).post(new C6573cWbN6pumKk(arrayList, 0));
    }

    public static final void a(List list) {
        C8255OooO0o0.OooOOO0(list, "$changedConfigKeys");
        try {
            C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Config config = (Config) K2.e.get((String) it2.next());
                if (config != null) {
                    b(config);
                }
            }
        } catch (Exception unused) {
            C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.inmobi.commons.core.configs.Config a(java.lang.String r3, java.lang.String r4, com.inmobi.media.J2 r5) {
        /*
            java.lang.String r0 = "type"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = com.inmobi.media.K2.f()
            java.lang.String r1 = "access$getTAG$cp(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.util.Objects.toString(r5)
            com.inmobi.commons.core.configs.Config r3 = com.inmobi.media.C6084y3.a(r4, r3)
            if (r4 != 0) goto L_0x001f
            java.lang.String r4 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r1)
            return r3
        L_0x001f:
            oOOO0O0O.oO0oO00o.SJowARcXwM r4 = com.inmobi.media.K2.f4371b
            java.lang.Object r4 = r4.getValue()
            com.inmobi.media.E2 r4 = (com.inmobi.media.E2) r4
            android.os.Message r4 = r4.obtainMessage()
            java.lang.String r0 = "obtainMessage(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r0)
            r0 = 0
            r4.what = r0
            com.inmobi.media.O2 r0 = new com.inmobi.media.O2
            r0.<init>(r3, r5)
            r4.obj = r0
            oOOO0O0O.oO0oO00o.SJowARcXwM r5 = com.inmobi.media.K2.f4371b
            java.lang.Object r5 = r5.getValue()
            com.inmobi.media.E2 r5 = (com.inmobi.media.E2) r5
            r5.sendMessage(r4)
            java.lang.String r4 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r1)
            java.util.Objects.toString(r3)
            java.lang.String r4 = r3.getAccountId$media_release()
            if (r4 == 0) goto L_0x0082
            java.lang.String r5 = r3.getType()
            java.lang.String r0 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.util.concurrent.ConcurrentHashMap r0 = com.inmobi.media.K2.e
            java.lang.String r2 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r2)
            java.lang.String r4 = com.inmobi.media.C6084y3.b(r4, r5)
            java.lang.Object r4 = r0.get(r4)
            com.inmobi.commons.core.configs.Config r4 = (com.inmobi.commons.core.configs.Config) r4
            if (r4 == 0) goto L_0x0082
            java.lang.String r5 = com.inmobi.media.K2.f()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r1)
            r4.getLastUpdateTimeStamp()
            goto L_0x0083
        L_0x0082:
            r4 = 0
        L_0x0083:
            if (r4 != 0) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r3 = r4
        L_0x0087:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.I2.a(java.lang.String, java.lang.String, com.inmobi.media.J2):com.inmobi.commons.core.configs.Config");
    }

    public static void b(Config config) {
        C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
        ArrayList arrayList = (ArrayList) K2.a.get(config);
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            C8255OooO0o0.OooOO0o(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                C8255OooO0o0.OooOO0o(next, "next(...)");
                if (((WeakReference) next).get() == null) {
                    it2.remove();
                }
            }
        }
        ArrayList<WeakReference> arrayList2 = (ArrayList) K2.a.get(config);
        if (arrayList2 != null) {
            for (WeakReference weakReference : arrayList2) {
                J2 j2 = (J2) weakReference.get();
                if (j2 != null) {
                    C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
                    j2.getClass().toString();
                    j2.a(config);
                }
            }
        }
    }

    public static Config a(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "accountId");
        C8255OooO0o0.OooOOO0(str2, "type");
        C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
        ConcurrentHashMap concurrentHashMap = K2.e;
        Config config = (Config) concurrentHashMap.get(C6084y3.b(str, str2));
        Config config2 = null;
        if (config != null) {
            C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
            config.getLastUpdateTimeStamp();
        } else {
            config = null;
        }
        if (config != null) {
            return config;
        }
        M2 m2 = (M2) K2.f.getValue();
        m2.getClass();
        Config config3 = (Config) m2.b("account_id=? AND config_type=?", new String[]{str, str2});
        if (config3 != null) {
            C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
            config3.toString();
            if (C6083y2.a(config3.getAccountId$media_release()) && config3.getType().length() > 0) {
                C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
                concurrentHashMap.put(C6084y3.b(config3.getAccountId$media_release(), config3.getType()), config3);
                b(config3);
            }
            config2 = config3;
        }
        C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
        if (config2 != null) {
            config2.getLastUpdateTimeStamp();
        }
        return config2;
    }

    public static Config a(String str) {
        C8255OooO0o0.OooOOO0(str, "accountId");
        C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
        Config a = a(str, "root");
        return a == null ? C6084y3.a(str, "root") : a;
    }

    public static void a(Config config) {
        C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
        Message obtainMessage = ((E2) K2.f4371b.getValue()).obtainMessage();
        C8255OooO0o0.OooOO0o(obtainMessage, "obtainMessage(...)");
        obtainMessage.what = 1;
        obtainMessage.obj = config;
        ((E2) K2.f4371b.getValue()).sendMessage(obtainMessage);
    }
}
