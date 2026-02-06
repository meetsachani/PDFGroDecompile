package com.ironsource;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class q4 {
    private final c2 a;

    public q4(c2 c2Var) {
        this.a = c2Var;
    }

    public String a(int i, int i2, int i3, int i4) {
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "interstitial=", ";rewarded=", ";banner=");
        BsUTWEAMAI.append(i3);
        BsUTWEAMAI.append(";native=");
        BsUTWEAMAI.append(i4);
        return BsUTWEAMAI.toString();
    }

    public void b(String str) {
        this.a.a(z1.AUCTION_REQUEST_WATERFALL, C3038OoooO.OooO0oo(IronSourceConstants.EVENTS_EXT1, str));
    }

    public void c(String str) {
        this.a.a(z1.AUCTION_RESULT_WATERFALL, C3038OoooO.OooO0oo(IronSourceConstants.EVENTS_EXT1, str));
    }

    public void a(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        this.a.a(z1.AUCTION_FAILED_NO_CANDIDATES, hashMap);
    }

    public void a(long j, int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        this.a.a(z1.AUCTION_FAILED, hashMap);
    }

    public void a(long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str);
        this.a.a(z1.AUCTION_SUCCESS, hashMap);
    }

    public void a(@Nullable Double d) {
        HashMap hashMap;
        if (d != null) {
            hashMap = new HashMap();
            hashMap.put(IronSourceConstants.EVENTS_EXT1, "flooring=" + d);
        } else {
            hashMap = null;
        }
        this.a.a(z1.AUCTION_REQUEST, hashMap);
    }

    public void a(String str) {
        this.a.a(z1.AD_FORMAT_CAPPED, C3038OoooO.OooO0oo("auctionId", str));
    }
}
