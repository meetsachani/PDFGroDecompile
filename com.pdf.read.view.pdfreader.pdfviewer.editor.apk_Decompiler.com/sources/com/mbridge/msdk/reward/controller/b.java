package com.mbridge.msdk.reward.controller;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class b extends Handler {
    private final a a;

    public b(a aVar) {
        super(Looper.getMainLooper());
        this.a = aVar;
    }

    public void handleMessage(Message message) {
        Message message2 = message;
        int i = message2.what;
        Object obj = message2.obj;
        c a2 = this.a.a(message2);
        CopyOnWriteArrayList<CampaignEx> i2 = this.a.i();
        List<CampaignEx> h = this.a.h();
        com.mbridge.msdk.reward.adapter.c n = this.a.n();
        boolean s = this.a.s();
        String l = this.a.l();
        String p = this.a.p();
        a.h k = this.a.k();
        InterVideoOutListener o = this.a.o();
        boolean r = this.a.r();
        MBridgeIds g = this.a.g();
        boolean t = this.a.t();
        boolean z = r;
        switch (i) {
            case 8:
                if (i2 != null && i2.size() > 0) {
                    boolean z2 = (h == null || h.size() <= 0) ? false : !TextUtils.isEmpty(h.get(0).getCMPTEntryUrl());
                    int nscpt = i2.get(0).getNscpt();
                    if (n == null || !n.a((List<CampaignEx>) i2, z2, nscpt)) {
                        if (k != null && s) {
                            com.mbridge.msdk.videocommon.a.a(p);
                            com.mbridge.msdk.videocommon.a.a();
                            com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880010, "load timeout");
                            if (a2 != null) {
                                a2.a(a3);
                            }
                            k.a(a3, a2);
                            return;
                        }
                        return;
                    } else if (k != null && s) {
                        k.c(l, p, a2);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 9:
                if (o != null && s) {
                    if (z) {
                        this.a.a();
                    }
                    o.onVideoLoadSuccess(g);
                    return;
                }
                return;
            case 16:
            case 18:
                if (o != null && s) {
                    String obj2 = obj instanceof String ? obj.toString() : "";
                    if (!(a2 == null || a2.p() == null)) {
                        obj2 = a2.p().g();
                    }
                    com.mbridge.msdk.videocommon.a.a(p);
                    com.mbridge.msdk.videocommon.a.a();
                    if (z) {
                        this.a.a();
                    }
                    o.onVideoLoadFail(g, obj2);
                    return;
                }
                return;
            case 17:
                if (o != null && s) {
                    if (z) {
                        this.a.a();
                    }
                    o.onLoadSuccess(g);
                    return;
                }
                return;
            case 1001001:
                this.a.a(false, d.b().a(0, t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94, p, true, 1));
                return;
            case 1001002:
                if (n == null) {
                    return;
                }
                if (n.l()) {
                    if (k != null) {
                        CopyOnWriteArrayList<CampaignEx> h2 = n.h();
                        if (h2 != null && h2.size() == 0) {
                            h2 = n.f();
                        }
                        this.a.a((List<CampaignEx>) h2);
                        c a4 = this.a.a((List<CampaignEx>) h2, a2);
                        if (a4 != null) {
                            a4.b((List<CampaignEx>) h2);
                        }
                        k.d(l, p, a4);
                        return;
                    }
                    return;
                } else if (n.g(false)) {
                    if (!n.l()) {
                        n.h(false);
                        if (!n.g(true)) {
                            return;
                        }
                        if (!n.l()) {
                            n.h(true);
                            return;
                        } else if (k != null) {
                            n.f(true);
                            CopyOnWriteArrayList<CampaignEx> h3 = n.h();
                            if (h3 != null && h3.size() == 0) {
                                h3 = n.f();
                            }
                            this.a.a((List<CampaignEx>) h3);
                            c a5 = this.a.a((List<CampaignEx>) h3, a2);
                            if (a5 != null) {
                                a5.b((List<CampaignEx>) h3);
                            }
                            k.d(l, p, a5);
                            return;
                        } else {
                            return;
                        }
                    } else if (k != null) {
                        n.f(false);
                        CopyOnWriteArrayList<CampaignEx> h4 = n.h();
                        if (h4 != null && h4.size() == 0) {
                            h4 = n.f();
                        }
                        this.a.a((List<CampaignEx>) h4);
                        c a6 = this.a.a((List<CampaignEx>) h4, a2);
                        if (a6 != null) {
                            a6.b((List<CampaignEx>) h4);
                        }
                        k.d(l, p, a6);
                        return;
                    } else {
                        return;
                    }
                } else if (!n.g(true)) {
                    return;
                } else {
                    if (!n.l()) {
                        n.h(true);
                        return;
                    } else if (k != null) {
                        n.f(true);
                        CopyOnWriteArrayList<CampaignEx> h5 = n.h();
                        if (h5 != null && h5.size() == 0) {
                            h5 = n.f();
                        }
                        this.a.a((List<CampaignEx>) h5);
                        c a7 = this.a.a((List<CampaignEx>) h5, a2);
                        if (a7 != null) {
                            a7.b((List<CampaignEx>) h5);
                        }
                        k.d(l, p, a7);
                        return;
                    } else {
                        return;
                    }
                }
            default:
                return;
        }
    }
}
