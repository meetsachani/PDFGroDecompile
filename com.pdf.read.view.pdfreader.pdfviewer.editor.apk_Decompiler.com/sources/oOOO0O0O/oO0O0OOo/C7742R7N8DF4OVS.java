package oOOO0O0O.oO0O0ooO;

import com.ironsource.m5;
import io.ktor.utils.io.pool.HISPj7KHQ7;
import java.nio.ByteBuffer;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOO.C9761HISPj7KHQ7;
import oOOO0O0O.oOo00OOO.C9762Wja3o2vx62;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0ooO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7742R7N8DF4OVS extends HISPj7KHQ7 {
    @NotNull
    private final C9761HISPj7KHQ7 allocator;
    private final int bufferSize = 4096;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7742R7N8DF4OVS() {
        super(1000);
        C9762Wja3o2vx62 wja3o2vx62 = C9762Wja3o2vx62.HISPj7KHQ7;
        this.allocator = wja3o2vx62;
    }

    public final Object DxDJysLV5r(Object obj) {
        C7750eyd3OXAZgV eyd3oxazgv = (C7750eyd3OXAZgV) obj;
        eyd3oxazgv.OooOo0o();
        eyd3oxazgv.OooO0oo();
        return eyd3oxazgv;
    }

    public final void OooO0O0(Object obj) {
        C7750eyd3OXAZgV eyd3oxazgv = (C7750eyd3OXAZgV) obj;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, m5.p);
        C9761HISPj7KHQ7 hISPj7KHQ7 = this.allocator;
        ByteBuffer SJowARcXwM = eyd3oxazgv.SJowARcXwM();
        ((C9762Wja3o2vx62) hISPj7KHQ7).getClass();
        C8255OooO0o0.OooOOO0(SJowARcXwM, m5.p);
        eyd3oxazgv.OooOo0O();
    }

    public final Object OooO0oo() {
        C9761HISPj7KHQ7 hISPj7KHQ7 = this.allocator;
        int i = this.bufferSize;
        ((C9762Wja3o2vx62) hISPj7KHQ7).getClass();
        ByteBuffer allocate = ByteBuffer.allocate(i);
        C8255OooO0o0.OooOO0o(allocate, "allocate(size)");
        int i2 = C9763eyd3OXAZgV.HISPj7KHQ7;
        return new C7750eyd3OXAZgV(allocate, (C7750eyd3OXAZgV) null, this);
    }

    public final void OooOOOo(Object obj) {
        C7750eyd3OXAZgV eyd3oxazgv = (C7750eyd3OXAZgV) obj;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, m5.p);
        if (((long) eyd3oxazgv.SJowARcXwM().limit()) != ((long) this.bufferSize)) {
            throw new IllegalStateException(("Buffer size mismatch. Expected: " + this.bufferSize + ", actual: " + ((long) eyd3oxazgv.SJowARcXwM().limit())).toString());
        } else if (eyd3oxazgv == C7750eyd3OXAZgV.Empty) {
            throw new IllegalStateException("ChunkBuffer.Empty couldn't be recycled".toString());
        } else if (eyd3oxazgv == C7750eyd3OXAZgV.Empty) {
            throw new IllegalStateException("Empty instance couldn't be recycled".toString());
        } else if (eyd3oxazgv.OooOOoo() != 0) {
            throw new IllegalStateException("Unable to clear buffer: it is still in use.".toString());
        } else if (eyd3oxazgv.OooOOo0() != null) {
            throw new IllegalStateException("Recycled instance shouldn't be a part of a chain.".toString());
        } else if (eyd3oxazgv.OooOOo() != null) {
            throw new IllegalStateException("Recycled instance shouldn't be a view or another buffer.".toString());
        }
    }
}
