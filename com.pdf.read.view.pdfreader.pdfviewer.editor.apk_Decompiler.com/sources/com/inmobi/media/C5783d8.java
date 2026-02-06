package com.inmobi.media;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.inmobi.commons.core.configs.AdConfig;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.HISPj7KHQ7;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.d8  reason: case insensitive filesystem */
public final class C5783d8 {
    public final AdConfig a;

    /* renamed from: b  reason: collision with root package name */
    public final C6018t7 f4481b;
    public final P7 c;
    public final W7 d;
    public final V7 e;
    public final C5810f5 f;
    public final String g = "d8";
    public final Handler h = new Handler(Looper.getMainLooper());
    public final WeakReference i;
    public C5903l8 j;
    public int k;
    public final Z0 l;
    public final C5784d9 m;
    public boolean n;
    public Ya o;
    public X7 p;

    public C5783d8(Context context, AdConfig adConfig, C6018t7 t7Var, P7 p7, W7 w7, V7 v7, X7 x7, C5810f5 f5Var) {
        C5784d9 d9Var;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        C8255OooO0o0.OooOOO0(t7Var, "nativeAdContainer");
        C8255OooO0o0.OooOOO0(p7, "dataModel");
        C8255OooO0o0.OooOOO0(w7, "viewEventListener");
        C8255OooO0o0.OooOOO0(v7, "clickEventListener");
        C8255OooO0o0.OooOOO0(x7, "timerFinishListener");
        this.a = adConfig;
        this.f4481b = t7Var;
        this.c = p7;
        this.d = w7;
        this.e = v7;
        this.f = f5Var;
        this.i = new WeakReference(context);
        this.l = new Z0();
        HashMap hashMap = C5784d9.c;
        WeakReference weakReference = C5784d9.d;
        C5784d9 d9Var2 = weakReference != null ? (C5784d9) weakReference.get() : null;
        if (d9Var2 == null) {
            synchronized (C5784d9.class) {
                try {
                    WeakReference weakReference2 = C5784d9.d;
                    if (weakReference2 != null) {
                        d9Var = (C5784d9) weakReference2.get();
                        if (d9Var == null) {
                        }
                    }
                    d9Var = new C5784d9(context);
                    C5784d9.d = new WeakReference(d9Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            d9Var2 = d9Var;
        }
        this.m = d9Var2;
        this.p = x7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.ViewGroup a(android.view.ViewGroup r4, com.inmobi.media.H7 r5) {
        /*
            r3 = this;
            java.lang.String r0 = "parent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "root"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.ref.WeakReference r0 = r3.i
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x0023
            com.inmobi.media.d9 r1 = r3.m
            com.inmobi.commons.core.configs.AdConfig r2 = r3.a
            android.view.View r0 = r1.a((android.content.Context) r0, (com.inmobi.media.D7) r5, (com.inmobi.commons.core.configs.AdConfig) r2)
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L_0x0023
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x0024
        L_0x0023:
            r0 = 0
        L_0x0024:
            if (r0 != 0) goto L_0x0027
            goto L_0x0030
        L_0x0027:
            java.util.HashMap r1 = com.inmobi.media.C5784d9.c
            android.view.ViewGroup$LayoutParams r4 = com.inmobi.media.N8.a((com.inmobi.media.D7) r5, (android.view.ViewGroup) r4)
            r0.setLayoutParams(r4)
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5783d8.a(android.view.ViewGroup, com.inmobi.media.H7):android.view.ViewGroup");
    }

    public final void b(View view, D7 d7) {
        if (d7.f) {
            view.setOnClickListener(new HISPj7KHQ7(2, this, d7));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: com.inmobi.media.M8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v28, resolved type: com.inmobi.media.C8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v40, resolved type: com.inmobi.media.C8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: com.inmobi.media.M8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: com.inmobi.media.M8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: com.inmobi.media.k8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: com.inmobi.media.k8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v97, resolved type: com.inmobi.media.C8} */
    /* JADX WARNING: type inference failed for: r0v88 */
    /* JADX WARNING: type inference failed for: r0v89 */
    /* JADX WARNING: type inference failed for: r0v90 */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0116, code lost:
        if ("UNKNOWN".equals(r0.y) != false) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0125, code lost:
        if (r13.e == null) goto L_0x00b3;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0249  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x024e  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x02a9  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x02cc  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x03a9  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x0419  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x018f  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.ViewGroup b(android.view.ViewGroup r24, com.inmobi.media.H7 r25) {
        /*
            r23 = this;
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = 1
            r23.b((android.view.View) r24, (com.inmobi.media.D7) r25)
            r11 = 0
            r0 = r11
        L_0x000c:
            int r1 = r9.B
            if (r0 >= r1) goto L_0x042d
            java.util.ArrayList r1 = r9.A     // Catch:{ IndexOutOfBoundsException -> 0x0421 }
            int r12 = r0 + 1
            java.lang.Object r0 = r1.get(r0)     // Catch:{ IndexOutOfBoundsException -> 0x0421 }
            r13 = r0
            com.inmobi.media.D7 r13 = (com.inmobi.media.D7) r13     // Catch:{ IndexOutOfBoundsException -> 0x0421 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13)
            java.lang.String r0 = r13.c
            java.lang.String r1 = "CONTAINER"
            boolean r0 = r1.equals(r0)
            r1 = 0
            if (r0 == 0) goto L_0x00e5
            java.lang.String r0 = r13.f4341b
            java.lang.String r2 = "card_scrollable"
            boolean r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r0, r2, r10)
            if (r0 == 0) goto L_0x00b6
            java.lang.ref.WeakReference r0 = r7.i
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x0047
            com.inmobi.media.d9 r2 = r7.m
            com.inmobi.commons.core.configs.AdConfig r3 = r7.a
            android.view.View r0 = r2.a((android.content.Context) r0, (com.inmobi.media.D7) r13, (com.inmobi.commons.core.configs.AdConfig) r3)
            r14 = r0
            goto L_0x0048
        L_0x0047:
            r14 = r1
        L_0x0048:
            boolean r0 = r14 instanceof com.inmobi.media.C5888k8
            if (r0 == 0) goto L_0x00b3
            r15 = r14
            com.inmobi.media.k8 r15 = (com.inmobi.media.C5888k8) r15
            byte r0 = r15.getType()
            com.inmobi.media.P7 r2 = r7.c
            java.lang.String r3 = "dataModel"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            if (r0 != 0) goto L_0x0063
            com.inmobi.media.Q7 r0 = new com.inmobi.media.Q7
            r0.<init>(r2, r7)
        L_0x0061:
            r3 = r0
            goto L_0x0080
        L_0x0063:
            if (r0 != r10) goto L_0x007f
            com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter r0 = new com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter     // Catch:{ NoClassDefFoundError -> 0x006b }
            r0.<init>(r2, r7)     // Catch:{ NoClassDefFoundError -> 0x006b }
            goto L_0x0061
        L_0x006b:
            r0 = move-exception
            java.lang.String r2 = "InMobi"
            java.lang.String r3 = "Error rendering ad! RecyclerView not found. Please check if the recyclerview support library was included"
            com.inmobi.media.I6.a((byte) r10, (java.lang.String) r2, (java.lang.String) r3)
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r2 = new com.inmobi.media.d2
            r2.<init>(r0)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r2)
        L_0x007f:
            r3 = r1
        L_0x0080:
            r7.j = r3
            if (r3 == 0) goto L_0x00b3
            r2 = r13
            com.inmobi.media.H7 r2 = (com.inmobi.media.H7) r2
            int r4 = r7.k
            if (r4 != 0) goto L_0x0090
            r0 = 8388611(0x800003, float:1.1754948E-38)
        L_0x008e:
            r5 = r0
            goto L_0x009e
        L_0x0090:
            com.inmobi.media.P7 r0 = r7.c
            int r0 = r0.d()
            int r0 = r0 - r10
            if (r4 != r0) goto L_0x009d
            r0 = 8388613(0x800005, float:1.175495E-38)
            goto L_0x008e
        L_0x009d:
            r5 = r10
        L_0x009e:
            r1 = r15
            r6 = r23
            r1.a(r2, r3, r4, r5, r6)
            java.util.HashMap r0 = com.inmobi.media.C5784d9.c
            android.view.ViewGroup$LayoutParams r0 = com.inmobi.media.N8.a((com.inmobi.media.D7) r13, (android.view.ViewGroup) r8)
            r15.setLayoutParams(r0)
            r7.a((android.view.View) r14, (com.inmobi.media.D7) r13)
            r8.addView(r14)
        L_0x00b3:
            r1 = r7
            goto L_0x041b
        L_0x00b6:
            java.lang.ref.WeakReference r0 = r7.i
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x00c8
            com.inmobi.media.d9 r1 = r7.m
            com.inmobi.commons.core.configs.AdConfig r2 = r7.a
            android.view.View r1 = r1.a((android.content.Context) r0, (com.inmobi.media.D7) r13, (com.inmobi.commons.core.configs.AdConfig) r2)
        L_0x00c8:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L_0x00b3
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0 = r13
            com.inmobi.media.H7 r0 = (com.inmobi.media.H7) r0
            android.view.ViewGroup r0 = r7.b((android.view.ViewGroup) r1, (com.inmobi.media.H7) r0)
            java.util.HashMap r1 = com.inmobi.media.C5784d9.c
            android.view.ViewGroup$LayoutParams r1 = com.inmobi.media.N8.a((com.inmobi.media.D7) r13, (android.view.ViewGroup) r8)
            r0.setLayoutParams(r1)
            r7.a((android.view.View) r0, (com.inmobi.media.D7) r13)
            r8.addView(r0)
            goto L_0x00b3
        L_0x00e5:
            java.lang.String r0 = r13.c
            java.lang.String r2 = "WEBVIEW"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0119
            r0 = r13
            com.inmobi.media.f9 r0 = (com.inmobi.media.C5814f9) r0
            boolean r3 = r0.z
            if (r3 == 0) goto L_0x010e
            com.inmobi.media.Ya r3 = r7.o
            if (r3 == 0) goto L_0x010e
            android.view.ViewParent r0 = r3.getParent()
            boolean r4 = r0 instanceof android.view.ViewGroup
            if (r4 == 0) goto L_0x0105
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x0106
        L_0x0105:
            r0 = r1
        L_0x0106:
            if (r0 == 0) goto L_0x010b
            r0.removeView(r3)
        L_0x010b:
            r7.o = r1
            goto L_0x0129
        L_0x010e:
            java.lang.String r0 = r0.y
            java.lang.String r3 = "UNKNOWN"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0128
            goto L_0x00b3
        L_0x0119:
            java.lang.String r0 = r13.c
            java.lang.String r3 = "IMAGE"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0128
            java.lang.Object r0 = r13.e
            if (r0 != 0) goto L_0x0128
            goto L_0x00b3
        L_0x0128:
            r3 = r1
        L_0x0129:
            if (r3 != 0) goto L_0x013f
            java.lang.ref.WeakReference r0 = r7.i
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x013e
            com.inmobi.media.d9 r3 = r7.m
            com.inmobi.commons.core.configs.AdConfig r4 = r7.a
            android.view.View r3 = r3.a((android.content.Context) r0, (com.inmobi.media.D7) r13, (com.inmobi.commons.core.configs.AdConfig) r4)
            goto L_0x013f
        L_0x013e:
            r3 = r1
        L_0x013f:
            if (r3 == 0) goto L_0x00b3
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            int r4 = r13.n
            r5 = -1
            if (r4 == r5) goto L_0x0161
            r4 = 4
            r3.setVisibility(r4)
            android.os.Handler r4 = r7.h
            oOOO0O0O.o0oo0OOO.Oooo00o r6 = new oOOO0O0O.o0oo0OOO.Oooo00o
            r6.<init>(r11, r0)
            int r0 = r13.n
            int r0 = r0 * 1000
            long r14 = (long) r0
            r4.postDelayed(r6, r14)
        L_0x015e:
            r16 = r2
            goto L_0x0174
        L_0x0161:
            int r4 = r13.o
            if (r4 == r5) goto L_0x015e
            android.os.Handler r6 = r7.h
            oOOO0O0O.o0oo0OOO.Oooo00o r14 = new oOOO0O0O.o0oo0OOO.Oooo00o
            r14.<init>(r10, r0)
            int r4 = r4 * 1000
            r16 = r2
            long r1 = (long) r4
            r6.postDelayed(r14, r1)
        L_0x0174:
            java.util.HashMap r0 = com.inmobi.media.C5784d9.c
            android.view.ViewGroup$LayoutParams r0 = com.inmobi.media.N8.a((com.inmobi.media.D7) r13, (android.view.ViewGroup) r8)
            r3.setLayoutParams(r0)
            r7.a((android.view.View) r3, (com.inmobi.media.D7) r13)
            r8.addView(r3)
            java.lang.String r0 = r13.c
            java.lang.String r1 = "VIDEO"
            boolean r0 = r1.equals(r0)
            java.lang.String r2 = "TAG"
            if (r0 == 0) goto L_0x029a
            r0 = r13
            com.inmobi.media.C8 r0 = (com.inmobi.media.C8) r0
            r4 = r3
            com.inmobi.media.M8 r4 = (com.inmobi.media.M8) r4
            com.inmobi.media.L8 r4 = r4.getVideoView()
            com.inmobi.media.H7 r6 = r0.r
            boolean r14 = r6 instanceof com.inmobi.media.H7
            if (r14 == 0) goto L_0x01a0
            goto L_0x01a1
        L_0x01a0:
            r6 = 0
        L_0x01a1:
            long r17 = java.lang.System.currentTimeMillis()
            if (r6 == 0) goto L_0x01b6
            long r10 = r6.y
            r19 = 0
            int r19 = (r19 > r10 ? 1 : (r19 == r10 ? 0 : -1))
            if (r19 == 0) goto L_0x01b0
            goto L_0x01b2
        L_0x01b0:
            r10 = r17
        L_0x01b2:
            r6.y = r10
            r6 = 0
            goto L_0x01b7
        L_0x01b6:
            r6 = r11
        L_0x01b7:
            r4.setClickable(r6)
            r10 = 2147483647(0x7fffffff, float:NaN)
            r4.setId(r10)
            r4.e = r6
            r4.f = r6
            java.lang.Object r10 = r0.e
            boolean r11 = r10 instanceof com.inmobi.media.C5893kd
            if (r11 == 0) goto L_0x01cd
            com.inmobi.media.kd r10 = (com.inmobi.media.C5893kd) r10
            goto L_0x01ce
        L_0x01cd:
            r10 = 0
        L_0x01ce:
            if (r10 == 0) goto L_0x01d8
            com.inmobi.media.jd r10 = (com.inmobi.media.C5878jd) r10
            java.lang.String r10 = r10.b()
            if (r10 != 0) goto L_0x01da
        L_0x01d8:
            java.lang.String r10 = ""
        L_0x01da:
            android.net.Uri r10 = android.net.Uri.parse(r10)
            r4.a = r10
            java.util.HashMap r11 = r0.t
            java.lang.String r6 = "placementType"
            java.lang.Object r6 = r11.get(r6)
            java.lang.String r11 = "null cannot be cast to non-null type kotlin.Byte"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r11)
            java.lang.Byte r6 = (java.lang.Byte) r6
            byte r6 = r6.byteValue()
            r11 = 1
            if (r11 != r6) goto L_0x01fc
            com.inmobi.media.g8 r6 = new com.inmobi.media.g8
            r6.<init>()
            goto L_0x0202
        L_0x01fc:
            java.lang.Object r6 = com.inmobi.media.C5828g8.d
            com.inmobi.media.g8 r6 = com.inmobi.media.C5813f8.a()
        L_0x0202:
            r4.c = r6
            int r11 = r4.d
            if (r11 == 0) goto L_0x020c
            r6.setAudioSessionId(r11)
            goto L_0x0212
        L_0x020c:
            int r6 = r6.getAudioSessionId()
            r4.d = r6
        L_0x0212:
            com.inmobi.media.g8 r6 = r4.c     // Catch:{ IOException -> 0x0242 }
            if (r6 == 0) goto L_0x0227
            android.content.Context r11 = r4.getContext()     // Catch:{ IOException -> 0x0225 }
            android.content.Context r11 = r11.getApplicationContext()     // Catch:{ IOException -> 0x0225 }
            r15 = 0
            r6.setDataSource(r11, r10, r15)     // Catch:{ IOException -> 0x0223 }
            goto L_0x0228
        L_0x0223:
            r6 = 1
            goto L_0x0244
        L_0x0225:
            r15 = 0
            goto L_0x0223
        L_0x0227:
            r15 = 0
        L_0x0228:
            r4.setTag(r0)
            com.inmobi.media.I8 r6 = new com.inmobi.media.I8
            r6.<init>(r4)
            r4.m = r6
            com.inmobi.media.K8 r6 = r4.B
            r4.setSurfaceTextureListener(r6)
            r6 = 1
            r4.setFocusable(r6)
            r4.setFocusableInTouchMode(r6)
            r4.requestFocus()
            goto L_0x0250
        L_0x0242:
            r6 = 1
            r15 = 0
        L_0x0244:
            com.inmobi.media.g8 r10 = r4.c
            if (r10 != 0) goto L_0x0249
            goto L_0x024b
        L_0x0249:
            r10.a = r5
        L_0x024b:
            if (r10 != 0) goto L_0x024e
            goto L_0x0250
        L_0x024e:
            r10.f4500b = r5
        L_0x0250:
            com.inmobi.media.D7 r10 = r0.w
            boolean r11 = r10 instanceof com.inmobi.media.C8
            if (r11 == 0) goto L_0x025b
            com.inmobi.media.C8 r10 = (com.inmobi.media.C8) r10
            r0.a((com.inmobi.media.C8) r10)
        L_0x025b:
            com.inmobi.media.Z7 r10 = new com.inmobi.media.Z7
            r10.<init>(r7, r0)
            r4.setQuartileCompletedListener(r10)
            com.inmobi.media.a8 r10 = new com.inmobi.media.a8
            r10.<init>(r7, r0)
            r4.setPlaybackEventListener(r10)
            com.inmobi.media.b8 r10 = new com.inmobi.media.b8
            r10.<init>(r7, r0)
            r4.setMediaErrorListener(r10)
            com.inmobi.media.t7 r10 = r7.f4481b
            boolean r11 = r10.t
            if (r11 != 0) goto L_0x029c
            boolean r11 = r10 instanceof com.inmobi.media.A8
            if (r11 == 0) goto L_0x029c
            com.inmobi.media.A8 r10 = (com.inmobi.media.A8) r10     // Catch:{ Exception -> 0x0283 }
            r10.b(r0, r4)     // Catch:{ Exception -> 0x0283 }
            goto L_0x029c
        L_0x0283:
            r0 = move-exception
            com.inmobi.media.f5 r4 = r7.f
            if (r4 == 0) goto L_0x029c
            java.lang.String r10 = r7.g
            java.lang.String r11 = "SDK encountered unexpected error in handling the onVideoViewCreated event; "
            java.lang.StringBuilder r11 = com.inmobi.media.C5871j6.a(r10, r2, r11)
            java.lang.String r0 = com.inmobi.media.Ed.a(r0, r11)
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            r4.b(r10, r0)
            goto L_0x029c
        L_0x029a:
            r6 = r10
            r15 = 0
        L_0x029c:
            r7.b((android.view.View) r3, (com.inmobi.media.D7) r13)
            java.lang.String r0 = r13.c
            java.lang.String r4 = "TIMER"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x02c4
            java.lang.String r0 = "timerView"
            r3.setTag(r0)
            boolean r0 = r13 instanceof com.inmobi.media.C5978q8
            if (r0 == 0) goto L_0x02c4
            boolean r0 = r3 instanceof com.inmobi.media.C6019t8
            if (r0 == 0) goto L_0x02c4
            r0 = r13
            com.inmobi.media.q8 r0 = (com.inmobi.media.C5978q8) r0
            r4 = r3
            com.inmobi.media.t8 r4 = (com.inmobi.media.C6019t8) r4
            com.inmobi.media.c8 r10 = new com.inmobi.media.c8
            r10.<init>(r7, r0)
            r4.setTimerEventsListener(r10)
        L_0x02c4:
            java.lang.String r0 = r13.c
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x039b
            boolean r0 = r3 instanceof com.inmobi.media.M8
            if (r0 == 0) goto L_0x02d5
            r0 = r3
            com.inmobi.media.M8 r0 = (com.inmobi.media.M8) r0
            r1 = r0
            goto L_0x02d6
        L_0x02d5:
            r1 = r15
        L_0x02d6:
            if (r1 == 0) goto L_0x039b
            com.inmobi.media.L8 r0 = r1.getVideoView()
            java.lang.Object r0 = r0.getTag()
            boolean r4 = r0 instanceof com.inmobi.media.C8
            if (r4 == 0) goto L_0x02e7
            com.inmobi.media.C8 r0 = (com.inmobi.media.C8) r0
            goto L_0x02e8
        L_0x02e7:
            r0 = r15
        L_0x02e8:
            if (r0 == 0) goto L_0x039b
            com.inmobi.media.kd r4 = r0.d()     // Catch:{ Exception -> 0x02f8 }
            if (r4 == 0) goto L_0x02fb
            com.inmobi.media.jd r4 = (com.inmobi.media.C5878jd) r4     // Catch:{ Exception -> 0x02f8 }
            java.lang.String r4 = r4.b()     // Catch:{ Exception -> 0x02f8 }
            r15 = r4
            goto L_0x02fb
        L_0x02f8:
            r0 = move-exception
            goto L_0x0376
        L_0x02fb:
            android.media.MediaMetadataRetriever r4 = new android.media.MediaMetadataRetriever     // Catch:{ Exception -> 0x02f8 }
            r4.<init>()     // Catch:{ Exception -> 0x02f8 }
            r4.setDataSource(r15)     // Catch:{ Exception -> 0x02f8 }
            r10 = 18
            java.lang.String r10 = r4.extractMetadata(r10)     // Catch:{ Exception -> 0x02f8 }
            r11 = 19
            java.lang.String r11 = r4.extractMetadata(r11)     // Catch:{ Exception -> 0x02f8 }
            if (r10 == 0) goto L_0x0316
            int r10 = java.lang.Integer.parseInt(r10)     // Catch:{ Exception -> 0x02f8 }
            goto L_0x0317
        L_0x0316:
            r10 = 0
        L_0x0317:
            if (r11 == 0) goto L_0x031e
            int r11 = java.lang.Integer.parseInt(r11)     // Catch:{ Exception -> 0x02f8 }
            goto L_0x031f
        L_0x031e:
            r11 = 0
        L_0x031f:
            r4.release()     // Catch:{ Exception -> 0x02f8 }
            com.inmobi.media.E7 r0 = r0.d     // Catch:{ Exception -> 0x02f8 }
            android.graphics.Point r0 = r0.a     // Catch:{ Exception -> 0x02f8 }
            java.util.HashMap r4 = com.inmobi.media.C5784d9.c     // Catch:{ Exception -> 0x02f8 }
            int r4 = r0.x     // Catch:{ Exception -> 0x02f8 }
            int r4 = com.inmobi.media.N8.a((int) r4)     // Catch:{ Exception -> 0x02f8 }
            double r14 = (double) r4     // Catch:{ Exception -> 0x02f8 }
            int r4 = r0.y     // Catch:{ Exception -> 0x02f8 }
            int r4 = com.inmobi.media.N8.a((int) r4)     // Catch:{ Exception -> 0x02f8 }
            double r6 = (double) r4     // Catch:{ Exception -> 0x02f8 }
            double r14 = r14 / r6
            double r6 = (double) r10     // Catch:{ Exception -> 0x02f8 }
            double r10 = (double) r11     // Catch:{ Exception -> 0x02f8 }
            double r19 = r6 / r10
            int r4 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r4 <= 0) goto L_0x0356
            int r4 = r0.y     // Catch:{ Exception -> 0x02f8 }
            int r4 = com.inmobi.media.N8.a((int) r4)     // Catch:{ Exception -> 0x02f8 }
            r19 = r6
            double r5 = (double) r4     // Catch:{ Exception -> 0x02f8 }
            double r5 = r5 * r14
            double r5 = r5 / r10
            double r5 = r5 * r19
            int r0 = r0.y     // Catch:{ Exception -> 0x02f8 }
            int r0 = com.inmobi.media.N8.a((int) r0)     // Catch:{ Exception -> 0x02f8 }
            double r10 = (double) r0     // Catch:{ Exception -> 0x02f8 }
            goto L_0x036e
        L_0x0356:
            r19 = r6
            int r4 = r0.x     // Catch:{ Exception -> 0x02f8 }
            int r4 = com.inmobi.media.N8.a((int) r4)     // Catch:{ Exception -> 0x02f8 }
            double r5 = (double) r4     // Catch:{ Exception -> 0x02f8 }
            int r0 = r0.x     // Catch:{ Exception -> 0x02f8 }
            int r0 = com.inmobi.media.N8.a((int) r0)     // Catch:{ Exception -> 0x02f8 }
            r21 = r5
            double r4 = (double) r0     // Catch:{ Exception -> 0x02f8 }
            double r4 = r4 * r14
            double r4 = r4 / r19
            double r10 = r10 * r4
            r5 = r21
        L_0x036e:
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams     // Catch:{ Exception -> 0x02f8 }
            int r4 = (int) r5     // Catch:{ Exception -> 0x02f8 }
            int r5 = (int) r10     // Catch:{ Exception -> 0x02f8 }
            r0.<init>(r4, r5)     // Catch:{ Exception -> 0x02f8 }
            goto L_0x038f
        L_0x0376:
            java.lang.String r4 = r1.a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            r5 = -1
            r4.<init>(r5, r5)
            com.inmobi.media.w5 r5 = com.inmobi.media.C6058w5.a
            java.lang.String r5 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r5)
            com.inmobi.media.g6 r5 = com.inmobi.media.C6058w5.d
            r5.a((com.inmobi.media.C5777d2) r0)
            r0 = r4
        L_0x038f:
            r4 = 13
            r0.addRule(r4)
            com.inmobi.media.L8 r1 = r1.getVideoView()
            r1.setLayoutParams(r0)
        L_0x039b:
            java.lang.String r0 = r13.c
            r1 = r16
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0419
            boolean r0 = r3 instanceof com.inmobi.media.Ya
            if (r0 == 0) goto L_0x0419
            com.inmobi.media.Ya r3 = (com.inmobi.media.Ya) r3
            boolean r0 = r13 instanceof com.inmobi.media.C5814f9
            if (r0 == 0) goto L_0x03b7
            r1 = r13
            com.inmobi.media.f9 r1 = (com.inmobi.media.C5814f9) r1
            boolean r1 = r1.x
            r3.setScrollable(r1)
        L_0x03b7:
            r1 = r23
            com.inmobi.media.t7 r4 = r1.f4481b
            com.inmobi.media.t7 r4 = r4.v
            r3.setReferenceContainer(r4)
            com.inmobi.media.t7 r4 = r1.f4481b
            com.inmobi.media.s7 r5 = r4.L
            if (r5 != 0) goto L_0x03cd
            com.inmobi.media.s7 r5 = new com.inmobi.media.s7
            r5.<init>(r4)
            r4.L = r5
        L_0x03cd:
            r3.setRenderViewEventListener(r5)
            com.inmobi.media.t7 r4 = r1.f4481b
            long r4 = r4.e
            r3.setPlacementId(r4)
            com.inmobi.media.t7 r4 = r1.f4481b
            boolean r4 = r4.f
            r3.setAllowAutoRedirection(r4)
            com.inmobi.media.t7 r4 = r1.f4481b
            java.lang.String r4 = r4.getCreativeId()
            r3.setCreativeId(r4)
            com.inmobi.media.t7 r4 = r1.f4481b
            java.lang.String r4 = r4.getImpressionId()
            r3.setImpressionId(r4)
            if (r0 == 0) goto L_0x041b
            com.inmobi.media.f9 r13 = (com.inmobi.media.C5814f9) r13
            boolean r0 = r13.z
            if (r0 == 0) goto L_0x041b
            com.inmobi.media.t7 r0 = r1.f4481b
            com.inmobi.media.f5 r4 = r0.j
            if (r4 == 0) goto L_0x040a
            java.lang.String r5 = r0.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r2)
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            java.lang.String r2 = "setHTMLTrackedView"
            r4.c(r5, r2)
        L_0x040a:
            byte r2 = r0.K
            if (r2 != 0) goto L_0x041b
            com.inmobi.media.Ya r2 = r0.I
            if (r2 != 0) goto L_0x041b
            com.inmobi.media.Ya r2 = r0.H
            if (r2 != 0) goto L_0x041b
            r0.I = r3
            goto L_0x041b
        L_0x0419:
            r1 = r23
        L_0x041b:
            r7 = r1
            r0 = r12
            r10 = 1
            r11 = 0
            goto L_0x000c
        L_0x0421:
            r0 = move-exception
            r1 = r7
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r0 = r0.getMessage()
            r2.<init>(r0)
            throw r2
        L_0x042d:
            r1 = r7
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5783d8.b(android.view.ViewGroup, com.inmobi.media.H7):android.view.ViewGroup");
    }

    public final C5873j8 a(C5873j8 j8Var, ViewGroup viewGroup, Ya ya) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        this.o = ya;
        C5873j8 a2 = a(j8Var, viewGroup);
        this.h.post(new C3429HISPj7KHQ7(this, 24, a2, viewGroup));
        return a2;
    }

    public static final void a(C5783d8 d8Var, C5873j8 j8Var, ViewGroup viewGroup) {
        C8255OooO0o0.OooOOO0(d8Var, "this$0");
        C8255OooO0o0.OooOOO0(viewGroup, "$parent");
        if (!d8Var.n) {
            H7 h7 = d8Var.c.e;
            if (j8Var != null && h7 != null) {
                d8Var.b((ViewGroup) j8Var, h7);
            }
        }
    }

    public final C5873j8 a(C5873j8 j8Var, ViewGroup viewGroup) {
        C5873j8 j8Var2;
        H7 h7 = this.c.e;
        if (j8Var == null) {
            Context context = (Context) this.i.get();
            if (!(context == null || h7 == null)) {
                View a2 = this.m.a(context, (D7) h7, this.a);
                if (a2 instanceof C5873j8) {
                    j8Var2 = (C5873j8) a2;
                }
            }
            j8Var2 = null;
        } else {
            j8Var2 = j8Var;
        }
        if (!(j8Var2 == null || j8Var == null)) {
            ViewParent parent = j8Var2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(j8Var2);
            }
            C5784d9 d9Var = this.m;
            d9Var.getClass();
            for (int childCount = j8Var2.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = j8Var2.getChildAt(childCount);
                j8Var2.removeViewAt(childCount);
                C8255OooO0o0.OooOO0(childAt);
                d9Var.a(childAt);
            }
            if (h7 != null) {
                HashMap hashMap = C5784d9.c;
                N8.a((View) j8Var2, h7.d);
            }
        }
        if (h7 != null) {
            C5784d9 d9Var2 = this.m;
            int i2 = h7.d.a.x;
            d9Var2.getClass();
            C5784d9.g = i2;
        }
        if (!(j8Var2 == null || h7 == null)) {
            HashMap hashMap2 = C5784d9.c;
            j8Var2.setLayoutParams(N8.a((D7) h7, viewGroup));
        }
        return j8Var2;
    }

    public final void a(View view, D7 d7) {
        boolean z = false;
        Z0 z0 = this.l;
        z0.getClass();
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(d7, "nativeAsset");
        ArrayList arrayList = new ArrayList();
        try {
            HashMap hashMap = C5784d9.c;
            float a2 = (float) N8.a(d7.d.c.x);
            float a3 = (float) N8.a(d7.d.d.x);
            if (a2 != a3) {
                arrayList.add(Z0.a(Z0.a(view, a2, a3), d7));
            }
            float a4 = (float) N8.a(d7.d.c.y);
            float a5 = (float) N8.a(d7.d.d.y);
            if (a4 != a5) {
                arrayList.add(Z0.a(Z0.b(view, a4, a5), d7));
            }
            float a6 = (float) N8.a(d7.d.a.x);
            float a7 = (float) N8.a(d7.d.f4346b.x);
            if (a6 != a7) {
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", new float[]{a7 / a6});
                C8255OooO0o0.OooOO0o(ofFloat, "ofFloat(...)");
                arrayList.add(Z0.a(ofFloat, d7));
            }
            float a8 = (float) N8.a(d7.d.a.y);
            float a9 = (float) N8.a(d7.d.f4346b.y);
            if (a8 != a9) {
                view.setPivotX(0.0f);
                view.setPivotY(0.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{a9 / a8});
                C8255OooO0o0.OooOO0o(ofFloat2, "ofFloat(...)");
                arrayList.add(Z0.a(ofFloat2, d7));
            }
        } catch (Exception unused) {
            C8255OooO0o0.OooOO0o(z0.a, "TAG");
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        Iterator it2 = d7.s.iterator();
        while (true) {
            if (it2.hasNext()) {
                if ("creativeView".equals(((C6033u8) it2.next()).f4576b)) {
                    z = true;
                    break;
                }
            } else {
                break;
            }
        }
        if (arrayList != null || z) {
            view.addOnAttachStateChangeListener(new Y7(this, arrayList, d7));
        }
    }

    public static final void a(WeakReference weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "$childViewRef");
        View view = (View) weakReference.get();
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public static final void a(C5783d8 d8Var, D7 d7, View view) {
        C8255OooO0o0.OooOOO0(d8Var, "this$0");
        C8255OooO0o0.OooOOO0(d7, "$asset");
        V7 v7 = d8Var.e;
        C8255OooO0o0.OooOO0(view);
        X7 x7 = v7.a;
        if (!x7.a) {
            x7.f4440b.a(view, d7);
            v7.a.f4440b.a(d7, false);
        }
    }

    public static final void b(WeakReference weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "$childViewRef");
        View view = (View) weakReference.get();
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
