package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.AdFormatType;
import kotlin.time.DurationUnit;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;

public final class HISPj7KHQ7 implements OooOOOO {
    public final long o0000OO;
    public final AdFormatType o0000OO0;
    public long o0000OOO;

    public HISPj7KHQ7(AdFormatType adFormatType, long j) {
        C8255OooO0o0.OooOOO0(adFormatType, "adFormatType");
        this.o0000OO0 = adFormatType;
        this.o0000OO = j;
    }

    public final long HISPj7KHQ7(long j) {
        long j2 = j - this.o0000OOO;
        long j3 = this.o0000OO;
        long SJowARcXwM = C8328eyd3OXAZgV.SJowARcXwM(C8326HISPj7KHQ7.R7N8DF4OVS(j3) - j2, DurationUnit.MILLISECONDS);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append(this.o0000OO0);
        sb.append(" timeout: ");
        sb.append(C8326HISPj7KHQ7.OooO0O0(j3));
        OooOOO0.OooOOo(sb, " , create ad duration: ", j2, " ms (createTime: ");
        sb.append(this.o0000OOO);
        OooOOO0.OooOOo(sb, " ms, loadStartTime: ", j, " ms). Return value: ");
        sb.append(C8326HISPj7KHQ7.OooO0O0(SJowARcXwM));
        MolocoLogger.debug$default(molocoLogger, "AdCreateLoadTimeoutManager", sb.toString(), false, 4, (Object) null);
        return SJowARcXwM;
    }

    public final void setCreateAdObjectStartTime(long j) {
        this.o0000OOO = j;
    }
}
