package com.box.androidsdk.content.utils;

import java.util.HashMap;
import java.util.Map;

final class SdkUtils$3 extends HashMap<Integer, Long> {
    public SdkUtils$3(int i) {
        super(i);
    }

    /* renamed from: a */
    public Long put(Integer num, Long l) {
        Long l2 = (Long) super.put(num, l);
        if (size() > 9) {
            a();
        }
        return l2;
    }

    private void a() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = HISPj7KHQ7.HISPj7KHQ7;
        for (Map.Entry entry : entrySet()) {
            if (((Long) entry.getValue()).longValue() < currentTimeMillis - j) {
                HISPj7KHQ7.d.remove(entry);
            }
        }
    }
}
