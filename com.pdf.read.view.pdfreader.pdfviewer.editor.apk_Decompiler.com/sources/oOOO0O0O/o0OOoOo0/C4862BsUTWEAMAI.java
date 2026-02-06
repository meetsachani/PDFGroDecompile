package oOOO0O0O.o0oOooO0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO00o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0oOooO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4862BsUTWEAMAI implements OooO00o {
    private final List<Long> cueTimesUs;
    private final List<List<C4567Wja3o2vx62>> cues;

    public C4862BsUTWEAMAI(ArrayList arrayList, ArrayList arrayList2) {
        this.cues = arrayList;
        this.cueTimesUs = arrayList2;
    }

    public final List getCues(long j) {
        int eyd3OXAZgV = C4650Oooo0o0.eyd3OXAZgV(this.cueTimesUs, Long.valueOf(j), false);
        return eyd3OXAZgV == -1 ? Collections.emptyList() : this.cues.get(eyd3OXAZgV);
    }

    public final long getEventTime(int i) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO00o(i >= 0);
        if (i < this.cueTimesUs.size()) {
            z = true;
        }
        C3607eyd3OXAZgV.OooO00o(z);
        return this.cueTimesUs.get(i).longValue();
    }

    public final int getEventTimeCount() {
        return this.cueTimesUs.size();
    }

    public final int getNextEventTimeIndex(long j) {
        int i;
        List<Long> list = this.cueTimesUs;
        Long valueOf = Long.valueOf(j);
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        int binarySearch = Collections.binarySearch(list, valueOf);
        if (binarySearch < 0) {
            i = ~binarySearch;
        } else {
            int size = list.size();
            do {
                binarySearch++;
                if (binarySearch >= size || list.get(binarySearch).compareTo(valueOf) != 0) {
                    i = binarySearch;
                }
                binarySearch++;
                break;
            } while (list.get(binarySearch).compareTo(valueOf) != 0);
            i = binarySearch;
        }
        if (i < this.cueTimesUs.size()) {
            return i;
        }
        return -1;
    }
}
