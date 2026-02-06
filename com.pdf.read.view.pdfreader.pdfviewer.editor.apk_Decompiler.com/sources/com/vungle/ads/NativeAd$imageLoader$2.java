package com.vungle.ads;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO00O.C7751OooO0Oo;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class NativeAd$imageLoader$2 extends Lambda implements Function0<C7751OooO0Oo> {
    final /* synthetic */ NativeAd this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAd$imageLoader$2(NativeAd nativeAd) {
        super(0);
        this.this$0 = nativeAd;
    }

    @NotNull
    public final C7751OooO0Oo invoke() {
        C7751OooO0Oo instance = C7751OooO0Oo.Companion.getInstance();
        instance.init(((R7N8DF4OVS) this.this$0.getExecutors()).getIoExecutor());
        return instance;
    }
}
