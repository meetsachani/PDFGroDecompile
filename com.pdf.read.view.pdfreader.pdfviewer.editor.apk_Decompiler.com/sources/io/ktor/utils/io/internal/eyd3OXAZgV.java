package io.ktor.utils.io.internal;

import io.ktor.utils.io.HISPj7KHQ7;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O0oo0.OooOO0O;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooo0o.OooO;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV implements OooOO0O {
    @NotNull
    private ByteBuffer byteBuffer = C7750eyd3OXAZgV.Empty.SJowARcXwM();
    @NotNull
    private HISPj7KHQ7 current;
    private int locked;
    @NotNull
    private OooO ringBufferCapacity = this.current.Oooo0OO().Wja3o2vx62;
    @NotNull
    private C7750eyd3OXAZgV view = C7750eyd3OXAZgV.Empty;

    public eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "channel");
        this.current = hISPj7KHQ7.o00Ooo();
        int i = C7750eyd3OXAZgV.HISPj7KHQ7;
    }

    public final void BsUTWEAMAI() {
        int i = this.locked;
        if (i > 0) {
            this.ringBufferCapacity.HISPj7KHQ7(i);
            this.locked = 0;
        }
        this.current.oo000o();
        this.current.o0O0O00();
    }

    public final void DxDJysLV5r() {
        HISPj7KHQ7 o00Ooo = this.current.o00Ooo();
        this.current = o00Ooo;
        ByteBuffer o0ooOoO = o00Ooo.o0ooOoO();
        if (o0ooOoO != null) {
            this.byteBuffer = o0ooOoO;
            ByteBuffer byteBuffer2 = this.current.Oooo0OO().HISPj7KHQ7;
            C8255OooO0o0.OooOOO0(byteBuffer2, "buffer");
            int i = C9763eyd3OXAZgV.HISPj7KHQ7;
            ByteBuffer order = byteBuffer2.slice().order(ByteOrder.BIG_ENDIAN);
            C8255OooO0o0.OooOO0o(order, "buffer.slice().order(ByteOrder.BIG_ENDIAN)");
            C7750eyd3OXAZgV eyd3oxazgv = new C7750eyd3OXAZgV(order, (C7750eyd3OXAZgV) null, (BsUTWEAMAI) null);
            this.view = eyd3oxazgv;
            C6676OooO0o.o00000o0(eyd3oxazgv, this.byteBuffer);
            this.ringBufferCapacity = this.current.Oooo0OO().Wja3o2vx62;
        }
    }

    public final Object HISPj7KHQ7(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        if (this.current.Oooo0oo() != null) {
            Object R7N8DF4OVS = R7N8DF4OVS(i, eyd3oxazgv);
            return R7N8DF4OVS == CoroutineSingletons.COROUTINE_SUSPENDED ? R7N8DF4OVS : Unit.INSTANCE;
        }
        int i2 = this.locked;
        if (i2 >= i) {
            return Unit.INSTANCE;
        }
        if (i2 > 0) {
            this.ringBufferCapacity.HISPj7KHQ7(i2);
            this.locked = 0;
        }
        Object o000000 = this.current.o000000(i, eyd3oxazgv);
        return o000000 == CoroutineSingletons.COROUTINE_SUSPENDED ? o000000 : Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R7N8DF4OVS(int r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.internal.WriteSessionImpl$tryAwaitJoinSwitch$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.internal.WriteSessionImpl$tryAwaitJoinSwitch$1 r0 = (io.ktor.utils.io.internal.WriteSessionImpl$tryAwaitJoinSwitch$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.internal.WriteSessionImpl$tryAwaitJoinSwitch$1 r0 = new io.ktor.utils.io.internal.WriteSessionImpl$tryAwaitJoinSwitch$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.internal.eyd3OXAZgV r5 = (io.ktor.utils.io.internal.eyd3OXAZgV) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x005f
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            int r6 = r4.locked
            if (r6 <= 0) goto L_0x0042
            oOOO0O0O.ooo0o.OooO r2 = r4.ringBufferCapacity
            r2.HISPj7KHQ7(r6)
            r6 = 0
            r4.locked = r6
        L_0x0042:
            io.ktor.utils.io.HISPj7KHQ7 r6 = r4.current
            r6.Oooo0oO(r3)
            io.ktor.utils.io.HISPj7KHQ7 r6 = r4.current
            r6.oo000o()
            io.ktor.utils.io.HISPj7KHQ7 r6 = r4.current
            r6.o0O0O00()
            io.ktor.utils.io.HISPj7KHQ7 r6 = r4.current
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r6.o000000(r5, r0)
            if (r5 != r1) goto L_0x005e
            return r1
        L_0x005e:
            r5 = r4
        L_0x005f:
            io.ktor.utils.io.HISPj7KHQ7 r6 = r5.current
            io.ktor.utils.io.HISPj7KHQ7 r6 = r6.o00Ooo()
            r5.current = r6
            java.nio.ByteBuffer r6 = r6.o0ooOoO()
            if (r6 != 0) goto L_0x006e
            goto L_0x00a5
        L_0x006e:
            r5.byteBuffer = r6
            io.ktor.utils.io.HISPj7KHQ7 r6 = r5.current
            oOOO0O0O.ooo0o.OooO0oO r6 = r6.Oooo0OO()
            java.nio.ByteBuffer r6 = r6.HISPj7KHQ7
            java.lang.String r0 = "buffer"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = new oOOO0O0O.oO0O0ooo.eyd3OXAZgV
            int r1 = oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV.HISPj7KHQ7
            java.nio.ByteBuffer r6 = r6.slice()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            java.nio.ByteBuffer r6 = r6.order(r1)
            java.lang.String r1 = "buffer.slice().order(ByteOrder.BIG_ENDIAN)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r1)
            r1 = 0
            r0.<init>(r6, r1, r1)
            r5.view = r0
            java.nio.ByteBuffer r6 = r5.byteBuffer
            oOOO0O0O.o0ooO00o.C6676OooO0o.o00000o0(r0, r6)
            io.ktor.utils.io.HISPj7KHQ7 r6 = r5.current
            oOOO0O0O.ooo0o.OooO0oO r6 = r6.Oooo0OO()
            oOOO0O0O.ooo0o.OooO r6 = r6.Wja3o2vx62
            r5.ringBufferCapacity = r6
        L_0x00a5:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.internal.eyd3OXAZgV.R7N8DF4OVS(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void Wja3o2vx62(int i) {
        int i2;
        if (i >= 0 && i <= (i2 = this.locked)) {
            this.locked = i2 - i;
            HISPj7KHQ7 hISPj7KHQ7 = this.current;
            ByteBuffer byteBuffer2 = this.byteBuffer;
            OooO oooO = this.ringBufferCapacity;
            hISPj7KHQ7.getClass();
            C8255OooO0o0.OooOOO0(byteBuffer2, "buffer");
            C8255OooO0o0.OooOOO0(oooO, "capacity");
            hISPj7KHQ7.Oooo00O(byteBuffer2, oooO, i);
        } else if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Written bytes count shouldn't be negative: "));
        } else {
            throw new IllegalStateException(C2371HISPj7KHQ7.OooO0o0(C2371HISPj7KHQ7.OooOO0(i, "Unable to mark ", " bytes as written: only "), this.locked, " were pre-locked."));
        }
    }

    public final C7750eyd3OXAZgV eyd3OXAZgV(int i) {
        int i2;
        int i3 = this.locked;
        OooO oooO = this.ringBufferCapacity;
        while (true) {
            i2 = oooO._availableForWrite$internal;
            if (i2 >= 0) {
                if (OooO.Wja3o2vx62.compareAndSet(oooO, i2, 0)) {
                    break;
                }
            } else {
                i2 = 0;
                break;
            }
        }
        int i4 = i2 + i3;
        this.locked = i4;
        if (i4 < i) {
            return null;
        }
        this.current.OoooO0O(i4, this.byteBuffer);
        if (this.byteBuffer.remaining() < i) {
            return null;
        }
        C6676OooO0o.o00000o0(this.view, this.byteBuffer);
        return this.view;
    }
}
