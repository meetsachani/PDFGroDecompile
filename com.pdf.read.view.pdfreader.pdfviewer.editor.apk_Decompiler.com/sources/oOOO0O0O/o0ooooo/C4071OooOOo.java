package oOOO0O0O.o0OOOoO;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OOOoO.OooOOo  reason: case insensitive filesystem */
public final class C4071OooOOo extends C4082OooOooO {
    private final C4077OooOoO complianceData;
    private final Integer eventCode;
    private final long eventTimeMs;
    private final long eventUptimeMs;
    private final C4079OooOoOO experimentIds;
    private final C4084Oooo00O networkConnectionInfo;
    private final byte[] sourceExtension;
    private final String sourceExtensionJsonProto3;
    private final long timezoneOffsetSeconds;

    public C4071OooOOo(long j, Integer num, C4077OooOoO oooOoO, long j2, byte[] bArr, String str, long j3, C4084Oooo00O oooo00O, C4079OooOoOO oooOoOO) {
        this.eventTimeMs = j;
        this.eventCode = num;
        this.complianceData = oooOoO;
        this.eventUptimeMs = j2;
        this.sourceExtension = bArr;
        this.sourceExtensionJsonProto3 = str;
        this.timezoneOffsetSeconds = j3;
        this.networkConnectionInfo = oooo00O;
        this.experimentIds = oooOoOO;
    }

    public final C4079OooOoOO BsUTWEAMAI() {
        return this.experimentIds;
    }

    public final long DxDJysLV5r() {
        return this.eventUptimeMs;
    }

    public final C4077OooOoO HISPj7KHQ7() {
        return this.complianceData;
    }

    public final long OyIbF7L6XB() {
        return this.timezoneOffsetSeconds;
    }

    public final C4084Oooo00O R7N8DF4OVS() {
        return this.networkConnectionInfo;
    }

    public final String SJowARcXwM() {
        return this.sourceExtensionJsonProto3;
    }

    public final Integer Wja3o2vx62() {
        return this.eventCode;
    }

    public final byte[] cWbN6pumKk() {
        return this.sourceExtension;
    }

    public final boolean equals(Object obj) {
        Integer num;
        C4077OooOoO oooOoO;
        String str;
        C4084Oooo00O oooo00O;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4082OooOooO)) {
            return false;
        }
        C4082OooOooO oooOooO = (C4082OooOooO) obj;
        if (this.eventTimeMs == ((C4071OooOOo) oooOooO).eventTimeMs && ((num = this.eventCode) != null ? num.equals(((C4071OooOOo) oooOooO).eventCode) : ((C4071OooOOo) oooOooO).eventCode == null) && ((oooOoO = this.complianceData) != null ? oooOoO.equals(((C4071OooOOo) oooOooO).complianceData) : ((C4071OooOOo) oooOooO).complianceData == null)) {
            C4071OooOOo oooOOo = (C4071OooOOo) oooOooO;
            if (this.eventUptimeMs == oooOOo.eventUptimeMs) {
                if (Arrays.equals(this.sourceExtension, oooOooO instanceof C4071OooOOo ? ((C4071OooOOo) oooOooO).sourceExtension : oooOOo.sourceExtension) && ((str = this.sourceExtensionJsonProto3) != null ? str.equals(oooOOo.sourceExtensionJsonProto3) : oooOOo.sourceExtensionJsonProto3 == null) && this.timezoneOffsetSeconds == oooOOo.timezoneOffsetSeconds && ((oooo00O = this.networkConnectionInfo) != null ? oooo00O.equals(oooOOo.networkConnectionInfo) : oooOOo.networkConnectionInfo == null)) {
                    C4079OooOoOO oooOoOO = this.experimentIds;
                    if (oooOoOO == null) {
                        if (oooOOo.experimentIds == null) {
                            return true;
                        }
                    } else if (oooOoOO.equals(oooOOo.experimentIds)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final long eyd3OXAZgV() {
        return this.eventTimeMs;
    }

    public final int hashCode() {
        long j = this.eventTimeMs;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.eventCode;
        int i2 = 0;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        C4077OooOoO oooOoO = this.complianceData;
        int hashCode2 = oooOoO == null ? 0 : oooOoO.hashCode();
        long j2 = this.eventUptimeMs;
        int hashCode3 = (((((hashCode ^ hashCode2) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.sourceExtension)) * 1000003;
        String str = this.sourceExtensionJsonProto3;
        int hashCode4 = str == null ? 0 : str.hashCode();
        long j3 = this.timezoneOffsetSeconds;
        int i3 = (((hashCode3 ^ hashCode4) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        C4084Oooo00O oooo00O = this.networkConnectionInfo;
        int hashCode5 = (i3 ^ (oooo00O == null ? 0 : oooo00O.hashCode())) * 1000003;
        C4079OooOoOO oooOoOO = this.experimentIds;
        if (oooOoOO != null) {
            i2 = oooOoOO.hashCode();
        }
        return hashCode5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.eventTimeMs + ", eventCode=" + this.eventCode + ", complianceData=" + this.complianceData + ", eventUptimeMs=" + this.eventUptimeMs + ", sourceExtension=" + Arrays.toString(this.sourceExtension) + ", sourceExtensionJsonProto3=" + this.sourceExtensionJsonProto3 + ", timezoneOffsetSeconds=" + this.timezoneOffsetSeconds + ", networkConnectionInfo=" + this.networkConnectionInfo + ", experimentIds=" + this.experimentIds + "}";
    }
}
