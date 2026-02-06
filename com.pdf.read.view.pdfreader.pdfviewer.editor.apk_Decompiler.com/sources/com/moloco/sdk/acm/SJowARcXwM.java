package com.moloco.sdk.acm;

import com.moloco.sdk.acm.services.BsUTWEAMAI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM {
    @NotNull
    public static final cWbN6pumKk Companion = new Object();
    private static final int MAX_TAGS_PER_EVENT = 10;
    private static final int MAX_TAG_CHAR_LEN = 50;
    @NotNull
    private final List<BsUTWEAMAI> eventTags = new ArrayList();
    @NotNull
    private final String name;
    @NotNull
    private final BsUTWEAMAI stopwatch;
    private long timeInMillis;

    public SJowARcXwM(String str, BsUTWEAMAI bsUTWEAMAI) {
        this.stopwatch = bsUTWEAMAI;
        this.name = str;
    }

    public final void BsUTWEAMAI() {
        if (this.timeInMillis == 0) {
            BsUTWEAMAI bsUTWEAMAI = this.stopwatch;
            bsUTWEAMAI.HISPj7KHQ7.getClass();
            this.timeInMillis = System.currentTimeMillis() - bsUTWEAMAI.Wja3o2vx62.get();
        }
    }

    public final void DxDJysLV5r() {
        BsUTWEAMAI bsUTWEAMAI = this.stopwatch;
        AtomicLong atomicLong = bsUTWEAMAI.Wja3o2vx62;
        bsUTWEAMAI.HISPj7KHQ7.getClass();
        atomicLong.set(System.currentTimeMillis());
    }

    public final List HISPj7KHQ7() {
        return this.eventTags;
    }

    public final void R7N8DF4OVS(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        if (this.eventTags.size() < 10 && str.length() <= 50 && str2.length() <= 50) {
            this.eventTags.add(new BsUTWEAMAI(str, str2));
        }
    }

    public final String Wja3o2vx62() {
        return this.name;
    }

    public final void cWbN6pumKk(long j) {
        if (j >= 0) {
            this.timeInMillis = j;
            return;
        }
        throw new IllegalArgumentException("Count cannot be negative".toString());
    }

    public final long eyd3OXAZgV() {
        return this.timeInMillis;
    }
}
