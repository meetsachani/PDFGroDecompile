package com.inmobi.media;

import com.inmobi.commons.core.configs.CrashConfig;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.y5  reason: case insensitive filesystem */
public final class C6086y5 {
    public final Fb a;

    /* renamed from: b  reason: collision with root package name */
    public final Fb f4593b;
    public final Fb c;
    public final Fb d;

    public C6086y5(CrashConfig crashConfig) {
        C8255OooO0o0.OooOOO0(crashConfig, "config");
        this.a = new Fb(crashConfig.getCrashConfig().getSamplingPercent());
        this.f4593b = new Fb(crashConfig.getCatchConfig().getSamplingPercent());
        this.c = new Fb(crashConfig.getANRConfig().getWatchdog().getSamplingPercent());
        this.d = new Fb(crashConfig.getANRConfig().getAppExitReason().getSamplingPercent());
    }
}
