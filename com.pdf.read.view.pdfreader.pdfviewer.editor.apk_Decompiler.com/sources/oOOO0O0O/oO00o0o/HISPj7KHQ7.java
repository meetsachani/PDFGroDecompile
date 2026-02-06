package oOOO0O0O.oO00O0o;

import oOOO0O0O.oO00O.C7259OooO;

public abstract class HISPj7KHQ7 {
    private String changed;
    private String channelExpiration;
    private String channelId;
    private String channelToken;
    private long messageNumber;
    private String resourceId;
    private String resourceState;
    private String resourceUri;

    public HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        long j = hISPj7KHQ7.messageNumber;
        String str = hISPj7KHQ7.resourceState;
        String str2 = hISPj7KHQ7.resourceId;
        String str3 = hISPj7KHQ7.resourceUri;
        String str4 = hISPj7KHQ7.channelId;
        BsUTWEAMAI(j);
        cWbN6pumKk(str);
        R7N8DF4OVS(str2);
        SJowARcXwM(str3);
        eyd3OXAZgV(str4);
        Wja3o2vx62(hISPj7KHQ7.channelExpiration);
        DxDJysLV5r(hISPj7KHQ7.channelToken);
        HISPj7KHQ7(hISPj7KHQ7.changed);
    }

    public void BsUTWEAMAI(long j) {
        if (j >= 1) {
            this.messageNumber = j;
            return;
        }
        throw new IllegalArgumentException();
    }

    public void DxDJysLV5r(String str) {
        this.channelToken = str;
    }

    public void HISPj7KHQ7(String str) {
        this.changed = str;
    }

    public final C7259OooO OyIbF7L6XB() {
        C7259OooO oooO = new C7259OooO(getClass().getSimpleName());
        oooO.HISPj7KHQ7(Long.valueOf(this.messageNumber), "messageNumber");
        oooO.HISPj7KHQ7(this.resourceState, "resourceState");
        oooO.HISPj7KHQ7(this.resourceId, "resourceId");
        oooO.HISPj7KHQ7(this.resourceUri, "resourceUri");
        oooO.HISPj7KHQ7(this.channelId, "channelId");
        oooO.HISPj7KHQ7(this.channelExpiration, "channelExpiration");
        oooO.HISPj7KHQ7(this.channelToken, "channelToken");
        oooO.HISPj7KHQ7(this.changed, "changed");
        return oooO;
    }

    public void R7N8DF4OVS(String str) {
        str.getClass();
        this.resourceId = str;
    }

    public void SJowARcXwM(String str) {
        str.getClass();
        this.resourceUri = str;
    }

    public void Wja3o2vx62(String str) {
        this.channelExpiration = str;
    }

    public void cWbN6pumKk(String str) {
        str.getClass();
        this.resourceState = str;
    }

    public void eyd3OXAZgV(String str) {
        str.getClass();
        this.channelId = str;
    }
}
