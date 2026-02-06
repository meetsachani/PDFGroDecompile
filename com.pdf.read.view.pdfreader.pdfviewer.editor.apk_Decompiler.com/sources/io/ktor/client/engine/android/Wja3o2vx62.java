package io.ktor.client.engine.android;

import java.util.List;
import oOOO0O0O.oO0O0O.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import org.jetbrains.annotations.NotNull;

public abstract class Wja3o2vx62 {
    /* access modifiers changed from: private */
    @NotNull
    public static final List<OooOOO0> METHODS_WITHOUT_BODY = OooOO0O.o00Ooo(OooOOO0.Get, OooOOO0.Head);

    static {
        int i = OooOOO0.HISPj7KHQ7;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0087, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0088, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008b, code lost:
        throw r6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS r4, java.io.OutputStream r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.client.engine.android.AndroidClientEngineKt$writeTo$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.client.engine.android.AndroidClientEngineKt$writeTo$1 r0 = (io.ktor.client.engine.android.AndroidClientEngineKt$writeTo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.engine.android.AndroidClientEngineKt$writeTo$1 r0 = new io.ktor.client.engine.android.AndroidClientEngineKt$writeTo$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r3) goto L_0x0039
            r4 = 2
            if (r2 != r4) goto L_0x0031
            java.lang.Object r4 = r0.L$0
            r5 = r4
            java.io.Closeable r5 = (java.io.Closeable) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x002f }
            goto L_0x0077
        L_0x002f:
            r4 = move-exception
            goto L_0x0086
        L_0x0031:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            java.lang.Object r4 = r0.L$0
            r5 = r4
            java.io.Closeable r5 = (java.io.Closeable) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x002f }
            goto L_0x006d
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            boolean r6 = r4 instanceof oOOO0O0O.oOo0oooO.C9937Wja3o2vx62     // Catch:{ all -> 0x002f }
            if (r6 == 0) goto L_0x0053
            oOOO0O0O.oOo0oooO.Wja3o2vx62 r4 = (oOOO0O0O.oOo0oooO.C9937Wja3o2vx62) r4     // Catch:{ all -> 0x002f }
            byte[] r4 = r4.DxDJysLV5r()     // Catch:{ all -> 0x002f }
            r5.write(r4)     // Catch:{ all -> 0x002f }
            goto L_0x0077
        L_0x0053:
            boolean r6 = r4 instanceof oOOO0O0O.oOo0oooO.C9930DxDJysLV5r     // Catch:{ all -> 0x002f }
            if (r6 == 0) goto L_0x0073
            oOOO0O0O.oOo0oooO.DxDJysLV5r r4 = (oOOO0O0O.oOo0oooO.C9930DxDJysLV5r) r4     // Catch:{ all -> 0x002f }
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r4 = r4.DxDJysLV5r()     // Catch:{ all -> 0x002f }
            r0.L$0 = r5     // Catch:{ all -> 0x002f }
            r0.label = r3     // Catch:{ all -> 0x002f }
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r6 = io.ktor.utils.io.jvm.javaio.R7N8DF4OVS.HISPj7KHQ7(r4, r5, r2, r0)     // Catch:{ all -> 0x002f }
            if (r6 != r1) goto L_0x006d
            return r1
        L_0x006d:
            java.lang.Number r6 = (java.lang.Number) r6     // Catch:{ all -> 0x002f }
            r6.longValue()     // Catch:{ all -> 0x002f }
            goto L_0x0077
        L_0x0073:
            boolean r6 = r4 instanceof oOOO0O0O.oOo0oooO.C9939eyd3OXAZgV     // Catch:{ all -> 0x002f }
            if (r6 == 0) goto L_0x0080
        L_0x0077:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x002f }
            r4 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x0080:
            io.ktor.client.call.UnsupportedContentTypeException r6 = new io.ktor.client.call.UnsupportedContentTypeException     // Catch:{ all -> 0x002f }
            r6.<init>(r4)     // Catch:{ all -> 0x002f }
            throw r6     // Catch:{ all -> 0x002f }
        L_0x0086:
            throw r4     // Catch:{ all -> 0x0087 }
        L_0x0087:
            r6 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.android.Wja3o2vx62.Wja3o2vx62(oOOO0O0O.oOo0oooO.R7N8DF4OVS, java.io.OutputStream, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
