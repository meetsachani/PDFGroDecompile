package oOOO0O0O.oOOOO0OO;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0O0.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;

public final class Wja3o2vx62 {
    private boolean allowOverride = true;
    @NotNull
    private final HISPj7KHQ7 koin = new HISPj7KHQ7();

    public final void DxDJysLV5r(List list) {
        C8255OooO0o0.OooOOO0(list, "modules");
        oOOO0O0O.oOOOO0O0.Wja3o2vx62 BsUTWEAMAI = this.koin.BsUTWEAMAI();
        Level level = Level.INFO;
        if (BsUTWEAMAI.eyd3OXAZgV(level)) {
            long nanoTime = System.nanoTime();
            this.koin.OyIbF7L6XB(list, this.allowOverride, false);
            double doubleValue = ((Number) new Pair(Unit.INSTANCE, Double.valueOf(((double) (System.nanoTime() - nanoTime)) / 1000000.0d)).getSecond()).doubleValue();
            int BsUTWEAMAI2 = this.koin.DxDJysLV5r().BsUTWEAMAI();
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 BsUTWEAMAI3 = this.koin.BsUTWEAMAI();
            BsUTWEAMAI3.Wja3o2vx62(level, "Started " + BsUTWEAMAI2 + " definitions in " + doubleValue + " ms");
            return;
        }
        this.koin.OyIbF7L6XB(list, this.allowOverride, false);
    }

    public final void HISPj7KHQ7() {
        this.koin.HISPj7KHQ7();
    }

    public final HISPj7KHQ7 Wja3o2vx62() {
        return this.koin;
    }

    public final void eyd3OXAZgV(eyd3OXAZgV eyd3oxazgv) {
        this.koin.OooO00o(eyd3oxazgv);
    }
}
