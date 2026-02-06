package oOOO0O0O.o0O0oOoo;

import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.cloudbridge.AppEventsCAPIManager;
import com.facebook.appevents.codeless.ViewIndexer;
import com.facebook.internal.Logger;
import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0O0oOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3941HISPj7KHQ7 implements GraphRequest.Callback {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3941HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                AppEventsCAPIManager.INSTANCE.getCAPIGSettingsFromGraphResponse$facebook_core_release(graphResponse);
                return;
            default:
                C8255OooO0o0.OooOOO0(graphResponse, "it");
                Logger.Companion.log(LoggingBehavior.APP_EVENTS, ViewIndexer.access$getTAG$cp(), "App index sent to FB!");
                return;
        }
    }
}
