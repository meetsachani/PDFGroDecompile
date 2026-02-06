package com.mbridge.msdk.mbbid.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbbid.common.middle.b;
import java.util.Map;

public class BidManager {
    private b a;

    /* renamed from: b  reason: collision with root package name */
    private BidListennning f5701b;
    private boolean c;

    public BidManager(String str, String str2) {
        this(str, str2, "0");
    }

    private void a(String str) {
        BidListennning bidListennning = this.f5701b;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    public static String getBuyerUid(Context context) {
        if (com.mbridge.msdk.util.b.a()) {
            try {
                c.c(true);
            } catch (Throwable th) {
                o0.b("BidManager", th.getMessage());
            }
        }
        return com.mbridge.msdk.mbbid.common.b.a(context, "");
    }

    public void bid() {
        b bVar = this.a;
        if (bVar != null) {
            bVar.a(this.c);
        } else {
            a("you need init the class :BidManager");
        }
    }

    public void setBidListener(BidListennning bidListennning) {
        this.f5701b = bidListennning;
        b bVar = this.a;
        if (bVar != null) {
            bVar.a(bidListennning);
        }
    }

    public void setRewardPlus(boolean z) {
        this.c = z;
    }

    public BidManager(String str, String str2, String str3) {
        this.c = false;
        this.a = new b(str, str2, str3);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends com.mbridge.msdk.mbbid.out.CommonBidRequestParams> BidManager(T r5) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            if (r5 != 0) goto L_0x0006
            r1 = r0
            goto L_0x000a
        L_0x0006:
            java.lang.String r1 = r5.getmPlacementId()
        L_0x000a:
            if (r5 != 0) goto L_0x000e
            r2 = r0
            goto L_0x0012
        L_0x000e:
            java.lang.String r2 = r5.getmUnitId()
        L_0x0012:
            if (r5 != 0) goto L_0x0015
            goto L_0x0019
        L_0x0015:
            java.lang.String r0 = r5.getmFloorPrice()
        L_0x0019:
            r4.<init>(r1, r2, r0)
            boolean r0 = r5 instanceof com.mbridge.msdk.mbbid.out.BannerBidRequestParams
            if (r0 == 0) goto L_0x005e
            com.mbridge.msdk.mbbid.common.middle.b r0 = r4.a
            r1 = r5
            com.mbridge.msdk.mbbid.out.BannerBidRequestParams r1 = (com.mbridge.msdk.mbbid.out.BannerBidRequestParams) r1
            int r2 = r1.getHeight()
            long r2 = (long) r2
            r0.a((long) r2)
            com.mbridge.msdk.mbbid.common.middle.b r0 = r4.a
            int r1 = r1.getWidth()
            long r1 = (long) r1
            r0.b((long) r1)
            com.mbridge.msdk.mbbid.common.middle.b r0 = r4.a
            r1 = 296(0x128, float:4.15E-43)
            r0.a((int) r1)
            boolean r0 = r5 instanceof com.mbridge.msdk.mbbid.out.SplashBidRequestParams
            if (r0 == 0) goto L_0x007f
            com.mbridge.msdk.mbbid.common.middle.b r0 = r4.a
            com.mbridge.msdk.mbbid.out.SplashBidRequestParams r5 = (com.mbridge.msdk.mbbid.out.SplashBidRequestParams) r5
            boolean r1 = r5.a()
            r0.b((boolean) r1)
            com.mbridge.msdk.mbbid.common.middle.b r0 = r4.a
            int r5 = r5.getOrientation()
            r0.b((int) r5)
            com.mbridge.msdk.mbbid.common.middle.b r5 = r4.a
            r0 = 297(0x129, float:4.16E-43)
            r5.a((int) r0)
            goto L_0x007f
        L_0x005e:
            boolean r0 = r5 instanceof com.mbridge.msdk.mbbid.out.AdvancedNativeBidRequestParams
            if (r0 == 0) goto L_0x007f
            com.mbridge.msdk.mbbid.common.middle.b r0 = r4.a
            com.mbridge.msdk.mbbid.out.AdvancedNativeBidRequestParams r5 = (com.mbridge.msdk.mbbid.out.AdvancedNativeBidRequestParams) r5
            int r1 = r5.getHeight()
            long r1 = (long) r1
            r0.a((long) r1)
            com.mbridge.msdk.mbbid.common.middle.b r0 = r4.a
            int r5 = r5.getWidth()
            long r1 = (long) r5
            r0.b((long) r1)
            com.mbridge.msdk.mbbid.common.middle.b r5 = r4.a
            r0 = 298(0x12a, float:4.18E-43)
            r5.a((int) r0)
        L_0x007f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbid.out.BidManager.<init>(com.mbridge.msdk.mbbid.out.CommonBidRequestParams):void");
    }

    public static String getBuyerUid(Context context, String str) {
        if (com.mbridge.msdk.util.b.a()) {
            try {
                c.c(true);
            } catch (Throwable th) {
                o0.b("BidManager", th.getMessage());
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return com.mbridge.msdk.mbbid.common.b.a(context, str);
    }

    public static String getBuyerUid(Context context, Map<String, String> map) {
        if (com.mbridge.msdk.util.b.a()) {
            try {
                c.c(true);
            } catch (Throwable th) {
                o0.b("BidManager", th.getMessage());
            }
        }
        return com.mbridge.msdk.mbbid.common.b.a(context, map);
    }
}
