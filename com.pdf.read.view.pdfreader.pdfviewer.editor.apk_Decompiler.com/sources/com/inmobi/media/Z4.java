package com.inmobi.media;

import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.controllers.PublisherCallbacks;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class Z4 extends Lambda implements Function0 {
    public final /* synthetic */ InMobiBanner a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PublisherCallbacks f4452b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Z4(InMobiBanner inMobiBanner, PublisherCallbacks publisherCallbacks, boolean z) {
        super(0);
        this.a = inMobiBanner;
        this.f4452b = publisherCallbacks;
        this.c = z;
    }

    public final Object invoke() {
        P1 mAdManager$media_release;
        this.a.a();
        if (InMobiBanner.access$checkForRefreshRate(this.a) && (mAdManager$media_release = this.a.getMAdManager$media_release()) != null) {
            mAdManager$media_release.a(this.f4452b, this.a.getFrameSizeString(), this.c);
        }
        return Unit.INSTANCE;
    }
}
