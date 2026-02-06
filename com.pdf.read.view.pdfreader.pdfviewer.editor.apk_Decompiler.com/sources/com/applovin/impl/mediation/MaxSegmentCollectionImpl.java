package com.applovin.impl.mediation;

import com.applovin.mediation.MaxSegment;
import com.applovin.mediation.MaxSegmentCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MaxSegmentCollectionImpl extends MaxSegmentCollection {
    private final List a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f3373b;

    public static class BuilderImpl implements MaxSegmentCollection.Builder {
        /* access modifiers changed from: private */
        public final List a = new ArrayList();

        public MaxSegmentCollection.Builder addSegment(MaxSegment maxSegment) {
            this.a.add(maxSegment);
            return this;
        }

        public MaxSegmentCollection build() {
            return new MaxSegmentCollectionImpl(this);
        }
    }

    public Map<String, List<Integer>> getJsonData() {
        return this.f3373b;
    }

    public List<MaxSegment> getSegments() {
        return this.a;
    }

    public String toString() {
        return "MaxSegmentColletionImpl{segments=" + this.a + "}";
    }

    private MaxSegmentCollectionImpl(BuilderImpl builderImpl) {
        List<MaxSegment> a2 = builderImpl.a;
        this.a = a2;
        this.f3373b = new HashMap();
        for (MaxSegment maxSegment : a2) {
            this.f3373b.put("segment_" + maxSegment.getKey(), maxSegment.getValues());
        }
    }
}
