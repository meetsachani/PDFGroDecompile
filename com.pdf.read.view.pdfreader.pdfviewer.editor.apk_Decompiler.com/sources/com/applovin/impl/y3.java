package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00O00oO.C2023OooOO0O;
import oOOO0O0O.o00ooOO.C3401Oooo00O;
import oOOO0O0O.o00ooOO.Oooo000;

public class y3 extends s3 {
    static final /* synthetic */ boolean p = true;
    private final b7 h;
    private final AtomicBoolean i = new AtomicBoolean();
    private MediaEvents j;
    private final VastProperties k;
    private final AtomicBoolean l = new AtomicBoolean();
    private final AtomicBoolean m = new AtomicBoolean();
    private final AtomicBoolean n = new AtomicBoolean();
    private final AtomicBoolean o = new AtomicBoolean();

    public y3(b7 b7Var) {
        super(b7Var);
        this.h = b7Var;
        float u1 = (float) b7Var.u1();
        if (b7Var.u1() == -1) {
            this.k = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.k = VastProperties.createVastPropertiesForSkippableMedia(u1, true, Position.STANDALONE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.j.bufferFinish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.j.bufferStart();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.j.adUserInteraction(InteractionType.CLICK);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.j.complete();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        this.j.firstQuartile();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.g.loaded(this.k);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.j.midpoint();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() {
        this.j.pause();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.j.resume();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.j.skipped();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.j.thirdQuartile();
    }

    public void A() {
        b("track resumed", (Runnable) new Oooo000(this, 8));
    }

    public void B() {
        b("track skipped", (Runnable) new Oooo000(this, 2));
    }

    public void C() {
        if (this.o.compareAndSet(false, true)) {
            b("track third quartile", (Runnable) new Oooo000(this, 7));
        }
    }

    public AdSessionContext a(WebView webView) {
        VerificationScriptResource verificationScriptResource;
        if (p || this.h.n1() != null) {
            ArrayList arrayList = new ArrayList();
            for (c7 c7Var : this.h.n1().b()) {
                List<i7> c = c7Var.c();
                if (c.isEmpty()) {
                    n7.a(c7Var.b(), g7.FAILED_TO_LOAD_RESOURCE, this.f3468b);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (i7 i7Var : c) {
                        if (CampaignEx.KEY_OMID.equalsIgnoreCase(i7Var.b())) {
                            arrayList2.add(i7Var);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        n7.a(c7Var.b(), g7.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.f3468b);
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            try {
                                arrayList3.add(new URL(((i7) it2.next()).c()));
                            } catch (Throwable th) {
                                if (o.a()) {
                                    this.c.a(this.d, "Failed to parse JavaScript resource url", th);
                                }
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            n7.a(c7Var.b(), g7.FAILED_TO_LOAD_RESOURCE, this.f3468b);
                        } else {
                            String e = c7Var.e();
                            String d = c7Var.d();
                            if (!StringUtils.isValidString(e) || StringUtils.isValidString(d)) {
                                Iterator it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    URL url = (URL) it3.next();
                                    if (StringUtils.isValidString(e)) {
                                        verificationScriptResource = VerificationScriptResource.createVerificationScriptResourceWithParameters(d, url, e);
                                    } else {
                                        verificationScriptResource = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url);
                                    }
                                    arrayList.add(verificationScriptResource);
                                }
                            } else {
                                n7.a(c7Var.b(), g7.FAILED_TO_LOAD_RESOURCE, this.f3468b);
                            }
                        }
                    }
                }
            }
            String a = this.f3468b.d0().a();
            if (TextUtils.isEmpty(a)) {
                if (o.a()) {
                    this.c.b(this.d, "JavaScript SDK content not loaded successfully");
                }
                return null;
            }
            try {
                return AdSessionContext.createNativeAdSessionContext(this.f3468b.d0().b(), a, arrayList, this.h.getOpenMeasurementContentUrl(), this.h.getOpenMeasurementCustomReferenceData());
            } catch (Throwable th2) {
                if (!o.a()) {
                    return null;
                }
                this.c.a(this.d, "Failed to create ad session context", th2);
                return null;
            }
        } else {
            throw new AssertionError();
        }
    }

    public void b(float f, boolean z) {
        if (this.l.compareAndSet(false, true)) {
            b("track started", (Runnable) new C3401Oooo00O(this, f, z));
        }
    }

    public void h() {
        b("track loaded", (Runnable) new Oooo000(this, 6));
    }

    public void i() {
        if (this.i.compareAndSet(true, false)) {
            b("buffer finished", (Runnable) new Oooo000(this, 3));
        }
    }

    public void j() {
        if (this.i.compareAndSet(false, true)) {
            b("buffer started", (Runnable) new Oooo000(this, 4));
        }
    }

    public void v() {
        b("track clicked", (Runnable) new Oooo000(this, 0));
    }

    public void w() {
        b("track completed", (Runnable) new Oooo000(this, 9));
    }

    public void x() {
        if (this.m.compareAndSet(false, true)) {
            b("track first quartile", (Runnable) new Oooo000(this, 10));
        }
    }

    public void y() {
        if (this.n.compareAndSet(false, true)) {
            b("track midpoint", (Runnable) new Oooo000(this, 1));
        }
    }

    public void z() {
        b("track paused", (Runnable) new Oooo000(this, 5));
    }

    public void b(boolean z) {
        b("track volume changed", (Runnable) new C2023OooOO0O(1, this, z));
    }

    public AdSessionConfiguration a() {
        try {
            CreativeType creativeType = CreativeType.VIDEO;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.NATIVE;
            return AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        } catch (Throwable th) {
            if (o.a()) {
                this.c.a(this.d, "Failed to create ad session configuration", th);
            }
            return null;
        }
    }

    public void a(AdSession adSession) {
        try {
            this.j = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            if (o.a()) {
                this.c.a(this.d, "Failed to create media events", th);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(float f, boolean z) {
        this.j.start(f, z ? 0.0f : 1.0f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(boolean z) {
        this.j.volumeChange(z ? 0.0f : 1.0f);
    }
}
