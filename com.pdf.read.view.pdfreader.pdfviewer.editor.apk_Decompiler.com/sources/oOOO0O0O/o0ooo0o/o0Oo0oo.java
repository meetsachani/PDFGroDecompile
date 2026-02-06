package oOOO0O0O.o0OOo0O;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0Oo0.C4544Ooooo00;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class o0Oo0oo extends C4140HISPj7KHQ7 {
    private final HashMap<Object, Integer> childIndexByUid = new HashMap<>();
    private final int[] firstPeriodInChildIndices;
    private final int[] firstWindowInChildIndices;
    private final int periodCount;
    private final C4204o00000oO[] timelines;
    private final Object[] uids;
    private final int windowCount;

    public o0Oo0oo(Collection collection, C4544Ooooo00 ooooo00) {
        super(ooooo00);
        int size = collection.size();
        this.firstPeriodInChildIndices = new int[size];
        this.firstWindowInChildIndices = new int[size];
        this.timelines = new C4204o00000oO[size];
        this.uids = new Object[size];
        Iterator it2 = collection.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it2.hasNext()) {
            C4190OooooOo oooooOo = (C4190OooooOo) it2.next();
            this.timelines[i3] = oooooOo.Wja3o2vx62();
            this.firstWindowInChildIndices[i3] = i;
            this.firstPeriodInChildIndices[i3] = i2;
            i += this.timelines[i3].OooO0oO();
            i2 += this.timelines[i3].OyIbF7L6XB();
            this.uids[i3] = oooooOo.HISPj7KHQ7();
            this.childIndexByUid.put(this.uids[i3], Integer.valueOf(i3));
            i3++;
        }
        this.windowCount = i;
        this.periodCount = i2;
    }

    public final int OooO(Object obj) {
        Integer num = this.childIndexByUid.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int OooO0oO() {
        return this.windowCount;
    }

    public final int OooOO0(int i) {
        return C4650Oooo0o0.BsUTWEAMAI(this.firstPeriodInChildIndices, i + 1, false, false);
    }

    public final int OooOO0O(int i) {
        return C4650Oooo0o0.BsUTWEAMAI(this.firstWindowInChildIndices, i + 1, false, false);
    }

    public final Object OooOO0o(int i) {
        return this.uids[i];
    }

    public final int OooOOO(int i) {
        return this.firstWindowInChildIndices[i];
    }

    public final int OooOOO0(int i) {
        return this.firstPeriodInChildIndices[i];
    }

    public final List OooOOo() {
        return Arrays.asList(this.timelines);
    }

    public final C4204o00000oO OooOOo0(int i) {
        return this.timelines[i];
    }

    public final int OyIbF7L6XB() {
        return this.periodCount;
    }
}
