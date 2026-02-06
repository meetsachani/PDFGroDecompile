package io.ktor.client.engine.android;

public abstract class DxDJysLV5r {
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0064, code lost:
        if ((r6 != null ? oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, "timed out", false) : false) != false) goto L_0x0068;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(java.net.HttpURLConnection r4, oOOO0O0O.oO0O0O0.eyd3OXAZgV r5, kotlin.jvm.functions.Function1 r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.client.engine.android.AndroidURLConnectionUtilsKt$timeoutAwareConnection$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.client.engine.android.AndroidURLConnectionUtilsKt$timeoutAwareConnection$1 r0 = (io.ktor.client.engine.android.AndroidURLConnectionUtilsKt$timeoutAwareConnection$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.engine.android.AndroidURLConnectionUtilsKt$timeoutAwareConnection$1 r0 = new io.ktor.client.engine.android.AndroidURLConnectionUtilsKt$timeoutAwareConnection$1
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r4 = r0.L$1
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Object r5 = r0.L$0
            oOOO0O0O.oO0O0O0.eyd3OXAZgV r5 = (oOOO0O0O.oO0O0O0.eyd3OXAZgV) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x004d
        L_0x002f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r4 = r6.invoke(r4)     // Catch:{ all -> 0x003f }
            return r4
        L_0x003f:
            r4 = move-exception
            r0.L$0 = r5
            r0.L$1 = r4
            r0.label = r3
            java.lang.Object r6 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0oo(r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x004d:
            boolean r6 = r4 instanceof java.net.SocketTimeoutException
            if (r6 != 0) goto L_0x0068
            boolean r6 = r4 instanceof java.net.ConnectException
            r7 = 0
            if (r6 == 0) goto L_0x0067
            java.lang.String r6 = r4.getMessage()
            if (r6 == 0) goto L_0x0063
            java.lang.String r0 = "timed out"
            boolean r6 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, r0, r7)
            goto L_0x0064
        L_0x0063:
            r6 = r7
        L_0x0064:
            if (r6 == 0) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r3 = r7
        L_0x0068:
            if (r3 == 0) goto L_0x00a2
            int r6 = oOOO0O0O.oO0O00o0.OooOo.HISPj7KHQ7
            java.lang.String r6 = "request"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r6)
            io.ktor.client.network.sockets.ConnectTimeoutException r6 = new io.ktor.client.network.sockets.ConnectTimeoutException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Connect timeout has expired [url="
            r7.<init>(r0)
            io.ktor.http.SJowARcXwM r0 = r5.SJowARcXwM()
            r7.append(r0)
            java.lang.String r0 = ", connect_timeout="
            r7.append(r0)
            io.ktor.client.plugins.OyIbF7L6XB r0 = oOOO0O0O.oO0O00o0.C7690OooOo0o.HISPj7KHQ7
            java.lang.Object r5 = r5.eyd3OXAZgV()
            oOOO0O0O.oO0O00o0.OooOo0O r5 = (oOOO0O0O.oO0O00o0.C7689OooOo0O) r5
            if (r5 == 0) goto L_0x0096
            java.lang.Long r5 = r5.eyd3OXAZgV()
            if (r5 != 0) goto L_0x0098
        L_0x0096:
            java.lang.String r5 = "unknown"
        L_0x0098:
            java.lang.String r0 = " ms]"
            java.lang.String r5 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0(r7, r5, r0)
            r6.<init>(r5, r4)
            r4 = r6
        L_0x00a2:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.android.DxDJysLV5r.HISPj7KHQ7(java.net.HttpURLConnection, oOOO0O0O.oO0O0O0.eyd3OXAZgV, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
