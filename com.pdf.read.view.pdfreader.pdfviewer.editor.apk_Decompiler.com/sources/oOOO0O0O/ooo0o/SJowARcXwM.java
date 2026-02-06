package oOOO0O0O.ooo0o;

import io.ktor.utils.io.HISPj7KHQ7;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.oO0O0oo0.OooO;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM implements OooO {
    @NotNull
    private final HISPj7KHQ7 channel;
    private int lastAvailable;
    @NotNull
    private C7750eyd3OXAZgV lastView = C7750eyd3OXAZgV.Empty;

    public SJowARcXwM(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "channel");
        this.channel = hISPj7KHQ7;
        int i = C7750eyd3OXAZgV.HISPj7KHQ7;
    }

    public final void HISPj7KHQ7() {
        int i = C7750eyd3OXAZgV.HISPj7KHQ7;
        Wja3o2vx62(C7750eyd3OXAZgV.Empty);
    }

    public final int OooO(int i) {
        HISPj7KHQ7();
        int min = Math.min(this.channel.OooO00o(), i);
        this.channel.OooOOoo(min);
        return min;
    }

    public final Object OooOOoo(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        HISPj7KHQ7();
        return this.channel.OooO(i, eyd3oxazgv);
    }

    public final void Wja3o2vx62(C7750eyd3OXAZgV eyd3oxazgv) {
        int i = this.lastAvailable;
        C7750eyd3OXAZgV eyd3oxazgv2 = this.lastView;
        int OooO0O0 = i - (eyd3oxazgv2.OooO0O0() - eyd3oxazgv2.OyIbF7L6XB());
        if (OooO0O0 > 0) {
            this.channel.OooOOoo(OooO0O0);
        }
        this.lastView = eyd3oxazgv;
        this.lastAvailable = eyd3oxazgv.OooO0O0() - eyd3oxazgv.OyIbF7L6XB();
    }

    public final C7750eyd3OXAZgV eyd3OXAZgV(int i) {
        ByteBuffer eyd3OXAZgV = this.channel.eyd3OXAZgV(0, i);
        if (eyd3OXAZgV == null) {
            return null;
        }
        int i2 = C9763eyd3OXAZgV.HISPj7KHQ7;
        ByteBuffer order = eyd3OXAZgV.slice().order(ByteOrder.BIG_ENDIAN);
        C8255OooO0o0.OooOO0o(order, "buffer.slice().order(ByteOrder.BIG_ENDIAN)");
        C7750eyd3OXAZgV eyd3oxazgv = new C7750eyd3OXAZgV(order, (C7750eyd3OXAZgV) null, (BsUTWEAMAI) null);
        eyd3oxazgv.OooO();
        Wja3o2vx62(eyd3oxazgv);
        return eyd3oxazgv;
    }
}
