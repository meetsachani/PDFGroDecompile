package com.facebook;

import com.facebook.FacebookSdk;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.inappmessaging.internal.CampaignCacheClient;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.google.firebase.remoteconfig.internal.ConfigStorageClient;
import com.vungle.ads.internal.VungleInternal;
import com.vungle.ads.internal.session.HISPj7KHQ7;
import java.util.concurrent.Callable;
import oOOO0O0O.o00o0oOO.C2935OyIbF7L6XB;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public final /* synthetic */ class OooO0O0 implements Callable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO0O0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final Object call() {
        switch (this.o0000OO0) {
            case 0:
                FacebookSdk.Wja3o2vx62((FacebookSdk.InitializeCallback) this.o0000OO);
                return null;
            case 1:
                return C2935OyIbF7L6XB.Wja3o2vx62((C2935OyIbF7L6XB) this.o0000OO);
            case 2:
                return ((CrashlyticsCore) this.o0000OO).lambda$checkForPreviousCrash$10();
            case 3:
                return ((CampaignCacheClient) this.o0000OO).lambda$get$1();
            case 4:
                return ((TaskCompletionSource) this.o0000OO).setResult(null);
            case 5:
                return ((FirebaseInstallations) this.o0000OO).deleteFirebaseInstallationId();
            case 6:
                return ((RemoteConfigComponent) this.o0000OO).getDefault();
            case 7:
                return ((ConfigStorageClient) this.o0000OO).read();
            case 8:
                return HISPj7KHQ7.m4377readUnclosedAdFromFile$lambda4((HISPj7KHQ7) this.o0000OO);
            default:
                return VungleInternal.m4354getAvailableBidTokens$lambda3((C8218SJowARcXwM) this.o0000OO);
        }
    }
}
