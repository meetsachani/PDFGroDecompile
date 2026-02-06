package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class F9 extends C5908ld {
    public final C5908ld e;
    public C6104z9 f;
    public final VastProperties g;
    public final C5810f5 h;
    public final String i = "F9";
    public final float j = 1.0f;
    public final WeakReference k;
    public WeakReference l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public F9(Context context, C5908ld ldVar, A8 a8, C6104z9 z9Var, VastProperties vastProperties, C5810f5 f5Var) {
        super(a8);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(ldVar, "mViewableAd");
        C8255OooO0o0.OooOOO0(a8, "adContainer");
        C8255OooO0o0.OooOOO0(vastProperties, "mVastProperties");
        this.e = ldVar;
        this.f = z9Var;
        this.g = vastProperties;
        this.h = f5Var;
        this.k = new WeakReference(context);
    }

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        return this.e.a(view, viewGroup, z);
    }

    public final View b() {
        return this.e.b();
    }

    public final X7 c() {
        return this.e.c();
    }

    public final View d() {
        return this.e.d();
    }

    public final void e() {
        try {
            C6066x xVar = this.a;
            if ((xVar instanceof A8) && !((A8) xVar).k()) {
                C6104z9 z9Var = this.f;
                if (z9Var != null) {
                    z9Var.a();
                }
                C5810f5 f5Var = this.h;
                if (f5Var != null) {
                    String str = this.i;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    StringBuilder sb = new StringBuilder("Unregistered VideoView to OMID AdSession : ");
                    C6104z9 z9Var2 = this.f;
                    sb.append(z9Var2 != null ? z9Var2.hashCode() : 0);
                    ((C5825g5) f5Var).a(str, sb.toString());
                }
            }
            this.e.e();
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.h;
            if (f5Var2 != null) {
                String str2 = this.i;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "Exception in stopTrackingForImpression with message : " + e2.getMessage());
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            this.e.e();
        } catch (Throwable th) {
            this.e.e();
            throw th;
        }
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C8255OooO0o0.OooOOO0(friendlyObstructionPurpose, "obstructionCode");
        C6104z9 z9Var = this.f;
        if (z9Var != null) {
            z9Var.a(view, friendlyObstructionPurpose);
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C6104z9 z9Var = this.f;
        if (z9Var != null) {
            byte b2 = z9Var.e;
            if (b2 > 0) {
                AdSession adSession = z9Var.f;
                if (adSession != null) {
                    adSession.removeFriendlyObstruction(view);
                    return;
                }
                return;
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(new Exception(OooOOO0.SJowARcXwM("Omid AdSession State Error currentState :: ", b2, ", expectedState :: 1"))));
        }
    }

    public final void a(HashMap hashMap) {
        try {
            C5810f5 f5Var = this.h;
            if (f5Var != null) {
                String str = this.i;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "startTrackingForImpression");
            }
            if (this.d.getViewability().getOmidConfig().isOmidEnabled()) {
                G9.a.getClass();
                if (Omid.isActive()) {
                    C5810f5 f5Var2 = this.h;
                    if (f5Var2 != null) {
                        String str2 = this.i;
                        C8255OooO0o0.OooOO0o(str2, "TAG");
                        ((C5825g5) f5Var2).a(str2, "OMID enabled and OM SDK initialised");
                    }
                    C6066x xVar = this.a;
                    if (xVar instanceof A8) {
                        View videoContainerView = ((A8) xVar).getVideoContainerView();
                        Map<View, FriendlyObstructionPurpose> map = null;
                        M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                        if (m8 instanceof View) {
                            E8 mediaController = m8.getVideoView().getMediaController();
                            this.l = new WeakReference(m8);
                            C5810f5 f5Var3 = this.h;
                            if (f5Var3 != null) {
                                String str3 = this.i;
                                C8255OooO0o0.OooOO0o(str3, "TAG");
                                ((C5825g5) f5Var3).a(str3, "creating new OM SDK ad session");
                            }
                            C6104z9 z9Var = this.f;
                            if (z9Var != null) {
                                if (mediaController != null) {
                                    map = mediaController.getFriendlyViews();
                                }
                                z9Var.a((View) m8, (Map) map, this.e.b());
                            }
                            C5810f5 f5Var4 = this.h;
                            if (f5Var4 != null) {
                                String str4 = this.i;
                                C8255OooO0o0.OooOO0o(str4, "TAG");
                                StringBuilder sb = new StringBuilder("Registered ad view with OMID Video AdSession ");
                                C6104z9 z9Var2 = this.f;
                                sb.append(z9Var2 != null ? z9Var2.hashCode() : 0);
                                ((C5825g5) f5Var4).a(str4, sb.toString());
                            }
                        }
                    }
                }
            }
            this.e.a(hashMap);
        } catch (Exception e2) {
            C5810f5 f5Var5 = this.h;
            if (f5Var5 != null) {
                String str5 = this.i;
                C8255OooO0o0.OooOO0o(str5, "TAG");
                ((C5825g5) f5Var5).b(str5, "Exception in startTrackingForImpression with message : " + e2.getMessage());
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            this.e.a(hashMap);
        } catch (Throwable th) {
            this.e.a(hashMap);
            throw th;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.inmobi.media.C8} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(byte r8) {
        /*
            r7 = this;
            java.lang.String r0 = "TAG"
            java.lang.String r1 = "Exception in onAdEvent with message : "
            java.lang.String r2 = "onAdView - event - "
            com.inmobi.media.f5 r3 = r7.h     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0027
            java.lang.String r4 = r7.i     // Catch:{ Exception -> 0x0024 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r0)     // Catch:{ Exception -> 0x0024 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0024 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x0024 }
            r5.append(r8)     // Catch:{ Exception -> 0x0024 }
            java.lang.String r2 = r5.toString()     // Catch:{ Exception -> 0x0024 }
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ Exception -> 0x0024 }
            r3.a(r4, r2)     // Catch:{ Exception -> 0x0024 }
            goto L_0x0027
        L_0x0021:
            r0 = move-exception
            goto L_0x00c1
        L_0x0024:
            r2 = move-exception
            goto L_0x0091
        L_0x0027:
            float r2 = r7.j     // Catch:{ Exception -> 0x0024 }
            r3 = 13
            r4 = 0
            if (r8 != r3) goto L_0x0030
            r2 = 0
            goto L_0x0082
        L_0x0030:
            r3 = 14
            if (r8 != r3) goto L_0x0035
            goto L_0x0082
        L_0x0035:
            r3 = 6
            if (r8 != r3) goto L_0x006b
            com.inmobi.media.x r3 = r7.a     // Catch:{ Exception -> 0x0024 }
            boolean r5 = r3 instanceof com.inmobi.media.A8     // Catch:{ Exception -> 0x0024 }
            if (r5 == 0) goto L_0x0082
            com.inmobi.media.A8 r3 = (com.inmobi.media.A8) r3     // Catch:{ Exception -> 0x0024 }
            android.view.View r3 = r3.getVideoContainerView()     // Catch:{ Exception -> 0x0024 }
            boolean r5 = r3 instanceof com.inmobi.media.M8     // Catch:{ Exception -> 0x0024 }
            r6 = 0
            if (r5 == 0) goto L_0x004c
            com.inmobi.media.M8 r3 = (com.inmobi.media.M8) r3     // Catch:{ Exception -> 0x0024 }
            goto L_0x004d
        L_0x004c:
            r3 = r6
        L_0x004d:
            if (r3 == 0) goto L_0x0082
            com.inmobi.media.L8 r2 = r3.getVideoView()     // Catch:{ Exception -> 0x0024 }
            int r4 = r2.getDuration()     // Catch:{ Exception -> 0x0024 }
            com.inmobi.media.L8 r2 = r3.getVideoView()     // Catch:{ Exception -> 0x0024 }
            java.lang.Object r2 = r2.getTag()     // Catch:{ Exception -> 0x0024 }
            boolean r3 = r2 instanceof com.inmobi.media.C8     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0066
            r6 = r2
            com.inmobi.media.C8 r6 = (com.inmobi.media.C8) r6     // Catch:{ Exception -> 0x0024 }
        L_0x0066:
            float r2 = r7.a((com.inmobi.media.C8) r6)     // Catch:{ Exception -> 0x0024 }
            goto L_0x0082
        L_0x006b:
            r3 = 5
            if (r8 != r3) goto L_0x0082
            com.inmobi.media.x r3 = r7.a     // Catch:{ Exception -> 0x0024 }
            boolean r5 = r3 instanceof com.inmobi.media.A8     // Catch:{ Exception -> 0x0024 }
            if (r5 == 0) goto L_0x0082
            com.inmobi.media.A8 r3 = (com.inmobi.media.A8) r3     // Catch:{ Exception -> 0x0024 }
            boolean r3 = r3.k()     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0082
            com.inmobi.media.ld r0 = r7.e
            r0.a((byte) r8)
            return
        L_0x0082:
            com.inmobi.media.z9 r3 = r7.f     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x008b
            com.iab.omid.library.inmobi.adsession.media.VastProperties r5 = r7.g     // Catch:{ Exception -> 0x0024 }
            r3.a(r8, r4, r2, r5)     // Catch:{ Exception -> 0x0024 }
        L_0x008b:
            com.inmobi.media.ld r0 = r7.e
            r0.a((byte) r8)
            goto L_0x00c0
        L_0x0091:
            com.inmobi.media.f5 r3 = r7.h     // Catch:{ all -> 0x0021 }
            if (r3 == 0) goto L_0x00af
            java.lang.String r4 = r7.i     // Catch:{ all -> 0x0021 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r0)     // Catch:{ all -> 0x0021 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0021 }
            r0.<init>(r1)     // Catch:{ all -> 0x0021 }
            java.lang.String r1 = r2.getMessage()     // Catch:{ all -> 0x0021 }
            r0.append(r1)     // Catch:{ all -> 0x0021 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0021 }
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ all -> 0x0021 }
            r3.b(r4, r0)     // Catch:{ all -> 0x0021 }
        L_0x00af:
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a     // Catch:{ all -> 0x0021 }
            com.inmobi.media.d2 r0 = new com.inmobi.media.d2     // Catch:{ all -> 0x0021 }
            r0.<init>(r2)     // Catch:{ all -> 0x0021 }
            com.inmobi.media.g6 r1 = com.inmobi.media.C6058w5.d     // Catch:{ all -> 0x0021 }
            r1.a((com.inmobi.media.C5777d2) r0)     // Catch:{ all -> 0x0021 }
            com.inmobi.media.ld r0 = r7.e
            r0.a((byte) r8)
        L_0x00c0:
            return
        L_0x00c1:
            com.inmobi.media.ld r1 = r7.e
            r1.a((byte) r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.F9.a(byte):void");
    }

    public final void a(Context context, byte b2) {
        C8255OooO0o0.OooOOO0(context, "context");
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            String str = this.i;
            ((C5825g5) f5Var).c(str, C6075x8.a(str, "TAG", "onActivityStateChanged - state - ", b2));
        }
        this.e.a(context, b2);
    }

    public final void a() {
        super.a();
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            String str = this.i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "destroy");
        }
        try {
            this.k.clear();
            WeakReference weakReference = this.l;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f = null;
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.h;
            if (f5Var2 != null) {
                String str2 = this.i;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "Exception in destroy with message : " + e2.getMessage());
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
        } catch (Throwable th) {
            this.e.a();
            throw th;
        }
        this.e.a();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float a(com.inmobi.media.C8 r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.util.HashMap r1 = r5.t
            java.lang.String r2 = "currentMediaVolume"
            java.lang.Object r1 = r1.get(r2)
            boolean r2 = r1 instanceof java.lang.Integer
            r3 = 0
            if (r2 == 0) goto L_0x0014
            java.lang.Integer r1 = (java.lang.Integer) r1
            goto L_0x0015
        L_0x0014:
            r1 = r3
        L_0x0015:
            java.util.HashMap r5 = r5.t
            java.lang.String r2 = "lastMediaVolume"
            java.lang.Object r5 = r5.get(r2)
            boolean r2 = r5 instanceof java.lang.Integer
            if (r2 == 0) goto L_0x0024
            r3 = r5
            java.lang.Integer r3 = (java.lang.Integer) r3
        L_0x0024:
            if (r1 == 0) goto L_0x0037
            if (r3 != 0) goto L_0x0029
            goto L_0x0037
        L_0x0029:
            int r5 = r1.intValue()
            if (r5 <= 0) goto L_0x0037
            int r5 = r3.intValue()
            if (r5 != 0) goto L_0x0037
            float r0 = r4.j
        L_0x0037:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.F9.a(com.inmobi.media.C8):float");
    }
}
