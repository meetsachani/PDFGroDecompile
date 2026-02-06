package org.koin.mp;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import oOOO0O0O.oOOOO0O0.eyd3OXAZgV;
import oOOO0O0O.oOOOO0OO.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;

final class KoinPlatform$startKoin$1 extends Lambda implements Function1<Wja3o2vx62, Unit> {
    final /* synthetic */ Level $level;
    final /* synthetic */ List<C9244HISPj7KHQ7> $modules;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public KoinPlatform$startKoin$1(Level level, List<C9244HISPj7KHQ7> list) {
        super(1);
        this.$level = level;
        this.$modules = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$startKoin");
        Level level = this.$level;
        C8255OooO0o0.OooOOO0(level, "level");
        wja3o2vx62.eyd3OXAZgV(new eyd3OXAZgV(level));
        wja3o2vx62.DxDJysLV5r(this.$modules);
    }
}
