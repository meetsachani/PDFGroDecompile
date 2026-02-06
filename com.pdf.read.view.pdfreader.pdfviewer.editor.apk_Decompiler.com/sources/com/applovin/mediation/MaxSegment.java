package com.applovin.mediation;

import com.applovin.impl.sdk.o;
import java.util.List;

public class MaxSegment {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final List f3597b;

    public MaxSegment(int i, List<Integer> list) {
        this.a = i;
        this.f3597b = list;
        a(i);
        for (Integer intValue : list) {
            a(intValue.intValue());
        }
    }

    private void a(int i) {
        if (i < 0) {
            o.h("MaxSegment", "Please ensure that the segment value entered is a non-negative number in the range of [0, 2147483647]: " + i);
        }
    }

    public int getKey() {
        return this.a;
    }

    public List<Integer> getValues() {
        return this.f3597b;
    }

    public String toString() {
        return "MaxSegment{key=" + this.a + ", values=" + this.f3597b + '}';
    }
}
