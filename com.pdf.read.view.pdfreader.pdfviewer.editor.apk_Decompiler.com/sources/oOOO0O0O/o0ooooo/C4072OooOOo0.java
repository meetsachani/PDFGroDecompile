package oOOO0O0O.o0OOOoO;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoO.OooOOo0  reason: case insensitive filesystem */
public final class C4072OooOOo0 {
    private C4077OooOoO complianceData;
    private Integer eventCode;
    private Long eventTimeMs;
    private Long eventUptimeMs;
    private C4079OooOoOO experimentIds;
    private C4084Oooo00O networkConnectionInfo;
    private byte[] sourceExtension;
    private String sourceExtensionJsonProto3;
    private Long timezoneOffsetSeconds;

    public final void BsUTWEAMAI(long j) {
        this.eventUptimeMs = Long.valueOf(j);
    }

    public final void DxDJysLV5r(long j) {
        this.eventTimeMs = Long.valueOf(j);
    }

    public final C4071OooOOo HISPj7KHQ7() {
        String str = this.eventTimeMs == null ? " eventTimeMs" : "";
        if (this.eventUptimeMs == null) {
            str = str.concat(" eventUptimeMs");
        }
        if (this.timezoneOffsetSeconds == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " timezoneOffsetSeconds");
        }
        if (str.isEmpty()) {
            return new C4071OooOOo(this.eventTimeMs.longValue(), this.eventCode, this.complianceData, this.eventUptimeMs.longValue(), this.sourceExtension, this.sourceExtensionJsonProto3, this.timezoneOffsetSeconds.longValue(), this.networkConnectionInfo, this.experimentIds);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final void OooO00o(long j) {
        this.timezoneOffsetSeconds = Long.valueOf(j);
    }

    public final void OyIbF7L6XB(String str) {
        this.sourceExtensionJsonProto3 = str;
    }

    public final void R7N8DF4OVS(C4069OooOO0o oooOO0o) {
        this.experimentIds = oooOO0o;
    }

    public final void SJowARcXwM(byte[] bArr) {
        this.sourceExtension = bArr;
    }

    public final void Wja3o2vx62(OooOO0 oooOO0) {
        this.complianceData = oooOO0;
    }

    public final void cWbN6pumKk(C4076OooOo0o oooOo0o) {
        this.networkConnectionInfo = oooOo0o;
    }

    public final void eyd3OXAZgV(Integer num) {
        this.eventCode = num;
    }
}
