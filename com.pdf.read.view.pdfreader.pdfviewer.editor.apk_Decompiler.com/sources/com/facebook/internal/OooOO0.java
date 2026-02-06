package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.inappmessaging.internal.ProtoStorageClient;
import com.google.firebase.messaging.ServiceStarter;
import com.google.firebase.remoteconfig.CustomSignals;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00oOoo0.C3178OooO0O0;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.oO0OO0oO.OooO00o;

public final /* synthetic */ class OooOO0 implements Callable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ OooOO0(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final Object call() {
        switch (this.o0000OO0) {
            case 0:
                LockOnGetVariable.HISPj7KHQ7((LockOnGetVariable) this.o0000OO, (Callable) this.o0000OOO);
                return null;
            case 1:
                return LottieAnimationView.eyd3OXAZgV((LottieAnimationView) this.o0000OO, (String) this.o0000OOO);
            case 2:
                return C3178OooO0O0.R7N8DF4OVS((InputStream) this.o0000OO, (String) this.o0000OOO);
            case 3:
                return ((ProtoStorageClient) this.o0000OO).lambda$write$0((C6163eyd3OXAZgV) this.o0000OOO);
            case 4:
                return ((ProtoStorageClient) this.o0000OO).lambda$read$1((o00000O) this.o0000OOO);
            case 5:
                return Integer.valueOf(ServiceStarter.getInstance().startMessagingService((Context) this.o0000OO, (Intent) this.o0000OOO));
            case 6:
                return ((FirebaseRemoteConfig) this.o0000OO).lambda$setCustomSignals$8((CustomSignals) this.o0000OOO);
            case 7:
                return ((FirebaseRemoteConfig) this.o0000OO).lambda$setConfigSettingsAsync$5((FirebaseRemoteConfigSettings) this.o0000OOO);
            case 8:
                return ((ConfigCacheClient) this.o0000OO).lambda$put$0((ConfigContainer) this.o0000OOO);
            default:
                return OooO00o.m4419getWrappedCallableWithFallback$lambda0((Callable) this.o0000OOO, (Function0) this.o0000OO);
        }
    }

    public /* synthetic */ OooOO0(ByteArrayInputStream byteArrayInputStream) {
        this.o0000OO0 = 2;
        this.o0000OO = byteArrayInputStream;
        this.o0000OOO = null;
    }

    public /* synthetic */ OooOO0(Callable callable, Function0 function0) {
        this.o0000OO0 = 9;
        this.o0000OOO = callable;
        this.o0000OO = function0;
    }
}
