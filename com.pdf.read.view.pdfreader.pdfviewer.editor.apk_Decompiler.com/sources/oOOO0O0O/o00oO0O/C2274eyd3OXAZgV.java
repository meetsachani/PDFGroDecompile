package oOOO0O0O.o00OO0o;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;

/* renamed from: oOOO0O0O.o00OO0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2274eyd3OXAZgV {
    public final long DxDJysLV5r;
    public final ImmutableList HISPj7KHQ7;
    public final long Wja3o2vx62;
    public final long eyd3OXAZgV;

    public C2274eyd3OXAZgV(List list, long j, long j2) {
        this.HISPj7KHQ7 = ImmutableList.copyOf(list);
        this.Wja3o2vx62 = j;
        this.eyd3OXAZgV = j2;
        long j3 = C.TIME_UNSET;
        if (!(j == C.TIME_UNSET || j2 == C.TIME_UNSET)) {
            j3 = j + j2;
        }
        this.DxDJysLV5r = j3;
    }
}
