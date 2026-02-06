package androidx.test.core.view;

public abstract class WindowCapture {
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0077 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(android.view.Window r7, android.graphics.Rect r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            boolean r0 = r9 instanceof androidx.test.core.view.WindowCapture$captureRegionToBitmap$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            androidx.test.core.view.WindowCapture$captureRegionToBitmap$1 r0 = (androidx.test.core.view.WindowCapture$captureRegionToBitmap$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.test.core.view.WindowCapture$captureRegionToBitmap$1 r0 = new androidx.test.core.view.WindowCapture$captureRegionToBitmap$1
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0046
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            boolean r7 = r0.Z$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x002c }
            goto L_0x007b
        L_0x002c:
            r8 = move-exception
            goto L_0x0086
        L_0x002e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0036:
            boolean r7 = r0.Z$0
            java.lang.Object r8 = r0.L$1
            android.graphics.Rect r8 = (android.graphics.Rect) r8
            java.lang.Object r2 = r0.L$0
            android.view.Window r2 = (android.view.Window) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x002c }
            r9 = r7
            r7 = r2
            goto L_0x0068
        L_0x0046:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            boolean r9 = androidx.test.platform.graphics.HardwareRendererCompat.HISPj7KHQ7()
            androidx.test.platform.graphics.HardwareRendererCompat.Wja3o2vx62(r4)
            android.view.View r2 = r7.getDecorView()     // Catch:{ all -> 0x0084 }
            java.lang.String r5 = "decorView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r5)     // Catch:{ all -> 0x0084 }
            r0.L$0 = r7     // Catch:{ all -> 0x0084 }
            r0.L$1 = r8     // Catch:{ all -> 0x0084 }
            r0.Z$0 = r9     // Catch:{ all -> 0x0084 }
            r0.label = r4     // Catch:{ all -> 0x0084 }
            java.lang.Object r2 = androidx.test.core.view.ViewCapture.Wja3o2vx62(r2, r0)     // Catch:{ all -> 0x0084 }
            if (r2 != r1) goto L_0x0068
            return r1
        L_0x0068:
            r2 = 0
            r0.L$0 = r2     // Catch:{ all -> 0x0084 }
            r0.L$1 = r2     // Catch:{ all -> 0x0084 }
            r0.Z$0 = r9     // Catch:{ all -> 0x0084 }
            r0.label = r3     // Catch:{ all -> 0x0084 }
            java.lang.Object r7 = Wja3o2vx62(r7, r8, r0)     // Catch:{ all -> 0x0084 }
            if (r7 != r1) goto L_0x0078
            return r1
        L_0x0078:
            r6 = r9
            r9 = r7
            r7 = r6
        L_0x007b:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9     // Catch:{ all -> 0x002c }
            androidx.test.platform.graphics.HardwareRendererCompat.Wja3o2vx62(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)
            return r9
        L_0x0084:
            r8 = move-exception
            r7 = r9
        L_0x0086:
            androidx.test.platform.graphics.HardwareRendererCompat.Wja3o2vx62(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.test.core.view.WindowCapture.HISPj7KHQ7(android.view.Window, android.graphics.Rect, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(android.view.Window r5, android.graphics.Rect r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof androidx.test.core.view.WindowCapture$generateBitmap$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            androidx.test.core.view.WindowCapture$generateBitmap$1 r0 = (androidx.test.core.view.WindowCapture$generateBitmap$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.test.core.view.WindowCapture$generateBitmap$1 r0 = new androidx.test.core.view.WindowCapture$generateBitmap$1
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r5 = r0.L$0
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0088
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            if (r6 == 0) goto L_0x003d
            int r7 = r6.width()
            goto L_0x0045
        L_0x003d:
            android.view.View r7 = r5.getDecorView()
            int r7 = r7.getWidth()
        L_0x0045:
            if (r6 == 0) goto L_0x004c
            int r2 = r6.height()
            goto L_0x0054
        L_0x004c:
            android.view.View r2 = r5.getDecorView()
            int r2 = r2.getHeight()
        L_0x0054:
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r7, r2, r4)
            java.lang.String r2 = "createBitmap(\n      boun…p.Config.ARGB_8888,\n    )"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r2)
            r0.L$0 = r7
            r0.label = r3
            oOOO0O0O.oO0oOoO0.OooO0O0 r2 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            r2.<init>(r3, r0)
            r2.OooOO0()
            androidx.test.core.view.WindowCapture$generateBitmapFromPixelCopy$2$onCopyFinished$1 r0 = new androidx.test.core.view.WindowCapture$generateBitmapFromPixelCopy$2$onCopyFinished$1
            r0.<init>(r2, r7)
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            r3.<init>(r4)
            android.view.PixelCopy.request(r5, r6, r7, r0, r3)
            java.lang.Object r5 = r2.OooO()
            if (r5 != r1) goto L_0x0087
            return r1
        L_0x0087:
            r5 = r7
        L_0x0088:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.test.core.view.WindowCapture.Wja3o2vx62(android.view.Window, android.graphics.Rect, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
