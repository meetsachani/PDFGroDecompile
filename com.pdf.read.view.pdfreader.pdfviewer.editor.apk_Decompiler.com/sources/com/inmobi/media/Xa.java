package com.inmobi.media;

import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;

public final class Xa extends Md {
    public final /* synthetic */ Ya a;

    public Xa(Ya ya) {
        this.a = ya;
    }

    public final boolean a() {
        return !C8024DxDJysLV5r.o0000oO0.equals(this.a.getViewState());
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.inmobi.media.I9 r7, com.inmobi.media.Od r8) {
        /*
            r6 = this;
            java.lang.String r0 = "orientation"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r1 = "finalInsets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)
            com.inmobi.media.Ya r1 = r6.a
            com.inmobi.media.f5 r2 = r1.i
            if (r2 == 0) goto L_0x001f
            java.lang.String r3 = com.inmobi.media.Ya.P0
            java.lang.String r4 = "TAG"
            java.lang.String r5 = "fireOnSafeAreaChanged "
            java.lang.String r4 = com.inmobi.media.Wa.a(r1, r3, r4, r5)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.c(r3, r4)
        L_0x001f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "window.imraid.broadcastEvent('onSafeAreaChange', "
            r2.<init>(r3)
            r3 = 0
            java.util.concurrent.ConcurrentHashMap r4 = r8.a     // Catch:{ Exception -> 0x003d }
            java.lang.Object r4 = r4.get(r7)     // Catch:{ Exception -> 0x003d }
            com.inmobi.media.Nd r4 = (com.inmobi.media.Nd) r4     // Catch:{ Exception -> 0x003d }
            if (r4 == 0) goto L_0x003d
            org.json.JSONObject r4 = r4.a()     // Catch:{ Exception -> 0x003d }
            int r5 = com.inmobi.media.J9.a((com.inmobi.media.I9) r7)     // Catch:{ Exception -> 0x003d }
            r4.put(r0, r5)     // Catch:{ Exception -> 0x003d }
            goto L_0x003e
        L_0x003d:
            r4 = r3
        L_0x003e:
            r2.append(r4)
            r0 = 41
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.b((java.lang.String) r0)
            com.inmobi.media.Ya r0 = r6.a
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap r8 = r8.a
            java.lang.Object r7 = r8.get(r7)
            com.inmobi.media.Nd r7 = (com.inmobi.media.Nd) r7
            if (r7 != 0) goto L_0x005e
            goto L_0x00c6
        L_0x005e:
            int r8 = r7.f4394b
            if (r8 != 0) goto L_0x0067
            int r8 = r7.c
            if (r8 != 0) goto L_0x0067
            goto L_0x00c6
        L_0x0067:
            r0.setCloseAssetArea(r7)
            com.inmobi.media.Nd r7 = r0.M0
            java.lang.String r8 = "insets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r8)
            android.view.View r8 = r0.getRootView()
            r1 = 65531(0xfffb, float:9.1828E-41)
            android.view.View r8 = r8.findViewById(r1)
            boolean r2 = r8 instanceof com.inmobi.media.C6014t3
            if (r2 == 0) goto L_0x0083
            com.inmobi.media.t3 r8 = (com.inmobi.media.C6014t3) r8
            goto L_0x0084
        L_0x0083:
            r8 = r3
        L_0x0084:
            if (r8 != 0) goto L_0x0087
            goto L_0x00c6
        L_0x0087:
            android.view.View r0 = r0.getRootView()
            android.view.View r0 = r0.findViewById(r1)
            boolean r1 = r0 instanceof com.inmobi.media.C6014t3
            if (r1 == 0) goto L_0x0096
            com.inmobi.media.t3 r0 = (com.inmobi.media.C6014t3) r0
            goto L_0x0097
        L_0x0096:
            r0 = r3
        L_0x0097:
            if (r0 != 0) goto L_0x009a
            goto L_0x00c6
        L_0x009a:
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r1 = r8 instanceof android.widget.RelativeLayout.LayoutParams
            if (r1 == 0) goto L_0x00a5
            android.widget.RelativeLayout$LayoutParams r8 = (android.widget.RelativeLayout.LayoutParams) r8
            goto L_0x00a6
        L_0x00a5:
            r8 = r3
        L_0x00a6:
            if (r8 != 0) goto L_0x00a9
            goto L_0x00c6
        L_0x00a9:
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            boolean r1 = r0 instanceof android.widget.RelativeLayout.LayoutParams
            if (r1 == 0) goto L_0x00b4
            r3 = r0
            android.widget.RelativeLayout$LayoutParams r3 = (android.widget.RelativeLayout.LayoutParams) r3
        L_0x00b4:
            if (r3 != 0) goto L_0x00b7
            goto L_0x00c6
        L_0x00b7:
            int r0 = r7.f4394b
            int r1 = r7.c
            r2 = 0
            r8.setMargins(r2, r0, r1, r2)
            int r8 = r7.f4394b
            int r7 = r7.c
            r3.setMargins(r2, r8, r7, r2)
        L_0x00c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Xa.a(com.inmobi.media.I9, com.inmobi.media.Od):void");
    }
}
