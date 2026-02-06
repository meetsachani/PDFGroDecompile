package oOOO0O0O.o00O0OO0;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;
import oOOO0O0O.o00O00o0.C1986Oooo0oO;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO0OO implements C2118OooooO0 {
    private long lastAudioVideoBufferedPositionUs;
    private final ImmutableList<OooO0O0> loadersWithTrackTypes;

    public OooO0OO(List list, List list2) {
        o00O0O builder = ImmutableList.builder();
        C8253OooO0Oo.OooO0oo(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            builder.Ooooo0o(new OooO0O0((C2118OooooO0) list.get(i), (List) list2.get(i)));
        }
        this.loadersWithTrackTypes = builder.OoooooO();
        this.lastAudioVideoBufferedPositionUs = C.TIME_UNSET;
    }

    public final boolean HISPj7KHQ7(C1986Oooo0oO oooo0oO) {
        boolean z;
        boolean z2 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (int i = 0; i < this.loadersWithTrackTypes.size(); i++) {
                long nextLoadPositionUs2 = this.loadersWithTrackTypes.get(i).getNextLoadPositionUs();
                boolean z3 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= oooo0oO.HISPj7KHQ7;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z3) {
                    z |= this.loadersWithTrackTypes.get(i).HISPj7KHQ7(oooo0oO);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    public final long getBufferedPositionUs() {
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        for (int i = 0; i < this.loadersWithTrackTypes.size(); i++) {
            OooO0O0 oooO0O0 = this.loadersWithTrackTypes.get(i);
            long bufferedPositionUs = oooO0O0.getBufferedPositionUs();
            if ((oooO0O0.eyd3OXAZgV().contains(1) || oooO0O0.eyd3OXAZgV().contains(2) || oooO0O0.eyd3OXAZgV().contains(4)) && bufferedPositionUs != Long.MIN_VALUE) {
                j = Math.min(j, bufferedPositionUs);
            }
            if (bufferedPositionUs != Long.MIN_VALUE) {
                j2 = Math.min(j2, bufferedPositionUs);
            }
        }
        if (j != Long.MAX_VALUE) {
            this.lastAudioVideoBufferedPositionUs = j;
            return j;
        } else if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        } else {
            long j3 = this.lastAudioVideoBufferedPositionUs;
            return j3 != C.TIME_UNSET ? j3 : j2;
        }
    }

    public final long getNextLoadPositionUs() {
        long j = Long.MAX_VALUE;
        for (int i = 0; i < this.loadersWithTrackTypes.size(); i++) {
            long nextLoadPositionUs = this.loadersWithTrackTypes.get(i).getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                j = Math.min(j, nextLoadPositionUs);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    public final boolean isLoading() {
        for (int i = 0; i < this.loadersWithTrackTypes.size(); i++) {
            if (this.loadersWithTrackTypes.get(i).isLoading()) {
                return true;
            }
        }
        return false;
    }

    public final void reevaluateBuffer(long j) {
        for (int i = 0; i < this.loadersWithTrackTypes.size(); i++) {
            this.loadersWithTrackTypes.get(i).reevaluateBuffer(j);
        }
    }
}
