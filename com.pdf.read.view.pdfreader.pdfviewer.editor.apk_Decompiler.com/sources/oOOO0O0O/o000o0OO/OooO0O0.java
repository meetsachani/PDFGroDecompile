package oOOO0O0O.o000O0oO;

import androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7;
import androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM;
import androidx.constraintlayout.core.widgets.analyzer.eyd3OXAZgV;
import java.util.ArrayList;

public final class OooO0O0 {
    public SJowARcXwM HISPj7KHQ7;
    public ArrayList Wja3o2vx62;

    public static long HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, long j) {
        SJowARcXwM sJowARcXwM = hISPj7KHQ7.DxDJysLV5r;
        if (sJowARcXwM instanceof eyd3OXAZgV) {
            return j;
        }
        ArrayList arrayList = hISPj7KHQ7.OooO0O0;
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) arrayList.get(i);
            if (r7n8df4ovs instanceof HISPj7KHQ7) {
                HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) r7n8df4ovs;
                if (hISPj7KHQ72.DxDJysLV5r != sJowARcXwM) {
                    j2 = Math.min(j2, HISPj7KHQ7(hISPj7KHQ72, ((long) hISPj7KHQ72.R7N8DF4OVS) + j));
                }
            }
        }
        if (hISPj7KHQ7 != sJowARcXwM.OyIbF7L6XB) {
            return j2;
        }
        long OooO00o = sJowARcXwM.OooO00o();
        HISPj7KHQ7 hISPj7KHQ73 = sJowARcXwM.SJowARcXwM;
        long j3 = j - OooO00o;
        return Math.min(Math.min(j2, HISPj7KHQ7(hISPj7KHQ73, j3)), j3 - ((long) hISPj7KHQ73.R7N8DF4OVS));
    }

    public static long Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, long j) {
        SJowARcXwM sJowARcXwM = hISPj7KHQ7.DxDJysLV5r;
        if (sJowARcXwM instanceof eyd3OXAZgV) {
            return j;
        }
        ArrayList arrayList = hISPj7KHQ7.OooO0O0;
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) arrayList.get(i);
            if (r7n8df4ovs instanceof HISPj7KHQ7) {
                HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) r7n8df4ovs;
                if (hISPj7KHQ72.DxDJysLV5r != sJowARcXwM) {
                    j2 = Math.max(j2, Wja3o2vx62(hISPj7KHQ72, ((long) hISPj7KHQ72.R7N8DF4OVS) + j));
                }
            }
        }
        if (hISPj7KHQ7 != sJowARcXwM.SJowARcXwM) {
            return j2;
        }
        long OooO00o = sJowARcXwM.OooO00o();
        HISPj7KHQ7 hISPj7KHQ73 = sJowARcXwM.OyIbF7L6XB;
        long j3 = j + OooO00o;
        return Math.max(Math.max(j2, Wja3o2vx62(hISPj7KHQ73, j3)), j3 - ((long) hISPj7KHQ73.R7N8DF4OVS));
    }
}
