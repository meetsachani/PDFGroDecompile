package io.ktor.utils.io.jvm.javaio;

import oOOO0O0O.oO0O.C7665Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;

public final class DxDJysLV5r extends Wja3o2vx62 {
    public final /* synthetic */ C7665Wja3o2vx62 Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(C8395OoooOoO ooooOoO, C7665Wja3o2vx62 wja3o2vx62) {
        super(ooooOoO);
        this.Wja3o2vx62 = wja3o2vx62;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0057 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0084  */
    public final java.lang.Object cWbN6pumKk(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1 r0 = (io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1 r0 = new io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1$loop$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.jvm.javaio.DxDJysLV5r r2 = (io.ktor.utils.io.jvm.javaio.DxDJysLV5r) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x007b
        L_0x002e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0036:
            java.lang.Object r2 = r0.L$1
            io.ktor.utils.io.jvm.javaio.Wja3o2vx62 r2 = (io.ktor.utils.io.jvm.javaio.Wja3o2vx62) r2
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.jvm.javaio.DxDJysLV5r r2 = (io.ktor.utils.io.jvm.javaio.DxDJysLV5r) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0058
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = 0
            r2 = r9
        L_0x0047:
            r2.result = r10
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = io.ktor.utils.io.jvm.javaio.Wja3o2vx62.eyd3OXAZgV(r2, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r10 != r1) goto L_0x0058
            return r1
        L_0x0058:
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.ByteArray"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r10, r5)
            byte[] r10 = (byte[]) r10
            oOOO0O0O.oO0O.Wja3o2vx62 r5 = r2.Wja3o2vx62
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r5 = r5.channel
            int r6 = r2.BsUTWEAMAI()
            int r7 = r2.DxDJysLV5r()
            r0.L$0 = r2
            r8 = 0
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r10 = r5.OooOOOO(r10, r6, r7, r0)
            if (r10 != r1) goto L_0x007b
            return r1
        L_0x007b:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r5 = -1
            if (r10 != r5) goto L_0x0047
            oOOO0O0O.oO0O.Wja3o2vx62 r0 = r2.Wja3o2vx62
            oOOO0O0O.oO0oOoO0.OooOO0O r0 = r0.context
            oOOO0O0O.oO0oOoO0.Ooooo00 r0 = (oOOO0O0O.oO0oOoO0.C8397Ooooo00) r0
            r0.Ooooooo()
            r2.result = r10
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.javaio.DxDJysLV5r.cWbN6pumKk(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
