package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.text.Regex;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public abstract class OooO {
    public static final Regex BsUTWEAMAI = new Regex("\\[ASSETURI]");
    public static final Regex DxDJysLV5r = new Regex("\\[CACHEBUSTING]");
    public static final C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.Wja3o2vx62(n$a.a);
    public static final Regex R7N8DF4OVS = new Regex("\\[[^]]*]");
    public static final Regex SJowARcXwM = new Regex("\\[ADPLAYHEAD]");
    public static final Regex Wja3o2vx62 = new Regex("\\[ERRORCODE]");
    public static final Regex cWbN6pumKk = new Regex("\\[MEDIAPLAYHEAD]");
    public static final Regex eyd3OXAZgV = new Regex("\\[CONTENTPLAYHEAD]");

    public static final C6940OooO0oo HISPj7KHQ7() {
        return (C6940OooO0oo) HISPj7KHQ7.getValue();
    }

    public static final String Wja3o2vx62(int i) {
        long j = (long) i;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format("%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % TimeUnit.HOURS.toMinutes(1)), Long.valueOf(timeUnit.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1)), Long.valueOf(j % ((long) 1000))}, 4));
    }
}
