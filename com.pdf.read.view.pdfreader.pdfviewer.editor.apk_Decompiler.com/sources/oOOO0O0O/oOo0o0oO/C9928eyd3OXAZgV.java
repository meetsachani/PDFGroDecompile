package oOOO0O0O.oOo0o0oO;

import io.ktor.util.date.Month;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo0o0oO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9928eyd3OXAZgV {
    public Month HISPj7KHQ7;
    @Nullable
    private Integer dayOfMonth;
    @Nullable
    private Integer hours;
    @Nullable
    private Integer minutes;
    @Nullable
    private Integer seconds;
    @Nullable
    private Integer year;

    public final void BsUTWEAMAI(Integer num) {
        this.seconds = num;
    }

    public final void DxDJysLV5r(Integer num) {
        this.minutes = num;
    }

    public final C9927Wja3o2vx62 HISPj7KHQ7() {
        Integer num = this.seconds;
        C8255OooO0o0.OooOO0(num);
        int intValue = num.intValue();
        Integer num2 = this.minutes;
        C8255OooO0o0.OooOO0(num2);
        int intValue2 = num2.intValue();
        Integer num3 = this.hours;
        C8255OooO0o0.OooOO0(num3);
        int intValue3 = num3.intValue();
        Integer num4 = this.dayOfMonth;
        C8255OooO0o0.OooOO0(num4);
        int intValue4 = num4.intValue();
        Month month = this.HISPj7KHQ7;
        if (month != null) {
            Integer num5 = this.year;
            C8255OooO0o0.OooOO0(num5);
            return C9925HISPj7KHQ7.HISPj7KHQ7(intValue, intValue2, intValue3, intValue4, month, num5.intValue());
        }
        C8255OooO0o0.Ooooo00("month");
        throw null;
    }

    public final void R7N8DF4OVS(Integer num) {
        this.year = num;
    }

    public final void Wja3o2vx62(Integer num) {
        this.dayOfMonth = num;
    }

    public final void eyd3OXAZgV(Integer num) {
        this.hours = num;
    }
}
