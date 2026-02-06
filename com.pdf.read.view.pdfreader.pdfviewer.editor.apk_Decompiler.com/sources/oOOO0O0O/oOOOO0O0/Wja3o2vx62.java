package oOOO0O0O.oOOOO0O0;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;

public abstract class Wja3o2vx62 {
    @NotNull
    private Level level;

    public Wja3o2vx62(Level level2) {
        C8255OooO0o0.OooOOO0(level2, "level");
        this.level = level2;
    }

    public final void DxDJysLV5r(Level level2, String str) {
        C8255OooO0o0.OooOOO0(level2, "lvl");
        C8255OooO0o0.OooOOO0(str, "msg");
        if (eyd3OXAZgV(level2)) {
            Wja3o2vx62(level2, str);
        }
    }

    public final void HISPj7KHQ7(String str) {
        C8255OooO0o0.OooOOO0(str, "msg");
        DxDJysLV5r(Level.DEBUG, str);
    }

    public abstract void Wja3o2vx62(Level level2, String str);

    public final boolean eyd3OXAZgV(Level level2) {
        C8255OooO0o0.OooOOO0(level2, "lvl");
        return this.level.compareTo(level2) <= 0;
    }
}
