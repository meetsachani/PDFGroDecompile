package oOOO0O0O.o0o0Oo;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O00.HISPj7KHQ7;
import oOOO0O0O.o00O00.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00OO0o.C2271SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO0OO implements C2271SJowARcXwM {
    private final List<DxDJysLV5r> cueInfos;
    private final long[] cueTimesUs;
    private final long[] sortedCueTimesUs;

    public OooO0OO(ArrayList arrayList) {
        this.cueInfos = Collections.unmodifiableList(new ArrayList(arrayList));
        this.cueTimesUs = new long[(arrayList.size() * 2)];
        for (int i = 0; i < arrayList.size(); i++) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) arrayList.get(i);
            int i2 = i * 2;
            long[] jArr = this.cueTimesUs;
            jArr[i2] = dxDJysLV5r.Wja3o2vx62;
            jArr[i2 + 1] = dxDJysLV5r.eyd3OXAZgV;
        }
        long[] jArr2 = this.cueTimesUs;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.sortedCueTimesUs = copyOf;
        Arrays.sort(copyOf);
    }

    public final List getCues(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.cueInfos.size(); i++) {
            long[] jArr = this.cueTimesUs;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                DxDJysLV5r dxDJysLV5r = this.cueInfos.get(i);
                Wja3o2vx62 wja3o2vx62 = dxDJysLV5r.HISPj7KHQ7;
                if (wja3o2vx62.BsUTWEAMAI == -3.4028235E38f) {
                    arrayList2.add(dxDJysLV5r);
                } else {
                    arrayList.add(wja3o2vx62);
                }
            }
        }
        Collections.sort(arrayList2, new C6937OooO0Oo(29));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            Wja3o2vx62 wja3o2vx622 = ((DxDJysLV5r) arrayList2.get(i3)).HISPj7KHQ7;
            wja3o2vx622.getClass();
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(wja3o2vx622);
            hISPj7KHQ7.SJowARcXwM((float) (-1 - i3), 1);
            arrayList.add(hISPj7KHQ7.HISPj7KHQ7());
        }
        return arrayList;
    }

    public final long getEventTime(int i) {
        boolean z = false;
        C8253OooO0Oo.OooO0oo(i >= 0);
        if (i < this.sortedCueTimesUs.length) {
            z = true;
        }
        C8253OooO0Oo.OooO0oo(z);
        return this.sortedCueTimesUs[i];
    }

    public final int getEventTimeCount() {
        return this.sortedCueTimesUs.length;
    }

    public final int getNextEventTimeIndex(long j) {
        int Wja3o2vx62 = C1919OooOo0o.Wja3o2vx62(this.sortedCueTimesUs, j, false);
        if (Wja3o2vx62 < this.sortedCueTimesUs.length) {
            return Wja3o2vx62;
        }
        return -1;
    }
}
