package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.Oooo000;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class o0OO00O {
    @NotNull
    public static final o0Oo0oo Companion = new o0Oo0oo((C8263OyIbF7L6XB) null);
    @Nullable
    private final Integer errorLogLevel;
    @Nullable
    private final Boolean metricsEnabled;

    public o0OO00O() {
        this((Integer) null, (Boolean) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ o0OO00O copy$default(o0OO00O o0oo00o, Integer num, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = o0oo00o.errorLogLevel;
        }
        if ((i & 2) != 0) {
            bool = o0oo00o.metricsEnabled;
        }
        return o0oo00o.copy(num, bool);
    }

    public static /* synthetic */ void getErrorLogLevel$annotations() {
    }

    public static /* synthetic */ void getMetricsEnabled$annotations() {
    }

    public static final void write$Self(@NotNull o0OO00O o0oo00o, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o0oo00o, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o0oo00o.errorLogLevel != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, Oooo000.HISPj7KHQ7, o0oo00o.errorLogLevel);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o0oo00o.metricsEnabled != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C8706cWbN6pumKk.HISPj7KHQ7, o0oo00o.metricsEnabled);
        }
    }

    @Nullable
    public final Integer component1() {
        return this.errorLogLevel;
    }

    @Nullable
    public final Boolean component2() {
        return this.metricsEnabled;
    }

    @NotNull
    public final o0OO00O copy(@Nullable Integer num, @Nullable Boolean bool) {
        return new o0OO00O(num, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0OO00O)) {
            return false;
        }
        o0OO00O o0oo00o = (o0OO00O) obj;
        return C8255OooO0o0.OooO0o(this.errorLogLevel, o0oo00o.errorLogLevel) && C8255OooO0o0.OooO0o(this.metricsEnabled, o0oo00o.metricsEnabled);
    }

    @Nullable
    public final Integer getErrorLogLevel() {
        return this.errorLogLevel;
    }

    @Nullable
    public final Boolean getMetricsEnabled() {
        return this.metricsEnabled;
    }

    public int hashCode() {
        Integer num = this.errorLogLevel;
        int i = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.metricsEnabled;
        if (bool != null) {
            i = bool.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "LogMetricsSettings(errorLogLevel=" + this.errorLogLevel + ", metricsEnabled=" + this.metricsEnabled + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ o0OO00O(int i, Integer num, Boolean bool, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.errorLogLevel = null;
        } else {
            this.errorLogLevel = num;
        }
        if ((i & 2) == 0) {
            this.metricsEnabled = null;
        } else {
            this.metricsEnabled = bool;
        }
    }

    public o0OO00O(@Nullable Integer num, @Nullable Boolean bool) {
        this.errorLogLevel = num;
        this.metricsEnabled = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0OO00O(Integer num, Boolean bool, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool);
    }
}
