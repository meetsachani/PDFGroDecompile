package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.impl.adview.g;
import com.applovin.impl.adview.l;
import com.applovin.impl.b7;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.w0;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00ooOO.C3394OooOoO;

public class u1 extends v1 {
    /* access modifiers changed from: private */
    public final b7 q0;
    /* access modifiers changed from: private */
    public final Set r0;

    public class a implements w0.b {
        public a() {
        }

        public void a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(u1.this.h0 - ((long) (u1.this.Q.getDuration() - u1.this.Q.getCurrentPosition())));
            int D = u1.this.D();
            HashSet hashSet = new HashSet();
            Iterator it2 = new HashSet(u1.this.r0).iterator();
            while (it2.hasNext()) {
                l7 l7Var = (l7) it2.next();
                if (l7Var.a(seconds, D)) {
                    hashSet.add(l7Var);
                    u1.this.r0.remove(l7Var);
                }
            }
            u1.this.a((Set) hashSet);
            if (D >= 25 && D < 50) {
                u1.this.q0.getAdEventTracker().x();
            } else if (D >= 50 && D < 75) {
                u1.this.q0.getAdEventTracker().y();
            } else if (D >= 75) {
                u1.this.q0.getAdEventTracker().C();
            }
        }

        public boolean b() {
            return !u1.this.k0;
        }
    }

    public u1(b bVar, Activity activity, Map map, k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        HashSet hashSet = new HashSet();
        this.r0 = hashSet;
        b7 b7Var = (b7) bVar;
        this.q0 = b7Var;
        if (b7Var.z1()) {
            ImageView a2 = h7.a(b7Var.t1().e(), activity, kVar);
            this.Y = a2;
            a2.setOnClickListener(new C3394OooOoO(this, activity, kVar, 0));
        }
        b7.d dVar = b7.d.VIDEO;
        hashSet.addAll(b7Var.a(dVar, m7.a));
        a(b7.d.IMPRESSION);
        a(dVar, "creativeView");
        b7Var.getAdEventTracker().g();
    }

    private boolean X() {
        return this.Y != null && this.q0.z1();
    }

    private void Y() {
        if (H() && !this.r0.isEmpty()) {
            if (o.a()) {
                o oVar = this.c;
                oVar.k("AppLovinFullscreenActivity", "Firing " + this.r0.size() + " un-fired video progress trackers when video was completed.");
            }
            a(this.r0);
        }
    }

    public void E() {
        a(b7.d.VIDEO, "skip");
        this.q0.getAdEventTracker().B();
        super.E();
    }

    public void F() {
        super.F();
        b7 b7Var = this.q0;
        if (b7Var != null) {
            b7Var.getAdEventTracker().i();
        }
    }

    public void P() {
        long j;
        int s;
        long j2 = 0;
        if (this.q0.Y() >= 0 || this.q0.Z() >= 0) {
            if (this.q0.Y() >= 0) {
                j = this.q0.Y();
            } else {
                b7 b7Var = this.q0;
                o7 x1 = b7Var.x1();
                if (x1 == null || x1.d() <= 0) {
                    long j3 = this.h0;
                    if (j3 > 0) {
                        j2 = j3;
                    }
                } else {
                    j2 = TimeUnit.SECONDS.toMillis((long) x1.d());
                }
                if (b7Var.f1() && (s = (int) b7Var.s()) > 0) {
                    j2 += TimeUnit.SECONDS.toMillis((long) s);
                }
                j = (long) ((((double) this.q0.Z()) / 100.0d) * ((double) j2));
            }
            c(j);
        }
    }

    public void T() {
        super.T();
        b7 b7Var = this.q0;
        if (b7Var != null) {
            b7Var.getAdEventTracker().j();
        }
    }

    public void U() {
        Y();
        if (!n7.a(this.q0)) {
            if (o.a()) {
                this.c.a("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
            }
            a("no_valid_companion_ad");
        } else if (!this.k0) {
            a(b7.d.COMPANION, "creativeView");
            this.q0.getAdEventTracker().w();
            super.U();
        }
    }

    public void W() {
        super.W();
        a(b7.d.VIDEO, this.g0 ? CampaignEx.JSON_NATIVE_VIDEO_MUTE : CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        this.q0.getAdEventTracker().b(this.g0);
    }

    public void d(long j) {
        super.d(j);
        this.q0.getAdEventTracker().b((float) TimeUnit.MILLISECONDS.toSeconds(j), a7.e(this.f3454b));
    }

    public void g(String str) {
        a(b7.d.ERROR, g7.MEDIA_FILE_ERROR);
        this.q0.getAdEventTracker().b(str);
        super.g(str);
    }

    public void t() {
        super.t();
        a(this.k0 ? b7.d.COMPANION : b7.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        this.q0.getAdEventTracker().z();
    }

    public void u() {
        super.u();
        a(this.k0 ? b7.d.COMPANION : b7.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        this.q0.getAdEventTracker().A();
    }

    public void w() {
        this.d0.c();
        super.w();
    }

    public void x() {
        a((ViewGroup) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity, k kVar, View view) {
        Uri c = this.q0.t1().c();
        if (c != null) {
            if (o.a()) {
                o oVar = this.c;
                oVar.a("AppLovinFullscreenActivity", "Industry Icon clicked, opening URL: " + c);
            }
            a(b7.d.INDUSTRY_ICON_CLICK);
            x6.a(c, (Context) activity, kVar);
        }
    }

    public void a(String str) {
        if (this.q0 != null) {
            a(b7.d.VIDEO, "close");
            a(b7.d.COMPANION, "close");
        }
        super.a(str);
    }

    public void a(ViewGroup viewGroup) {
        super.a(viewGroup);
        if (X()) {
            a(b7.d.INDUSTRY_ICON_IMPRESSION);
            this.Y.setVisibility(0);
        }
        this.d0.a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1), new a());
        ArrayList arrayList = new ArrayList();
        a aVar = this.R;
        if (aVar != null) {
            arrayList.add(new u3(aVar, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        g gVar = this.S;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        e0 e0Var = this.T;
        if (e0Var != null) {
            arrayList.add(new u3(e0Var, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        ProgressBar progressBar = this.W;
        if (progressBar != null) {
            arrayList.add(new u3(progressBar, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        ProgressBar progressBar2 = this.X;
        if (progressBar2 != null) {
            arrayList.add(new u3(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        ImageView imageView = this.U;
        if (imageView != null) {
            arrayList.add(new u3(imageView, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        l lVar = this.V;
        if (lVar != null) {
            arrayList.add(new u3(lVar, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = this.j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        this.q0.getAdEventTracker().b((View) this.Q, (List) arrayList);
    }

    public void a(MotionEvent motionEvent, Bundle bundle) {
        a(b7.d.VIDEO_CLICK);
        this.q0.getAdEventTracker().v();
        super.a(motionEvent, bundle);
    }

    /* access modifiers changed from: private */
    public void a(Set set) {
        a(set, g7.UNSPECIFIED);
    }

    private void a(b7.d dVar) {
        a(dVar, g7.UNSPECIFIED);
    }

    private void a(b7.d dVar, String str) {
        a(dVar, str, g7.UNSPECIFIED);
    }

    private void a(b7.d dVar, g7 g7Var) {
        a(dVar, "", g7Var);
    }

    private void a(b7.d dVar, String str, g7 g7Var) {
        a(this.q0.a(dVar, str), g7Var);
    }

    private void a(Set set, g7 g7Var) {
        if (set != null && !set.isEmpty()) {
            long seconds = TimeUnit.MILLISECONDS.toSeconds((long) this.Q.getCurrentPosition());
            p7 y1 = this.q0.y1();
            Uri d = y1 != null ? y1.d() : null;
            if (o.a()) {
                o oVar = this.c;
                oVar.a("AppLovinFullscreenActivity", "Firing " + set.size() + " tracker(s): " + set);
            }
            n7.a(set, seconds, d, g7Var, this.f3454b);
        }
    }
}
