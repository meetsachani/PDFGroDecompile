package oOOO0O0O.o00OoO0;

import com.google.android.gms.ads.MobileAds;

/* renamed from: oOOO0O0O.o00OoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2456HISPj7KHQ7 {
    private String adsSdkName = "";
    private boolean shouldRecordObservation = true;

    public final C2458Wja3o2vx62 HISPj7KHQ7() {
        return new C2458Wja3o2vx62(this.adsSdkName, this.shouldRecordObservation);
    }

    public final void Wja3o2vx62() {
        if (MobileAds.ERROR_DOMAIN.length() > 0) {
            this.adsSdkName = MobileAds.ERROR_DOMAIN;
            return;
        }
        throw new IllegalStateException("adsSdkName must be set".toString());
    }

    public final void eyd3OXAZgV(boolean z) {
        this.shouldRecordObservation = z;
    }
}
