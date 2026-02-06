package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewParent;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o000ooo0.C1827HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

public final class A8 extends C6018t7 {
    public final String U;
    public final String V;
    public final C5810f5 W;
    public final String X = "A8";
    public final String Y = "InMobi";
    public WeakReference Z;
    public final C6103z8 a0 = new C6103z8(this);
    public final C6089y8 b0 = new C6089y8(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A8(Context context, byte b2, P7 p7, String str, Set set, AdConfig adConfig, long j, boolean z, String str2, Z2 z2, C6031u6 u6Var, C5810f5 f5Var) {
        super(context, b2, p7, str, set, adConfig, j, z, str2, z2, u6Var, f5Var);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(p7, "dataModel");
        C8255OooO0o0.OooOOO0(str, "impressionId");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        C8255OooO0o0.OooOOO0(str2, "creativeId");
        this.U = str;
        this.V = str2;
        this.W = f5Var;
    }

    public final void a(View view, boolean z) {
        L8 l8 = (L8) view.findViewById(Integer.MAX_VALUE);
        if (l8 != null) {
            Object tag = l8.getTag();
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (c8 != null) {
                new Handler(Looper.getMainLooper()).post(new C1827HISPj7KHQ7((Object) c8, z, (Object) this, (Object) l8, 9));
            }
        }
    }

    public final void b(View view) {
        if (!this.r && !this.t && (view instanceof L8)) {
            this.r = true;
            Z2 z2 = this.h;
            if (z2 != null) {
                z2.a();
            }
            Object tag = ((L8) view).getTag();
            if (tag instanceof C8) {
                C8255OooO0o0.OooOO0o(this.X, "TAG");
                C8 c8 = (C8) tag;
                Object obj = c8.t.get("didImpressionFire");
                if (!C8255OooO0o0.OooO0o(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                    ArrayList arrayList = c8.s;
                    HashMap j = j(c8);
                    Iterator it2 = arrayList.iterator();
                    List<String> list = null;
                    while (it2.hasNext()) {
                        C6033u8 u8Var = (C6033u8) it2.next();
                        if ("VideoImpression".equals(u8Var.f4576b)) {
                            if (C8337OooOOo0.o0ooOOo(u8Var.d, "http", false)) {
                                D7.a(u8Var, j, (C5902l7) null, this.W);
                            }
                            HashMap hashMap = u8Var.e;
                            Object obj2 = hashMap != null ? hashMap.get("referencedEvents") : null;
                            list = obj2 instanceof List ? (List) obj2 : null;
                            if (list != null) {
                                for (String a : list) {
                                    c8.a(a, j, (C5902l7) null, this.W);
                                }
                            }
                        }
                    }
                    if (list == null || list.isEmpty()) {
                        c8.a("start", j, (C5902l7) null, this.W);
                        c8.a("Impression", j, this.O, this.W);
                    }
                    H7 h7 = this.f4569b.e;
                    if (h7 != null) {
                        h7.a("Impression", j(c8), this.O, this.W);
                    }
                    c8.t.put("didImpressionFire", Boolean.TRUE);
                    C5908ld ldVar = this.p;
                    if (ldVar != null) {
                        ldVar.a((byte) 0);
                    }
                    O0 o0 = this.w;
                    if (o0 != null) {
                        o0.f();
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: com.inmobi.media.M8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: com.inmobi.media.C8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: com.inmobi.media.M8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v13, resolved type: com.inmobi.media.M8} */
    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v4, types: [com.inmobi.media.D7] */
    /* JADX WARNING: type inference failed for: r8v16 */
    /* JADX WARNING: type inference failed for: r8v17 */
    /* JADX WARNING: type inference failed for: r8v18 */
    /* JADX WARNING: type inference failed for: r8v19 */
    /* JADX WARNING: type inference failed for: r8v20 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.inmobi.media.D7 r13) {
        /*
            r12 = this;
            java.lang.String r0 = "shouldAutoPlay"
            java.lang.String r1 = "SDK encountered unexpected error in handling the onVideoRequestedFullScreen event; "
            java.lang.String r2 = "Action 3 not valid for asset of type: "
            java.lang.String r3 = "asset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r3)
            byte r3 = r13.k
            if (r3 == 0) goto L_0x02ca
            java.lang.String r4 = "VIDEO"
            r5 = 1
            r6 = 2
            java.lang.String r7 = "event"
            r8 = 0
            java.lang.String r9 = "TAG"
            java.lang.String r10 = "Action 2 not valid for asset of type: "
            if (r3 != r6) goto L_0x009c
            byte r0 = r12.a     // Catch:{ Exception -> 0x0048 }
            if (r5 != r0) goto L_0x006b
            super.c((com.inmobi.media.D7) r13)     // Catch:{ Exception -> 0x0048 }
            java.lang.String r0 = r13.c     // Catch:{ Exception -> 0x0048 }
            boolean r0 = r4.equals(r0)     // Catch:{ Exception -> 0x0048 }
            if (r0 != 0) goto L_0x004b
            com.inmobi.media.f5 r0 = r12.W     // Catch:{ Exception -> 0x0048 }
            if (r0 == 0) goto L_0x004a
            java.lang.String r1 = r12.X     // Catch:{ Exception -> 0x0048 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r9)     // Catch:{ Exception -> 0x0048 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0048 }
            r2.<init>(r10)     // Catch:{ Exception -> 0x0048 }
            java.lang.String r3 = r13.c     // Catch:{ Exception -> 0x0048 }
            r2.append(r3)     // Catch:{ Exception -> 0x0048 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0048 }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x0048 }
            r0.b(r1, r2)     // Catch:{ Exception -> 0x0048 }
            goto L_0x004a
        L_0x0048:
            r0 = move-exception
            goto L_0x0077
        L_0x004a:
            return
        L_0x004b:
            android.view.View r0 = r12.getVideoContainerView()     // Catch:{ Exception -> 0x0048 }
            boolean r1 = r0 instanceof com.inmobi.media.M8     // Catch:{ Exception -> 0x0048 }
            if (r1 == 0) goto L_0x0056
            r8 = r0
            com.inmobi.media.M8 r8 = (com.inmobi.media.M8) r8     // Catch:{ Exception -> 0x0048 }
        L_0x0056:
            if (r8 == 0) goto L_0x0066
            com.inmobi.media.L8 r0 = r8.getVideoView()     // Catch:{ Exception -> 0x0048 }
            r0.c()     // Catch:{ Exception -> 0x0048 }
            com.inmobi.media.L8 r0 = r8.getVideoView()     // Catch:{ Exception -> 0x0048 }
            r0.j()     // Catch:{ Exception -> 0x0048 }
        L_0x0066:
            r12.r()     // Catch:{ Exception -> 0x0048 }
            goto L_0x02ca
        L_0x006b:
            com.inmobi.media.O0 r0 = r12.w     // Catch:{ Exception -> 0x0048 }
            if (r0 == 0) goto L_0x0072
            r0.h()     // Catch:{ Exception -> 0x0048 }
        L_0x0072:
            r12.r()     // Catch:{ Exception -> 0x0048 }
            goto L_0x02ca
        L_0x0077:
            com.inmobi.media.f5 r1 = r12.W
            if (r1 == 0) goto L_0x008f
            java.lang.String r2 = r12.X
            java.lang.StringBuilder r3 = com.inmobi.media.C5871j6.a(r2, r9, r10)
            java.lang.String r13 = r13.c
            r3.append(r13)
            java.lang.String r13 = r3.toString()
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r2, r13)
        L_0x008f:
            com.inmobi.media.w5 r13 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r13 = com.inmobi.media.C5765c5.a(r0, r7)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r13)
            goto L_0x02ca
        L_0x009c:
            r11 = 3
            if (r3 != r11) goto L_0x0146
            java.lang.String r0 = r13.c     // Catch:{ Exception -> 0x00c4 }
            boolean r0 = r4.equals(r0)     // Catch:{ Exception -> 0x00c4 }
            if (r0 != 0) goto L_0x00c7
            com.inmobi.media.f5 r0 = r12.W     // Catch:{ Exception -> 0x00c4 }
            if (r0 == 0) goto L_0x00c6
            java.lang.String r1 = r12.X     // Catch:{ Exception -> 0x00c4 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r9)     // Catch:{ Exception -> 0x00c4 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00c4 }
            r3.<init>(r2)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r13 = r13.c     // Catch:{ Exception -> 0x00c4 }
            r3.append(r13)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r13 = r3.toString()     // Catch:{ Exception -> 0x00c4 }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x00c4 }
            r0.b(r1, r13)     // Catch:{ Exception -> 0x00c4 }
            goto L_0x00c6
        L_0x00c4:
            r13 = move-exception
            goto L_0x011d
        L_0x00c6:
            return
        L_0x00c7:
            com.inmobi.media.Ya r13 = r12.H     // Catch:{ Exception -> 0x00c4 }
            if (r13 == 0) goto L_0x00e0
            com.inmobi.media.f5 r0 = r13.i     // Catch:{ Exception -> 0x00c4 }
            if (r0 == 0) goto L_0x00db
            java.lang.String r1 = com.inmobi.media.Ya.P0     // Catch:{ Exception -> 0x00c4 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r9)     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r2 = "replayToInterActive"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x00c4 }
            r0.a(r1, r2)     // Catch:{ Exception -> 0x00c4 }
        L_0x00db:
            java.lang.String r0 = "window.imraid.broadcastEvent('replay');"
            r13.b((java.lang.String) r0)     // Catch:{ Exception -> 0x00c4 }
        L_0x00e0:
            android.view.View r13 = r12.g()     // Catch:{ Exception -> 0x00c4 }
            if (r13 == 0) goto L_0x0100
            com.inmobi.media.t8 r0 = com.inmobi.media.C6018t7.a((android.view.View) r13)     // Catch:{ Exception -> 0x00c4 }
            if (r0 == 0) goto L_0x00ef
            r0.d()     // Catch:{ Exception -> 0x00c4 }
        L_0x00ef:
            android.view.ViewParent r0 = r13.getParent()     // Catch:{ Exception -> 0x00c4 }
            boolean r1 = r0 instanceof android.view.ViewGroup     // Catch:{ Exception -> 0x00c4 }
            if (r1 == 0) goto L_0x00fa
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ Exception -> 0x00c4 }
            goto L_0x00fb
        L_0x00fa:
            r0 = r8
        L_0x00fb:
            if (r0 == 0) goto L_0x0100
            r0.removeView(r13)     // Catch:{ Exception -> 0x00c4 }
        L_0x0100:
            android.view.View r13 = r12.getVideoContainerView()     // Catch:{ Exception -> 0x00c4 }
            boolean r0 = r13 instanceof com.inmobi.media.M8     // Catch:{ Exception -> 0x00c4 }
            if (r0 == 0) goto L_0x010b
            r8 = r13
            com.inmobi.media.M8 r8 = (com.inmobi.media.M8) r8     // Catch:{ Exception -> 0x00c4 }
        L_0x010b:
            if (r8 == 0) goto L_0x02ca
            com.inmobi.media.L8 r13 = r8.getVideoView()     // Catch:{ Exception -> 0x00c4 }
            r13.k()     // Catch:{ Exception -> 0x00c4 }
            com.inmobi.media.L8 r13 = r8.getVideoView()     // Catch:{ Exception -> 0x00c4 }
            r13.start()     // Catch:{ Exception -> 0x00c4 }
            goto L_0x02ca
        L_0x011d:
            com.inmobi.media.f5 r0 = r12.W
            if (r0 == 0) goto L_0x0132
            java.lang.String r1 = r12.X
            java.lang.String r2 = "Encountered unexpected error in handling replay action on video: "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r1, r9, r2)
            java.lang.String r2 = com.inmobi.media.Ed.a(r13, r2)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r1, r2)
        L_0x0132:
            java.lang.String r0 = r12.Y
            java.lang.String r1 = "SDK encountered unexpected error in replaying video"
            com.inmobi.media.I6.a((byte) r6, (java.lang.String) r0, (java.lang.String) r1)
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r13 = com.inmobi.media.C5765c5.a(r13, r7)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r13)
            goto L_0x02ca
        L_0x0146:
            if (r3 != r5) goto L_0x014d
            super.c((com.inmobi.media.D7) r13)
            goto L_0x02ca
        L_0x014d:
            r2 = 4
            if (r3 != r2) goto L_0x01e8
            byte r13 = r12.a     // Catch:{ Exception -> 0x015f }
            if (r13 != 0) goto L_0x01ad
            android.view.View r13 = r12.getVideoContainerView()     // Catch:{ Exception -> 0x015f }
            boolean r0 = r13 instanceof com.inmobi.media.M8     // Catch:{ Exception -> 0x015f }
            if (r0 == 0) goto L_0x0161
            com.inmobi.media.M8 r13 = (com.inmobi.media.M8) r13     // Catch:{ Exception -> 0x015f }
            goto L_0x0162
        L_0x015f:
            r13 = move-exception
            goto L_0x01bf
        L_0x0161:
            r13 = r8
        L_0x0162:
            if (r13 == 0) goto L_0x02ca
            com.inmobi.media.L8 r13 = r13.getVideoView()     // Catch:{ Exception -> 0x015f }
            java.lang.Object r0 = r13.getTag()     // Catch:{ Exception -> 0x015f }
            boolean r2 = r0 instanceof com.inmobi.media.C8     // Catch:{ Exception -> 0x015f }
            if (r2 == 0) goto L_0x0173
            r8 = r0
            com.inmobi.media.C8 r8 = (com.inmobi.media.C8) r8     // Catch:{ Exception -> 0x015f }
        L_0x0173:
            int r0 = r13.getState()     // Catch:{ Exception -> 0x015f }
            if (r0 == r5) goto L_0x02ca
            if (r8 == 0) goto L_0x02ca
            r12.a((com.inmobi.media.C8) r8, (com.inmobi.media.L8) r13)     // Catch:{ Exception -> 0x0180 }
            goto L_0x02ca
        L_0x0180:
            r13 = move-exception
            com.inmobi.media.f5 r0 = r12.W     // Catch:{ Exception -> 0x015f }
            if (r0 == 0) goto L_0x019f
            java.lang.String r2 = r12.X     // Catch:{ Exception -> 0x015f }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r9)     // Catch:{ Exception -> 0x015f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x015f }
            r3.<init>(r1)     // Catch:{ Exception -> 0x015f }
            java.lang.String r1 = r13.getMessage()     // Catch:{ Exception -> 0x015f }
            r3.append(r1)     // Catch:{ Exception -> 0x015f }
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x015f }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x015f }
            r0.b(r2, r1)     // Catch:{ Exception -> 0x015f }
        L_0x019f:
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a     // Catch:{ Exception -> 0x015f }
            com.inmobi.media.d2 r0 = new com.inmobi.media.d2     // Catch:{ Exception -> 0x015f }
            r0.<init>(r13)     // Catch:{ Exception -> 0x015f }
            com.inmobi.media.g6 r13 = com.inmobi.media.C6058w5.d     // Catch:{ Exception -> 0x015f }
            r13.a((com.inmobi.media.C5777d2) r0)     // Catch:{ Exception -> 0x015f }
            goto L_0x02ca
        L_0x01ad:
            com.inmobi.media.f5 r13 = r12.W     // Catch:{ Exception -> 0x015f }
            if (r13 == 0) goto L_0x02ca
            java.lang.String r0 = r12.X     // Catch:{ Exception -> 0x015f }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)     // Catch:{ Exception -> 0x015f }
            java.lang.String r1 = "Invalid action! Online inline videos can be expanded to fullscreen!"
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13     // Catch:{ Exception -> 0x015f }
            r13.b(r0, r1)     // Catch:{ Exception -> 0x015f }
            goto L_0x02ca
        L_0x01bf:
            com.inmobi.media.f5 r0 = r12.W
            if (r0 == 0) goto L_0x01d4
            java.lang.String r1 = r12.X
            java.lang.String r2 = "Encountered unexpected error in handling fullscreen action on video: "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r1, r9, r2)
            java.lang.String r2 = com.inmobi.media.Ed.a(r13, r2)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r1, r2)
        L_0x01d4:
            java.lang.String r0 = r12.Y
            java.lang.String r1 = "SDK encountered unexpected error in expanding video to fullscreen"
            com.inmobi.media.I6.a((byte) r6, (java.lang.String) r0, (java.lang.String) r1)
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r13 = com.inmobi.media.C5765c5.a(r13, r7)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r13)
            goto L_0x02ca
        L_0x01e8:
            r1 = 5
            if (r3 != r1) goto L_0x024e
            android.view.View r13 = r12.getVideoContainerView()     // Catch:{ Exception -> 0x01f6 }
            boolean r1 = r13 instanceof com.inmobi.media.M8     // Catch:{ Exception -> 0x01f6 }
            if (r1 == 0) goto L_0x01f8
            com.inmobi.media.M8 r13 = (com.inmobi.media.M8) r13     // Catch:{ Exception -> 0x01f6 }
            goto L_0x01f9
        L_0x01f6:
            r13 = move-exception
            goto L_0x0225
        L_0x01f8:
            r13 = r8
        L_0x01f9:
            if (r13 == 0) goto L_0x02ca
            com.inmobi.media.L8 r1 = r13.getVideoView()     // Catch:{ Exception -> 0x01f6 }
            java.lang.Object r1 = r1.getTag()     // Catch:{ Exception -> 0x01f6 }
            boolean r2 = r1 instanceof com.inmobi.media.C8     // Catch:{ Exception -> 0x01f6 }
            if (r2 == 0) goto L_0x020a
            r8 = r1
            com.inmobi.media.C8 r8 = (com.inmobi.media.C8) r8     // Catch:{ Exception -> 0x01f6 }
        L_0x020a:
            if (r8 == 0) goto L_0x021c
            java.util.HashMap r1 = r8.t     // Catch:{ Exception -> 0x01f6 }
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x01f6 }
            r1.put(r0, r2)     // Catch:{ Exception -> 0x01f6 }
            com.inmobi.media.D7 r1 = r8.w     // Catch:{ Exception -> 0x01f6 }
            if (r1 == 0) goto L_0x021c
            java.util.HashMap r1 = r1.t     // Catch:{ Exception -> 0x01f6 }
            r1.put(r0, r2)     // Catch:{ Exception -> 0x01f6 }
        L_0x021c:
            com.inmobi.media.L8 r13 = r13.getVideoView()     // Catch:{ Exception -> 0x01f6 }
            r13.start()     // Catch:{ Exception -> 0x01f6 }
            goto L_0x02ca
        L_0x0225:
            com.inmobi.media.f5 r0 = r12.W
            if (r0 == 0) goto L_0x023a
            java.lang.String r1 = r12.X
            java.lang.String r2 = "Encountered unexpected error in handling play action on video: "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r1, r9, r2)
            java.lang.String r2 = com.inmobi.media.Ed.a(r13, r2)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r1, r2)
        L_0x023a:
            java.lang.String r0 = r12.Y
            java.lang.String r1 = "SDK encountered unexpected error in playing video"
            com.inmobi.media.I6.a((byte) r6, (java.lang.String) r0, (java.lang.String) r1)
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r13 = com.inmobi.media.C5765c5.a(r13, r7)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r13)
            goto L_0x02ca
        L_0x024e:
            byte r0 = r12.a     // Catch:{ Exception -> 0x027a }
            if (r5 != r0) goto L_0x029c
            super.c((com.inmobi.media.D7) r13)     // Catch:{ Exception -> 0x027a }
            java.lang.String r0 = r13.c     // Catch:{ Exception -> 0x027a }
            boolean r0 = r4.equals(r0)     // Catch:{ Exception -> 0x027a }
            if (r0 != 0) goto L_0x027d
            com.inmobi.media.f5 r0 = r12.W     // Catch:{ Exception -> 0x027a }
            if (r0 == 0) goto L_0x027c
            java.lang.String r1 = r12.X     // Catch:{ Exception -> 0x027a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r9)     // Catch:{ Exception -> 0x027a }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x027a }
            r2.<init>(r10)     // Catch:{ Exception -> 0x027a }
            java.lang.String r3 = r13.c     // Catch:{ Exception -> 0x027a }
            r2.append(r3)     // Catch:{ Exception -> 0x027a }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x027a }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x027a }
            r0.b(r1, r2)     // Catch:{ Exception -> 0x027a }
            goto L_0x027c
        L_0x027a:
            r0 = move-exception
            goto L_0x02a7
        L_0x027c:
            return
        L_0x027d:
            android.view.View r0 = r12.getVideoContainerView()     // Catch:{ Exception -> 0x027a }
            boolean r1 = r0 instanceof com.inmobi.media.M8     // Catch:{ Exception -> 0x027a }
            if (r1 == 0) goto L_0x0288
            r8 = r0
            com.inmobi.media.M8 r8 = (com.inmobi.media.M8) r8     // Catch:{ Exception -> 0x027a }
        L_0x0288:
            if (r8 == 0) goto L_0x0298
            com.inmobi.media.L8 r0 = r8.getVideoView()     // Catch:{ Exception -> 0x027a }
            r0.c()     // Catch:{ Exception -> 0x027a }
            com.inmobi.media.L8 r0 = r8.getVideoView()     // Catch:{ Exception -> 0x027a }
            r0.j()     // Catch:{ Exception -> 0x027a }
        L_0x0298:
            r12.r()     // Catch:{ Exception -> 0x027a }
            goto L_0x02ca
        L_0x029c:
            com.inmobi.media.O0 r0 = r12.w     // Catch:{ Exception -> 0x027a }
            if (r0 == 0) goto L_0x02a3
            r0.h()     // Catch:{ Exception -> 0x027a }
        L_0x02a3:
            r12.r()     // Catch:{ Exception -> 0x027a }
            goto L_0x02ca
        L_0x02a7:
            com.inmobi.media.f5 r1 = r12.W
            if (r1 == 0) goto L_0x02bf
            java.lang.String r2 = r12.X
            java.lang.StringBuilder r3 = com.inmobi.media.C5871j6.a(r2, r9, r10)
            java.lang.String r13 = r13.c
            r3.append(r13)
            java.lang.String r13 = r3.toString()
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r2, r13)
        L_0x02bf:
            com.inmobi.media.w5 r13 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r13 = com.inmobi.media.C5765c5.a(r0, r7)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r13)
        L_0x02ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A8.c(com.inmobi.media.D7):void");
    }

    public final void d(C8 c8) {
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        C5810f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            StringBuilder a = C5871j6.a(str, "TAG", "Firing Q4 beacons for completion at ");
            a.append(c8.D);
            ((C5825g5) f5Var).c(str, a.toString());
        }
        c8.t.put("didQ4Fire", Boolean.TRUE);
        c8.a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, j(c8), (C5902l7) null, this.W);
        C5908ld ldVar = this.p;
        if (ldVar != null) {
            ldVar.a((byte) 12);
        }
        C5810f5 f5Var2 = this.W;
        if (f5Var2 != null) {
            String str2 = this.X;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).c(str2, "onVideoQuartileEvent(Q4)");
        }
    }

    public final void e(C8 c8) {
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        if (!this.t) {
            c8.t.put("lastMediaVolume", 0);
            c8.a(CampaignEx.JSON_NATIVE_VIDEO_MUTE, j(c8), (C5902l7) null, this.W);
            C5810f5 f5Var = this.W;
            if (f5Var != null) {
                String str = this.X;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "onVideoMuted");
            }
            C5908ld ldVar = this.p;
            if (ldVar != null) {
                ldVar.a((byte) 13);
            }
        }
    }

    public final void f(C8 c8) {
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        if (!this.t) {
            C6019t8 a = C6018t7.a(g());
            if (a != null) {
                a.b();
            }
            c8.a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, j(c8), (C5902l7) null, this.W);
            C5810f5 f5Var = this.W;
            if (f5Var != null) {
                String str = this.X;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "onVideoPaused");
            }
            C5908ld ldVar = this.p;
            if (ldVar != null) {
                ldVar.a((byte) 7);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(com.inmobi.media.C8 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "videoAsset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            boolean r0 = r7.t
            if (r0 == 0) goto L_0x000a
            return
        L_0x000a:
            com.inmobi.media.f5 r0 = r7.W
            if (r0 == 0) goto L_0x001c
            java.lang.String r1 = r7.X
            java.lang.String r2 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r2 = "onVideoPlayed"
            r0.c(r1, r2)
        L_0x001c:
            byte r0 = r7.a
            r1 = 0
            if (r0 != 0) goto L_0x008a
            java.util.HashMap r0 = r8.t
            java.lang.String r2 = "currentMediaVolume"
            java.lang.Object r0 = r0.get(r2)
            boolean r3 = r0 instanceof java.lang.Integer
            if (r3 == 0) goto L_0x0030
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            r3 = 0
            if (r0 == 0) goto L_0x0039
            int r0 = r0.intValue()
            goto L_0x003a
        L_0x0039:
            r0 = r3
        L_0x003a:
            java.util.HashMap r4 = r8.t
            java.lang.String r5 = "lastMediaVolume"
            java.lang.Object r4 = r4.get(r5)
            boolean r6 = r4 instanceof java.lang.Integer
            if (r6 == 0) goto L_0x0049
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L_0x004a
        L_0x0049:
            r4 = r1
        L_0x004a:
            if (r4 == 0) goto L_0x0051
            int r4 = r4.intValue()
            goto L_0x0052
        L_0x0051:
            r4 = r3
        L_0x0052:
            if (r0 <= 0) goto L_0x0059
            if (r4 != 0) goto L_0x0059
            r7.i(r8)
        L_0x0059:
            java.util.HashMap r0 = r8.t
            java.lang.Object r0 = r0.get(r2)
            boolean r2 = r0 instanceof java.lang.Integer
            if (r2 == 0) goto L_0x0066
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L_0x0067
        L_0x0066:
            r0 = r1
        L_0x0067:
            if (r0 == 0) goto L_0x006e
            int r0 = r0.intValue()
            goto L_0x006f
        L_0x006e:
            r0 = r3
        L_0x006f:
            java.util.HashMap r2 = r8.t
            java.lang.Object r2 = r2.get(r5)
            boolean r4 = r2 instanceof java.lang.Integer
            if (r4 == 0) goto L_0x007c
            java.lang.Integer r2 = (java.lang.Integer) r2
            goto L_0x007d
        L_0x007c:
            r2 = r1
        L_0x007d:
            if (r2 == 0) goto L_0x0083
            int r3 = r2.intValue()
        L_0x0083:
            if (r0 != 0) goto L_0x008a
            if (r3 <= 0) goto L_0x008a
            r7.e(r8)
        L_0x008a:
            java.util.HashMap r0 = r8.t
            java.lang.String r2 = "didStartPlaying"
            java.lang.Object r0 = r0.get(r2)
            boolean r3 = r0 instanceof java.lang.Boolean
            if (r3 == 0) goto L_0x0099
            r1 = r0
            java.lang.Boolean r1 = (java.lang.Boolean) r1
        L_0x0099:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r0)
            if (r0 == 0) goto L_0x00b2
            java.util.HashMap r8 = r8.t
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r8.put(r2, r0)
            com.inmobi.media.md r8 = r7.getViewableAd()
            if (r8 == 0) goto L_0x00b2
            r0 = 6
            r8.a((byte) r0)
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A8.g(com.inmobi.media.C8):void");
    }

    public final String getCreativeId() {
        return this.V;
    }

    public final C6052w getFullScreenEventsListener() {
        return this.a0;
    }

    public final String getImpressionId() {
        return this.U;
    }

    public final View getVideoContainerView() {
        WeakReference weakReference = this.Z;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.inmobi.media.C5923md getViewableAd() {
        /*
            r11 = this;
            android.content.Context r7 = r11.j()
            com.inmobi.media.ld r0 = r11.p
            if (r0 != 0) goto L_0x0111
            if (r7 == 0) goto L_0x0111
            com.inmobi.media.f5 r0 = r11.j
            java.lang.String r8 = "TAG"
            if (r0 == 0) goto L_0x001c
            java.lang.String r1 = r11.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r2 = "fireLoadedAndServedBeacons"
            r0.c(r1, r2)
        L_0x001c:
            com.inmobi.media.P7 r0 = r11.f4569b
            com.inmobi.media.H7 r0 = r0.e
            if (r0 == 0) goto L_0x002e
            java.util.HashMap r0 = r11.a((com.inmobi.media.D7) r0)
            r1 = 1
            r11.a((byte) r1, (java.util.Map) r0)
            r1 = 2
            r11.a((byte) r1, (java.util.Map) r0)
        L_0x002e:
            com.inmobi.media.s5 r0 = new com.inmobi.media.s5
            com.inmobi.media.pd r1 = new com.inmobi.media.pd
            com.inmobi.media.f5 r2 = r11.W
            r1.<init>(r11, r2)
            com.inmobi.media.f5 r2 = r11.W
            r0.<init>(r11, r1, r2)
            r11.p = r0
            java.util.Set r0 = r11.d
            if (r0 == 0) goto L_0x0111
            java.util.Iterator r9 = r0.iterator()
        L_0x0046:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x0111
            java.lang.Object r0 = r9.next()
            com.inmobi.media.Hc r0 = (com.inmobi.media.Hc) r0
            byte r1 = r0.a     // Catch:{ Exception -> 0x0068 }
            r2 = 3
            if (r1 != r2) goto L_0x0046
            java.util.HashMap r1 = r0.f4360b     // Catch:{ Exception -> 0x0068 }
            java.lang.String r2 = "omidAdSession"
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x0068 }
            boolean r2 = r1 instanceof com.inmobi.media.C6104z9     // Catch:{ Exception -> 0x0068 }
            r3 = 0
            if (r2 == 0) goto L_0x006b
            com.inmobi.media.z9 r1 = (com.inmobi.media.C6104z9) r1     // Catch:{ Exception -> 0x0068 }
            r4 = r1
            goto L_0x006c
        L_0x0068:
            r0 = move-exception
            goto L_0x00ed
        L_0x006b:
            r4 = r3
        L_0x006c:
            java.util.HashMap r1 = r0.f4360b     // Catch:{ Exception -> 0x0068 }
            java.lang.String r2 = "videoAutoPlay"
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x0068 }
            boolean r2 = r1 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x0068 }
            if (r2 == 0) goto L_0x007b
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ Exception -> 0x0068 }
            goto L_0x007c
        L_0x007b:
            r1 = r3
        L_0x007c:
            r2 = 0
            if (r1 == 0) goto L_0x0084
            boolean r1 = r1.booleanValue()     // Catch:{ Exception -> 0x0068 }
            goto L_0x0085
        L_0x0084:
            r1 = r2
        L_0x0085:
            java.util.HashMap r5 = r0.f4360b     // Catch:{ Exception -> 0x0068 }
            java.lang.String r6 = "videoSkippable"
            java.lang.Object r5 = r5.get(r6)     // Catch:{ Exception -> 0x0068 }
            boolean r6 = r5 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x0068 }
            if (r6 == 0) goto L_0x0094
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x0068 }
            goto L_0x0095
        L_0x0094:
            r5 = r3
        L_0x0095:
            if (r5 == 0) goto L_0x009c
            boolean r5 = r5.booleanValue()     // Catch:{ Exception -> 0x0068 }
            goto L_0x009d
        L_0x009c:
            r5 = r2
        L_0x009d:
            java.util.HashMap r0 = r0.f4360b     // Catch:{ Exception -> 0x0068 }
            java.lang.String r6 = "videoSkipOffset"
            java.lang.Object r0 = r0.get(r6)     // Catch:{ Exception -> 0x0068 }
            boolean r6 = r0 instanceof java.lang.Integer     // Catch:{ Exception -> 0x0068 }
            if (r6 == 0) goto L_0x00ac
            r3 = r0
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ Exception -> 0x0068 }
        L_0x00ac:
            if (r3 == 0) goto L_0x00b2
            int r2 = r3.intValue()     // Catch:{ Exception -> 0x0068 }
        L_0x00b2:
            if (r5 == 0) goto L_0x00bd
            float r0 = (float) r2     // Catch:{ Exception -> 0x0068 }
            com.iab.omid.library.inmobi.adsession.media.Position r2 = com.iab.omid.library.inmobi.adsession.media.Position.STANDALONE     // Catch:{ Exception -> 0x0068 }
            com.iab.omid.library.inmobi.adsession.media.VastProperties r0 = com.iab.omid.library.inmobi.adsession.media.VastProperties.createVastPropertiesForSkippableMedia(r0, r1, r2)     // Catch:{ Exception -> 0x0068 }
        L_0x00bb:
            r5 = r0
            goto L_0x00c4
        L_0x00bd:
            com.iab.omid.library.inmobi.adsession.media.Position r0 = com.iab.omid.library.inmobi.adsession.media.Position.STANDALONE     // Catch:{ Exception -> 0x0068 }
            com.iab.omid.library.inmobi.adsession.media.VastProperties r0 = com.iab.omid.library.inmobi.adsession.media.VastProperties.createVastPropertiesForNonSkippableMedia(r1, r0)     // Catch:{ Exception -> 0x0068 }
            goto L_0x00bb
        L_0x00c4:
            com.inmobi.media.ld r2 = r11.p     // Catch:{ Exception -> 0x0068 }
            if (r4 == 0) goto L_0x00db
            if (r2 == 0) goto L_0x00db
            com.inmobi.media.F9 r10 = new com.inmobi.media.F9     // Catch:{ Exception -> 0x0068 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)     // Catch:{ Exception -> 0x0068 }
            com.inmobi.media.f5 r6 = r11.W     // Catch:{ Exception -> 0x0068 }
            r0 = r10
            r1 = r7
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x0068 }
            r11.p = r10     // Catch:{ Exception -> 0x0068 }
            goto L_0x0046
        L_0x00db:
            com.inmobi.media.f5 r0 = r11.W     // Catch:{ Exception -> 0x0068 }
            if (r0 == 0) goto L_0x0046
            java.lang.String r1 = r11.X     // Catch:{ Exception -> 0x0068 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)     // Catch:{ Exception -> 0x0068 }
            java.lang.String r2 = "Did not find a OMID video ad session; the OMID decorator will not be applied."
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x0068 }
            r0.b(r1, r2)     // Catch:{ Exception -> 0x0068 }
            goto L_0x0046
        L_0x00ed:
            com.inmobi.media.f5 r1 = r11.W
            if (r1 == 0) goto L_0x0102
            java.lang.String r2 = r11.X
            java.lang.String r3 = "Exception occurred while creating the video viewable ad : "
            java.lang.StringBuilder r3 = com.inmobi.media.C5871j6.a(r2, r8, r3)
            java.lang.String r3 = com.inmobi.media.Ed.a(r0, r3)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r2, r3)
        L_0x0102:
            com.inmobi.media.w5 r1 = com.inmobi.media.C6058w5.a
            java.lang.String r1 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r1)
            com.inmobi.media.g6 r1 = com.inmobi.media.C6058w5.d
            r1.a((com.inmobi.media.C5777d2) r0)
            goto L_0x0046
        L_0x0111:
            com.inmobi.media.ld r0 = r11.p
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A8.getViewableAd():com.inmobi.media.md");
    }

    public final void h(C8 c8) {
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        if (!this.t) {
            C6019t8 a = C6018t7.a(g());
            if (a != null) {
                a.c();
            }
            c8.a(CampaignEx.JSON_NATIVE_VIDEO_RESUME, j(c8), (C5902l7) null, this.W);
            C5810f5 f5Var = this.W;
            if (f5Var != null) {
                String str = this.X;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "onVideoResumed");
            }
            C5908ld ldVar = this.p;
            if (ldVar != null) {
                ldVar.a((byte) 8);
            }
        }
    }

    public final rd i() {
        return this.b0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.HashMap j(com.inmobi.media.C8 r14) {
        /*
            r13 = this;
            com.inmobi.media.H7 r0 = r14.r
            boolean r1 = r0 instanceof com.inmobi.media.H7
            r2 = 0
            if (r1 == 0) goto L_0x0008
            goto L_0x0009
        L_0x0008:
            r0 = r2
        L_0x0009:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.ref.WeakReference r3 = r13.Z
            if (r3 == 0) goto L_0x0019
            java.lang.Object r3 = r3.get()
            android.view.View r3 = (android.view.View) r3
            goto L_0x001a
        L_0x0019:
            r3 = r2
        L_0x001a:
            boolean r4 = r3 instanceof com.inmobi.media.M8
            if (r4 == 0) goto L_0x0021
            com.inmobi.media.M8 r3 = (com.inmobi.media.M8) r3
            goto L_0x0022
        L_0x0021:
            r3 = r2
        L_0x0022:
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r3 == 0) goto L_0x0046
            com.inmobi.media.L8 r3 = r3.getVideoView()
            if (r3 == 0) goto L_0x0046
            int r3 = r3.getDuration()
            double r5 = (double) r3
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r5 = r5 * r7
            double r7 = (double) r4
            double r5 = r5 / r7
            int r3 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooO(r5)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r5 = "$MD"
            java.lang.Object r3 = r1.put(r5, r3)
            java.lang.String r3 = (java.lang.String) r3
        L_0x0046:
            java.lang.String r3 = "[ERRORCODE]"
            java.lang.String r5 = "405"
            r1.put(r3, r5)
            java.security.SecureRandom r3 = new java.security.SecureRandom
            r3.<init>()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r6 = 0
            r7 = r6
        L_0x0059:
            r8 = 2147483647(0x7fffffff, float:NaN)
            if (r7 != 0) goto L_0x0066
            int r7 = r3.nextInt()
            r7 = r7 & r8
            int r7 = r7 % 10
            goto L_0x0059
        L_0x0066:
            r5.append(r7)
            r7 = 1
        L_0x006a:
            r9 = 8
            if (r7 >= r9) goto L_0x007b
            int r9 = r3.nextInt()
            r9 = r9 & r8
            int r9 = r9 % 10
            r5.append(r9)
            int r7 = r7 + 1
            goto L_0x006a
        L_0x007b:
            java.lang.String r3 = r5.toString()
            java.lang.String r5 = "toString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r5)
            java.lang.String r5 = "[CACHEBUSTING]"
            r1.put(r5, r3)
            com.inmobi.media.kd r3 = r14.d()
            if (r3 == 0) goto L_0x009f
            com.inmobi.media.jd r3 = (com.inmobi.media.C5878jd) r3
            java.lang.String r3 = r3.b()
            if (r3 == 0) goto L_0x009f
            java.lang.String r5 = "[ASSETURI]"
            java.lang.Object r3 = r1.put(r5, r3)
            java.lang.String r3 = (java.lang.String) r3
        L_0x009f:
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.String r3 = java.lang.String.valueOf(r7)
            java.lang.String r5 = "$TS"
            r1.put(r5, r3)
            java.util.HashMap r14 = r14.t
            java.lang.String r3 = "seekPosition"
            java.lang.Object r14 = r14.get(r3)
            boolean r3 = r14 instanceof java.lang.Integer
            if (r3 == 0) goto L_0x00bb
            r2 = r14
            java.lang.Integer r2 = (java.lang.Integer) r2
        L_0x00bb:
            if (r2 == 0) goto L_0x00c1
            int r6 = r2.intValue()
        L_0x00c1:
            java.util.Locale r14 = java.util.Locale.US
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r5 = (long) r6
            long r7 = r2.toHours(r5)
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            long r7 = r2.toMinutes(r5)
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.HOURS
            long r10 = r2.toHours(r5)
            long r9 = r9.toMinutes(r10)
            long r7 = r7 - r9
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            long r8 = r2.toSeconds(r5)
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MINUTES
            long r11 = r2.toMinutes(r5)
            long r10 = r10.toSeconds(r11)
            long r8 = r8 - r10
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            long r9 = r2.toSeconds(r5)
            long r11 = (long) r4
            long r9 = r9 * r11
            long r5 = r5 - r9
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r7, r8, r2}
            r3 = 4
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "%02d:%02d:%02d.%03d"
            java.lang.String r14 = java.lang.String.format(r14, r3, r2)
            java.lang.String r2 = "[CONTENTPLAYHEAD]"
            r1.put(r2, r14)
            if (r0 == 0) goto L_0x0123
            long r2 = r0.y
            java.lang.String r14 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "$STS"
            java.lang.Object r14 = r1.put(r0, r14)
            java.lang.String r14 = (java.lang.String) r14
        L_0x0123:
            com.inmobi.media.P7 r14 = r13.f4569b
            java.util.Map r14 = r14.t
            if (r14 != 0) goto L_0x012e
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
        L_0x012e:
            r1.putAll(r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A8.j(com.inmobi.media.C8):java.util.HashMap");
    }

    public final boolean k() {
        return this.a == 0 && f() != null;
    }

    public final void l() {
        super.l();
        View videoContainerView = getVideoContainerView();
        M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
        if (m8 != null) {
            L8 videoView = m8.getVideoView();
            if (this.a == 0 && !k() && videoView.getVideoVolume() > 0) {
                videoView.setLastVolume(-2);
                a(true);
            }
            videoView.pause();
        }
    }

    public final boolean n() {
        return !this.A;
    }

    public final void r() {
        Z2 z2 = this.h;
        if (z2 != null) {
            if (!z2.g.get()) {
                z2.d.h = 1;
                C8255OooO0o0.OooOO0(z2.c);
            }
            this.h.b();
        }
        C5908ld ldVar = this.p;
        if (ldVar != null) {
            ldVar.a((byte) 15);
        }
    }

    public final void i(C8 c8) {
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        if (!this.t) {
            c8.t.put("lastMediaVolume", 15);
            c8.a(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, j(c8), (C5902l7) null, this.W);
            C5810f5 f5Var = this.W;
            if (f5Var != null) {
                String str = this.X;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "onVideoUnMuted");
            }
            C5908ld ldVar = this.p;
            if (ldVar != null) {
                ldVar.a((byte) 14);
            }
        }
    }

    public static final void a(C8 c8, boolean z, A8 a8, L8 l8) {
        int videoVolume;
        int lastVolume;
        int videoVolume2;
        int lastVolume2;
        int videoVolume3;
        C8255OooO0o0.OooOOO0(a8, "this$0");
        c8.t.put("visible", Boolean.valueOf(z));
        if (!z || a8.u) {
            C8255OooO0o0.OooOO0(l8);
            if (a8.a == 0 && !a8.k() && !a8.u && (videoVolume = l8.getVideoVolume()) != (lastVolume = l8.getLastVolume()) && lastVolume > 0) {
                a8.a(true);
                l8.setLastVolume(videoVolume);
            }
            l8.a(c8.E);
            return;
        }
        c8.t.put("lastVisibleTimestamp", Long.valueOf(SystemClock.uptimeMillis()));
        if (l8.getPauseScheduled() && l8.getMediaPlayer() != null) {
            if (c8.c()) {
                l8.k();
            } else {
                l8.c();
            }
        }
        Handler handler = l8.s;
        boolean z2 = false;
        if (handler != null) {
            handler.removeMessages(0);
        }
        l8.t = false;
        if (a8.a == 0 && !a8.k() && (videoVolume3 = l8.getVideoVolume()) != l8.getLastVolume() && l8.isPlaying()) {
            if (videoVolume3 <= 0) {
                z2 = true;
            }
            a8.a(z2);
            l8.setLastVolume(videoVolume3);
        }
        if (a8.a == 0 && !a8.k() && !c8.B && !l8.isPlaying() && l8.getState() == 5 && (videoVolume2 = l8.getVideoVolume()) != (lastVolume2 = l8.getLastVolume()) && lastVolume2 > 0) {
            a8.a(true);
            l8.setLastVolume(videoVolume2);
        }
        if (1 == l8.getState()) {
            C5828g8 mediaPlayer = l8.getMediaPlayer();
            if (mediaPlayer != null) {
                mediaPlayer.f4500b = 3;
            }
        } else if (2 == l8.getState() || 4 == l8.getState() || (5 == l8.getState() && c8.B)) {
            l8.start();
        }
    }

    public final void b(C8 c8, L8 l8) {
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        C8255OooO0o0.OooOOO0(l8, "videoView");
        C5810f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onVideoViewCreated");
        }
        l8.setIsLockScreen(this.D);
        ViewParent parent = l8.getParent();
        M8 m8 = parent instanceof M8 ? (M8) parent : null;
        if (m8 != null) {
            this.Z = new WeakReference(m8);
            E8 mediaController = m8.getVideoView().getMediaController();
            if (mediaController != null) {
                mediaController.setVideoAd(this);
            }
        }
    }

    public final void b() {
        L8 videoView;
        if (!this.t) {
            View videoContainerView = getVideoContainerView();
            M8 m8 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
            if (!(m8 == null || (videoView = m8.getVideoView()) == null)) {
                videoView.g();
            }
            super.b();
        }
    }

    public final void a(boolean z) {
        O0 o0;
        if (this.a == 0 && !k() && (o0 = this.w) != null) {
            C5810f5 f5Var = o0.a.j;
            if (f5Var != null) {
                String e = Q0.e();
                C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
                ((C5825g5) f5Var).a(e, "onAudioStateChanged");
            }
            if (!o0.a.Z()) {
                E0 e0 = (E0) o0.f4395b.get();
                if (e0 != null) {
                    e0.a(z);
                    return;
                }
                C5810f5 f5Var2 = o0.a.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).b("InMobi", "Listener was garbage collected.Unable to give callback");
                }
            }
        }
    }

    public final void b(C8 c8) {
        HashMap hashMap;
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        if (!this.t) {
            Object obj = c8.t.get("didRequestFullScreen");
            if (C8255OooO0o0.OooO0o(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                HashMap hashMap2 = c8.t;
                Boolean bool = Boolean.FALSE;
                hashMap2.put("didRequestFullScreen", bool);
                D7 d7 = c8.w;
                if (!(d7 == null || (hashMap = d7.t) == null)) {
                    hashMap.put("didRequestFullScreen", bool);
                }
                a();
                c8.t.put("isFullScreen", bool);
            }
        }
    }

    public final void a(C8 c8, int i) {
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        if (!this.t) {
            C5810f5 f5Var = this.W;
            if (f5Var != null) {
                String str = this.X;
                ((C5825g5) f5Var).a(str, C6075x8.a(str, "TAG", "Moat onVideoError + ", i));
            }
            c8.a("error", j(c8), (C5902l7) null, this.W);
            C5810f5 f5Var2 = this.W;
            if (f5Var2 != null) {
                String str2 = this.X;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).c(str2, "onVideoError");
            }
            C5908ld ldVar = this.p;
            if (ldVar != null) {
                ldVar.a((byte) 17);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0055, code lost:
        if (r0.isPlaying() == true) goto L_0x0059;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.inmobi.media.C8 r7, com.inmobi.media.L8 r8) {
        /*
            r6 = this;
            boolean r0 = r6.t
            if (r0 != 0) goto L_0x00c0
            java.lang.ref.WeakReference r0 = r6.x
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L_0x000e
            goto L_0x00c0
        L_0x000e:
            java.util.HashMap r0 = r7.t
            java.lang.String r1 = "didRequestFullScreen"
            java.lang.Object r0 = r0.get(r1)
            boolean r2 = r0 instanceof java.lang.Boolean
            if (r2 == 0) goto L_0x001d
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            r2 = 0
            if (r0 == 0) goto L_0x0026
            boolean r0 = r0.booleanValue()
            goto L_0x0027
        L_0x0026:
            r0 = r2
        L_0x0027:
            if (r0 != 0) goto L_0x00c0
            java.util.HashMap r0 = r7.t
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r0.put(r1, r3)
            int r1 = r8.getCurrentPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "seekPosition"
            r0.put(r4, r1)
            int r1 = r8.getVolume()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r5 = "lastMediaVolume"
            r0.put(r5, r1)
            com.inmobi.media.g8 r0 = r8.getMediaPlayer()
            if (r0 == 0) goto L_0x0058
            boolean r0 = r0.isPlaying()
            r1 = 1
            if (r0 != r1) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r1 = r2
        L_0x0059:
            if (r1 == 0) goto L_0x006b
            com.inmobi.media.g8 r0 = r8.getMediaPlayer()
            if (r0 == 0) goto L_0x0064
            r0.pause()
        L_0x0064:
            com.inmobi.media.F7 r0 = r8.getAudioFocusManager$media_release()
            r0.a()
        L_0x006b:
            com.inmobi.media.g8 r0 = r8.getMediaPlayer()
            if (r0 != 0) goto L_0x0072
            goto L_0x0075
        L_0x0072:
            r1 = 4
            r0.a = r1
        L_0x0075:
            java.util.HashMap r0 = r7.t
            java.lang.String r1 = "isFullScreen"
            r0.put(r1, r3)
            java.util.HashMap r7 = r7.t
            com.inmobi.media.g8 r8 = r8.getMediaPlayer()
            if (r8 == 0) goto L_0x0088
            int r2 = r8.getCurrentPosition()
        L_0x0088:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            r7.put(r4, r8)
            com.inmobi.media.f5 r7 = r6.j
            if (r7 == 0) goto L_0x00a1
            java.lang.String r8 = r6.m
            java.lang.String r0 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r0)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            java.lang.String r0 = "launchFullscreen"
            r7.c(r8, r0)
        L_0x00a1:
            com.inmobi.media.t7 r7 = com.inmobi.media.C6018t7.c((com.inmobi.media.C6018t7) r6)
            if (r7 != 0) goto L_0x00a8
            goto L_0x00c0
        L_0x00a8:
            com.inmobi.media.O0 r8 = r7.w
            if (r8 == 0) goto L_0x00af
            r8.e()
        L_0x00af:
            com.inmobi.media.A r8 = r6.M
            int r0 = r6.hashCode()
            com.inmobi.media.m7 r1 = new com.inmobi.media.m7
            r1.<init>(r6, r7)
            r8.getClass()
            com.inmobi.media.A.a(r0, r1)
        L_0x00c0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A8.a(com.inmobi.media.C8, com.inmobi.media.L8):void");
    }

    public final void c(C8 c8) {
        C8255OooO0o0.OooOOO0(c8, "videoAsset");
        C5810f5 f5Var = this.W;
        if (f5Var != null) {
            String str = this.X;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "Video completed; rewards, if any, will be unlocked and end-card displayed");
        }
        Object obj = c8.t.get("didSignalVideoCompleted");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        Z2 z2 = this.h;
        if (z2 != null) {
            if (!z2.g.get()) {
                z2.d.i = 1;
                C8255OooO0o0.OooOO0(z2.c);
            }
            this.h.b();
        }
        if (C8255OooO0o0.OooO0o(bool, Boolean.TRUE)) {
            C5810f5 f5Var2 = this.W;
            if (f5Var2 != null) {
                String str2 = this.X;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).c(str2, "Ignoring callback onAdRewardsUnlocked(), as it is only fired after first time video is played.");
            }
        } else {
            q();
            O0 o0 = this.w;
            if (o0 != null) {
                C5810f5 f5Var3 = o0.a.j;
                if (f5Var3 != null) {
                    String e = Q0.e();
                    C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
                    ((C5825g5) f5Var3).a(e, "onMediaPlaybackComplete");
                }
                if (!o0.a.Z()) {
                    E0 e0 = (E0) o0.f4395b.get();
                    if (e0 != null) {
                        e0.f();
                    } else {
                        C5810f5 f5Var4 = o0.a.j;
                        if (f5Var4 != null) {
                            ((C5825g5) f5Var4).b("InMobi", "Listener was garbage collected.Unable to give callback");
                        }
                    }
                }
            }
        }
        if (1 == this.a) {
            b((D7) c8);
        }
    }
}
