package com.moloco.sdk.internal.publisher.nativead.model;

import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk {
    public final String HISPj7KHQ7;
    public final List Wja3o2vx62;

    public cWbN6pumKk(String str, List list, int i) {
        switch (i) {
            case 1:
                C8255OooO0o0.OooOOO0(str, "clickThroughUrl");
                C8255OooO0o0.OooOOO0(list, "clickTrackingUrls");
                this.HISPj7KHQ7 = str;
                this.Wja3o2vx62 = list;
                return;
            default:
                C8255OooO0o0.OooOOO0(list, "clickTrackerUrls");
                this.HISPj7KHQ7 = str;
                this.Wja3o2vx62 = list;
                return;
        }
    }
}
