package org.jacoco.core.analysis;

import java.io.Serializable;
import java.util.Comparator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO0OoO.C9225HISPj7KHQ7;

public class CounterComparator implements Comparator<C9225HISPj7KHQ7>, Serializable {
    public static final CounterComparator COVEREDITEMS = new CounterComparator(ICounter$CounterValue.COVEREDCOUNT);
    public static final CounterComparator COVEREDRATIO = new CounterComparator(ICounter$CounterValue.COVEREDRATIO);
    public static final CounterComparator MISSEDITEMS = new CounterComparator(ICounter$CounterValue.MISSEDCOUNT);
    public static final CounterComparator MISSEDRATIO = new CounterComparator(ICounter$CounterValue.MISSEDRATIO);
    public static final CounterComparator TOTALITEMS = new CounterComparator(ICounter$CounterValue.TOTALCOUNT);
    private static final long serialVersionUID = -3777463066252746748L;
    private final boolean reverse;
    private final ICounter$CounterValue value;

    private CounterComparator(ICounter$CounterValue iCounter$CounterValue) {
        this(iCounter$CounterValue, false);
    }

    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C2371HISPj7KHQ7.OooOo00(obj);
        C2371HISPj7KHQ7.OooOo00(obj2);
        return compare((C9225HISPj7KHQ7) null, (C9225HISPj7KHQ7) null);
    }

    public NodeComparator on(ICoverageNode$CounterEntity iCoverageNode$CounterEntity) {
        return new NodeComparator(this, iCoverageNode$CounterEntity);
    }

    public CounterComparator reverse() {
        return new CounterComparator(this.value, !this.reverse);
    }

    private CounterComparator(ICounter$CounterValue iCounter$CounterValue, boolean z) {
        this.value = iCounter$CounterValue;
        this.reverse = z;
    }

    public int compare(C9225HISPj7KHQ7 hISPj7KHQ7, C9225HISPj7KHQ7 hISPj7KHQ72) {
        int compare = Double.compare(hISPj7KHQ7.getValue(), hISPj7KHQ72.getValue());
        return this.reverse ? -compare : compare;
    }
}
