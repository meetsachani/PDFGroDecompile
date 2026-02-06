package com.google.firebase.remoteconfig.ktx;

import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlinx.coroutines.channels.Wja3o2vx62;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0o00Ooo.C4795DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class RemoteConfigKt$configUpdates$1$registration$1 implements ConfigUpdateListener {
    final /* synthetic */ C8524OooO0o0 $$this$callbackFlow;
    final /* synthetic */ FirebaseRemoteConfig $this_configUpdates;

    public RemoteConfigKt$configUpdates$1$registration$1(FirebaseRemoteConfig firebaseRemoteConfig, C8524OooO0o0 oooO0o0) {
        this.$this_configUpdates = firebaseRemoteConfig;
        this.$$this$callbackFlow = oooO0o0;
    }

    /* access modifiers changed from: private */
    public static final void onUpdate$lambda$0(C8524OooO0o0 oooO0o0, ConfigUpdate configUpdate) {
        C8255OooO0o0.OooOOO0(oooO0o0, "$$this$callbackFlow");
        C8255OooO0o0.OooOOO0(configUpdate, "$configUpdate");
        Wja3o2vx62.cWbN6pumKk(oooO0o0, configUpdate);
    }

    public void onError(@NotNull FirebaseRemoteConfigException firebaseRemoteConfigException) {
        C8255OooO0o0.OooOOO0(firebaseRemoteConfigException, "error");
        C6887OooO0oo.OooO0oo(this.$$this$callbackFlow, eyd3OXAZgV.HISPj7KHQ7("Error listening for config updates.", firebaseRemoteConfigException));
    }

    public void onUpdate(@NotNull ConfigUpdate configUpdate) {
        C8255OooO0o0.OooOOO0(configUpdate, "configUpdate");
        this.$this_configUpdates.schedule(new C4795DxDJysLV5r(this.$$this$callbackFlow, configUpdate, 1));
    }
}
