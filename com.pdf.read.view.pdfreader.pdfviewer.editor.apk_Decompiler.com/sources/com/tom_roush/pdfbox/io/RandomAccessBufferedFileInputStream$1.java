package com.tom_roush.pdfbox.io;

import java.util.LinkedHashMap;
import java.util.Map;

class RandomAccessBufferedFileInputStream$1 extends LinkedHashMap<Long, byte[]> {
    private static final long serialVersionUID = -6302488539257741101L;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RandomAccessBufferedFileInputStream$1(HISPj7KHQ7 hISPj7KHQ7, int i, float f, boolean z) {
        super(i, f, z);
        this.this$0 = hISPj7KHQ7;
    }

    public boolean removeEldestEntry(Map.Entry<Long, byte[]> entry) {
        boolean z = size() > this.this$0.maxCachedPages;
        if (z) {
            this.this$0.lastRemovedCachePage = entry.getValue();
        }
        return z;
    }
}
