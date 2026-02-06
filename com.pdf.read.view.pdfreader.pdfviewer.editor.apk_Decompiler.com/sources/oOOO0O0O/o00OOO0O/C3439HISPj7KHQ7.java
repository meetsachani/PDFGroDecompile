package oOOO0O0O.o00ooo0o;

import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.v4;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import org.json.JSONArray;

/* renamed from: oOOO0O0O.o00ooo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3439HISPj7KHQ7 implements C0761HISPj7KHQ7 {
    public final /* synthetic */ AppLovinNativeAdImpl o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3439HISPj7KHQ7(AppLovinNativeAdImpl appLovinNativeAdImpl, int i) {
        this.o0000OO0 = i;
        this.o0000OO = appLovinNativeAdImpl;
    }

    public final Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.lambda$getDirectClickTrackingPostbacks$1((v4) obj);
            default:
                return this.o0000OO.lambda$getOpenMeasurementVerificationScriptResources$2((JSONArray) obj);
        }
    }
}
