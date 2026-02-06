package com.applovin.impl;

import android.content.Context;
import com.amazon.aps.ads.Aps;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.applovin.mediation.MaxAdFormat;
import java.util.Arrays;
import java.util.List;

public class v implements DTBAdCallback {
    private final MaxAdFormat a;

    /* renamed from: b  reason: collision with root package name */
    private final a f3549b;
    private DTBAdRequest c;

    public interface a {
        void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat);

        void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat);
    }

    public v(w wVar, MaxAdFormat maxAdFormat, Context context, a aVar) {
        this(Arrays.asList(new DTBAdSize[]{wVar.a()}), maxAdFormat, context, aVar);
    }

    public void a() {
        DTBAdRequest dTBAdRequest = this.c;
        if (dTBAdRequest == null) {
            this.f3549b.onAdLoadFailed((AdError) null, this.a);
        } else {
            dTBAdRequest.loadAd(this);
        }
    }

    public void onFailure(AdError adError) {
        this.f3549b.onAdLoadFailed(adError, this.a);
    }

    public void onSuccess(DTBAdResponse dTBAdResponse) {
        this.f3549b.onAdResponseLoaded(dTBAdResponse, this.a);
    }

    public v(List list, MaxAdFormat maxAdFormat, Context context, a aVar) {
        this.a = maxAdFormat;
        this.f3549b = aVar;
        try {
            DTBAdSize[] dTBAdSizeArr = new DTBAdSize[list.size()];
            for (int i = 0; i < list.size(); i++) {
                Object obj = list.get(i);
                if (obj instanceof DTBAdSize) {
                    dTBAdSizeArr[i] = (DTBAdSize) obj;
                }
            }
            if (a7.a(Aps.getSdkVersion(), "10.0.0") >= 0) {
                Class<?> cls = Class.forName("com.amazon.aps.ads.model.ApsAdNetwork");
                Class<?> cls2 = Class.forName("com.amazon.device.ads.DTBAdNetworkInfo");
                this.c = DTBAdRequest.class.getConstructor(new Class[]{Context.class, cls2}).newInstance(new Object[]{context.getApplicationContext(), cls2.getConstructor(new Class[]{cls}).newInstance(new Object[]{cls.getField("MAX").get((Object) null)})});
            } else {
                this.c = DTBAdRequest.class.getConstructor((Class[]) null).newInstance((Object[]) null);
            }
            this.c.setSizes(dTBAdSizeArr);
        } catch (Throwable unused) {
        }
    }
}
