package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.a3;
import com.ironsource.a8;
import com.ironsource.ac;
import com.ironsource.ds;
import com.ironsource.gl;
import com.ironsource.ii;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.on;
import com.ironsource.q9;
import com.ironsource.tk;
import com.ironsource.zb;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public class r extends y implements RewardedVideoSmashListener, a8 {
    /* access modifiers changed from: private */
    public b h;
    /* access modifiers changed from: private */
    public gl i;
    private Timer j;
    private int k;
    private String l;
    private String m;
    private Placement n;
    private long o;
    private String p;
    private JSONObject q;
    private int r;
    private String s;
    private final Object t;
    private final Object u;
    private long v;
    private final ii.a w;

    public class a extends TimerTask {
        public a() {
        }

        public void run() {
            int i;
            boolean z;
            b a2 = r.this.h;
            b bVar = b.LOAD_IN_PROGRESS;
            String str = "Rewarded Video - load instance time out";
            if (a2 == bVar || r.this.h == b.INIT_IN_PROGRESS) {
                if (r.this.h == bVar) {
                    i = 1025;
                } else {
                    str = "Rewarded Video - init instance time out";
                    i = 1032;
                }
                r.this.a(b.NOT_LOADED);
                z = true;
            } else {
                z = false;
                i = 510;
            }
            r.this.a(str);
            if (z) {
                r.this.a(ac.RV_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(r.this.v())}});
                r.this.a(ac.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(r.this.v())}});
                r.this.i.c(r.this);
                return;
            }
            r.this.a(ac.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_LOAD_FAILED_TIMEOUT)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(r.this.v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, r.this.h.name()}});
        }
    }

    public enum b {
        NO_INIT,
        INIT_IN_PROGRESS,
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS,
        ENDED
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r(com.ironsource.mediationsdk.r r10, com.ironsource.gl r11, com.ironsource.mediationsdk.AbstractAdapter r12, int r13, java.lang.String r14, org.json.JSONObject r15, int r16, java.lang.String r17) {
        /*
            r9 = this;
            r8 = r9
            r0 = r10
            java.lang.String r1 = r0.l
            java.lang.String r2 = r0.m
            com.ironsource.a3 r3 = r0.f4994b
            com.ironsource.mediationsdk.model.NetworkSettings r3 = r3.h()
            int r5 = r0.k
            r0 = r9
            r4 = r11
            r6 = r12
            r7 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0 = r14
            r8.p = r0
            r0 = r15
            r8.q = r0
            r0 = r16
            r8.r = r0
            r0 = r17
            r8.s = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.r.<init>(com.ironsource.mediationsdk.r, com.ironsource.gl, com.ironsource.mediationsdk.AbstractAdapter, int, java.lang.String, org.json.JSONObject, int, java.lang.String):void");
    }

    private void C() {
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (!TextUtils.isEmpty(pluginType)) {
                this.a.setPluginData(pluginType);
            }
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("setCustomParams() ", th);
            OyIbF7L6XB.append(th.getMessage());
            a(OyIbF7L6XB.toString());
        }
    }

    private void D() {
        synchronized (this.u) {
            Timer timer = new Timer();
            this.j = timer;
            timer.schedule(new a(), (long) (this.k * 1000));
        }
    }

    private void E() {
        synchronized (this.u) {
            try {
                Timer timer = this.j;
                if (timer != null) {
                    timer.cancel();
                    this.j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void t() {
        a("isBidder = " + p() + ", shouldEarlyInit = " + s());
        a(b.INIT_IN_PROGRESS);
        C();
        try {
            this.a.initRewardedVideoWithCallback(this.l, this.m, this.d, this);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("initForBidding exception: ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            b(OyIbF7L6XB.toString());
            onRewardedVideoInitFailed(new IronSourceError(IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* access modifiers changed from: private */
    public long v() {
        return OooOOO0.Wja3o2vx62() - this.o;
    }

    public boolean A() {
        if (this.h != b.LOADED) {
            return false;
        }
        try {
            return this.a.isRewardedVideoAvailable(this.d);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("isReadyToShow exception: ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            b(OyIbF7L6XB.toString());
            a(ac.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 5002}, new Object[]{"reason", th.getLocalizedMessage()}});
            return false;
        }
    }

    public void B() {
        a(ac.RV_CAP_SESSION);
    }

    public void collectBiddingData(AdData adData, @NotNull BiddingDataCallback biddingDataCallback) {
        a(ac.RV_INSTANCE_COLLECT_TOKEN);
        try {
            this.a.collectRewardedVideoBiddingData(this.d, adData != null ? tk.a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("collectBiddingData exception: ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            b(OyIbF7L6XB.toString());
            IronLog.INTERNAL.error(th.toString());
        }
    }

    public IronSource.AD_UNIT d() {
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    public String k() {
        return "LWSProgRvSmash";
    }

    public int l() {
        return 2;
    }

    public void onRewardedVideoAdClicked() {
        a("onRewardedVideoAdClicked");
        this.i.b(this, this.n);
        b(ac.RV_BUSINESS_INSTANCE_CLICKED);
    }

    public void onRewardedVideoAdClosed() {
        a("onRewardedVideoAdClosed");
        synchronized (this.t) {
            try {
                if (this.h != b.SHOW_IN_PROGRESS) {
                    b(ac.RV_INSTANCE_CLOSED);
                    ac acVar = ac.RV_SMASH_UNEXPECTED_STATE;
                    Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_adClosed)};
                    a(acVar, new Object[][]{objArr, new Object[]{"reason", "adClosed: " + this.h}});
                    return;
                }
                a(b.ENDED);
                this.v = OooOOO0.Wja3o2vx62();
                this.i.b(this);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void onRewardedVideoAdEnded() {
        a("onRewardedVideoAdEnded");
        this.i.f(this);
        b(ac.RV_INSTANCE_ENDED);
    }

    public void onRewardedVideoAdOpened() {
        a("onRewardedVideoAdOpened");
        this.i.d(this);
        b(ac.RV_BUSINESS_INSTANCE_OPENED);
    }

    public void onRewardedVideoAdRewarded() {
        a("onRewardedVideoAdRewarded");
        long time = new Date().getTime();
        this.i.a(this, this.n);
        Map<String, Object> m2 = m();
        Placement placement = this.n;
        if (placement != null) {
            m2.put("placement", placement.getPlacementName());
            m2.put(IronSourceConstants.EVENTS_REWARD_NAME, this.n.getRewardName());
            m2.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.n.getRewardAmount()));
        }
        if (!TextUtils.isEmpty(p.j().i())) {
            m2.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, p.j().i());
        }
        if (p.j().p() != null) {
            for (String next : p.j().p().keySet()) {
                m2.put(C0810OooO0o.OooO0o("custom_", next), p.j().p().get(next));
            }
        }
        if (!TextUtils.isEmpty(this.p)) {
            m2.put("auctionId", this.p);
        }
        JSONObject jSONObject = this.q;
        if (jSONObject != null && jSONObject.length() > 0) {
            m2.put("genericParams", this.q);
        }
        ac acVar = ac.RV_BUSINESS_INSTANCE_REWARDED;
        if (c(acVar)) {
            ds.i().a(m2, this.r, this.s);
        }
        m2.put("sessionDepth", Integer.valueOf(this.f));
        zb zbVar = new zb(acVar, new JSONObject(m2));
        zbVar.a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.getTransId(zbVar.d(), c()));
        long j2 = this.v;
        if (j2 != 0) {
            long j3 = time - j2;
            a("onRewardedVideoAdRewarded timeAfterClosed=" + j3);
            zbVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        }
        ds.i().a(zbVar);
    }

    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        b(ac.RV_INSTANCE_SHOW_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        synchronized (this.t) {
            try {
                if (this.h != b.SHOW_IN_PROGRESS) {
                    ac acVar = ac.RV_SMASH_UNEXPECTED_STATE;
                    Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_showFailed)};
                    a(acVar, new Object[][]{objArr, new Object[]{"reason", "showFailed: " + this.h}});
                    return;
                }
                a(b.ENDED);
                this.i.a(ironSourceError, this);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void onRewardedVideoAdStarted() {
        a("onRewardedVideoAdStarted");
        this.i.a(this);
        b(ac.RV_INSTANCE_STARTED);
    }

    public void onRewardedVideoAdVisible() {
        a("onRewardedVideoAdVisible");
        b(ac.RV_INSTANCE_VISIBLE);
    }

    public void onRewardedVideoAvailabilityChanged(boolean z) {
        boolean z2;
        a("onRewardedVideoAvailabilityChanged available=" + z + " state=" + this.h.name());
        synchronized (this.t) {
            try {
                if (this.h == b.LOAD_IN_PROGRESS) {
                    a(z ? b.LOADED : b.NOT_LOADED);
                    z2 = false;
                } else {
                    z2 = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (!z2) {
            E();
            a(z ? ac.RV_BUSINESS_INSTANCE_LOAD_SUCCESS : ac.RV_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
            if (z) {
                this.i.e(this);
            } else {
                this.i.c(this);
            }
        } else if (z) {
            a(ac.RV_INSTANCE_AVAILABILITY_TRUE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.h.name()}});
        } else {
            a(ac.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, this.h.name()}});
        }
    }

    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoInitFailed error=" + ironSourceError.getErrorMessage());
        E();
        a(ac.RV_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
        a(ac.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
        synchronized (this.t) {
            try {
                if (this.h != b.INIT_IN_PROGRESS) {
                    ac acVar = ac.RV_SMASH_UNEXPECTED_STATE;
                    Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initFailed)};
                    a(acVar, new Object[][]{objArr, new Object[]{"reason", "initFailed: " + this.h}});
                    return;
                }
                a(b.NO_INIT);
                this.i.c(this);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void onRewardedVideoInitSuccess() {
        a("onRewardedVideoInitSuccess");
        synchronized (this.t) {
            try {
                if (this.h != b.INIT_IN_PROGRESS) {
                    ac acVar = ac.RV_SMASH_UNEXPECTED_STATE;
                    Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initSuccess)};
                    a(acVar, new Object[][]{objArr, new Object[]{"reason", "initSuccess: " + this.h}});
                    return;
                }
                a(b.NOT_LOADED);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        if (ironSourceError.getErrorCode() == 1058) {
            a(ac.RV_INSTANCE_LOAD_NO_FILL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
            return;
        }
        if (ironSourceError.getErrorCode() == 1057) {
            this.g = Long.valueOf(System.currentTimeMillis());
        }
        a(ac.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
    }

    public void onRewardedVideoLoadSuccess() {
    }

    public String u() {
        return this.p;
    }

    public LoadWhileShowSupportState w() {
        try {
            return this.a.getLoadWhileShowSupportState(this.d);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("Exception while calling adapter.getLoadWhileShowSupportState() - ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            b(OyIbF7L6XB.toString());
            return LoadWhileShowSupportState.NONE;
        }
    }

    public Placement x() {
        return this.n;
    }

    public boolean y() {
        return this.h == b.LOADED;
    }

    public boolean z() {
        b bVar = this.h;
        return bVar == b.INIT_IN_PROGRESS || bVar == b.LOAD_IN_PROGRESS;
    }

    public r(String str, String str2, NetworkSettings networkSettings, gl glVar, int i2, AbstractAdapter abstractAdapter, int i3) {
        super(new a3(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), abstractAdapter);
        this.t = new Object();
        this.u = new Object();
        this.w = on.O().e();
        this.l = str;
        this.m = str2;
        this.i = glVar;
        this.j = null;
        this.k = i2;
        this.f = i3;
        this.h = b.NO_INIT;
        this.v = 0;
        if (r()) {
            t();
        }
    }

    private void b(ac acVar) {
        b(acVar, (Object[][]) null);
    }

    private boolean c(ac acVar) {
        return acVar == ac.RV_BUSINESS_INSTANCE_LOAD || acVar == ac.RV_BUSINESS_INSTANCE_LOAD_SUCCESS || acVar == ac.RV_INSTANCE_LOAD_FAILED || acVar == ac.RV_INSTANCE_LOAD_FAILED_REASON || acVar == ac.RV_INSTANCE_LOAD_NO_FILL || acVar == ac.RV_BUSINESS_INSTANCE_OPENED || acVar == ac.RV_INSTANCE_CLOSED || acVar == ac.RV_INSTANCE_SHOW || acVar == ac.RV_INSTANCE_SHOW_FAILED || acVar == ac.RV_BUSINESS_INSTANCE_CLICKED || acVar == ac.RV_BUSINESS_INSTANCE_REWARDED;
    }

    public void a(ac acVar) {
        a(acVar, (Object[][]) null, false);
    }

    public void a(ac acVar, Object[][] objArr) {
        a(acVar, objArr, false);
    }

    public void b(ac acVar, Object[][] objArr) {
        a(acVar, objArr, true);
    }

    private void a(ac acVar, Object[][] objArr, boolean z) {
        Placement placement;
        Map<String, Object> m2 = m();
        if (!TextUtils.isEmpty(this.p)) {
            m2.put("auctionId", this.p);
        }
        JSONObject jSONObject = this.q;
        if (jSONObject != null && jSONObject.length() > 0) {
            m2.put("genericParams", this.q);
        }
        if (z && (placement = this.n) != null && !TextUtils.isEmpty(placement.getPlacementName())) {
            m2.put("placement", this.n.getPlacementName());
        }
        if (c(acVar)) {
            ds.i().a(m2, this.r, this.s);
        }
        m2.put("sessionDepth", Integer.valueOf(this.f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m2.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, c() + " smash: RV sendProviderEvent " + Log.getStackTraceString(e), 3);
            }
        }
        ds.i().a(new zb(acVar, new JSONObject(m2)));
        if (acVar == ac.RV_INSTANCE_CLOSED) {
            this.w.b(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
    }

    public void b(boolean z) {
        b(ac.RV_INSTANCE_SHOW_CHANCE, new Object[][]{new Object[]{"status", z ? "true" : PdfBoolean.FALSE}});
    }

    public void a(Placement placement) {
        E();
        a("showVideo()");
        this.n = placement;
        a(b.SHOW_IN_PROGRESS);
        b(ac.RV_INSTANCE_SHOW);
        try {
            this.a.showRewardedVideo(this.d, this);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("showVideo exception: ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            b(OyIbF7L6XB.toString());
            onRewardedVideoAdShowFailed(new IronSourceError(IronSourceError.ERROR_RV_SHOW_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* access modifiers changed from: private */
    public void a(b bVar) {
        a("current state=" + this.h + ", new state=" + bVar);
        synchronized (this.t) {
            this.h = bVar;
        }
    }

    public void a(String str, JSONObject jSONObject) {
        b bVar;
        b bVar2;
        a("loadVideo() auctionId: " + this.p + " state: " + this.h);
        this.g = null;
        a(false);
        synchronized (this.t) {
            try {
                bVar = this.h;
                bVar2 = b.LOAD_IN_PROGRESS;
                if (!(bVar == bVar2 || bVar == b.SHOW_IN_PROGRESS)) {
                    a(bVar2);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (bVar == bVar2) {
            a(ac.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 5003}, new Object[]{"reason", "load during load"}});
        } else if (bVar == b.SHOW_IN_PROGRESS) {
            a(ac.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 5004}, new Object[]{"reason", "load during show"}});
        } else {
            D();
            this.o = OooOOO0.Wja3o2vx62();
            a(ac.RV_BUSINESS_INSTANCE_LOAD);
            try {
                if (p()) {
                    this.a.loadRewardedVideoForBidding(this.d, jSONObject, str, this);
                    return;
                }
                C();
                this.a.initAndLoadRewardedVideo(this.l, this.m, this.d, jSONObject, this);
            } catch (Throwable th2) {
                StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("loadVideo exception: ", th2);
                OyIbF7L6XB.append(th2.getLocalizedMessage());
                b(OyIbF7L6XB.toString());
                a(ac.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(p() ? IronSourceConstants.errorCode_loadException : IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th2.getLocalizedMessage()}});
            }
        }
    }
}
