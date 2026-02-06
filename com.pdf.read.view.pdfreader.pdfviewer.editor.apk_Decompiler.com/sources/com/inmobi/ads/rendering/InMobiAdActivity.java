package com.inmobi.ads.rendering;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.inmobi.media.C5741ab;
import com.inmobi.media.C5810f5;
import com.inmobi.media.C5825g5;
import com.inmobi.media.C6014t3;
import com.inmobi.media.C6052w;
import com.inmobi.media.C6066x;
import com.inmobi.media.C6083y2;
import com.inmobi.media.E3;
import com.inmobi.media.K9;
import com.inmobi.media.N3;
import com.inmobi.media.P;
import com.inmobi.media.P4;
import com.inmobi.media.Pd;
import com.inmobi.media.Q3;
import com.inmobi.media.R4;
import com.inmobi.media.T4;
import com.inmobi.media.U3;
import com.inmobi.media.Y3;
import com.inmobi.media.Ya;
import com.ironsource.d9;
import oOOO0O0O.o0oo0OO.C6515HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class InMobiAdActivity extends Activity {
    public static final SparseArray k = new SparseArray();
    public static Ya l;
    public static C5741ab m;
    public R4 a;

    /* renamed from: b  reason: collision with root package name */
    public P4 f4325b;
    public Ya c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public C5810f5 h;
    public Pd i;
    public OnBackInvokedCallback j;

    public static final void a(InMobiAdActivity inMobiAdActivity) {
        C8255OooO0o0.OooOOO0(inMobiAdActivity, "this$0");
        inMobiAdActivity.a();
    }

    public static final boolean b(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        U3 u3;
        C8255OooO0o0.OooOOO0(inMobiAdActivity, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya = inMobiAdActivity.c;
            if (!(ya == null || (u3 = ya.o0) == null)) {
                U3.a(u3, 6, true, (String) null, 12);
            }
            Ya ya2 = inMobiAdActivity.c;
            if (ya2 != null) {
                ya2.reload();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean c(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        U3 u3;
        C8255OooO0o0.OooOOO0(inMobiAdActivity, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya = inMobiAdActivity.c;
            if (ya == null || !ya.canGoBack()) {
                Ya ya2 = inMobiAdActivity.c;
                if (!(ya2 == null || (u3 = ya2.o0) == null)) {
                    U3.a(u3, 5, true, (String) null, 12);
                }
                inMobiAdActivity.e = true;
                inMobiAdActivity.finish();
            } else {
                Ya ya3 = inMobiAdActivity.c;
                if (ya3 != null) {
                    ya3.goBack();
                }
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean d(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        Ya ya;
        C8255OooO0o0.OooOOO0(inMobiAdActivity, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya2 = inMobiAdActivity.c;
            if (!(ya2 == null || !ya2.canGoForward() || (ya = inMobiAdActivity.c) == null)) {
                ya.goForward();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public final void onBackPressed() {
        a();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("InMobiAdActivity", "onConfigChanged");
        }
        super.onConfigurationChanged(configuration);
        R4 r4 = this.a;
        if (r4 != null) {
            r4.b();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006f, code lost:
        if (r1 == null) goto L_0x0071;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x023b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01b4 A[Catch:{ Exception -> 0x0231 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01b5 A[Catch:{ Exception -> 0x0231 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01be A[Catch:{ Exception -> 0x0231 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01bf A[Catch:{ Exception -> 0x0231 }] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01d8 A[Catch:{ Exception -> 0x01d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01de A[Catch:{ Exception -> 0x01d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x020c A[Catch:{ Exception -> 0x01d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0218 A[Catch:{ Exception -> 0x01d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x021f A[Catch:{ Exception -> 0x01d0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x022d A[Catch:{ Exception -> 0x01d0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r34) {
        /*
            r33 = this;
            r13 = r33
            super.onCreate(r34)
            com.inmobi.media.f5 r0 = r13.h
            java.lang.String r14 = "InMobiAdActivity"
            if (r0 == 0) goto L_0x0012
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r1 = "onCreate called"
            r0.a(r14, r1)
        L_0x0012:
            boolean r0 = com.inmobi.media.Kb.q()
            r15 = 2
            if (r0 != 0) goto L_0x002f
            r33.finish()
            com.inmobi.media.f5 r0 = r13.h
            if (r0 == 0) goto L_0x0027
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r1 = "session not found. close"
            r0.b(r14, r1)
        L_0x0027:
            java.lang.String r0 = "InMobi"
            java.lang.String r1 = "Session not found, AdActivity will be closed"
            com.inmobi.media.I6.a((byte) r15, (java.lang.String) r0, (java.lang.String) r1)
            return
        L_0x002f:
            r0 = 0
            r13.f = r0
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r1 < r2) goto L_0x003b
            com.inmobi.media.N3.b(r33)
        L_0x003b:
            android.content.Intent r1 = r33.getIntent()
            java.lang.String r2 = "com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE"
            r3 = 102(0x66, float:1.43E-43)
            int r1 = r1.getIntExtra(r2, r3)
            r13.d = r1
            com.inmobi.media.R4 r1 = new com.inmobi.media.R4
            r1.<init>(r13)
            r13.a = r1
            android.content.Intent r1 = r33.getIntent()
            java.lang.String r2 = "loggerCacheKey"
            java.lang.String r1 = r1.getStringExtra(r2)
            r16 = 0
            if (r1 == 0) goto L_0x0077
            java.util.HashMap r2 = com.inmobi.media.S4.a     // Catch:{ ClassCastException -> 0x0071 }
            java.lang.Object r1 = r2.get(r1)     // Catch:{ ClassCastException -> 0x0071 }
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch:{ ClassCastException -> 0x0071 }
            if (r1 == 0) goto L_0x006d
            java.lang.Object r1 = r1.get()     // Catch:{ ClassCastException -> 0x0071 }
            goto L_0x006f
        L_0x006d:
            r1 = r16
        L_0x006f:
            if (r1 != 0) goto L_0x0073
        L_0x0071:
            r1 = r16
        L_0x0073:
            com.inmobi.media.f5 r1 = (com.inmobi.media.C5810f5) r1
            r13.h = r1
        L_0x0077:
            int r1 = r13.d
            r2 = 100
            java.lang.String r17 = "orientationHandler"
            if (r1 == r2) goto L_0x00b0
            if (r1 == r3) goto L_0x0083
            goto L_0x0255
        L_0x0083:
            com.inmobi.media.P4 r0 = new com.inmobi.media.P4
            r0.<init>(r13)
            com.inmobi.media.f5 r1 = r13.h
            if (r1 == 0) goto L_0x008e
            r0.h = r1
        L_0x008e:
            com.inmobi.media.R4 r1 = r13.a
            if (r1 == 0) goto L_0x00ac
            java.util.HashSet r2 = r1.f4415b
            r2.add(r0)
            r1.a()
            r13.f4325b = r0
            android.content.Intent r1 = r33.getIntent()
            java.lang.String r2 = "getIntent(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            android.util.SparseArray r2 = k
            r0.a((android.content.Intent) r1, (android.util.SparseArray) r2)
            goto L_0x0255
        L_0x00ac:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r17)
            throw r16
        L_0x00b0:
            android.content.Intent r1 = r33.getIntent()
            java.lang.String r2 = "com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL"
            java.lang.String r12 = r1.getStringExtra(r2)
            android.content.Intent r1 = r33.getIntent()
            java.lang.String r2 = "placementId"
            r3 = -9223372036854775808
            long r10 = r1.getLongExtra(r2, r3)
            android.content.Intent r1 = r33.getIntent()
            java.lang.String r2 = "viewTouchTimestamp"
            r3 = -1
            long r1 = r1.getLongExtra(r2, r3)
            android.content.Intent r3 = r33.getIntent()
            java.lang.String r4 = "allowAutoRedirection"
            boolean r8 = r3.getBooleanExtra(r4, r0)
            android.content.Intent r3 = r33.getIntent()
            java.lang.String r4 = "impressionId"
            java.lang.String r5 = r3.getStringExtra(r4)
            android.content.Intent r3 = r33.getIntent()
            java.lang.String r4 = "creativeId"
            java.lang.String r9 = r3.getStringExtra(r4)
            android.content.Intent r3 = r33.getIntent()
            java.lang.String r4 = "supportLockScreen"
            boolean r0 = r3.getBooleanExtra(r4, r0)
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x011d }
            java.lang.String r4 = "lpTelemetryControlInfo"
            r6 = 33
            if (r3 < r6) goto L_0x010d
            android.content.Intent r3 = r33.getIntent()     // Catch:{ Exception -> 0x011d }
            java.lang.Object r3 = r3.getParcelableExtra("lpTelemetryControlInfo", com.inmobi.media.C6017t6.class)     // Catch:{ Exception -> 0x011d }
            com.inmobi.media.t6 r3 = (com.inmobi.media.C6017t6) r3     // Catch:{ Exception -> 0x011d }
            goto L_0x011b
        L_0x010d:
            android.content.Intent r3 = r33.getIntent()     // Catch:{ Exception -> 0x011d }
            android.os.Parcelable r3 = r3.getParcelableExtra(r4)     // Catch:{ Exception -> 0x011d }
            boolean r4 = r3 instanceof com.inmobi.media.C6017t6     // Catch:{ Exception -> 0x011d }
            if (r4 == 0) goto L_0x011d
            com.inmobi.media.t6 r3 = (com.inmobi.media.C6017t6) r3     // Catch:{ Exception -> 0x011d }
        L_0x011b:
            r7 = r3
            goto L_0x011f
        L_0x011d:
            r7 = r16
        L_0x011f:
            if (r0 == 0) goto L_0x013e
            android.view.Window r0 = r33.getWindow()
            r3 = 1
            r0.requestFeature(r3)
            com.inmobi.media.E3 r0 = com.inmobi.media.E3.a
            boolean r0 = r0.w()
            if (r0 == 0) goto L_0x0135
            r13.setShowWhenLocked(r3)
            goto L_0x013e
        L_0x0135:
            android.view.Window r0 = r33.getWindow()
            r3 = 524288(0x80000, float:7.34684E-40)
            r0.addFlags(r3)
        L_0x013e:
            com.inmobi.media.Ga r0 = com.inmobi.media.Ya.O0
            com.inmobi.media.Ya r3 = l
            if (r3 == 0) goto L_0x014f
            com.inmobi.media.ab r0 = r3.getListener()
            com.inmobi.commons.core.configs.AdConfig r3 = r3.getAdConfig()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            goto L_0x0152
        L_0x014f:
            r3 = r16
            r4 = r3
        L_0x0152:
            if (r4 != 0) goto L_0x016e
            java.util.HashMap r3 = com.inmobi.media.C6084y3.a
            java.lang.String r3 = com.inmobi.media.Kb.b()
            java.lang.String r4 = "ads"
            com.inmobi.commons.core.configs.Config r3 = com.inmobi.media.C6084y3.a(r3, r4)
            java.lang.String r4 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r4)
            com.inmobi.commons.core.configs.AdConfig r3 = (com.inmobi.commons.core.configs.AdConfig) r3
            com.inmobi.media.ab r4 = m
            if (r4 == 0) goto L_0x016e
            r0 = r3
            r6 = r4
            goto L_0x0170
        L_0x016e:
            r6 = r0
            r0 = r3
        L_0x0170:
            com.inmobi.media.Ya r4 = new com.inmobi.media.Ya     // Catch:{ Exception -> 0x0235 }
            r18 = 4
            long r18 = r1 + r18
            com.inmobi.media.f5 r3 = r13.h     // Catch:{ Exception -> 0x0235 }
            r20 = 0
            r21 = 0
            r22 = 164(0xa4, float:2.3E-43)
            r23 = 1
            r24 = 0
            r25 = 1
            r1 = r4
            r2 = r33
            r26 = r3
            r3 = r23
            r15 = r4
            r4 = r24
            r27 = r6
            r6 = r25
            r28 = r7
            r7 = r20
            r29 = r8
            r30 = r9
            r8 = r18
            r31 = r10
            r10 = r21
            r11 = r26
            r18 = r12
            r12 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r10, r11, r12)     // Catch:{ Exception -> 0x0231 }
            r13.c = r15     // Catch:{ Exception -> 0x0231 }
            r1 = r31
            r15.setPlacementId(r1)     // Catch:{ Exception -> 0x0231 }
            com.inmobi.media.Ya r1 = r13.c     // Catch:{ Exception -> 0x0231 }
            if (r1 != 0) goto L_0x01b5
            goto L_0x01ba
        L_0x01b5:
            r2 = r30
            r1.setCreativeId(r2)     // Catch:{ Exception -> 0x0231 }
        L_0x01ba:
            com.inmobi.media.Ya r1 = r13.c     // Catch:{ Exception -> 0x0231 }
            if (r1 != 0) goto L_0x01bf
            goto L_0x01c4
        L_0x01bf:
            r2 = r29
            r1.setAllowAutoRedirection(r2)     // Catch:{ Exception -> 0x0231 }
        L_0x01c4:
            com.inmobi.media.Ya r1 = r13.c     // Catch:{ Exception -> 0x0231 }
            if (r1 == 0) goto L_0x01d8
            r4 = r27
            if (r0 == 0) goto L_0x01d2
            r1.a((com.inmobi.media.C5741ab) r4, (com.inmobi.commons.core.configs.AdConfig) r0)     // Catch:{ Exception -> 0x01d0 }
            goto L_0x01da
        L_0x01d0:
            r0 = move-exception
            goto L_0x0237
        L_0x01d2:
            java.lang.String r0 = "adConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r0)     // Catch:{ Exception -> 0x01d0 }
            throw r16     // Catch:{ Exception -> 0x01d0 }
        L_0x01d8:
            r4 = r27
        L_0x01da:
            com.inmobi.media.Ya r0 = r13.c     // Catch:{ Exception -> 0x01d0 }
            if (r0 == 0) goto L_0x01e3
            r3 = r28
            r0.setLandingPageTelemetryControlInfoOnWebViewClient(r3)     // Catch:{ Exception -> 0x01d0 }
        L_0x01e3:
            android.widget.RelativeLayout r0 = new android.widget.RelativeLayout     // Catch:{ Exception -> 0x01d0 }
            r0.<init>(r13)     // Catch:{ Exception -> 0x01d0 }
            android.widget.RelativeLayout$LayoutParams r1 = new android.widget.RelativeLayout$LayoutParams     // Catch:{ Exception -> 0x01d0 }
            r2 = -1
            r1.<init>(r2, r2)     // Catch:{ Exception -> 0x01d0 }
            r3 = 10
            r1.addRule(r3)     // Catch:{ Exception -> 0x01d0 }
            r3 = 65533(0xfffd, float:9.1831E-41)
            r5 = 2
            r1.addRule(r5, r3)     // Catch:{ Exception -> 0x01d0 }
            r0.setBackgroundColor(r2)     // Catch:{ Exception -> 0x01d0 }
            com.inmobi.media.Ya r2 = r13.c     // Catch:{ Exception -> 0x01d0 }
            r0.addView(r2, r1)     // Catch:{ Exception -> 0x01d0 }
            r13.a((android.widget.RelativeLayout) r0)     // Catch:{ Exception -> 0x01d0 }
            r13.setContentView(r0)     // Catch:{ Exception -> 0x01d0 }
            com.inmobi.media.Ya r0 = r13.c     // Catch:{ Exception -> 0x01d0 }
            if (r0 == 0) goto L_0x0214
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r18)     // Catch:{ Exception -> 0x01d0 }
            r1 = r18
            r0.loadUrl(r1)     // Catch:{ Exception -> 0x01d0 }
        L_0x0214:
            com.inmobi.media.Ya r0 = r13.c     // Catch:{ Exception -> 0x01d0 }
            if (r0 == 0) goto L_0x021b
            r0.setFullScreenActivityContext(r13)     // Catch:{ Exception -> 0x01d0 }
        L_0x021b:
            com.inmobi.media.R4 r0 = r13.a     // Catch:{ Exception -> 0x01d0 }
            if (r0 == 0) goto L_0x022d
            com.inmobi.media.Ya r1 = r13.c     // Catch:{ Exception -> 0x01d0 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ Exception -> 0x01d0 }
            java.util.HashSet r2 = r0.f4415b     // Catch:{ Exception -> 0x01d0 }
            r2.add(r1)     // Catch:{ Exception -> 0x01d0 }
            r0.a()     // Catch:{ Exception -> 0x01d0 }
            goto L_0x0255
        L_0x022d:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r17)     // Catch:{ Exception -> 0x01d0 }
            throw r16     // Catch:{ Exception -> 0x01d0 }
        L_0x0231:
            r0 = move-exception
            r4 = r27
            goto L_0x0237
        L_0x0235:
            r0 = move-exception
            r4 = r6
        L_0x0237:
            com.inmobi.media.f5 r1 = r13.h
            if (r1 == 0) goto L_0x0242
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r2 = "Exception while initializing In-App browser"
            r1.a(r14, r2, r0)
        L_0x0242:
            com.inmobi.media.w5 r1 = com.inmobi.media.C6058w5.a
            java.lang.String r1 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r1)
            com.inmobi.media.g6 r1 = com.inmobi.media.C6058w5.d
            r1.a((com.inmobi.media.C5777d2) r0)
            r4.c()
            r33.finish()
        L_0x0255:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.rendering.InMobiAdActivity.onCreate(android.os.Bundle):void");
    }

    public final void onDestroy() {
        Ya ya;
        U3 u3;
        C6052w fullScreenEventsListener;
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("InMobiAdActivity", "onDestroy");
        }
        if (this.e) {
            int i2 = this.d;
            if (100 == i2) {
                Ya ya2 = this.c;
                if (!(ya2 == null || (fullScreenEventsListener = ya2.getFullScreenEventsListener()) == null)) {
                    try {
                        fullScreenEventsListener.b(this.c);
                        Ya ya3 = this.c;
                        C8255OooO0o0.OooOO0(ya3);
                        ya3.b();
                        R4 r4 = this.a;
                        if (r4 != null) {
                            Ya ya4 = this.c;
                            C8255OooO0o0.OooOO0(ya4);
                            r4.f4415b.remove(ya4);
                            r4.a();
                            this.c = null;
                        } else {
                            C8255OooO0o0.Ooooo00("orientationHandler");
                            throw null;
                        }
                    } catch (Exception unused) {
                    }
                }
            } else if (102 == i2) {
                P4 p4 = this.f4325b;
                if (p4 != null) {
                    R4 r42 = this.a;
                    if (r42 != null) {
                        r42.f4415b.remove(p4);
                        r42.a();
                        P p = p4.c;
                        if (p != null) {
                            p.b();
                        }
                        RelativeLayout relativeLayout = p4.d;
                        if (relativeLayout != null) {
                            relativeLayout.removeAllViews();
                        }
                        Q3 q3 = p4.e;
                        if (q3 != null) {
                            Y3 y3 = q3.c;
                            if (y3 != null) {
                                y3.destroy();
                            }
                            q3.c = null;
                            q3.d = null;
                            q3.e = null;
                            Pd pd = q3.g;
                            if (pd != null) {
                                pd.a();
                            }
                            q3.removeAllViews();
                        }
                        p4.a.clear();
                        p4.f4403b = null;
                        p4.c = null;
                        p4.d = null;
                        p4.e = null;
                    } else {
                        C8255OooO0o0.Ooooo00("orientationHandler");
                        throw null;
                    }
                }
                this.f4325b = null;
            }
        } else {
            int i3 = this.d;
            if (100 != i3 && 102 == i3) {
                P4 p42 = this.f4325b;
                if (p42 != null) {
                    R4 r43 = this.a;
                    if (r43 != null) {
                        r43.f4415b.remove(p42);
                        r43.a();
                        P p2 = p42.c;
                        if (p2 != null) {
                            p2.b();
                        }
                        RelativeLayout relativeLayout2 = p42.d;
                        if (relativeLayout2 != null) {
                            relativeLayout2.removeAllViews();
                        }
                        Q3 q32 = p42.e;
                        if (q32 != null) {
                            Y3 y32 = q32.c;
                            if (y32 != null) {
                                y32.destroy();
                            }
                            q32.c = null;
                            q32.d = null;
                            q32.e = null;
                            Pd pd2 = q32.g;
                            if (pd2 != null) {
                                pd2.a();
                            }
                            q32.removeAllViews();
                        }
                        p42.a.clear();
                        p42.f4403b = null;
                        p42.c = null;
                        p42.d = null;
                        p42.e = null;
                    } else {
                        C8255OooO0o0.Ooooo00("orientationHandler");
                        throw null;
                    }
                }
                this.f4325b = null;
            }
            if (!(100 != this.d || (ya = this.c) == null || (u3 = ya.o0) == null)) {
                U3.a(u3, 9, true, (String) null, 12);
            }
        }
        Pd pd3 = this.i;
        if (pd3 != null) {
            pd3.a();
        }
        super.onDestroy();
    }

    public final void onMultiWindowModeChanged(boolean z) {
        P4 p4;
        R4 r4;
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("InMobiAdActivity", "multiWindow mode - " + z);
        }
        super.onMultiWindowModeChanged(z);
        if (!z && (p4 = this.f4325b) != null) {
            C6066x xVar = p4.f4403b;
            K9 orientationProperties = (xVar == null || !(xVar instanceof Ya)) ? null : ((Ya) xVar).getOrientationProperties();
            if (orientationProperties != null && (r4 = this.a) != null) {
                r4.a(orientationProperties);
            }
        }
    }

    public final void onNewIntent(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("InMobiAdActivity", "onNewIntent");
        }
        super.onNewIntent(intent);
        this.f = false;
        this.c = null;
        setIntent(intent);
        P4 p4 = this.f4325b;
        if (p4 != null) {
            SparseArray sparseArray = k;
            C8255OooO0o0.OooOOO0(sparseArray, "adContainers");
            p4.a(intent, sparseArray);
            P p = p4.c;
            if (p != null) {
                p.g();
            }
        }
    }

    public final void onResume() {
        P4 p4;
        P p;
        C6052w fullScreenEventsListener;
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("InMobiAdActivity", d9.h.u0);
        }
        super.onResume();
        if (!this.e) {
            int i2 = this.d;
            if (100 == i2) {
                Ya ya = this.c;
                if (ya != null && (fullScreenEventsListener = ya.getFullScreenEventsListener()) != null) {
                    try {
                        if (!this.f) {
                            this.f = true;
                            fullScreenEventsListener.a(this.c);
                        }
                    } catch (Exception unused) {
                    }
                }
            } else if (102 == i2 && (p4 = this.f4325b) != null && (p = p4.c) != null) {
                p.c();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.inmobi.ads.rendering.InMobiAdActivity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onStart() {
        /*
            r5 = this;
            com.inmobi.media.f5 r0 = r5.h
            if (r0 == 0) goto L_0x000d
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r1 = "InMobiAdActivity"
            java.lang.String r2 = "onStart"
            r0.c(r1, r2)
        L_0x000d:
            super.onStart()
            com.inmobi.media.E3 r0 = com.inmobi.media.E3.a
            boolean r1 = r0.B()
            r2 = 0
            if (r1 == 0) goto L_0x0037
            android.window.OnBackInvokedCallback r1 = r5.j
            if (r1 != 0) goto L_0x0025
            oOOO0O0O.Oooo000.OooOo0 r1 = new oOOO0O0O.Oooo000.OooOo0
            r3 = 3
            r1.<init>(r5, r3)
            r5.j = r1
        L_0x0025:
            android.window.OnBackInvokedDispatcher r1 = r5.getOnBackInvokedDispatcher()
            android.window.OnBackInvokedCallback r3 = r5.j
            if (r3 == 0) goto L_0x0031
            r1.registerOnBackInvokedCallback(0, r3)
            goto L_0x0037
        L_0x0031:
            java.lang.String r0 = "backInvokedCallback"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r0)
            throw r2
        L_0x0037:
            boolean r1 = r5.e
            if (r1 != 0) goto L_0x0087
            int r1 = r5.d
            r3 = 102(0x66, float:1.43E-43)
            if (r3 != r1) goto L_0x0087
            com.inmobi.media.P4 r1 = r5.f4325b
            if (r1 == 0) goto L_0x0087
            com.inmobi.media.P r3 = r1.c
            if (r3 == 0) goto L_0x004c
            r3.g()
        L_0x004c:
            com.inmobi.media.x r3 = r1.f4403b
            if (r3 == 0) goto L_0x0087
            boolean r4 = r3 instanceof com.inmobi.media.Ya
            if (r4 != 0) goto L_0x0056
            r3 = 0
            goto L_0x005a
        L_0x0056:
            com.inmobi.media.Ya r3 = (com.inmobi.media.Ya) r3
            boolean r3 = r3.H0
        L_0x005a:
            r4 = 1
            if (r3 != r4) goto L_0x0087
            boolean r3 = r0.z()
            if (r3 != 0) goto L_0x0087
            boolean r0 = r0.F()
            if (r0 == 0) goto L_0x0087
            java.lang.ref.WeakReference r0 = r1.a
            java.lang.Object r0 = r0.get()
            boolean r1 = r0 instanceof com.inmobi.ads.rendering.InMobiAdActivity
            if (r1 == 0) goto L_0x0076
            r2 = r0
            com.inmobi.ads.rendering.InMobiAdActivity r2 = (com.inmobi.ads.rendering.InMobiAdActivity) r2
        L_0x0076:
            if (r2 == 0) goto L_0x0087
            android.view.Window r0 = r2.getWindow()
            if (r0 == 0) goto L_0x0087
            android.view.View r0 = r0.getDecorView()
            r1 = 5638(0x1606, float:7.9E-42)
            r0.setSystemUiVisibility(r1)
        L_0x0087:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.rendering.InMobiAdActivity.onStart():void");
    }

    public final void onStop() {
        P4 p4;
        P p;
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("InMobiAdActivity", "onStop");
        }
        super.onStop();
        if (E3.a.B() && this.j != null) {
            OnBackInvokedDispatcher OyIbF7L6XB = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.j;
            if (onBackInvokedCallback != null) {
                OyIbF7L6XB.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            } else {
                C8255OooO0o0.Ooooo00("backInvokedCallback");
                throw null;
            }
        }
        if (!this.e && (p4 = this.f4325b) != null && (p = p4.c) != null) {
            p.d();
        }
    }

    public final void a(RelativeLayout relativeLayout) {
        float f2 = N3.d().c;
        LinearLayout linearLayout = new LinearLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) (((float) 48) * f2));
        linearLayout.setOrientation(0);
        linearLayout.setId(65533);
        linearLayout.setWeightSum(100.0f);
        linearLayout.setBackgroundResource(17301658);
        linearLayout.setBackgroundColor(-7829368);
        relativeLayout.setBackgroundColor(-7829368);
        layoutParams.addRule(12);
        if (C6083y2.a((Context) this)) {
            Pd pd = this.i;
            if (pd != null) {
                pd.a();
            }
            this.i = new Pd(this, new T4(layoutParams), this.h);
        }
        relativeLayout.addView(linearLayout, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 25.0f;
        C6014t3 t3Var = new C6014t3(this, (byte) 2, this.h);
        t3Var.setOnTouchListener(new C6515HISPj7KHQ7(this, 0));
        linearLayout.addView(t3Var, layoutParams2);
        C6014t3 t3Var2 = new C6014t3(this, (byte) 3, this.h);
        t3Var2.setOnTouchListener(new C6515HISPj7KHQ7(this, 1));
        linearLayout.addView(t3Var2, layoutParams2);
        C6014t3 t3Var3 = new C6014t3(this, (byte) 4, this.h);
        t3Var3.setOnTouchListener(new C6515HISPj7KHQ7(this, 2));
        linearLayout.addView(t3Var3, layoutParams2);
        C6014t3 t3Var4 = new C6014t3(this, (byte) 6, this.h);
        t3Var4.setOnTouchListener(new C6515HISPj7KHQ7(this, 3));
        linearLayout.addView(t3Var4, layoutParams2);
    }

    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        super.onMultiWindowModeChanged(z, configuration);
        onMultiWindowModeChanged(z);
    }

    public static final boolean a(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        U3 u3;
        C8255OooO0o0.OooOOO0(inMobiAdActivity, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya = inMobiAdActivity.c;
            if (!(ya == null || (u3 = ya.o0) == null)) {
                U3.a(u3, 5, true, (String) null, 12);
            }
            inMobiAdActivity.e = true;
            inMobiAdActivity.finish();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public final void a() {
        U3 u3;
        P p;
        C5810f5 f5Var = this.h;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("InMobiAdActivity", "onBackPressed");
        }
        int i2 = this.d;
        if (i2 == 102) {
            C5810f5 f5Var2 = this.h;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).c("InMobiAdActivity", "back pressed on ad");
            }
            P4 p4 = this.f4325b;
            if (p4 != null && (p = p4.c) != null) {
                p.a();
            }
        } else if (i2 == 100) {
            C5810f5 f5Var3 = this.h;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).c("InMobiAdActivity", "back pressed in browser");
            }
            Ya ya = this.c;
            if (!(ya == null || (u3 = ya.o0) == null)) {
                U3.a(u3, 7, true, (String) null, 12);
            }
            this.e = true;
            finish();
        }
    }
}
