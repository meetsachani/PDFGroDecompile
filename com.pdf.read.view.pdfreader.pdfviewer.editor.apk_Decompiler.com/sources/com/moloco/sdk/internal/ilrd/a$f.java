package com.moloco.sdk.internal.ilrd;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

public final class a$f extends Lambda implements Function0<Long> {
    public final /* synthetic */ R7N8DF4OVS a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$f(R7N8DF4OVS r7n8df4ovs) {
        super(0);
        this.a = r7n8df4ovs;
    }

    @NotNull
    /* renamed from: a */
    public final Long invoke() {
        long j;
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.a.DxDJysLV5r.getValue();
        if (bsUTWEAMAI != null) {
            j = bsUTWEAMAI.DxDJysLV5r;
        } else {
            this.a.HISPj7KHQ7.getClass();
            j = System.currentTimeMillis();
        }
        return Long.valueOf(j);
    }
}
