package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.b7;
import com.applovin.impl.j7;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;

class b5 extends z4 {
    private final b7 l;

    public b5(b7 b7Var, k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", b7Var, kVar, appLovinAdLoadListener);
        this.l = b7Var;
    }

    private String d(String str) {
        for (String next : StringUtils.getRegexMatches(StringUtils.match(str, (String) this.a.a(l4.I4)), 1)) {
            if (!TextUtils.isEmpty(next)) {
                Uri a = a(next, Collections.emptyList(), false);
                if (a != null) {
                    str = str.replace(next, a.toString());
                    this.g.a(a);
                } else if (o.a()) {
                    o oVar = this.c;
                    String str2 = this.f3570b;
                    oVar.b(str2, "Failed to cache JavaScript resource: " + next);
                }
            }
        }
        return str;
    }

    private void l() {
        if (!k()) {
            if (this.l.C1()) {
                e7 o1 = this.l.o1();
                if (o1 != null) {
                    j7 e = o1.e();
                    if (e != null) {
                        Uri c = e.c();
                        String uri = c != null ? c.toString() : "";
                        String b2 = e.b();
                        if (URLUtil.isValidUrl(uri) || StringUtils.isValidString(b2)) {
                            if (e.d() == j7.a.STATIC) {
                                if (o.a()) {
                                    o oVar = this.c;
                                    String str = this.f3570b;
                                    oVar.a(str, "Caching static companion ad at " + uri + "...");
                                }
                                Uri a = a(uri, Collections.emptyList(), false);
                                if (a != null) {
                                    e.a(a);
                                    this.l.b(true);
                                } else if (o.a()) {
                                    this.c.b(this.f3570b, "Failed to cache static companion ad");
                                }
                            } else if (e.d() == j7.a.HTML) {
                                if (StringUtils.isValidString(uri)) {
                                    if (o.a()) {
                                        o oVar2 = this.c;
                                        String str2 = this.f3570b;
                                        oVar2.a(str2, "Begin caching HTML companion ad. Fetching from " + uri + "...");
                                    }
                                    String c2 = c(uri, (List) null, false);
                                    if (StringUtils.isValidString(c2)) {
                                        if (o.a()) {
                                            this.c.a(this.f3570b, "HTML fetched. Caching HTML now...");
                                        }
                                        e.a(a(c2, Collections.emptyList(), (b) this.l));
                                        this.l.b(true);
                                    } else if (o.a()) {
                                        o oVar3 = this.c;
                                        String str3 = this.f3570b;
                                        oVar3.b(str3, "Unable to load companion ad resources from " + uri);
                                    }
                                } else {
                                    if (o.a()) {
                                        C3038OoooO.OooOOO0("Caching provided HTML for companion ad. No fetch required. HTML: ", b2, this.c, this.f3570b);
                                    }
                                    if (((Boolean) this.a.a(l4.H4)).booleanValue()) {
                                        b2 = d(b2);
                                    }
                                    e.a(a(b2, Collections.emptyList(), (b) this.l));
                                    this.l.b(true);
                                }
                            } else if (e.d() == j7.a.IFRAME && o.a()) {
                                this.c.a(this.f3570b, "Skip caching of iFrame resource...");
                            }
                        } else if (o.a()) {
                            this.c.k(this.f3570b, "Companion ad does not have any resources attached. Skipping...");
                        }
                    } else if (o.a()) {
                        this.c.b(this.f3570b, "Failed to retrieve non-video resources from companion ad. Skipping...");
                    }
                } else if (o.a()) {
                    this.c.a(this.f3570b, "No companion ad provided. Skipping...");
                }
            } else if (o.a()) {
                this.c.a(this.f3570b, "Companion ad caching disabled. Skipping...");
            }
        }
    }

    private void m() {
        if (!k() && n7.a(this.l)) {
            String q1 = this.l.q1();
            if (StringUtils.isValidString(q1)) {
                String a = a(q1, this.l.c0(), this.g);
                if (this.l.isOpenMeasurementEnabled()) {
                    a = this.a.d0().a(a, a2.a((AppLovinAdImpl) this.g));
                }
                this.l.d(a);
                if (o.a()) {
                    o oVar = this.c;
                    String str = this.f3570b;
                    oVar.a(str, "Finish caching HTML template " + this.l.q1() + " for ad #" + this.l.getAdIdNumber());
                }
            } else if (o.a()) {
                this.c.a(this.f3570b, "Unable to load HTML template");
            }
        }
    }

    private void n() {
        p7 y1;
        Uri e;
        if (!k()) {
            if (this.l.D1()) {
                if (this.l.x1() != null && (y1 = this.l.y1()) != null && (e = y1.e()) != null) {
                    Uri b2 = b(e.toString(), Collections.emptyList(), false);
                    if (b2 != null) {
                        if (o.a()) {
                            o oVar = this.c;
                            String str = this.f3570b;
                            oVar.a(str, "Video file successfully cached into: " + b2);
                        }
                        y1.a(b2);
                    } else if (o.a()) {
                        o oVar2 = this.c;
                        String str2 = this.f3570b;
                        oVar2.b(str2, "Failed to cache video file: " + y1);
                    }
                }
            } else if (o.a()) {
                this.c.a(this.f3570b, "Video caching disabled. Skipping...");
            }
        }
    }

    public void a(int i) {
        this.l.getAdEventTracker().f();
        super.a(i);
    }

    public void e() {
        this.l.getAdEventTracker().h();
        super.e();
    }

    public void run() {
        super.run();
        boolean Q0 = this.l.Q0();
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            StringBuilder sb = new StringBuilder("Begin caching for VAST ");
            sb.append(Q0 ? "streaming " : "");
            sb.append("ad #");
            sb.append(this.g.getAdIdNumber());
            sb.append("...");
            oVar.a(str, sb.toString());
        }
        if (Q0) {
            i();
            if (this.l.A1()) {
                e();
            }
            b7.c r1 = this.l.r1();
            b7.c cVar = b7.c.COMPANION_AD;
            if (r1 == cVar) {
                l();
                m();
                a((b) this.l);
            } else {
                n();
            }
            if (!this.l.A1()) {
                e();
            }
            if (this.l.r1() == cVar) {
                n();
            } else {
                l();
                m();
                a((b) this.l);
            }
        } else {
            i();
            l();
            n();
            m();
            a((b) this.l);
            e();
        }
        if (o.a()) {
            o oVar2 = this.c;
            String str2 = this.f3570b;
            oVar2.a(str2, "Finished caching VAST ad #" + this.l.getAdIdNumber());
        }
        this.l.B1();
        j();
    }
}
