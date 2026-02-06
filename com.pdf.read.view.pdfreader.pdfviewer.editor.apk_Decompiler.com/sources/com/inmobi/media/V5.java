package com.inmobi.media;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class V5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4429b;
    public int c;
    public int d;

    public V5(FrameLayout frameLayout, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(frameLayout, "view");
        this.a = frameLayout;
        this.f4429b = f5Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004f, code lost:
        r1 = r5.f4429b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0051, code lost:
        if (r1 != null) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0053, code lost:
        r2 = com.inmobi.media.Y5.a;
        ((com.inmobi.media.C5825g5) r1).b(r2, com.inmobi.media.Ed.a(r0, com.inmobi.media.C5871j6.a(r2, "access$getTAG$p(...)", "SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); ")));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onGlobalLayout() {
        /*
            r5 = this;
            com.inmobi.media.f5 r0 = r5.f4429b     // Catch:{ Exception -> 0x0013 }
            if (r0 == 0) goto L_0x0015
            java.lang.String r1 = com.inmobi.media.Y5.a     // Catch:{ Exception -> 0x0013 }
            java.lang.String r2 = "access$getTAG$p(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)     // Catch:{ Exception -> 0x0013 }
            java.lang.String r2 = "close called"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x0013 }
            r0.a(r1, r2)     // Catch:{ Exception -> 0x0013 }
            goto L_0x0015
        L_0x0013:
            r0 = move-exception
            goto L_0x004f
        L_0x0015:
            android.widget.FrameLayout r0 = r5.a     // Catch:{ Exception -> 0x0013 }
            int r0 = r0.getWidth()     // Catch:{ Exception -> 0x0013 }
            float r0 = (float) r0     // Catch:{ Exception -> 0x0013 }
            float r1 = com.inmobi.media.N3.b()     // Catch:{ Exception -> 0x0013 }
            float r0 = r0 / r1
            int r0 = com.inmobi.media.C6083y2.b(r0)     // Catch:{ Exception -> 0x0013 }
            r5.c = r0     // Catch:{ Exception -> 0x0013 }
            android.widget.FrameLayout r0 = r5.a     // Catch:{ Exception -> 0x0013 }
            int r0 = r0.getHeight()     // Catch:{ Exception -> 0x0013 }
            float r0 = (float) r0     // Catch:{ Exception -> 0x0013 }
            float r1 = com.inmobi.media.N3.b()     // Catch:{ Exception -> 0x0013 }
            float r0 = r0 / r1
            int r0 = com.inmobi.media.C6083y2.b(r0)     // Catch:{ Exception -> 0x0013 }
            r5.d = r0     // Catch:{ Exception -> 0x0013 }
            android.widget.FrameLayout r0 = r5.a     // Catch:{ Exception -> 0x0013 }
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()     // Catch:{ Exception -> 0x0013 }
            r0.removeOnGlobalLayoutListener(r5)     // Catch:{ Exception -> 0x0013 }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0013 }
            monitor-enter(r0)     // Catch:{ Exception -> 0x0013 }
            r0.notify()     // Catch:{ all -> 0x004c }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x004c }
            monitor-exit(r0)     // Catch:{ Exception -> 0x0013 }
            goto L_0x0066
        L_0x004c:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ Exception -> 0x0013 }
            throw r1     // Catch:{ Exception -> 0x0013 }
        L_0x004f:
            com.inmobi.media.f5 r1 = r5.f4429b
            if (r1 == 0) goto L_0x0066
            java.lang.String r2 = com.inmobi.media.Y5.a
            java.lang.String r3 = "access$getTAG$p(...)"
            java.lang.String r4 = "SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); "
            java.lang.StringBuilder r3 = com.inmobi.media.C5871j6.a(r2, r3, r4)
            java.lang.String r0 = com.inmobi.media.Ed.a(r0, r3)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r2, r0)
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.V5.onGlobalLayout():void");
    }
}
