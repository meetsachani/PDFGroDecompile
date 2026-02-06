package com.inmobi.ads;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.C5810f5;
import com.inmobi.media.C5825g5;
import com.inmobi.media.P1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class d extends Lambda implements Function0 {
    public final /* synthetic */ InMobiBanner a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte[] f4322b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(InMobiBanner inMobiBanner, byte[] bArr) {
        super(0);
        this.a = inMobiBanner;
        this.f4322b = bArr;
    }

    public final Object invoke() {
        C5810f5 p;
        P1 mAdManager$media_release = this.a.getMAdManager$media_release();
        if (!(mAdManager$media_release == null || (p = mAdManager$media_release.p()) == null)) {
            String access$getTAG$cp = InMobiBanner.access$getTAG$cp();
            C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
            ((C5825g5) p).c(access$getTAG$cp, "load with response");
        }
        P1 mAdManager$media_release2 = this.a.getMAdManager$media_release();
        if (mAdManager$media_release2 != null) {
            mAdManager$media_release2.a(this.f4322b, (PublisherCallbacks) this.a.e);
        }
        return Unit.INSTANCE;
    }
}
