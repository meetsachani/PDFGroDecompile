package oOOO0O0O.oO0O0ooo;

import com.ironsource.m5;
import java.nio.ByteBuffer;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import oOOO0O0O.ooo0o.OooO0O0;
import oOOO0O0O.ooo0o.cWbN6pumKk;

/* renamed from: oOOO0O0O.oO0O0ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7749Wja3o2vx62 implements BsUTWEAMAI {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7749Wja3o2vx62(int i) {
        this.o0000OO0 = i;
    }

    public final Object OooooO0() {
        switch (this.o0000OO0) {
            case 0:
                ByteBuffer allocate = ByteBuffer.allocate(4096);
                C8255OooO0o0.OooOO0o(allocate, "allocate(size)");
                int i = C9763eyd3OXAZgV.HISPj7KHQ7;
                return new C7750eyd3OXAZgV(allocate, (C7750eyd3OXAZgV) null, this);
            case 1:
                throw new UnsupportedOperationException("This pool doesn't support borrow");
            default:
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(cWbN6pumKk.HISPj7KHQ7());
                C8255OooO0o0.OooOO0o(allocateDirect, "allocateDirect(BUFFER_SIZE)");
                return new OooO0O0(8, allocateDirect);
        }
    }

    public final void Wja3o2vx62(Object obj) {
        C8255OooO0o0.OooOOO0(obj, m5.p);
    }

    public final void close() {
    }

    public void o00000O0(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C7750eyd3OXAZgV eyd3oxazgv = (C7750eyd3OXAZgV) obj;
                C8255OooO0o0.OooOOO0(eyd3oxazgv, m5.p);
                C8255OooO0o0.OooOOO0(eyd3oxazgv.SJowARcXwM(), m5.p);
                return;
            case 1:
                C8255OooO0o0.OooOOO0((C7750eyd3OXAZgV) obj, m5.p);
                return;
            default:
                Wja3o2vx62(obj);
                return;
        }
    }
}
