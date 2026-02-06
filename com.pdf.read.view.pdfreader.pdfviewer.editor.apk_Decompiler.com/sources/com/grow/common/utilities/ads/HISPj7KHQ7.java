package com.grow.common.utilities.ads;

import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class HISPj7KHQ7 implements OnInitializationCompleteListener {
    public final /* synthetic */ Function1 HISPj7KHQ7;

    public /* synthetic */ HISPj7KHQ7(Function1 function1) {
        this.HISPj7KHQ7 = function1;
    }

    public final void onInitializationComplete(InitializationStatus initializationStatus) {
        AdModuleApplication$initializeMobileAds$1.invokeSuspend$lambda$0(this.HISPj7KHQ7, initializationStatus);
    }
}
