package io.ktor.client.plugins.cookies;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0O.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

final class AcceptAllCookiesStorage$cleanup$1 extends Lambda implements Function1<BsUTWEAMAI, Boolean> {
    final /* synthetic */ long $timestamp;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AcceptAllCookiesStorage$cleanup$1(long j) {
        super(1);
        this.$timestamp = j;
    }

    @NotNull
    public final Boolean invoke(@NotNull BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "cookie");
        C9927Wja3o2vx62 DxDJysLV5r = bsUTWEAMAI.DxDJysLV5r();
        if (DxDJysLV5r == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(DxDJysLV5r.HISPj7KHQ7() < this.$timestamp);
    }
}
