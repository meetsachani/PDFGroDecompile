package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.s5  reason: case insensitive filesystem */
public final class C6002s5 extends C5908ld {
    public final A8 e;
    public final C5968pd f;
    public final C5810f5 g;
    public final String h = "s5";
    public final WeakReference i;
    public final C6102z7 j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6002s5(A8 a8, C5968pd pdVar, C5810f5 f5Var) {
        super(a8);
        C8255OooO0o0.OooOOO0(a8, "mAdContainer");
        C8255OooO0o0.OooOOO0(pdVar, "mViewableAd");
        this.e = a8;
        this.f = pdVar;
        this.g = f5Var;
        this.i = new WeakReference(a8.j());
        this.j = new C6102z7((byte) 0, f5Var);
    }

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "inflate view");
        }
        View b2 = this.f.b();
        Context context = (Context) this.i.get();
        if (!(b2 == null || context == null)) {
            this.j.a(context, b2, this.e);
        }
        return this.f.a(view, viewGroup, z);
    }

    public final View b() {
        return this.f.b();
    }

    public final X7 c() {
        return this.f.f4537b;
    }

    public final void e() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "stop tracking for impression");
        }
        try {
            Context context = (Context) this.i.get();
            if (context != null) {
                C5810f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).a(str2, "stop tracking");
                }
                this.j.a(context, this.e);
            }
            this.f.getClass();
        } catch (Exception e2) {
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                String str3 = this.h;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).b(str3, "Exception in stopTrackingForImpression with message : " + e2.getMessage());
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            this.f.getClass();
        } catch (Throwable th) {
            this.f.getClass();
            throw th;
        }
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C8255OooO0o0.OooOOO0(friendlyObstructionPurpose, "obstructionCode");
        this.f.getClass();
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "childView");
        this.f.getClass();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.inmobi.media.C8} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.util.HashMap r11) {
        /*
            r10 = this;
            java.lang.String r0 = "Exception in startTrackingForImpression with message : "
            com.inmobi.media.f5 r1 = r10.g
            r2 = 0
            java.lang.String r3 = "TAG"
            if (r1 == 0) goto L_0x002e
            java.lang.String r4 = r10.h
            java.lang.String r5 = "start tracking impression with "
            java.lang.StringBuilder r5 = com.inmobi.media.C5871j6.a(r4, r3, r5)
            if (r11 == 0) goto L_0x001c
            int r11 = r11.size()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L_0x001d
        L_0x001c:
            r11 = r2
        L_0x001d:
            r5.append(r11)
            java.lang.String r11 = " friendlyViews"
            r5.append(r11)
            java.lang.String r11 = r5.toString()
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.a(r4, r11)
        L_0x002e:
            com.inmobi.media.x r11 = r10.a     // Catch:{ Exception -> 0x003e }
            android.view.View r11 = r11.getVideoContainerView()     // Catch:{ Exception -> 0x003e }
            boolean r1 = r11 instanceof com.inmobi.media.M8     // Catch:{ Exception -> 0x003e }
            if (r1 == 0) goto L_0x0040
            com.inmobi.media.M8 r11 = (com.inmobi.media.M8) r11     // Catch:{ Exception -> 0x003e }
            goto L_0x0041
        L_0x003b:
            r11 = move-exception
            goto L_0x00da
        L_0x003e:
            r11 = move-exception
            goto L_0x00aa
        L_0x0040:
            r11 = r2
        L_0x0041:
            java.lang.ref.WeakReference r1 = r10.i     // Catch:{ Exception -> 0x003e }
            java.lang.Object r1 = r1.get()     // Catch:{ Exception -> 0x003e }
            r5 = r1
            android.content.Context r5 = (android.content.Context) r5     // Catch:{ Exception -> 0x003e }
            com.inmobi.commons.core.configs.AdConfig r1 = r10.d     // Catch:{ Exception -> 0x003e }
            com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig r9 = r1.getViewability()     // Catch:{ Exception -> 0x003e }
            if (r5 == 0) goto L_0x00d4
            if (r11 == 0) goto L_0x00d4
            com.inmobi.media.A8 r1 = r10.e     // Catch:{ Exception -> 0x003e }
            boolean r1 = r1.t     // Catch:{ Exception -> 0x003e }
            if (r1 != 0) goto L_0x00d4
            com.inmobi.media.L8 r11 = r11.getVideoView()     // Catch:{ Exception -> 0x003e }
            com.inmobi.media.f5 r1 = r10.g     // Catch:{ Exception -> 0x003e }
            if (r1 == 0) goto L_0x006e
            java.lang.String r4 = r10.h     // Catch:{ Exception -> 0x003e }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r3)     // Catch:{ Exception -> 0x003e }
            java.lang.String r6 = "start tracking"
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1     // Catch:{ Exception -> 0x003e }
            r1.a(r4, r6)     // Catch:{ Exception -> 0x003e }
        L_0x006e:
            com.inmobi.media.z7 r1 = r10.j     // Catch:{ Exception -> 0x003e }
            com.inmobi.media.A8 r4 = r10.e     // Catch:{ Exception -> 0x003e }
            r1.a(r5, r11, r4, r9)     // Catch:{ Exception -> 0x003e }
            com.inmobi.media.pd r1 = r10.f     // Catch:{ Exception -> 0x003e }
            android.view.View r6 = r1.b()     // Catch:{ Exception -> 0x003e }
            java.lang.Object r11 = r11.getTag()     // Catch:{ Exception -> 0x003e }
            boolean r1 = r11 instanceof com.inmobi.media.C8     // Catch:{ Exception -> 0x003e }
            if (r1 == 0) goto L_0x0086
            r2 = r11
            com.inmobi.media.C8 r2 = (com.inmobi.media.C8) r2     // Catch:{ Exception -> 0x003e }
        L_0x0086:
            if (r2 == 0) goto L_0x00d4
            if (r6 == 0) goto L_0x00d4
            boolean r11 = r10.a((com.inmobi.media.C8) r2)     // Catch:{ Exception -> 0x003e }
            if (r11 == 0) goto L_0x00d4
            com.inmobi.media.f5 r11 = r10.g     // Catch:{ Exception -> 0x003e }
            if (r11 == 0) goto L_0x00a0
            java.lang.String r1 = r10.h     // Catch:{ Exception -> 0x003e }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)     // Catch:{ Exception -> 0x003e }
            java.lang.String r2 = "start tracking inline ad"
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11     // Catch:{ Exception -> 0x003e }
            r11.a(r1, r2)     // Catch:{ Exception -> 0x003e }
        L_0x00a0:
            com.inmobi.media.z7 r4 = r10.j     // Catch:{ Exception -> 0x003e }
            com.inmobi.media.A8 r7 = r10.e     // Catch:{ Exception -> 0x003e }
            com.inmobi.media.y8 r8 = r7.b0     // Catch:{ Exception -> 0x003e }
            r4.a(r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x003e }
            goto L_0x00d4
        L_0x00aa:
            com.inmobi.media.f5 r1 = r10.g     // Catch:{ all -> 0x003b }
            if (r1 == 0) goto L_0x00c8
            java.lang.String r2 = r10.h     // Catch:{ all -> 0x003b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ all -> 0x003b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x003b }
            r3.<init>(r0)     // Catch:{ all -> 0x003b }
            java.lang.String r0 = r11.getMessage()     // Catch:{ all -> 0x003b }
            r3.append(r0)     // Catch:{ all -> 0x003b }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x003b }
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1     // Catch:{ all -> 0x003b }
            r1.b(r2, r0)     // Catch:{ all -> 0x003b }
        L_0x00c8:
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a     // Catch:{ all -> 0x003b }
            com.inmobi.media.d2 r0 = new com.inmobi.media.d2     // Catch:{ all -> 0x003b }
            r0.<init>(r11)     // Catch:{ all -> 0x003b }
            com.inmobi.media.g6 r11 = com.inmobi.media.C6058w5.d     // Catch:{ all -> 0x003b }
            r11.a((com.inmobi.media.C5777d2) r0)     // Catch:{ all -> 0x003b }
        L_0x00d4:
            com.inmobi.media.pd r11 = r10.f
            r11.getClass()
            return
        L_0x00da:
            com.inmobi.media.pd r0 = r10.f
            r0.getClass()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6002s5.a(java.util.HashMap):void");
    }

    public final void a(byte b2) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            ((C5825g5) f5Var).a(str, C6075x8.a(str, "TAG", "Received event : ", b2));
        }
        this.f.getClass();
    }

    public final void a(Context context, byte b2) {
        C5968pd pdVar;
        C8255OooO0o0.OooOOO0(context, "context");
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            ((C5825g5) f5Var).c(str, C6075x8.a(str, "TAG", "onActivityStateChanged state - ", b2));
        }
        if (b2 == 0) {
            try {
                C6102z7 z7Var = this.j;
                z7Var.getClass();
                M4 m4 = (M4) z7Var.d.get(context);
                if (m4 != null) {
                    C8255OooO0o0.OooOO0o(m4.d, "TAG");
                    for (Map.Entry entry : m4.a.entrySet()) {
                        K4 k4 = (K4) entry.getValue();
                        m4.c.a((View) entry.getKey(), k4.a, k4.f4372b);
                    }
                    if (!m4.e.hasMessages(0)) {
                        m4.e.postDelayed(m4.f, m4.g);
                    }
                    m4.c.f();
                }
            } catch (Exception e2) {
                C5810f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).b(str2, "Exception in onActivityStateChanged with message : " + e2.getMessage());
                }
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(new C5777d2(e2));
                pdVar = this.f;
            } catch (Throwable th) {
                this.f.getClass();
                throw th;
            }
        } else if (b2 == 1) {
            C6102z7 z7Var2 = this.j;
            z7Var2.getClass();
            M4 m42 = (M4) z7Var2.d.get(context);
            if (m42 != null) {
                C8255OooO0o0.OooOO0o(m42.d, "TAG");
                m42.c.a();
                m42.e.removeCallbacksAndMessages((Object) null);
                m42.f4383b.clear();
            }
        } else if (b2 == 2) {
            C6102z7 z7Var3 = this.j;
            z7Var3.getClass();
            C5810f5 f5Var3 = z7Var3.f4598b;
            if (f5Var3 != null) {
                String str3 = z7Var3.c;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).a(str3, "Activity destroyed, removing impression tracker");
            }
            M4 m43 = (M4) z7Var3.d.remove(context);
            if (m43 != null) {
                m43.a.clear();
                m43.f4383b.clear();
                m43.c.a();
                m43.e.removeMessages(0);
                m43.c.b();
            }
            if (context instanceof Activity) {
                z7Var3.d.isEmpty();
            }
        } else {
            C5810f5 f5Var4 = this.g;
            if (f5Var4 != null) {
                String str4 = this.h;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var4).b(str4, "UnHandled sate ( " + b2 + " ) received in onActivityStateChanged()");
            }
        }
        pdVar = this.f;
        pdVar.getClass();
    }

    public final void a() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "destroy");
        }
        Context context = (Context) this.i.get();
        View b2 = this.f.b();
        if (!(context == null || b2 == null)) {
            this.j.a(context, b2, this.e);
        }
        super.a();
        this.i.clear();
        this.f.a();
    }

    public final boolean a(C8 c8) {
        Object obj = c8.t.get("isFullScreen");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        if (this.e.a != 0 || booleanValue) {
            return false;
        }
        return true;
    }
}
