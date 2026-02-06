package com.ping.comed.collect;

import java.io.Serializable;
import java.util.List;

final class ExplicitOrdering<T> extends C7003OooooO0 implements Serializable {
    private static final long serialVersionUID = 0;
    final ImmutableMap<T, Integer> rankMap;

    public ExplicitOrdering(ImmutableMap<T, Integer> immutableMap) {
        this.rankMap = immutableMap;
    }

    private static <T> ImmutableMap<T, Integer> buildRankMap(List<T> list) {
        C6979OooOoo0 builder = ImmutableMap.builder();
        int i = 0;
        for (T Wja3o2vx62 : list) {
            builder.Wja3o2vx62(Wja3o2vx62, Integer.valueOf(i));
            i++;
        }
        return builder.HISPj7KHQ7();
    }

    private int rank(T t) {
        Integer num = this.rankMap.get(t);
        if (num != null) {
            return num.intValue();
        }
        throw new Ordering$IncomparableValueException(t);
    }

    public int compare(T t, T t2) {
        return rank(t) - rank(t2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ExplicitOrdering) {
            return this.rankMap.equals(((ExplicitOrdering) obj).rankMap);
        }
        return false;
    }

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.rankMap.keySet() + ")";
    }

    public ExplicitOrdering(List<T> list) {
        this(buildRankMap(list));
    }
}
