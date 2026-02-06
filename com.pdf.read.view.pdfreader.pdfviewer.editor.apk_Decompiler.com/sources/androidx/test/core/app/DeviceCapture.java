package androidx.test.core.app;

public abstract class DeviceCapture {
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r5) {
        /*
            boolean r0 = r5 instanceof androidx.test.core.app.DeviceCapture$forceRedrawGlobalWindowViews$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            androidx.test.core.app.DeviceCapture$forceRedrawGlobalWindowViews$1 r0 = (androidx.test.core.app.DeviceCapture$forceRedrawGlobalWindowViews$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.test.core.app.DeviceCapture$forceRedrawGlobalWindowViews$1 r0 = new androidx.test.core.app.DeviceCapture$forceRedrawGlobalWindowViews$1
            r0.<init>(r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r2 = r0.L$0
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x005b
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            java.util.List r5 = androidx.test.platform.view.inspector.WindowInspectorCompat.HISPj7KHQ7()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Found "
            r2.<init>(r4)
            int r4 = r5.size()
            r2.append(r4)
            java.lang.String r4 = " global views to redraw"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "DeviceCapture"
            android.util.Log.d(r4, r2)
            java.util.Iterator r5 = r5.iterator()
            r2 = r5
        L_0x005b:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0077
            java.lang.Object r5 = r2.next()
            android.view.View r5 = (android.view.View) r5
            java.lang.String r4 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r4)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r5 = androidx.test.core.view.ViewCapture.Wja3o2vx62(r5, r0)
            if (r5 != r1) goto L_0x005b
            goto L_0x0079
        L_0x0077:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0079:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.test.core.app.DeviceCapture.HISPj7KHQ7(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
