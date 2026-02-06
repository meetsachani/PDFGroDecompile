package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6557Oooo0o0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;

/* renamed from: com.inmobi.media.hd  reason: case insensitive filesystem */
public final class C5848hd {
    public static final C5848hd a = new C5848hd();

    /* renamed from: b  reason: collision with root package name */
    public static final C8218SJowARcXwM f4508b = HISPj7KHQ7.Wja3o2vx62(C5833gd.a);
    public static final C8218SJowARcXwM c = HISPj7KHQ7.Wja3o2vx62(C5818fd.a);

    public static void a(C5834h hVar, AdConfig adConfig, C5863id idVar, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(hVar, "ad");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        ((ExecutorService) f4508b.getValue()).execute(new C3377HISPj7KHQ7((Object) hVar, (Object) adConfig, (Object) idVar, (Object) f5Var, 25));
    }

    public static final void b(C5834h hVar, AdConfig adConfig, C5863id idVar, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(hVar, "$ad");
        C8255OooO0o0.OooOOO0(adConfig, "$adConfig");
        C5848hd hdVar = a;
        try {
            if (hdVar.a(hVar.s(), idVar)) {
                C5834h a2 = J.a(hVar, adConfig, f5Var);
                if (a2 == null) {
                    hdVar.a(hVar, false, 75);
                } else {
                    hdVar.a(a2, true, 0);
                }
            }
        } catch (JSONException unused) {
            hdVar.a(hVar, false, 58);
        } catch (VastException e) {
            hdVar.a(hVar, false, e.getTelemetryErrorCode());
        }
    }

    public final synchronized boolean a(String str, C5863id idVar) {
        C8218SJowARcXwM sJowARcXwM = c;
        List list = (List) ((HashMap) sJowARcXwM.getValue()).get(str);
        if (list != null) {
            list.add(new WeakReference(idVar));
            return false;
        }
        ((HashMap) sJowARcXwM.getValue()).put(str, OooOO0O.o00o0O(new WeakReference(idVar)));
        return true;
    }

    public final synchronized void a(C5834h hVar, boolean z, short s) {
        try {
            List<WeakReference> list = (List) ((HashMap) c.getValue()).remove(hVar.s());
            if (list != null) {
                for (WeakReference weakReference : list) {
                    C5863id idVar = (C5863id) weakReference.get();
                    if (idVar != null) {
                        new Handler(Looper.getMainLooper()).post(new C6557Oooo0o0(idVar, hVar, z, s));
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        } finally {
        }
    }

    public static final void a(C5863id idVar, C5834h hVar, boolean z, short s) {
        C8255OooO0o0.OooOOO0(hVar, "$ad");
        idVar.a(hVar, z, s);
    }
}
