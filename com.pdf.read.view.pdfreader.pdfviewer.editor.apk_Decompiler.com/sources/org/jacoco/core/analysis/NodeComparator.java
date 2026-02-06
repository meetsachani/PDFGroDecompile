package org.jacoco.core.analysis;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO0OoO.C9225HISPj7KHQ7;
import oOOO0O0O.oOOO0OoO.C9226Wja3o2vx62;

public class NodeComparator implements Comparator<C9226Wja3o2vx62>, Serializable {
    private static final long serialVersionUID = 8550521643608826519L;
    private final Comparator<C9225HISPj7KHQ7> counterComparator;
    private final ICoverageNode$CounterEntity entity;

    public NodeComparator(Comparator<C9225HISPj7KHQ7> comparator, ICoverageNode$CounterEntity iCoverageNode$CounterEntity) {
        this.counterComparator = comparator;
        this.entity = iCoverageNode$CounterEntity;
    }

    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C2371HISPj7KHQ7.OooOo00(obj);
        C2371HISPj7KHQ7.OooOo00(obj2);
        return compare((C9226Wja3o2vx62) null, (C9226Wja3o2vx62) null);
    }

    public NodeComparator second(Comparator<C9226Wja3o2vx62> comparator) {
        final Comparator<C9226Wja3o2vx62> comparator2 = comparator;
        return new NodeComparator((Comparator) null, (ICoverageNode$CounterEntity) null) {
            private static final long serialVersionUID = -5515272752138802838L;

            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                C2371HISPj7KHQ7.OooOo00(obj);
                C2371HISPj7KHQ7.OooOo00(obj2);
                return compare((C9226Wja3o2vx62) null, (C9226Wja3o2vx62) null);
            }

            public int compare(C9226Wja3o2vx62 wja3o2vx62, C9226Wja3o2vx62 wja3o2vx622) {
                int compare = this.compare(wja3o2vx62, wja3o2vx622);
                return compare == 0 ? comparator2.compare(wja3o2vx62, wja3o2vx622) : compare;
            }
        };
    }

    public <T extends C9226Wja3o2vx62> List<T> sort(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection);
        Collections.sort(arrayList, this);
        return arrayList;
    }

    public int compare(C9226Wja3o2vx62 wja3o2vx62, C9226Wja3o2vx62 wja3o2vx622) {
        wja3o2vx62.HISPj7KHQ7();
        wja3o2vx622.HISPj7KHQ7();
        return this.counterComparator.compare((Object) null, (Object) null);
    }
}
