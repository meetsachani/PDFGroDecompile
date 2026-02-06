package oOOO0O0O.o0oOo0o0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO00o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0oOo0o0.OooO0Oo  reason: case insensitive filesystem */
public final class C4837OooO0Oo implements OooO00o {
    private final List<C4832BsUTWEAMAI> cueInfos;
    private final long[] cueTimesUs;
    private final long[] sortedCueTimesUs;

    public C4837OooO0Oo(ArrayList arrayList) {
        this.cueInfos = Collections.unmodifiableList(new ArrayList(arrayList));
        this.cueTimesUs = new long[(arrayList.size() * 2)];
        for (int i = 0; i < arrayList.size(); i++) {
            C4832BsUTWEAMAI bsUTWEAMAI = (C4832BsUTWEAMAI) arrayList.get(i);
            int i2 = i * 2;
            long[] jArr = this.cueTimesUs;
            jArr[i2] = bsUTWEAMAI.Wja3o2vx62;
            jArr[i2 + 1] = bsUTWEAMAI.eyd3OXAZgV;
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
                C4832BsUTWEAMAI bsUTWEAMAI = this.cueInfos.get(i);
                C4567Wja3o2vx62 wja3o2vx62 = bsUTWEAMAI.HISPj7KHQ7;
                if (wja3o2vx62.o0000Oo0 == -3.4028235E38f) {
                    arrayList2.add(bsUTWEAMAI);
                } else {
                    arrayList.add(wja3o2vx62);
                }
            }
        }
        Collections.sort(arrayList2, new C4839R7N8DF4OVS(1));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            C4567Wja3o2vx62 wja3o2vx622 = ((C4832BsUTWEAMAI) arrayList2.get(i3)).HISPj7KHQ7;
            wja3o2vx622.getClass();
            C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7(wja3o2vx622);
            hISPj7KHQ7.SJowARcXwM((float) (-1 - i3), 1);
            arrayList.add(hISPj7KHQ7.HISPj7KHQ7());
        }
        return arrayList;
    }

    public final long getEventTime(int i) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO00o(i >= 0);
        if (i < this.sortedCueTimesUs.length) {
            z = true;
        }
        C3607eyd3OXAZgV.OooO00o(z);
        return this.sortedCueTimesUs[i];
    }

    public final int getEventTimeCount() {
        return this.sortedCueTimesUs.length;
    }

    public final int getNextEventTimeIndex(long j) {
        int Wja3o2vx62 = C4650Oooo0o0.Wja3o2vx62(this.sortedCueTimesUs, j, false);
        if (Wja3o2vx62 < this.sortedCueTimesUs.length) {
            return Wja3o2vx62;
        }
        return -1;
    }
}
