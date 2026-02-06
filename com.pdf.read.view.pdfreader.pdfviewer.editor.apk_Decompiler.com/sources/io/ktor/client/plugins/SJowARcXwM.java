package io.ktor.client.plugins;

import io.ktor.client.HISPj7KHQ7;
import oOOO0O0O.oO0O00o0.C7692OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM implements C7692OooOoO0 {
    @NotNull
    private final HISPj7KHQ7 client;
    @Nullable
    private io.ktor.client.call.HISPj7KHQ7 currentCall;
    private final int maxSendCount;
    private int sentCount;

    public SJowARcXwM(int i, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "client");
        this.maxSendCount = i;
        this.client = hISPj7KHQ7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(io.ktor.client.request.Wja3o2vx62 r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.client.plugins.HttpSend$DefaultSender$execute$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.client.plugins.HttpSend$DefaultSender$execute$1 r0 = (io.ktor.client.plugins.HttpSend$DefaultSender$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.client.plugins.HttpSend$DefaultSender$execute$1 r0 = new io.ktor.client.plugins.HttpSend$DefaultSender$execute$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            java.lang.Object r6 = r0.L$0
            io.ktor.client.plugins.SJowARcXwM r6 = (io.ktor.client.plugins.SJowARcXwM) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x005d
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            io.ktor.client.call.HISPj7KHQ7 r7 = r5.currentCall
            if (r7 == 0) goto L_0x003e
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oo(r7, r3)
        L_0x003e:
            int r7 = r5.sentCount
            int r2 = r5.maxSendCount
            if (r7 >= r2) goto L_0x0081
            int r7 = r7 + r4
            r5.sentCount = r7
            io.ktor.client.HISPj7KHQ7 r7 = r5.client
            oOOO0O0O.oO0O0O0.R7N8DF4OVS r7 = r7.OooOo0o()
            java.lang.Object r2 = r6.DxDJysLV5r()
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r7.HISPj7KHQ7(r6, r2, r0)
            if (r7 != r1) goto L_0x005c
            return r1
        L_0x005c:
            r6 = r5
        L_0x005d:
            boolean r0 = r7 instanceof io.ktor.client.call.HISPj7KHQ7
            if (r0 == 0) goto L_0x0064
            r3 = r7
            io.ktor.client.call.HISPj7KHQ7 r3 = (io.ktor.client.call.HISPj7KHQ7) r3
        L_0x0064:
            if (r3 == 0) goto L_0x0069
            r6.currentCall = r3
            return r3
        L_0x0069:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to execute send pipeline. Expected [HttpClientCall], but received "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L_0x0081:
            io.ktor.client.plugins.SendCountExceedException r6 = new io.ktor.client.plugins.SendCountExceedException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Max send count "
            r7.<init>(r0)
            int r0 = r5.maxSendCount
            java.lang.String r1 = " exceeded. Consider increasing the property maxSendCount if more is required."
            java.lang.String r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0o0(r7, r0, r1)
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.SJowARcXwM.HISPj7KHQ7(io.ktor.client.request.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
