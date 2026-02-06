package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.controller.d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.report.b;
import com.mbridge.msdk.videocommon.entity.c;
import java.util.Map;

public class o extends k {
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s = false;
    protected int t = 0;
    private Map<Integer, String> u;
    private MBridgeVideoView.u v;
    private int w = -1;

    public class a implements Runnable {
        final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        public void run() {
            Object obj = this.a;
            if (obj instanceof String) {
                o.this.b((String) obj);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(CampaignEx campaignEx, c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i, z);
        if (this.a) {
            this.u = campaignEx.getAdvImpList();
        }
        this.t = campaignEx.getVideoCompleteTime();
    }

    public void a(int i, Object obj) {
        int i2;
        CampaignEx campaignEx;
        if (i != 2) {
            int i3 = 0;
            if (i != 20) {
                if (i != 130) {
                    if (i != 6) {
                        if (i != 7) {
                            if (i == 15) {
                                j();
                                h();
                                i();
                                if (q0.a().a("i_l_s_t_r_i", false) && !this.q) {
                                    this.q = true;
                                    MBridgeVideoView.u uVar = this.v;
                                    if (uVar != null) {
                                        uVar.a();
                                    }
                                }
                                if (obj == null || !(obj instanceof MBridgeVideoView.v)) {
                                    i2 = 0;
                                } else {
                                    int i4 = ((MBridgeVideoView.v) obj).a;
                                    i3 = ((MBridgeVideoView.v) obj).f6130b;
                                    i2 = i4;
                                }
                                if (i3 == 0 && (campaignEx = this.f6136b) != null) {
                                    i3 = campaignEx.getVideoLength();
                                }
                                b.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f6136b, i2, i3, this.j);
                                b.a(this.f6136b, this.u, this.g, i2);
                                if (!this.r) {
                                    this.r = true;
                                    b.a(this.f6136b, this.g);
                                }
                                if (!this.s) {
                                    int i5 = this.t;
                                    if (i5 != 0) {
                                        i3 = i5;
                                    }
                                    if (i2 >= i3) {
                                        this.s = true;
                                        i = 17;
                                    }
                                }
                                o0.b("NotifyListener", "onPlayProgress:" + i2);
                                this.w = i2;
                            } else if (i != 16) {
                                switch (i) {
                                    case 11:
                                        a();
                                        l();
                                        break;
                                    case 12:
                                        a aVar = new a(obj);
                                        if (d.a().e()) {
                                            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
                                        } else {
                                            aVar.run();
                                        }
                                        l();
                                        c();
                                        b();
                                        e();
                                        a();
                                        break;
                                    case 13:
                                        try {
                                            c();
                                            b();
                                            break;
                                        } catch (Throwable th) {
                                            o0.b("NotifyListener", th.getMessage(), th);
                                            return;
                                        }
                                }
                            }
                        } else if (this.a && obj != null && (obj instanceof Integer)) {
                            int intValue = ((Integer) obj).intValue();
                            if (intValue == 2) {
                                if (!this.o) {
                                    this.o = true;
                                    b.e(com.mbridge.msdk.foundation.controller.c.m().d(), this.f6136b);
                                }
                            } else if (intValue == 1 && !this.n) {
                                this.n = true;
                                b.f(com.mbridge.msdk.foundation.controller.c.m().d(), this.f6136b);
                            }
                        }
                    }
                } else if (obj instanceof Integer) {
                    this.t = ((Integer) obj).intValue();
                }
            } else if (q0.a().a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.u)) {
                this.v = (MBridgeVideoView.u) obj;
            }
            this.i.a(i, obj);
        }
        if (this.a && !this.p) {
            this.p = true;
            l();
            b.b(com.mbridge.msdk.foundation.controller.c.m().d(), this.f6136b);
        }
        this.i.a(i, obj);
    }
}
