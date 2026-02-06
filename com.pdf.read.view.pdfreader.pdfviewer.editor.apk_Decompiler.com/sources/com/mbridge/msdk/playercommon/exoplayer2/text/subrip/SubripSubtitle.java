package com.mbridge.msdk.playercommon.exoplayer2.text.subrip;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

final class SubripSubtitle implements Subtitle {
    private final long[] cueTimesUs;
    private final Cue[] cues;

    public SubripSubtitle(Cue[] cueArr, long[] jArr) {
        this.cues = cueArr;
        this.cueTimesUs = jArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r4 = r3.cues[r4];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.mbridge.msdk.playercommon.exoplayer2.text.Cue> getCues(long r4) {
        /*
            r3 = this;
            long[] r0 = r3.cueTimesUs
            r1 = 1
            r2 = 0
            int r4 = com.mbridge.msdk.playercommon.exoplayer2.util.Util.binarySearchFloor((long[]) r0, (long) r4, (boolean) r1, (boolean) r2)
            r5 = -1
            if (r4 == r5) goto L_0x0017
            com.mbridge.msdk.playercommon.exoplayer2.text.Cue[] r5 = r3.cues
            r4 = r5[r4]
            if (r4 != 0) goto L_0x0012
            goto L_0x0017
        L_0x0012:
            java.util.List r4 = java.util.Collections.singletonList(r4)
            return r4
        L_0x0017:
            java.util.List r4 = java.util.Collections.emptyList()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.text.subrip.SubripSubtitle.getCues(long):java.util.List");
    }

    public long getEventTime(int i) {
        boolean z = false;
        Assertions.checkArgument(i >= 0);
        if (i < this.cueTimesUs.length) {
            z = true;
        }
        Assertions.checkArgument(z);
        return this.cueTimesUs[i];
    }

    public int getEventTimeCount() {
        return this.cueTimesUs.length;
    }

    public int getNextEventTimeIndex(long j) {
        int binarySearchCeil = Util.binarySearchCeil(this.cueTimesUs, j, false, false);
        if (binarySearchCeil < this.cueTimesUs.length) {
            return binarySearchCeil;
        }
        return -1;
    }
}
