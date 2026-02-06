package oOOO0O0O.oO00000;

import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 implements ConfigUpdateListener {
    public final /* synthetic */ Wja3o2vx62 HISPj7KHQ7;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = wja3o2vx62;
    }

    public final void onError(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        C8255OooO0o0.OooOOO0(firebaseRemoteConfigException, "error");
    }

    public final void onUpdate(ConfigUpdate configUpdate) {
        C8255OooO0o0.OooOOO0(configUpdate, "configUpdate");
        FirebaseRemoteConfig OooO0o = this.HISPj7KHQ7.OooO0o();
        if (OooO0o != null) {
            OooO0o.activate();
        }
    }
}
