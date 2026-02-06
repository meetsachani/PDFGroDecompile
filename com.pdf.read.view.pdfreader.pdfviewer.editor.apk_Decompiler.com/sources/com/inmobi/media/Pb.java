package com.inmobi.media;

import android.content.Context;
import android.os.Process;
import com.facebook.appevents.UserDataStore;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import org.json.JSONObject;

public final class Pb {
    public static final Pb a = new Pb();

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f4405b;
    public static final String c = "Pb";
    public static String d;
    public static boolean e;
    public static long f;
    public static final List g = OooOO0O.o00o0O(0, 0, 0, 0);
    public static final SignalsConfig.SessionConfig h = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", (J2) null)).getSessionConfig();
    public static final AtomicBoolean i = new AtomicBoolean(false);
    public static final C5796e6 j;
    public static final C6040v1 k = new C6040v1((Integer) -1, (Function0) Nb.a, false, 12);
    public static final C6040v1 l = new C6040v1((Integer) -1, (Function0) Ob.a, false, 12);

    static {
        Class<Pb> cls = Pb.class;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(cls, "sessionCnt", "getSessionCnt()I", 0);
        C8256OooO0oO.OyIbF7L6XB(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(cls, "userRetention", "getUserRetention()I", 0);
        C8256OooO0oO.OyIbF7L6XB(propertyReference1Impl2);
        f4405b = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LinkedHashMap linkedHashMap = K2.a;
        C5796e6 e6Var = null;
        Context d2 = Kb.d();
        if (d2 != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            e6Var = C5781d6.a(d2, "session_pref_file");
        }
        j = e6Var;
    }

    public static int a() {
        C5796e6 e6Var = j;
        if (e6Var == null) {
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        return Integer.min((int) ((currentTimeMillis - e6Var.a.getLong("u-ret", currentTimeMillis)) / SignalManager.TWENTY_FOUR_HOURS_MILLIS), Integer.MAX_VALUE);
    }

    public static void c() {
        if (!i.getAndSet(true)) {
            LinkedHashMap linkedHashMap = K2.a;
            if (((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", (J2) null)).getIceConfig().isSessionEnabled()) {
                d = OooOOO0.cWbN6pumKk("toString(...)");
                C8255OooO0o0.OooOO0o(c, "TAG");
            }
            f = System.currentTimeMillis() - Process.getElapsedCpuTime();
            SignalsConfig.SessionConfig sessionConfig = h;
            if (sessionConfig.getSigControlList().contains(5)) {
                C5796e6 e6Var = j;
                if (e6Var != null) {
                    C5796e6.a(e6Var, "cnt", Integer.min(e6Var.a.getInt("cnt", 0) + 1, Integer.MAX_VALUE), false, 4, (Object) null);
                }
                k.a();
            }
            if (sessionConfig.getSigControlList().contains(6)) {
                C5796e6 e6Var2 = j;
                if (e6Var2 != null && !e6Var2.a.contains("u-ret")) {
                    C5796e6.a(e6Var2, "u-ret", System.currentTimeMillis(), false, 4, (Object) null);
                }
                l.a();
            }
        }
    }

    public final JSONObject b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SignalsConfig.SessionConfig sessionConfig = h;
        if (sessionConfig.getSigControlList().contains(0)) {
            linkedHashMap.put(UserDataStore.STATE, Long.valueOf(f));
        }
        if (sessionConfig.getSigControlList().contains(5)) {
            C6040v1 v1Var = k;
            KProperty[] kPropertyArr = f4405b;
            if (((Number) v1Var.getValue(this, kPropertyArr[0])).intValue() != -1) {
                linkedHashMap.put("cnt", Integer.valueOf(((Number) v1Var.getValue(this, kPropertyArr[0])).intValue()));
            }
        }
        if (sessionConfig.getSigControlList().contains(6)) {
            C6040v1 v1Var2 = l;
            KProperty[] kPropertyArr2 = f4405b;
            if (((Number) v1Var2.getValue(this, kPropertyArr2[1])).intValue() != -1) {
                linkedHashMap.put("u-ret", Integer.valueOf(((Number) v1Var2.getValue(this, kPropertyArr2[1])).intValue()));
            }
        }
        ArrayList o0000ooO = OooOO0.o0000ooO(g);
        if (!sessionConfig.getSigControlList().contains(1)) {
            o0000ooO.set(0, -1);
        }
        if (!sessionConfig.getSigControlList().contains(2)) {
            o0000ooO.set(1, -1);
        }
        if (!sessionConfig.getSigControlList().contains(3)) {
            o0000ooO.set(2, -1);
        }
        if (!sessionConfig.getSigControlList().contains(4)) {
            o0000ooO.set(3, -1);
        }
        if (!o0000ooO.isEmpty()) {
            Iterator it2 = o0000ooO.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((Number) it2.next()).intValue() != -1) {
                        linkedHashMap.put("dep", o0000ooO);
                        break;
                    }
                }
            }
        }
        try {
            return new JSONObject(linkedHashMap);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static void a(String str, Boolean bool) {
        C8255OooO0o0.OooOOO0(str, "adtype");
        if (str.equals("banner") && h.getSigControlList().contains(1)) {
            List list = g;
            list.set(0, Integer.valueOf(Integer.min(((Number) list.get(0)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (str.equals("int") && !C8255OooO0o0.OooO0o(bool, Boolean.TRUE) && h.getSigControlList().contains(2)) {
            List list2 = g;
            list2.set(1, Integer.valueOf(Integer.min(((Number) list2.get(1)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (str.equals("native") && h.getSigControlList().contains(4)) {
            List list3 = g;
            list3.set(3, Integer.valueOf(Integer.min(((Number) list3.get(3)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (C8255OooO0o0.OooO0o(bool, Boolean.TRUE) && h.getSigControlList().contains(3)) {
            List list4 = g;
            list4.set(2, Integer.valueOf(Integer.min(((Number) list4.get(2)).intValue() + 1, Integer.MAX_VALUE)));
        }
    }
}
