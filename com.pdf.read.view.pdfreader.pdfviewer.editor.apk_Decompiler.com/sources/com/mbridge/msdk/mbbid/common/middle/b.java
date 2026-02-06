package com.mbridge.msdk.mbbid.common.middle;

import android.content.Context;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.lang.reflect.Method;

public class b {
    private String a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f5699b;
    private String c;
    /* access modifiers changed from: private */
    public Context d;
    private BidListennning e;
    /* access modifiers changed from: private */
    public BidResponsedEx f;
    private int g;
    /* access modifiers changed from: private */
    public boolean h = false;
    private long i;
    private long j;
    private boolean k;
    private int l;

    public b(String str, String str2, String str3) {
        this.a = str;
        this.f5699b = str2;
        this.c = str3;
        this.d = c.m().d();
    }

    public void b(boolean z) {
        this.k = z;
    }

    public void b(int i2) {
        this.l = i2;
    }

    public class a extends a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5700b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            super(str, str2);
            this.f5700b = str3;
        }

        public void a(BidResponsedEx bidResponsedEx) {
            boolean unused = b.this.h = false;
            BidResponsedEx unused2 = b.this.f = bidResponsedEx;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.d, b.this.f5699b, bidResponsedEx.getBidId(), this.f5700b, bidResponsedEx.getBidToken());
            b.this.a((BidResponsed) bidResponsedEx);
        }

        public void a(int i, String str) {
            boolean unused = b.this.h = false;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.d, b.this.f5699b, str, this.f5700b);
            b.this.a(str);
        }
    }

    public void b(long j2) {
        this.j = j2;
    }

    public void a(int i2) {
        this.g = i2;
    }

    public void a(long j2) {
        this.i = j2;
    }

    public void a(boolean z) {
        try {
            if (!this.h) {
                this.h = true;
                if (this.d == null) {
                    a("context is null");
                }
                com.mbridge.msdk.mbbid.common.net.a aVar = new com.mbridge.msdk.mbbid.common.net.a(this.d);
                e eVar = new e();
                String b2 = c.m().b();
                eVar.a("app_id", b2);
                eVar.a("sign", SameMD5.getMD5(b2 + c.m().c()));
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f5699b);
                if (TextUtils.isEmpty(this.a)) {
                    this.a = "";
                }
                eVar.a("placement_id", this.a);
                if (com.mbridge.msdk.util.b.a()) {
                    eVar.a("install_ids", c.a());
                }
                eVar.a("bid_floor", this.c);
                eVar.a(e.h, t0.a(this.d, this.f5699b));
                eVar.a(e.g, com.mbridge.msdk.foundation.same.buffer.b.a(this.f5699b, ""));
                String str = "1";
                eVar.a("req_type", this.k ? str : "2");
                eVar.a(d9.h.n, k0.F(this.d) + "");
                int i2 = this.g;
                if (i2 == 296) {
                    if (this.i <= 0 || this.j <= 0) {
                        a("bid required param is missing or error");
                        return;
                    }
                    eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + "x" + this.i);
                    Method method = BannerUtils.class.getMethod("getCloseIds", new Class[]{String.class});
                    if (method.invoke((Object) null, new Object[]{this.f5699b}) instanceof String) {
                        eVar.a("close_id", method.invoke((Object) null, new Object[]{this.f5699b}).toString());
                    }
                } else if (i2 == 297) {
                    if (this.i <= 0 || this.j <= 0) {
                        a("ad display area is too small");
                        return;
                    }
                    eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + "x" + this.i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.l);
                    sb.append("");
                    eVar.a(d9.h.n, sb.toString());
                } else if (i2 != 298) {
                    if (!z) {
                        str = "0";
                    }
                    eVar.a("rw_plus", str);
                } else if (this.i <= 0 || this.j <= 0) {
                    a("bid required param is missing or error");
                    return;
                } else {
                    eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + "x" + this.i);
                }
                String md5 = SameMD5.getMD5(t0.d());
                eVar.a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                a aVar2 = new a(this.a, this.f5699b, md5);
                aVar2.setUnitId(this.f5699b);
                aVar2.setPlacementId(this.a);
                aVar.get(1, d.h().a(false, ""), eVar, (com.mbridge.msdk.foundation.same.net.b) aVar2, "bid_request", (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
                return;
            }
            a("current unit is biding");
        } catch (Exception unused) {
            a("banner module is miss");
        } catch (Throwable th) {
            a(th.getMessage());
        }
    }

    public void a(BidListennning bidListennning) {
        this.e = bidListennning;
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        BidListennning bidListennning = this.e;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    /* access modifiers changed from: private */
    public void a(BidResponsed bidResponsed) {
        BidListennning bidListennning = this.e;
        if (bidListennning != null) {
            bidListennning.onSuccessed(bidResponsed);
        }
    }
}
