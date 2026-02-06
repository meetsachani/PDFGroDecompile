package com.moloco.sdk.acm;

import com.ironsource.d9;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r {
    @NotNull
    public static final eyd3OXAZgV Companion = new Object();
    private static final int MAX_TAGS_PER_EVENT = 10;
    private static final int MAX_TAG_CHAR_LEN = 50;
    private int countValue;
    @NotNull
    private final List<BsUTWEAMAI> eventTags = new ArrayList();
    @NotNull
    private final String name;

    public DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, d9.h.j0);
        this.name = str;
        this.countValue = 1;
    }

    public final void BsUTWEAMAI(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        if (this.eventTags.size() < 10 && str.length() <= 50 && str2.length() <= 50) {
            this.eventTags.add(new BsUTWEAMAI(str, str2));
        }
    }

    public final void DxDJysLV5r(int i) {
        if (i >= 0) {
            this.countValue = i;
            return;
        }
        throw new IllegalArgumentException("Count cannot be negative".toString());
    }

    public final int HISPj7KHQ7() {
        return this.countValue;
    }

    public final List Wja3o2vx62() {
        return this.eventTags;
    }

    public final String eyd3OXAZgV() {
        return this.name;
    }
}
