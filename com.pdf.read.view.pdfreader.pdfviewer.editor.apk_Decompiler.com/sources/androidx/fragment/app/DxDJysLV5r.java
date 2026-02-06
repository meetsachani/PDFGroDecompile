package androidx.fragment.app;

import oOOO0O0O.o000OoOO.C1464eyd3OXAZgV;
import oOOO0O0O.o000ooo0.C1833OooO0o0;
import oOOO0O0O.o000ooo0.Oooo0;

public final class DxDJysLV5r extends BsUTWEAMAI {
    private C1833OooO0o0 animation;
    private boolean isAnimLoaded;
    private final boolean isPop;

    public DxDJysLV5r(Oooo0 oooo0, C1464eyd3OXAZgV eyd3oxazgv, boolean z) {
        super(oooo0, eyd3oxazgv);
        this.isPop = z;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:70:0x00fb */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00fb A[SYNTHETIC, Splitter:B:70:0x00fb] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000ooo0.C1833OooO0o0 BsUTWEAMAI(android.content.Context r9) {
        /*
            r8 = this;
            boolean r0 = r8.isAnimLoaded
            if (r0 == 0) goto L_0x0008
            oOOO0O0O.o000ooo0.OooO0o0 r9 = r8.animation
            goto L_0x011c
        L_0x0008:
            oOOO0O0O.o000ooo0.Oooo0 r0 = r8.Wja3o2vx62()
            androidx.fragment.app.Fragment r0 = r0.R7N8DF4OVS()
            oOOO0O0O.o000ooo0.Oooo0 r1 = r8.Wja3o2vx62()
            androidx.fragment.app.SpecialEffectsController$Operation$State r1 = r1.BsUTWEAMAI()
            androidx.fragment.app.SpecialEffectsController$Operation$State r2 = androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE
            r3 = 0
            r4 = 1
            if (r1 != r2) goto L_0x0020
            r1 = r4
            goto L_0x0021
        L_0x0020:
            r1 = r3
        L_0x0021:
            boolean r2 = r8.isPop
            int r5 = r0.getNextTransition()
            if (r2 == 0) goto L_0x0035
            if (r1 == 0) goto L_0x0030
            int r2 = r0.getPopEnterAnim()
            goto L_0x0040
        L_0x0030:
            int r2 = r0.getPopExitAnim()
            goto L_0x0040
        L_0x0035:
            if (r1 == 0) goto L_0x003c
            int r2 = r0.getEnterAnim()
            goto L_0x0040
        L_0x003c:
            int r2 = r0.getExitAnim()
        L_0x0040:
            r0.setAnimations(r3, r3, r3, r3)
            android.view.ViewGroup r3 = r0.mContainer
            r6 = 0
            if (r3 == 0) goto L_0x0056
            r7 = 2131363812(0x7f0a07e4, float:1.8347443E38)
            java.lang.Object r3 = r3.getTag(r7)
            if (r3 == 0) goto L_0x0056
            android.view.ViewGroup r3 = r0.mContainer
            r3.setTag(r7, r6)
        L_0x0056:
            android.view.ViewGroup r3 = r0.mContainer
            if (r3 == 0) goto L_0x0063
            android.animation.LayoutTransition r3 = r3.getLayoutTransition()
            if (r3 == 0) goto L_0x0063
        L_0x0060:
            r9 = r6
            goto L_0x0118
        L_0x0063:
            android.view.animation.Animation r3 = r0.onCreateAnimation(r5, r1, r2)
            if (r3 == 0) goto L_0x0070
            oOOO0O0O.o000ooo0.OooO0o0 r9 = new oOOO0O0O.o000ooo0.OooO0o0
            r9.<init>((android.view.animation.Animation) r3)
            goto L_0x0118
        L_0x0070:
            android.animation.Animator r0 = r0.onCreateAnimator(r5, r1, r2)
            if (r0 == 0) goto L_0x007d
            oOOO0O0O.o000ooo0.OooO0o0 r9 = new oOOO0O0O.o000ooo0.OooO0o0
            r9.<init>((android.animation.Animator) r0)
            goto L_0x0118
        L_0x007d:
            if (r2 != 0) goto L_0x00da
            if (r5 == 0) goto L_0x00da
            r0 = 4097(0x1001, float:5.741E-42)
            if (r5 == r0) goto L_0x00d0
            r0 = 8194(0x2002, float:1.1482E-41)
            if (r5 == r0) goto L_0x00c6
            r0 = 8197(0x2005, float:1.1486E-41)
            if (r5 == r0) goto L_0x00b4
            r0 = 4099(0x1003, float:5.744E-42)
            if (r5 == r0) goto L_0x00aa
            r0 = 4100(0x1004, float:5.745E-42)
            if (r5 == r0) goto L_0x0098
            r0 = -1
        L_0x0096:
            r2 = r0
            goto L_0x00da
        L_0x0098:
            if (r1 == 0) goto L_0x00a2
            r0 = 16842936(0x10100b8, float:2.3694074E-38)
            int r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000(r0, r9)
            goto L_0x0096
        L_0x00a2:
            r0 = 16842937(0x10100b9, float:2.3694076E-38)
            int r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000(r0, r9)
            goto L_0x0096
        L_0x00aa:
            if (r1 == 0) goto L_0x00b0
            r0 = 2130837509(0x7f020005, float:1.7279974E38)
            goto L_0x0096
        L_0x00b0:
            r0 = 2130837510(0x7f020006, float:1.7279976E38)
            goto L_0x0096
        L_0x00b4:
            if (r1 == 0) goto L_0x00be
            r0 = 16842938(0x10100ba, float:2.369408E-38)
            int r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000(r0, r9)
            goto L_0x0096
        L_0x00be:
            r0 = 16842939(0x10100bb, float:2.3694082E-38)
            int r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000(r0, r9)
            goto L_0x0096
        L_0x00c6:
            if (r1 == 0) goto L_0x00cc
            r0 = 2130837507(0x7f020003, float:1.727997E38)
            goto L_0x0096
        L_0x00cc:
            r0 = 2130837508(0x7f020004, float:1.7279972E38)
            goto L_0x0096
        L_0x00d0:
            if (r1 == 0) goto L_0x00d6
            r0 = 2130837511(0x7f020007, float:1.7279978E38)
            goto L_0x0096
        L_0x00d6:
            r0 = 2130837512(0x7f020008, float:1.727998E38)
            goto L_0x0096
        L_0x00da:
            if (r2 == 0) goto L_0x0060
            android.content.res.Resources r0 = r9.getResources()
            java.lang.String r0 = r0.getResourceTypeName(r2)
            java.lang.String r1 = "anim"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x00fb
            android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r9, r2)     // Catch:{ NotFoundException -> 0x00f9, RuntimeException -> 0x00fb }
            if (r1 == 0) goto L_0x0060
            oOOO0O0O.o000ooo0.OooO0o0 r3 = new oOOO0O0O.o000ooo0.OooO0o0     // Catch:{ NotFoundException -> 0x00f9, RuntimeException -> 0x00fb }
            r3.<init>((android.view.animation.Animation) r1)     // Catch:{ NotFoundException -> 0x00f9, RuntimeException -> 0x00fb }
        L_0x00f7:
            r9 = r3
            goto L_0x0118
        L_0x00f9:
            r9 = move-exception
            throw r9
        L_0x00fb:
            android.animation.Animator r1 = android.animation.AnimatorInflater.loadAnimator(r9, r2)     // Catch:{ RuntimeException -> 0x0107 }
            if (r1 == 0) goto L_0x0060
            oOOO0O0O.o000ooo0.OooO0o0 r3 = new oOOO0O0O.o000ooo0.OooO0o0     // Catch:{ RuntimeException -> 0x0107 }
            r3.<init>((android.animation.Animator) r1)     // Catch:{ RuntimeException -> 0x0107 }
            goto L_0x00f7
        L_0x0107:
            r1 = move-exception
            if (r0 != 0) goto L_0x0117
            android.view.animation.Animation r9 = android.view.animation.AnimationUtils.loadAnimation(r9, r2)
            if (r9 == 0) goto L_0x0060
            oOOO0O0O.o000ooo0.OooO0o0 r0 = new oOOO0O0O.o000ooo0.OooO0o0
            r0.<init>((android.view.animation.Animation) r9)
            r9 = r0
            goto L_0x0118
        L_0x0117:
            throw r1
        L_0x0118:
            r8.animation = r9
            r8.isAnimLoaded = r4
        L_0x011c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DxDJysLV5r.BsUTWEAMAI(android.content.Context):oOOO0O0O.o000ooo0.OooO0o0");
    }
}
