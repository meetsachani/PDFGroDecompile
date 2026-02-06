package oOOO0O0O.oO0O0ooO;

import com.ironsource.m5;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0OO00.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0ooO.OooO00o  reason: case insensitive filesystem */
public final class C7740OooO00o extends R7N8DF4OVS {
    @NotNull
    private final ByteBuffer instance;
    @NotNull
    private final Function1<ByteBuffer, Unit> release;

    public C7740OooO00o(ByteBuffer byteBuffer, Function1 function1) {
        this.instance = byteBuffer;
        this.release = function1;
    }

    public final Object DxDJysLV5r() {
        ByteBuffer byteBuffer = this.instance;
        C8255OooO0o0.OooOOO0(byteBuffer, "buffer");
        int i = C9763eyd3OXAZgV.HISPj7KHQ7;
        ByteBuffer order = byteBuffer.slice().order(ByteOrder.BIG_ENDIAN);
        C8255OooO0o0.OooOO0o(order, "buffer.slice().order(ByteOrder.BIG_ENDIAN)");
        return new C7750eyd3OXAZgV(order, (C7750eyd3OXAZgV) null, this);
    }

    public final void eyd3OXAZgV(Object obj) {
        C8255OooO0o0.OooOOO0((C7750eyd3OXAZgV) obj, m5.p);
        this.release.invoke(this.instance);
    }
}
