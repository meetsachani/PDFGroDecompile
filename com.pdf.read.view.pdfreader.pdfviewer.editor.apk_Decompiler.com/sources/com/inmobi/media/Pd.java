package com.inmobi.media;

import android.view.View;
import com.ironsource.d9;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Pd implements Kd {
    public static final WeakHashMap g = new WeakHashMap();
    public final Md a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4406b;
    public View c;
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final WeakReference e;
    public I9 f;

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x002c, code lost:
        r3 = r3.getWindow();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Pd(android.app.Activity r3, com.inmobi.media.Md r4, com.inmobi.media.C5810f5 r5) {
        /*
            r2 = this;
            java.lang.String r0 = "windowInsetListener"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            r2.<init>()
            r2.a = r4
            r2.f4406b = r5
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
            r2.d = r4
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            r4.<init>(r3)
            r2.e = r4
            com.inmobi.media.E3 r3 = com.inmobi.media.E3.a
            boolean r3 = r3.F()
            java.lang.String r0 = "WindowInsetsHandler"
            if (r3 == 0) goto L_0x007f
            java.lang.Object r3 = r4.get()
            android.app.Activity r3 = (android.app.Activity) r3
            if (r3 == 0) goto L_0x0037
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto L_0x0037
            android.view.View r3 = r3.getDecorView()
            goto L_0x0038
        L_0x0037:
            r3 = 0
        L_0x0038:
            if (r3 == 0) goto L_0x0088
            r2.c = r3
            if (r5 == 0) goto L_0x0046
            r4 = r5
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            java.lang.String r1 = "startListeningToInsets"
            r4.a(r0, r1)
        L_0x0046:
            java.util.WeakHashMap r4 = g
            java.lang.Object r0 = r4.get(r3)
            if (r0 != 0) goto L_0x0056
            com.inmobi.media.Ld r0 = new com.inmobi.media.Ld
            r0.<init>(r3)
            r4.put(r3, r0)
        L_0x0056:
            com.inmobi.media.Ld r0 = (com.inmobi.media.Ld) r0
            java.util.ArrayList r3 = r0.a
            r3.add(r2)
            if (r5 == 0) goto L_0x0088
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r0 = " created - "
            r3.append(r0)
            int r4 = r4.size()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5
            java.lang.String r4 = "WindowInsetsHandler_INSTANCE"
            r5.a(r4, r3)
            goto L_0x0088
        L_0x007f:
            if (r5 == 0) goto L_0x0088
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5
            java.lang.String r3 = "WindowInsetsHandler is not supported for this version"
            r5.a(r0, r3)
        L_0x0088:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Pd.<init>(android.app.Activity, com.inmobi.media.Md, com.inmobi.media.f5):void");
    }

    public final void a(Nd nd, int i) {
        I9 a2 = J9.a(N3.g());
        Od od = (Od) this.d.get(Integer.valueOf(i));
        if (od == null) {
            od = new Od();
            this.d.put(Integer.valueOf(i), od);
        }
        C8255OooO0o0.OooOOO0(a2, d9.h.n);
        Nd nd2 = (Nd) od.a.get(a2);
        if (nd2 == null || !C8255OooO0o0.OooO0o(nd, nd2)) {
            C5810f5 f5Var = this.f4406b;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("WindowInsetsHandler", "safeArea - New value, updating to KV store");
            }
            C8255OooO0o0.OooOOO0(nd, "insets");
            od.a.put(a2, nd);
            ConcurrentHashMap concurrentHashMap = this.d;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(concurrentHashMap.size()));
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                linkedHashMap.put(entry.getKey(), ((Od) entry.getValue()).a());
            }
            N3.a(linkedHashMap);
        } else {
            C5810f5 f5Var2 = this.f4406b;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("WindowInsetsHandler", "SafeArea - Same value, no need to update");
            }
        }
        if (this.f != a2) {
            this.f = a2;
            Md md = this.a;
            Object obj = this.d.get(Integer.valueOf(i));
            C8255OooO0o0.OooOO0(obj);
            md.a(a2, (Od) obj);
        }
    }

    public final void a() {
        View view = this.c;
        if (view != null) {
            WeakHashMap weakHashMap = g;
            Ld ld = (Ld) weakHashMap.get(view);
            if (ld != null) {
                ld.a.remove(this);
                if (ld.a.isEmpty()) {
                    ld.a();
                    weakHashMap.remove(view);
                }
            }
            C5810f5 f5Var = this.f4406b;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("WindowInsetsHandler_INSTANCE", this + " destroy - " + weakHashMap.size());
            }
        }
    }
}
