package com.facebook.login;

import com.facebook.GraphRequest;
import com.facebook.GraphResponse;

public final /* synthetic */ class HISPj7KHQ7 implements GraphRequest.Callback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ DeviceAuthDialog Wja3o2vx62;

    public /* synthetic */ HISPj7KHQ7(DeviceAuthDialog deviceAuthDialog, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = deviceAuthDialog;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        switch (this.HISPj7KHQ7) {
            case 0:
                DeviceAuthDialog.cWbN6pumKk(this.Wja3o2vx62, graphResponse);
                return;
            default:
                DeviceAuthDialog.BsUTWEAMAI(this.Wja3o2vx62, graphResponse);
                return;
        }
    }
}
