package com.moloco.sdk.internal.ilrd.provider;

import com.google.protobuf.C5705OooOooO;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.moloco.sdk.C4976OoooO0;
import com.moloco.sdk.C4977OoooO00;
import com.moloco.sdk.internal.ilrd.SJowARcXwM;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class eyd3OXAZgV implements ImpressionDataListener {
    public final /* synthetic */ DxDJysLV5r HISPj7KHQ7;

    public eyd3OXAZgV(DxDJysLV5r dxDJysLV5r) {
        this.HISPj7KHQ7 = dxDJysLV5r;
    }

    public final void onImpressionSuccess(ImpressionData impressionData) {
        C8255OooO0o0.OooOOO0(impressionData, "impressionData");
        DxDJysLV5r dxDJysLV5r = this.HISPj7KHQ7;
        if (C6887OooO0oo.Oooo0O0(dxDJysLV5r.Wja3o2vx62)) {
            C4977OoooO00 OooO0oo = C4976OoooO0.OooO0oo();
            String auctionId = impressionData.getAuctionId();
            if (auctionId != null) {
                OooO0oo.eyd3OXAZgV(auctionId);
            }
            String adFormat = impressionData.getAdFormat();
            if (adFormat != null) {
                OooO0oo.Wja3o2vx62(adFormat);
            }
            String adNetwork = impressionData.getAdNetwork();
            if (adNetwork != null) {
                OooO0oo.OooO00o(adNetwork);
            }
            String instanceName = impressionData.getInstanceName();
            if (instanceName != null) {
                OooO0oo.SJowARcXwM(instanceName);
            }
            String instanceId = impressionData.getInstanceId();
            if (instanceId != null) {
                OooO0oo.cWbN6pumKk(instanceId);
            }
            String country = impressionData.getCountry();
            if (country != null) {
                OooO0oo.DxDJysLV5r(country);
            }
            String placement = impressionData.getPlacement();
            if (placement != null) {
                OooO0oo.OooO0O0(placement);
            }
            Double revenue = impressionData.getRevenue();
            if (revenue != null) {
                OooO0oo.OooO0Oo(revenue.doubleValue());
            }
            String precision = impressionData.getPrecision();
            if (precision != null) {
                OooO0oo.OooO0OO(precision);
            }
            String ab = impressionData.getAb();
            if (ab != null) {
                OooO0oo.HISPj7KHQ7(ab);
            }
            String segmentName = impressionData.getSegmentName();
            if (segmentName != null) {
                OooO0oo.OooO0o0(segmentName);
            }
            Double lifetimeRevenue = impressionData.getLifetimeRevenue();
            if (lifetimeRevenue != null) {
                OooO0oo.OyIbF7L6XB(lifetimeRevenue.doubleValue());
            }
            String encryptedCPM = impressionData.getEncryptedCPM();
            if (encryptedCPM != null) {
                OooO0oo.R7N8DF4OVS(encryptedCPM);
            }
            String creativeId = impressionData.getCreativeId();
            if (creativeId != null) {
                OooO0oo.BsUTWEAMAI(creativeId);
            }
            C5705OooOooO build = OooO0oo.build();
            C8255OooO0o0.OooOO0o(build, "newBuilder()\n           …   }\n            .build()");
            HISPj7KHQ7.SJowARcXwM(dxDJysLV5r.Wja3o2vx62, (C9869SJowARcXwM) null, (CoroutineStart) null, new b$b$a(dxDJysLV5r, new SJowARcXwM((C4976OoooO0) build), (C9872eyd3OXAZgV<? super b$b$a>) null), 3);
        }
    }
}
