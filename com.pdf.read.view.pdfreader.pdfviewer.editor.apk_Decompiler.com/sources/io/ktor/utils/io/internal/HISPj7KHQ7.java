package io.ktor.utils.io.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8358OooOOO0;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final /* synthetic */ AtomicReferenceFieldUpdater suspension$FU = AtomicReferenceFieldUpdater.newUpdater(HISPj7KHQ7.class, Object.class, "suspension");
    @NotNull
    private volatile /* synthetic */ Object suspension;

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object DxDJysLV5r(kotlin.jvm.functions.Function0 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.internal.AwaitingSlot$trySuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.internal.AwaitingSlot$trySuspend$1 r0 = (io.ktor.utils.io.internal.AwaitingSlot$trySuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.internal.AwaitingSlot$trySuspend$1 r0 = new io.ktor.utils.io.internal.AwaitingSlot$trySuspend$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0032
            if (r2 != r4) goto L_0x002a
            int r7 = r0.I$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0062
        L_0x002a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0032:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            oOOO0O0O.oO0oOoO0.Ooooo00 r8 = oOOO0O0O.o00O0O.SJowARcXwM.eyd3OXAZgV()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = suspension$FU
        L_0x003b:
            r5 = 0
            boolean r5 = r2.compareAndSet(r6, r5, r8)
            if (r5 == 0) goto L_0x005b
            java.lang.Object r7 = r7.invoke()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x0061
            r0.I$0 = r4
            r0.label = r4
            java.lang.Object r7 = r8.OoooOoO(r0)
            if (r7 != r1) goto L_0x0059
            return r1
        L_0x0059:
            r7 = r4
            goto L_0x0062
        L_0x005b:
            java.lang.Object r5 = r2.get(r6)
            if (r5 == 0) goto L_0x003b
        L_0x0061:
            r7 = r3
        L_0x0062:
            if (r7 == 0) goto L_0x0065
            r3 = r4
        L_0x0065:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.internal.HISPj7KHQ7.DxDJysLV5r(kotlin.jvm.functions.Function0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void HISPj7KHQ7(Throwable th) {
        C8355OooOO0O oooOO0O = (C8355OooOO0O) suspension$FU.getAndSet(this, (Object) null);
        if (oooOO0O != null) {
            if (th != null) {
                ((C8397Ooooo00) oooOO0O).OoooOOO(new C8358OooOOO0(false, th));
            } else {
                ((C8397Ooooo00) oooOO0O).Ooooooo();
            }
        }
    }

    public final void Wja3o2vx62() {
        C8355OooOO0O oooOO0O = (C8355OooOO0O) suspension$FU.getAndSet(this, (Object) null);
        if (oooOO0O != null) {
            ((C8397Ooooo00) oooOO0O).Ooooooo();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(kotlin.jvm.functions.Function0 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.internal.AwaitingSlot$sleep$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.internal.AwaitingSlot$sleep$1 r0 = (io.ktor.utils.io.internal.AwaitingSlot$sleep$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.internal.AwaitingSlot$sleep$1 r0 = new io.ktor.utils.io.internal.AwaitingSlot$sleep$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.internal.HISPj7KHQ7 r5 = (io.ktor.utils.io.internal.HISPj7KHQ7) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0042
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r4.DxDJysLV5r(r5, r0)
            if (r6 != r1) goto L_0x0041
            return r1
        L_0x0041:
            r5 = r4
        L_0x0042:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L_0x004d
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x004d:
            r5.Wja3o2vx62()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.internal.HISPj7KHQ7.eyd3OXAZgV(kotlin.jvm.functions.Function0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
