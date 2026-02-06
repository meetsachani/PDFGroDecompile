package io.ktor.client;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.C7679OooO0Oo;
import oOOO0O0O.oO0O00o0.OooO0OO;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0o0O.C7724Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class HttpClientConfig$install$3 extends Lambda implements Function1<HISPj7KHQ7, Unit> {
    final /* synthetic */ OooO0OO $plugin;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientConfig$install$3(OooO0OO oooO0OO) {
        super(1);
        this.$plugin = oooO0OO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((HISPj7KHQ7) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
        Object obj = hISPj7KHQ7.DxDJysLV5r().pluginConfigurations.get(this.$plugin.getKey());
        C8255OooO0o0.OooOO0(obj);
        Object Wja3o2vx62 = this.$plugin.Wja3o2vx62((Function1) obj);
        this.$plugin.HISPj7KHQ7(Wja3o2vx62, hISPj7KHQ7);
        ((BsUTWEAMAI) ((C7724Wja3o2vx62) hISPj7KHQ7.eyd3OXAZgV().HISPj7KHQ7(C7679OooO0Oo.HISPj7KHQ7(), HttpClientConfig$install$3$attributes$1.INSTANCE))).BsUTWEAMAI(this.$plugin.getKey(), Wja3o2vx62);
    }
}
