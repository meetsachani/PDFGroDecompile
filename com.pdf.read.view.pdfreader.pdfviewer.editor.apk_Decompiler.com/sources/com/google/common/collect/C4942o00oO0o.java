package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Ooo.C5248o000O0oO;

/* renamed from: com.google.common.collect.o00oO0o  reason: case insensitive filesystem */
public final class C4942o00oO0o extends C5248o000O0oO {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ int Wja3o2vx62 = 8;

    public /* synthetic */ C4942o00oO0o(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Map Wja3o2vx62() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return CompactHashMap.createWithExpectedSize(this.Wja3o2vx62);
            default:
                return CompactLinkedHashMap.createWithExpectedSize(this.Wja3o2vx62);
        }
    }
}
