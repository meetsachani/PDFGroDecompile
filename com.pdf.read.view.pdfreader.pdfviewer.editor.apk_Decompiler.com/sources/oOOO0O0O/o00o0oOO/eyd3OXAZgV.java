package oOOO0O0O.o00O0OOO;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.o0Oo0oo;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O00o0.C1964OooOO0o;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class eyd3OXAZgV implements HISPj7KHQ7 {
    private static final o0Oo0oo CUES_DISPLAY_PRIORITY_COMPARATOR = o0Oo0oo.natural().onResultOf(new C1964OooOO0o(4)).compound(o0Oo0oo.natural().reverse().onResultOf(new C1964OooOO0o(5)));
    private final List<C2274eyd3OXAZgV> cuesWithTimingList = new ArrayList();

    public final void BsUTWEAMAI(long j) {
        int i = 0;
        while (i < this.cuesWithTimingList.size()) {
            int i2 = (j > this.cuesWithTimingList.get(i).Wja3o2vx62 ? 1 : (j == this.cuesWithTimingList.get(i).Wja3o2vx62 ? 0 : -1));
            if (i2 > 0 && j > this.cuesWithTimingList.get(i).DxDJysLV5r) {
                this.cuesWithTimingList.remove(i);
                i--;
            } else if (i2 < 0) {
                return;
            }
            i++;
        }
    }

    public final boolean DxDJysLV5r(C2274eyd3OXAZgV eyd3oxazgv, long j) {
        long j2 = eyd3oxazgv.Wja3o2vx62;
        C8253OooO0Oo.OooO0oo(j2 != C.TIME_UNSET);
        C8253OooO0Oo.OooO0oo(eyd3oxazgv.eyd3OXAZgV != C.TIME_UNSET);
        boolean z = j2 <= j && j < eyd3oxazgv.DxDJysLV5r;
        for (int size = this.cuesWithTimingList.size() - 1; size >= 0; size--) {
            if (j2 >= this.cuesWithTimingList.get(size).Wja3o2vx62) {
                this.cuesWithTimingList.add(size + 1, eyd3oxazgv);
                return z;
            }
        }
        this.cuesWithTimingList.add(0, eyd3oxazgv);
        return z;
    }

    public final ImmutableList HISPj7KHQ7(long j) {
        if (!this.cuesWithTimingList.isEmpty()) {
            if (j >= this.cuesWithTimingList.get(0).Wja3o2vx62) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.cuesWithTimingList.size(); i++) {
                    C2274eyd3OXAZgV eyd3oxazgv = this.cuesWithTimingList.get(i);
                    if (j >= eyd3oxazgv.Wja3o2vx62 && j < eyd3oxazgv.DxDJysLV5r) {
                        arrayList.add(eyd3oxazgv);
                    }
                    if (j < eyd3oxazgv.Wja3o2vx62) {
                        break;
                    }
                }
                ImmutableList sortedCopyOf = ImmutableList.sortedCopyOf(CUES_DISPLAY_PRIORITY_COMPARATOR, arrayList);
                o00O0O builder = ImmutableList.builder();
                for (int i2 = 0; i2 < sortedCopyOf.size(); i2++) {
                    builder.Oooooo0(((C2274eyd3OXAZgV) sortedCopyOf.get(i2)).HISPj7KHQ7);
                }
                return builder.OoooooO();
            }
        }
        return ImmutableList.of();
    }

    public final long Wja3o2vx62(long j) {
        if (this.cuesWithTimingList.isEmpty()) {
            return C.TIME_UNSET;
        }
        if (j < this.cuesWithTimingList.get(0).Wja3o2vx62) {
            return C.TIME_UNSET;
        }
        long j2 = this.cuesWithTimingList.get(0).Wja3o2vx62;
        for (int i = 0; i < this.cuesWithTimingList.size(); i++) {
            long j3 = this.cuesWithTimingList.get(i).Wja3o2vx62;
            long j4 = this.cuesWithTimingList.get(i).DxDJysLV5r;
            if (j4 > j) {
                if (j3 > j) {
                    break;
                }
                j2 = Math.max(j2, j3);
            } else {
                j2 = Math.max(j2, j4);
            }
        }
        return j2;
    }

    public final void clear() {
        this.cuesWithTimingList.clear();
    }

    public final long eyd3OXAZgV(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            if (i >= this.cuesWithTimingList.size()) {
                break;
            }
            long j3 = this.cuesWithTimingList.get(i).Wja3o2vx62;
            long j4 = this.cuesWithTimingList.get(i).DxDJysLV5r;
            if (j < j3) {
                j2 = j2 == C.TIME_UNSET ? j3 : Math.min(j2, j3);
            } else {
                if (j < j4) {
                    j2 = j2 == C.TIME_UNSET ? j4 : Math.min(j2, j4);
                }
                i++;
            }
        }
        if (j2 != C.TIME_UNSET) {
            return j2;
        }
        return Long.MIN_VALUE;
    }
}
