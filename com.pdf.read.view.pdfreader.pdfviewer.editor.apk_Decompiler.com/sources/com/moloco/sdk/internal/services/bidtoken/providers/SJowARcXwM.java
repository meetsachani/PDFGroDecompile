package com.moloco.sdk.internal.services.bidtoken.providers;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM {
    public final Integer HISPj7KHQ7;
    public final Integer Wja3o2vx62;
    public final Boolean eyd3OXAZgV;

    public SJowARcXwM(Integer num, Integer num2, Boolean bool) {
        this.HISPj7KHQ7 = num;
        this.Wja3o2vx62 = num2;
        this.eyd3OXAZgV = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SJowARcXwM)) {
            return false;
        }
        SJowARcXwM sJowARcXwM = (SJowARcXwM) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, sJowARcXwM.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, sJowARcXwM.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, sJowARcXwM.eyd3OXAZgV);
    }

    public final int hashCode() {
        int i = 0;
        Integer num = this.HISPj7KHQ7;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.eyd3OXAZgV;
        if (bool != null) {
            i = bool.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        return "BatteryInfoSignal(maxBatteryLevel=" + this.HISPj7KHQ7 + ", batteryStatus=" + this.Wja3o2vx62 + ", isPowerSaveMode=" + this.eyd3OXAZgV + ')';
    }
}
