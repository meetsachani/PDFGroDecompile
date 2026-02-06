package androidx.test.core.view;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import androidx.test.core.internal.os.HandlerExecutor;
import androidx.test.internal.platform.reflect.ReflectiveField;
import androidx.test.internal.platform.reflect.ReflectiveMethod;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class ViewCapture {
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b7 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(android.view.View r8, android.graphics.Rect r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            boolean r0 = r10 instanceof androidx.test.core.view.ViewCapture$captureToBitmap$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            androidx.test.core.view.ViewCapture$captureToBitmap$1 r0 = (androidx.test.core.view.ViewCapture$captureToBitmap$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.test.core.view.ViewCapture$captureToBitmap$1 r0 = new androidx.test.core.view.ViewCapture$captureToBitmap$1
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0048
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            boolean r8 = r0.Z$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x002d }
            goto L_0x00bb
        L_0x002d:
            r9 = move-exception
            goto L_0x00c6
        L_0x0030:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0038:
            boolean r8 = r0.Z$0
            java.lang.Object r9 = r0.L$1
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            java.lang.Object r2 = r0.L$0
            android.view.View r2 = (android.view.View) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x002d }
            r10 = r8
            r8 = r2
            goto L_0x00a8
        L_0x0048:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            boolean r10 = r8.isAttachedToWindow()
            r2 = 0
            java.lang.Object[] r5 = new java.lang.Object[r2]
            if (r10 == 0) goto L_0x00d4
            android.os.Handler r10 = r8.getHandler()
            android.os.Looper r10 = r10.getLooper()
            boolean r10 = r10.isCurrentThread()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Must be called from view's handler thread. Current: "
            r5.<init>(r6)
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            java.lang.String r6 = r6.getName()
            r5.append(r6)
            java.lang.String r6 = ", view handler: "
            r5.append(r6)
            android.os.Handler r6 = r8.getHandler()
            android.os.Looper r6 = r6.getLooper()
            java.lang.Thread r6 = r6.getThread()
            java.lang.String r6 = r6.getName()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            if (r10 == 0) goto L_0x00ca
            boolean r10 = androidx.test.platform.graphics.HardwareRendererCompat.HISPj7KHQ7()
            androidx.test.platform.graphics.HardwareRendererCompat.Wja3o2vx62(r4)
            r0.L$0 = r8     // Catch:{ all -> 0x00c4 }
            r0.L$1 = r9     // Catch:{ all -> 0x00c4 }
            r0.Z$0 = r10     // Catch:{ all -> 0x00c4 }
            r0.label = r4     // Catch:{ all -> 0x00c4 }
            java.lang.Object r2 = Wja3o2vx62(r8, r0)     // Catch:{ all -> 0x00c4 }
            if (r2 != r1) goto L_0x00a8
            return r1
        L_0x00a8:
            r2 = 0
            r0.L$0 = r2     // Catch:{ all -> 0x00c4 }
            r0.L$1 = r2     // Catch:{ all -> 0x00c4 }
            r0.Z$0 = r10     // Catch:{ all -> 0x00c4 }
            r0.label = r3     // Catch:{ all -> 0x00c4 }
            java.lang.Object r8 = eyd3OXAZgV(r8, r9, r0)     // Catch:{ all -> 0x00c4 }
            if (r8 != r1) goto L_0x00b8
            return r1
        L_0x00b8:
            r7 = r10
            r10 = r8
            r8 = r7
        L_0x00bb:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10     // Catch:{ all -> 0x002d }
            androidx.test.platform.graphics.HardwareRendererCompat.Wja3o2vx62(r8)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            return r10
        L_0x00c4:
            r9 = move-exception
            r8 = r10
        L_0x00c6:
            androidx.test.platform.graphics.HardwareRendererCompat.Wja3o2vx62(r8)
            throw r9
        L_0x00ca:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = androidx.test.internal.util.Checks.eyd3OXAZgV(r5, r2)
            r8.<init>(r9)
            throw r8
        L_0x00d4:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "View must be attached to a window"
            java.lang.String r9 = androidx.test.internal.util.Checks.eyd3OXAZgV(r9, r5)
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.test.core.view.ViewCapture.HISPj7KHQ7(android.view.View, android.graphics.Rect, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(android.view.View r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof androidx.test.core.view.ViewCapture$forceRedraw$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            androidx.test.core.view.ViewCapture$forceRedraw$1 r0 = (androidx.test.core.view.ViewCapture$forceRedraw$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.test.core.view.ViewCapture$forceRedraw$1 r0 = new androidx.test.core.view.ViewCapture$forceRedraw$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            java.lang.Object r0 = r0.L$0
            android.view.View r0 = (android.view.View) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x0030 }
            goto L_0x00b2
        L_0x0030:
            r6 = move-exception
            goto L_0x00c5
        L_0x0033:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            android.os.Handler r6 = r5.getHandler()
            android.os.Looper r6 = r6.getLooper()
            boolean r6 = r6.isCurrentThread()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            if (r6 == 0) goto L_0x00d6
            java.lang.Class<androidx.test.internal.platform.os.ControlledLooper> r6 = androidx.test.internal.platform.os.ControlledLooper.class
            androidx.test.core.view.ViewCapture$getControlledLooper$1 r2 = androidx.test.core.view.ViewCapture$getControlledLooper$1.HISPj7KHQ7
            java.lang.Object r6 = androidx.test.internal.platform.ServiceLoaderWrapper.HISPj7KHQ7(r6, r2)
            java.lang.String r2 = "loadSingleService(Contro…_OP_CONTROLLED_LOOPER\n  }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r2)
            androidx.test.internal.platform.os.ControlledLooper r6 = (androidx.test.internal.platform.os.ControlledLooper) r6
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            r0.L$0 = r5     // Catch:{ all -> 0x008e }
            r0.L$1 = r6     // Catch:{ all -> 0x008e }
            r0.label = r3     // Catch:{ all -> 0x008e }
            oOOO0O0O.oO0oOoO0.OooO0O0 r2 = new oOOO0O0O.oO0oOoO0.OooO0O0     // Catch:{ all -> 0x008e }
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)     // Catch:{ all -> 0x008e }
            r2.<init>(r3, r0)     // Catch:{ all -> 0x008e }
            r2.OooOO0()     // Catch:{ all -> 0x008e }
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x008e }
            r3 = 29
            if (r0 < r3) goto L_0x0094
            boolean r0 = r5.isHardwareAccelerated()     // Catch:{ all -> 0x008e }
            if (r0 == 0) goto L_0x0094
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()     // Catch:{ all -> 0x008e }
            androidx.test.core.view.ViewCapture$forceRedraw$2$1 r3 = new androidx.test.core.view.ViewCapture$forceRedraw$2$1     // Catch:{ all -> 0x008e }
            r3.<init>(r2)     // Catch:{ all -> 0x008e }
            r0.registerFrameCommitCallback(r3)     // Catch:{ all -> 0x008e }
            goto L_0x00a6
        L_0x008e:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
            goto L_0x00c5
        L_0x0094:
            androidx.test.core.view.ViewCapture$forceRedraw$2$2 r0 = new androidx.test.core.view.ViewCapture$forceRedraw$2$2     // Catch:{ all -> 0x008e }
            r0.<init>(r2)     // Catch:{ all -> 0x008e }
            r6.element = r0     // Catch:{ all -> 0x008e }
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()     // Catch:{ all -> 0x008e }
            T r3 = r6.element     // Catch:{ all -> 0x008e }
            android.view.ViewTreeObserver$OnDrawListener r3 = (android.view.ViewTreeObserver.OnDrawListener) r3     // Catch:{ all -> 0x008e }
            r0.addOnDrawListener(r3)     // Catch:{ all -> 0x008e }
        L_0x00a6:
            r5.invalidate()     // Catch:{ all -> 0x008e }
            java.lang.Object r0 = r2.OooO()     // Catch:{ all -> 0x008e }
            if (r0 != r1) goto L_0x00b0
            return r1
        L_0x00b0:
            r0 = r5
            r5 = r6
        L_0x00b2:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0030 }
            T r1 = r5.element
            if (r1 == 0) goto L_0x00c4
            android.os.Handler r1 = r0.getHandler()
            androidx.test.core.view.ViewCapture$forceRedraw$3 r2 = new androidx.test.core.view.ViewCapture$forceRedraw$3
            r2.<init>(r0, r5)
            r1.post(r2)
        L_0x00c4:
            return r6
        L_0x00c5:
            T r1 = r5.element
            if (r1 == 0) goto L_0x00d5
            android.os.Handler r1 = r0.getHandler()
            androidx.test.core.view.ViewCapture$forceRedraw$3 r2 = new androidx.test.core.view.ViewCapture$forceRedraw$3
            r2.<init>(r0, r5)
            r1.post(r2)
        L_0x00d5:
            throw r6
        L_0x00d6:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Must be called from view's handler thread"
            java.lang.String r6 = androidx.test.internal.util.Checks.eyd3OXAZgV(r6, r2)
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.test.core.view.ViewCapture.Wja3o2vx62(android.view.View, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object eyd3OXAZgV(View view, Rect rect, C9872eyd3OXAZgV eyd3oxazgv) {
        Bitmap createBitmap = Bitmap.createBitmap(rect != null ? rect.width() : view.getWidth(), rect != null ? rect.height() : view.getHeight(), Bitmap.Config.ARGB_8888);
        C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(rectWidth, … Bitmap.Config.ARGB_8888)");
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
            oooO0O0.OooOO0();
            PixelCopy.Request.Builder OooOO0o = PixelCopy.Request.Builder.ofWindow(view);
            if (rect == null) {
                int[] iArr = {0, 0};
                view.getLocationInWindow(iArr);
                int i2 = iArr[0];
                int i3 = iArr[1];
                rect = new Rect(i2, i3, view.getWidth() + i2, view.getHeight() + i3);
            }
            PixelCopy.Request OooOOO0 = OooOO0o.setSourceRect(rect).setDestinationBitmap(createBitmap).build();
            C8255OooO0o0.OooOO0o(OooOOO0, "ofWindow(this)\n        .…tBitmap)\n        .build()");
            ViewCapture$generateBitmapFromPixelCopy$4$onCopyFinished$1 viewCapture$generateBitmapFromPixelCopy$4$onCopyFinished$1 = new ViewCapture$generateBitmapFromPixelCopy$4$onCopyFinished$1(oooO0O0);
            Handler handler = view.getHandler();
            C8255OooO0o0.OooOO0o(handler, "handler");
            PixelCopy.request(OooOOO0, new HandlerExecutor(handler), viewCapture$generateBitmapFromPixelCopy$4$onCopyFinished$1);
            Object OooO = oooO0O0.OooO();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return OooO;
        } else if (view instanceof SurfaceView) {
            SurfaceView surfaceView = (SurfaceView) view;
            C8347OooO0O0 oooO0O02 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
            oooO0O02.OooOO0();
            PixelCopy.request(surfaceView, rect, createBitmap, new ViewCapture$generateBitmapFromSurfaceViewPixelCopy$2$onCopyFinished$1(oooO0O02, createBitmap), surfaceView.getHandler());
            Object OooO2 = oooO0O02.OooO();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            return OooO2;
        } else {
            Object HISPj7KHQ7 = new ReflectiveField("android.view.ViewRootImpl", "mSurface").HISPj7KHQ7(new ReflectiveMethod(new Class[0]).Wja3o2vx62(view, new Object[0]));
            C8255OooO0o0.OooOO0o(HISPj7KHQ7, "ReflectiveField<Surface>…rface\").get(viewRootImpl)");
            Surface surface = (Surface) HISPj7KHQ7;
            C8347OooO0O0 oooO0O03 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
            oooO0O03.OooOO0();
            int[] iArr2 = {0, 0};
            if (i < 29) {
                view.getLocationInWindow(iArr2);
                Log.w("ViewCapture", "Could not calculate offset of view in surface on API 28, resulting image may have incorrect positioning");
            } else {
                view.getLocationInSurface(iArr2);
            }
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            Rect rect2 = new Rect(i4, i5, view.getWidth() + i4, view.getHeight() + i5);
            Log.d("ViewCapture", "getBoundsInSurface " + rect2);
            if (rect != null) {
                int i6 = rect2.left;
                int i7 = rect2.top;
                rect2 = new Rect(rect.left + i6, rect.top + i7, i6 + rect.right, i7 + rect.bottom);
            }
            PixelCopy.request(surface, rect2, createBitmap, new ViewCapture$generateBitmapFromPixelCopy$2$onCopyFinished$1(oooO0O03, createBitmap), new Handler(Looper.getMainLooper()));
            Object OooO3 = oooO0O03.OooO();
            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
            return OooO3;
        }
    }
}
