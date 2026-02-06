package oOOO0O0O.o0OOOo0o;

import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoBidTokenListener;

/* renamed from: oOOO0O0O.o0OOOo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C4057Wja3o2vx62 implements MolocoBidTokenListener {
    public final /* synthetic */ SignalCallbacks HISPj7KHQ7;

    public /* synthetic */ C4057Wja3o2vx62(SignalCallbacks signalCallbacks) {
        this.HISPj7KHQ7 = signalCallbacks;
    }

    public final void onBidTokenResult(String str, MolocoAdError.ErrorType errorType) {
        MolocoMediationAdapter.collectSignals$lambda$3(this.HISPj7KHQ7, str, errorType);
    }
}
