package com.vungle.ads.internal.downloader;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO00o.C7403OooO0O0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

public final class AssetDownloader$okHttpClient$2 extends Lambda implements Function0<OkHttpClient> {
    final /* synthetic */ AssetDownloader this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AssetDownloader$okHttpClient$2(AssetDownloader assetDownloader) {
        super(0);
        this.this$0 = assetDownloader;
    }

    @NotNull
    public final OkHttpClient invoke() {
        return C7403OooO0O0.INSTANCE.createOkHttpClient(this.this$0.pathProvider);
    }
}
