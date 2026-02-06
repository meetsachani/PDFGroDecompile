package com.mbridge.msdk.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerErrorConstant;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.widget.FeedBackButton;
import java.io.File;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class MBridgeBTVideoView extends BTBaseView {
    /* access modifiers changed from: private */
    public static boolean P = false;
    /* access modifiers changed from: private */
    public static long Q;
    private AdSession A;
    private AdEvents B;
    /* access modifiers changed from: private */
    public MediaEvents C;
    private d D;
    /* access modifiers changed from: private */
    public int E = 2;
    private int F;
    private boolean G = false;
    private int H = 2;
    private int I = 1;
    private String J;
    private boolean K = false;
    private boolean L = false;
    private boolean M = false;
    private RelativeLayout N;
    /* access modifiers changed from: private */
    public ProgressBar O;
    /* access modifiers changed from: private */
    public PlayerView p;
    private SoundImageView q;
    /* access modifiers changed from: private */
    public TextView r;
    private View s;
    private FeedBackButton t;
    private ImageView u;
    /* access modifiers changed from: private */
    public WebView v;
    private com.mbridge.msdk.videocommon.download.a w;
    private int x = 0;
    private int y = 0;
    private int z = 0;

    public class a implements View.OnClickListener {
        public a() {
        }

        public void onClick(View view) {
            boolean isSilent = MBridgeBTVideoView.this.p.isSilent();
            if (MBridgeBTVideoView.this.v != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.n);
                    jSONObject.put("id", MBridgeBTVideoView.this.d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, MBridgeBTVideoView.this.E);
                    jSONObject.put("data", jSONObject2);
                    f.a().a(MBridgeBTVideoView.this.v, "onPlayerMuteBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    o0.a("OperateViews", "onPlayerMuteBtnClicked isMute = " + isSilent + " mute = " + MBridgeBTVideoView.this.E);
                } catch (Exception e) {
                    com.mbridge.msdk.video.bt.component.d.c().a(MBridgeBTVideoView.this.v, e.getMessage());
                }
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            if (MBridgeBTVideoView.this.v != null) {
                BTBaseView.a(MBridgeBTVideoView.this.v, "onPlayerCloseBtnClicked", MBridgeBTVideoView.this.d);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        public void onClick(View view) {
            if (MBridgeBTVideoView.this.C != null) {
                try {
                    MBridgeBTVideoView.this.C.adUserInteraction(InteractionType.CLICK);
                    o0.a("omsdk", "btv adUserInteraction click");
                } catch (Exception e) {
                    o0.b("omsdk", e.getMessage());
                }
            }
            if (MBridgeBTVideoView.this.v != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.n);
                    jSONObject.put("id", MBridgeBTVideoView.this.d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("x", String.valueOf(view.getX()));
                    jSONObject2.put("y", String.valueOf(view.getY()));
                    jSONObject.put("data", jSONObject2);
                    f.a().a(MBridgeBTVideoView.this.v, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception unused) {
                    com.mbridge.msdk.video.bt.component.d.c().a(MBridgeBTVideoView.this.v, "onClicked", MBridgeBTVideoView.this.d);
                }
            }
        }
    }

    public static final class d extends DefaultVideoPlayerStatusListener {
        private MBridgeBTVideoView a;

        /* renamed from: b  reason: collision with root package name */
        private WebView f6055b;
        /* access modifiers changed from: private */
        public MediaEvents c;
        private String d;
        private String e;
        private int f;
        private int g;
        private boolean h;
        private boolean i = false;
        private boolean j = false;
        private boolean k = false;
        private int l;
        private int m;
        private boolean n = false;
        private boolean o = false;

        public d(MBridgeBTVideoView mBridgeBTVideoView, WebView webView, MediaEvents mediaEvents) {
            this.a = mBridgeBTVideoView;
            this.f6055b = webView;
            this.c = mediaEvents;
            if (mBridgeBTVideoView != null) {
                this.d = mBridgeBTVideoView.d;
                this.e = mBridgeBTVideoView.c;
            }
        }

        public void b(int i2, int i3) {
            this.l = i2;
            this.m = i3;
            a();
        }

        public void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                if (this.c != null && this.o) {
                    o0.b("omsdk", "bt onBufferingEnd");
                    this.o = false;
                    this.c.bufferFinish();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void onBufferingStart(String str) {
            try {
                o0.b("omsdk", "bt onBufferingStart1");
                super.onBufferingStart(str);
                if (this.c != null) {
                    o0.b("omsdk", "bt onBufferingStart");
                    this.c.bufferStart();
                    this.o = true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void onBufferingTimeOut(String str) {
            try {
                if (!str.equals(PlayerErrorConstant.PREPARE_TIMEOUT)) {
                    if (!str.equals(PlayerErrorConstant.PLAYERING_TIMEOUT)) {
                        return;
                    }
                }
                if (this.f6055b != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", BTBaseView.n);
                        jSONObject.put("id", this.d);
                        jSONObject.put("data", new JSONObject());
                        f.a().a(this.f6055b, "onPlayerTimeout", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        com.mbridge.msdk.video.bt.component.d.c().a(this.f6055b, e2.getMessage());
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }

        public void onPlayCompleted() {
            super.onPlayCompleted();
            MBridgeBTVideoView mBridgeBTVideoView = this.a;
            CampaignEx campaignEx = mBridgeBTVideoView.f6050b;
            if (campaignEx == null) {
                mBridgeBTVideoView.r.setText("0");
            } else if (campaignEx.getVideoCompleteTime() > 0) {
                this.a.r.setText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
            } else {
                this.a.r.setText("0");
            }
            this.a.p.setClickable(false);
            WebView webView = this.f6055b;
            if (webView != null) {
                BTBaseView.a(webView, "onPlayerFinish", this.d);
            }
            MediaEvents mediaEvents = this.c;
            if (mediaEvents != null) {
                mediaEvents.complete();
                o0.a("omsdk", "play:  videoEvents.complete()");
            }
            this.f = this.g;
            boolean unused = MBridgeBTVideoView.P = true;
            this.a.stop();
        }

        public void onPlayError(String str) {
            super.onPlayError(str);
            if (this.f6055b != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.o);
                    jSONObject.put("id", this.d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error", str);
                    jSONObject2.put("id", this.d);
                    jSONObject.put("data", jSONObject2);
                    f.a().a(this.f6055b, "onPlayerFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    com.mbridge.msdk.video.bt.component.d.c().a(this.f6055b, e2.getMessage());
                }
            }
        }

        public void onPlayProgress(int i2, int i3) {
            int i4;
            String str;
            super.onPlayProgress(i2, i3);
            if (MBridgeBTVideoView.Q == 0) {
                long unused = MBridgeBTVideoView.Q = System.currentTimeMillis();
            }
            MBridgeBTVideoView mBridgeBTVideoView = this.a;
            if (mBridgeBTVideoView.h) {
                CampaignEx campaignEx = mBridgeBTVideoView.f6050b;
                if (campaignEx != null) {
                    i4 = campaignEx.getVideoCompleteTime();
                    com.mbridge.msdk.foundation.feedback.b.b().b(this.a.f6050b.getCampaignUnitId() + "_1", i2);
                } else {
                    i4 = 0;
                }
                if (i4 > i3 || i4 <= 0) {
                    i4 = i3;
                }
                int i5 = i4 <= 0 ? i3 - i2 : i4 - i2;
                if (i5 <= 0) {
                    str = i4 <= 0 ? "0" : (String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
                } else if (i4 <= 0) {
                    str = OooOOO0.DxDJysLV5r(i5, "");
                } else {
                    str = i5 + ((String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left", "string")));
                }
                CampaignEx campaignEx2 = this.a.f6050b;
                if (campaignEx2 != null && campaignEx2.getUseSkipTime() == 1) {
                    int min = Math.min(this.a.f6050b.getVst(), i3);
                    if (min >= i4 || min < 0) {
                        int i6 = i4 - i2;
                        if (this.a.f6050b.getAdType() == 287) {
                            if (i6 > 0) {
                                str = i6 + ((String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                            } else if (i6 == 0) {
                                this.a.r.setVisibility(4);
                            }
                        }
                    } else {
                        int i7 = min - i2;
                        if (i7 > 0) {
                            str = i7 + ((String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                        } else if (this.a.f6050b.getAdType() == 287 && i7 == 0) {
                            this.a.r.setVisibility(4);
                        }
                    }
                }
                this.a.r.setText(str);
            }
            this.g = i3;
            this.f = i2;
            this.a.O.setMax(this.g);
            this.a.O.setProgress(this.f);
            if (this.f6055b != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.n);
                    jSONObject.put("id", this.d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", this.d);
                    jSONObject2.put(NotificationCompat.CATEGORY_PROGRESS, MBridgeBTVideoView.b(i2, i3));
                    jSONObject2.put("time", String.valueOf(i2));
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(i3));
                    jSONObject.put("data", jSONObject2);
                    f.a().a(this.f6055b, "onPlayerProgressChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    com.mbridge.msdk.video.bt.component.d.c().a(this.f6055b, e2.getMessage());
                }
            }
            MediaEvents mediaEvents = this.c;
            if (mediaEvents != null) {
                int i8 = (i2 * 100) / i3;
                int i9 = ((i2 + 1) * 100) / i3;
                if (i8 <= 25 && 25 < i9 && !this.i) {
                    this.i = true;
                    mediaEvents.firstQuartile();
                    o0.a("omsdk", "play:  videoEvents.firstQuartile()");
                } else if (i8 <= 50 && 50 < i9 && !this.j) {
                    this.j = true;
                    mediaEvents.midpoint();
                    o0.a("omsdk", "play:  videoEvents.midpoint()");
                } else if (i8 <= 75 && 75 < i9 && !this.k) {
                    this.k = true;
                    mediaEvents.thirdQuartile();
                    o0.a("omsdk", "play:  videoEvents.thirdQuartile()");
                }
            }
            a(i2, i3);
        }

        public void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        public void onPlayStarted(int i2) {
            super.onPlayStarted(i2);
            if (!this.h) {
                this.a.O.setMax(i2);
                WebView webView = this.f6055b;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerPlay", this.d);
                }
                this.h = true;
                if (this.c != null) {
                    try {
                        MBridgeBTVideoView mBridgeBTVideoView = this.a;
                        this.c.start((float) i2, (mBridgeBTVideoView == null || mBridgeBTVideoView.p == null) ? 0.0f : this.a.p.getVolume());
                        o0.a("omsdk", "play2: videoEvents.start()");
                    } catch (Exception e2) {
                        o0.b("omsdk", e2.getMessage());
                    }
                }
            }
            boolean unused = MBridgeBTVideoView.P = false;
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x00a2 A[Catch:{ Exception -> 0x006a }] */
        /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void a() {
            /*
                r4 = this;
                java.lang.String r0 = "DefaultVideoPlayerStatusListener"
                com.mbridge.msdk.foundation.tools.q0 r1 = com.mbridge.msdk.foundation.tools.q0.a()
                java.lang.String r2 = "h_c_r_w_p_c"
                r3 = 0
                boolean r1 = r1.a((java.lang.String) r2, (boolean) r3)
                if (r1 != 0) goto L_0x0010
                return
            L_0x0010:
                int r1 = r4.l
                r2 = 100
                if (r1 == r2) goto L_0x00bd
                int r2 = r4.m
                if (r2 != 0) goto L_0x00bd
                boolean r2 = r4.n
                if (r2 != 0) goto L_0x00bd
                if (r1 == 0) goto L_0x00bd
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r1 = r4.a
                if (r1 == 0) goto L_0x00bd
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r1.f6050b
                if (r1 != 0) goto L_0x002a
                goto L_0x00bd
            L_0x002a:
                int r1 = r1.getAdType()     // Catch:{ Exception -> 0x006a }
                r2 = 94
                if (r1 == r2) goto L_0x006c
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r1 = r4.a     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r1.f6050b     // Catch:{ Exception -> 0x006a }
                int r1 = r1.getAdType()     // Catch:{ Exception -> 0x006a }
                r2 = 287(0x11f, float:4.02E-43)
                if (r1 != r2) goto L_0x003f
                goto L_0x006c
            L_0x003f:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
                r1.<init>()     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r4.a     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x006a }
                java.lang.String r2 = r2.getId()     // Catch:{ Exception -> 0x006a }
                r1.append(r2)     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r4.a     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x006a }
                java.lang.String r2 = r2.getVideoUrlEncode()     // Catch:{ Exception -> 0x006a }
                r1.append(r2)     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r4.a     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x006a }
                java.lang.String r2 = r2.getBidToken()     // Catch:{ Exception -> 0x006a }
                r1.append(r2)     // Catch:{ Exception -> 0x006a }
                java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x006a }
                goto L_0x0096
            L_0x006a:
                r1 = move-exception
                goto L_0x00b2
            L_0x006c:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
                r1.<init>()     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r4.a     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x006a }
                java.lang.String r2 = r2.getRequestId()     // Catch:{ Exception -> 0x006a }
                r1.append(r2)     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r4.a     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x006a }
                java.lang.String r2 = r2.getId()     // Catch:{ Exception -> 0x006a }
                r1.append(r2)     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r4.a     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x006a }
                java.lang.String r2 = r2.getVideoUrlEncode()     // Catch:{ Exception -> 0x006a }
                r1.append(r2)     // Catch:{ Exception -> 0x006a }
                java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x006a }
            L_0x0096:
                com.mbridge.msdk.videocommon.download.b r2 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x006a }
                java.lang.String r3 = r4.e     // Catch:{ Exception -> 0x006a }
                com.mbridge.msdk.videocommon.download.a r1 = r2.a((java.lang.String) r3, (java.lang.String) r1)     // Catch:{ Exception -> 0x006a }
                if (r1 == 0) goto L_0x00bd
                r1.v()     // Catch:{ Exception -> 0x006a }
                r1 = 1
                r4.n = r1     // Catch:{ Exception -> 0x006a }
                boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x006a }
                if (r1 == 0) goto L_0x00bd
                java.lang.String r1 = "CDRate is : 0  and start download when player create!"
                com.mbridge.msdk.foundation.tools.o0.b(r0, r1)     // Catch:{ Exception -> 0x006a }
                goto L_0x00bd
            L_0x00b2:
                boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r2 == 0) goto L_0x00bd
                java.lang.String r1 = r1.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r1)
            L_0x00bd:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.d.a():void");
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x0095 A[Catch:{ Exception -> 0x005d }] */
        /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void a(int r6, int r7) {
            /*
                r5 = this;
                java.lang.String r0 = "DefaultVideoPlayerStatusListener"
                java.lang.String r1 = "CDRate is : "
                int r2 = r5.l     // Catch:{ Exception -> 0x005d }
                r3 = 100
                if (r2 == r3) goto L_0x00b7
                boolean r4 = r5.n     // Catch:{ Exception -> 0x005d }
                if (r4 != 0) goto L_0x00b7
                if (r2 != 0) goto L_0x0011
                return
            L_0x0011:
                int r2 = r5.m     // Catch:{ Exception -> 0x005d }
                if (r2 < 0) goto L_0x00b7
                int r7 = r7 * r2
                int r7 = r7 / r3
                if (r6 < r7) goto L_0x00b7
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r6 = r5.a     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r6 = r6.f6050b     // Catch:{ Exception -> 0x005d }
                int r6 = r6.getAdType()     // Catch:{ Exception -> 0x005d }
                r2 = 94
                if (r6 == r2) goto L_0x005f
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r6 = r5.a     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r6 = r6.f6050b     // Catch:{ Exception -> 0x005d }
                int r6 = r6.getAdType()     // Catch:{ Exception -> 0x005d }
                r2 = 287(0x11f, float:4.02E-43)
                if (r6 != r2) goto L_0x0032
                goto L_0x005f
            L_0x0032:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005d }
                r6.<init>()     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r5.a     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x005d }
                java.lang.String r2 = r2.getId()     // Catch:{ Exception -> 0x005d }
                r6.append(r2)     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r5.a     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x005d }
                java.lang.String r2 = r2.getVideoUrlEncode()     // Catch:{ Exception -> 0x005d }
                r6.append(r2)     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r5.a     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x005d }
                java.lang.String r2 = r2.getBidToken()     // Catch:{ Exception -> 0x005d }
                r6.append(r2)     // Catch:{ Exception -> 0x005d }
                java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x005d }
                goto L_0x0089
            L_0x005d:
                r6 = move-exception
                goto L_0x00b0
            L_0x005f:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005d }
                r6.<init>()     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r5.a     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x005d }
                java.lang.String r2 = r2.getRequestId()     // Catch:{ Exception -> 0x005d }
                r6.append(r2)     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r5.a     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x005d }
                java.lang.String r2 = r2.getId()     // Catch:{ Exception -> 0x005d }
                r6.append(r2)     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r2 = r5.a     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6050b     // Catch:{ Exception -> 0x005d }
                java.lang.String r2 = r2.getVideoUrlEncode()     // Catch:{ Exception -> 0x005d }
                r6.append(r2)     // Catch:{ Exception -> 0x005d }
                java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x005d }
            L_0x0089:
                com.mbridge.msdk.videocommon.download.b r2 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x005d }
                java.lang.String r3 = r5.e     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.videocommon.download.a r6 = r2.a((java.lang.String) r3, (java.lang.String) r6)     // Catch:{ Exception -> 0x005d }
                if (r6 == 0) goto L_0x00b7
                r6.v()     // Catch:{ Exception -> 0x005d }
                r6 = 1
                r5.n = r6     // Catch:{ Exception -> 0x005d }
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005d }
                r6.<init>(r1)     // Catch:{ Exception -> 0x005d }
                r6.append(r7)     // Catch:{ Exception -> 0x005d }
                java.lang.String r7 = " and start download !"
                r6.append(r7)     // Catch:{ Exception -> 0x005d }
                java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x005d }
                com.mbridge.msdk.foundation.tools.o0.b(r0, r6)     // Catch:{ Exception -> 0x005d }
                goto L_0x00b7
            L_0x00b0:
                java.lang.String r6 = r6.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r6)
            L_0x00b7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.d.a(int, int):void");
        }
    }

    public MBridgeBTVideoView(Context context) {
        super(context);
    }

    private int getBufferTimeout() {
        int i = 5;
        try {
            com.mbridge.msdk.videocommon.setting.a c2 = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (c2 == null) {
                com.mbridge.msdk.videocommon.setting.b.b().a();
            }
            if (c2 != null) {
                i = (int) c2.i();
            }
            o0.c(BTBaseView.TAG, "MBridgeBaseView buffetTimeout:" + i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return i;
    }

    private int getCDRate() {
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.c, false).g();
    }

    private String getPlayURL() {
        try {
            String videoUrlEncode = this.f6050b.getVideoUrlEncode();
            com.mbridge.msdk.videocommon.download.a aVar = this.w;
            if (aVar == null) {
                return videoUrlEncode;
            }
            String k = aVar.k();
            return (y0.a(k) || !new File(k).exists()) ? videoUrlEncode : k;
        } catch (Throwable th) {
            o0.b(BTBaseView.TAG, th.getMessage(), th);
            return "";
        }
    }

    public AdEvents getAdEvents() {
        return this.B;
    }

    public AdSession getAdSession() {
        return this.A;
    }

    public int getMute() {
        return this.E;
    }

    public MediaEvents getVideoEvents() {
        return this.C;
    }

    public void init(Context context) {
        int findLayout = findLayout("mbridge_reward_videoview_item");
        if (g0.a(findLayout)) {
            this.f.inflate(findLayout, this);
            boolean e = e();
            this.h = e;
            if (!e) {
                o0.b(BTBaseView.TAG, "MBridgeVideoView init fail");
            }
            b();
        }
        P = false;
    }

    public void onAttachedToWindow() {
        View rootView;
        super.onAttachedToWindow();
        if (!this.M) {
            this.H = com.mbridge.msdk.video.bt.component.d.c().g(this.c);
        }
        View view = this.s;
        int i = 0;
        if (view != null) {
            view.setVisibility(this.y == 0 ? 8 : 0);
        }
        SoundImageView soundImageView = this.q;
        if (soundImageView != null) {
            soundImageView.setVisibility(this.z == 0 ? 8 : 0);
        }
        CampaignEx campaignEx = this.f6050b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.c);
            com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.c, "_1"), this.f6050b);
        }
        TextView textView = this.r;
        if (textView != null) {
            if (this.x == 0) {
                i = 8;
            }
            textView.setVisibility(i);
            if (this.r.getVisibility() == 0 && com.mbridge.msdk.foundation.feedback.b.b().a()) {
                com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.c, "_1"), this.t);
            }
        }
        if (this.A != null && (rootView = getRootView()) != null) {
            this.A.removeFriendlyObstruction(rootView);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onDestory() {
        try {
            if (this.p != null) {
                AdSession adSession = this.A;
                if (adSession != null) {
                    adSession.finish();
                }
                this.p.setOnClickListener((View.OnClickListener) null);
                this.p.release();
                this.p = null;
                if (!TextUtils.isEmpty(this.J)) {
                    e eVar = new e();
                    long j = Q;
                    if (j != 0) {
                        j = System.currentTimeMillis() - Q;
                    }
                    eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", this.f6050b, eVar);
                }
            }
            SoundImageView soundImageView = this.q;
            if (soundImageView != null) {
                soundImageView.setOnClickListener((View.OnClickListener) null);
            }
            View view = this.s;
            if (view != null) {
                view.setOnClickListener((View.OnClickListener) null);
            }
            if (this.v != null) {
                this.v = null;
            }
            if (this.A != null) {
                this.A = null;
            }
            if (this.C != null) {
                this.C = null;
            }
            setOnClickListener((View.OnClickListener) null);
        } catch (Throwable th) {
            o0.a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void onPause() {
        PlayerView playerView = this.p;
        if (playerView != null) {
            boolean isPlayIng = playerView.isPlayIng();
            this.L = isPlayIng;
            this.p.setIsBTVideoPlaying(isPlayIng);
            MediaEvents mediaEvents = this.C;
            if (mediaEvents != null) {
                this.p.setVideoEvents(mediaEvents);
            }
            this.p.onPause();
        }
    }

    public void onResume() {
        PlayerView playerView = this.p;
        if (playerView != null) {
            playerView.setDesk(true);
            this.p.setIsCovered(false);
            if (this.L) {
                this.p.start(true);
            }
            this.p.resumeOMSDK();
        }
    }

    public void onStop() {
        PlayerView playerView = this.p;
        if (playerView != null) {
            playerView.setIsCovered(true);
        }
    }

    public void pause() {
        try {
            PlayerView playerView = this.p;
            if (playerView != null) {
                playerView.pause();
                WebView webView = this.v;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerPause", this.d);
                }
            }
        } catch (Exception e) {
            o0.b(BTBaseView.TAG, e.getMessage(), e);
        }
    }

    public void play() {
        d dVar;
        try {
            if (!this.M) {
                String playURL = getPlayURL();
                this.J = playURL;
                this.p.initVFPData(playURL, this.f6050b.getVideoUrlEncode(), this.D);
                if (this.H == 1) {
                    playMute();
                } else {
                    playUnMute();
                }
                try {
                    if (this.B != null) {
                        o0.b("omsdk", "bt impressionOccurred");
                        this.B.impressionOccurred();
                    }
                } catch (Throwable th) {
                    o0.a(BTBaseView.TAG, th.getMessage());
                }
                if (!this.p.playVideo() && (dVar = this.D) != null) {
                    dVar.onPlayError("play video failed");
                }
                this.M = true;
                return;
            }
            if (this.G) {
                this.p.playVideo(0);
                this.G = false;
            } else {
                this.p.start(false);
            }
            try {
                MediaEvents mediaEvents = this.C;
                if (mediaEvents != null) {
                    mediaEvents.resume();
                    o0.a("omsdk", "btv play2:  videoEvents.resume()");
                }
            } catch (Throwable th2) {
                o0.a(BTBaseView.TAG, th2.getMessage());
            }
            WebView webView = this.v;
            if (webView != null) {
                BTBaseView.a(webView, "onPlayerPlay", this.d);
            }
        } catch (Exception e) {
            o0.b(BTBaseView.TAG, e.getMessage(), e);
        }
    }

    public boolean playMute() {
        try {
            PlayerView playerView = this.p;
            if (!(playerView == null || this.v == null)) {
                playerView.closeSound();
                this.q.setSoundStatus(false);
                this.E = 1;
                try {
                    MediaEvents mediaEvents = this.C;
                    if (mediaEvents != null) {
                        mediaEvents.volumeChange(0.0f);
                    }
                } catch (Exception e) {
                    o0.a("OMSDK", e.getMessage());
                }
                BTBaseView.a(this.v, "onPlayerMute", this.d);
                return true;
            }
        } catch (Exception e2) {
            o0.b(BTBaseView.TAG, e2.getMessage());
        }
        return false;
    }

    public boolean playUnMute() {
        try {
            PlayerView playerView = this.p;
            if (playerView == null || this.v == null) {
                return false;
            }
            playerView.openSound();
            this.q.setSoundStatus(true);
            this.E = 2;
            try {
                MediaEvents mediaEvents = this.C;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(1.0f);
                }
            } catch (Exception e) {
                o0.a("OMSDK", e.getMessage());
            }
            BTBaseView.a(this.v, "onUnmute", this.d);
            return true;
        } catch (Exception e2) {
            o0.b(BTBaseView.TAG, e2.getMessage());
            return false;
        }
    }

    public void preLoadData() {
        d();
        this.F = getBufferTimeout();
        String playURL = getPlayURL();
        this.J = playURL;
        if (this.h && !TextUtils.isEmpty(playURL) && this.f6050b != null) {
            AdSession adSession = this.A;
            if (adSession != null) {
                adSession.registerAdView(this.p);
                AdSession adSession2 = this.A;
                SoundImageView soundImageView = this.q;
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                adSession2.addFriendlyObstruction(soundImageView, friendlyObstructionPurpose, (String) null);
                this.A.addFriendlyObstruction(this.r, friendlyObstructionPurpose, (String) null);
                this.A.addFriendlyObstruction(this.s, FriendlyObstructionPurpose.VIDEO_CONTROLS, (String) null);
            }
            d dVar = new d(this, this.v, this.C);
            this.D = dVar;
            dVar.b(a(this.f6050b), getCDRate());
            this.p.setDesk(false);
            this.p.initBufferIngParam(this.F);
            soundOperate(this.E, -1, (String) null);
        }
        P = false;
    }

    public void resume() {
        try {
            PlayerView playerView = this.p;
            if (playerView != null) {
                if (this.G) {
                    playerView.playVideo(0);
                    this.G = false;
                } else {
                    playerView.onResume();
                }
                try {
                    MediaEvents mediaEvents = this.C;
                    if (mediaEvents != null) {
                        mediaEvents.resume();
                        o0.a("omsdk", "btv play3:  videoEvents.resume()");
                    }
                } catch (Throwable th) {
                    o0.a(BTBaseView.TAG, th.getMessage());
                }
                WebView webView = this.v;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerResume", this.d);
                }
            }
        } catch (Exception e) {
            o0.b(BTBaseView.TAG, e.getMessage());
        }
    }

    public void setAdEvents(AdEvents adEvents) {
        this.B = adEvents;
    }

    public void setAdSession(AdSession adSession) {
        this.A = adSession;
    }

    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        if (campaignEx == null || campaignEx.getVideoCompleteTime() <= 0) {
            this.r.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_shape_progress", "drawable"));
            this.r.setWidth(t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 30.0f));
            return;
        }
        this.r.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_time_count_num_bg", "drawable"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C5436HISPj7KHQ7.HISPj7KHQ7(30.0f));
        int a2 = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 5.0f);
        layoutParams.setMargins(a2, 0, 0, 0);
        this.r.setPadding(a2, 0, a2, 0);
        this.r.setLayoutParams(layoutParams);
    }

    public void setCloseViewVisable(int i) {
        this.s.setVisibility(i == 0 ? 4 : 0);
    }

    public void setCountDownTextViewVisable(int i) {
        this.r.setVisibility(i == 0 ? 4 : 0);
    }

    public void setCreateWebView(WebView webView) {
        this.v = webView;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) {
        if (i <= 0) {
            i = this.N.getPaddingLeft();
        }
        if (i2 <= 0) {
            i2 = this.N.getPaddingRight();
        }
        if (i3 <= 0) {
            i3 = this.N.getPaddingTop();
        }
        if (i4 <= 0) {
            i4 = this.N.getPaddingBottom();
        }
        o0.b(BTBaseView.TAG, "NOTCH BTVideoView ".concat(String.format("%1s-%2s-%3s-%4s", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)})));
        this.N.setPadding(i, i3, i2, i4);
    }

    public void setOrientation(int i) {
        this.I = i;
    }

    public void setPlaybackParams(float f) {
        PlayerView playerView = this.p;
        if (playerView != null) {
            playerView.setPlaybackParams(f);
        }
    }

    public void setProgressBarState(int i) {
        ProgressBar progressBar = this.O;
        if (progressBar != null) {
            progressBar.setVisibility(i == 0 ? 8 : 0);
            CampaignEx campaignEx = this.f6050b;
            if (campaignEx != null && campaignEx.getProgressBarShow() == 1) {
                this.O.setVisibility(0);
            }
        }
    }

    public void setShowClose(int i) {
        this.y = i;
    }

    public void setShowMute(int i) {
        this.z = i;
    }

    public void setShowTime(int i) {
        this.x = i;
    }

    public void setSoundImageViewVisble(int i) {
        this.q.setVisibility(i == 0 ? 4 : 0);
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.C = mediaEvents;
        d dVar = this.D;
        if (dVar != null) {
            MediaEvents unused = dVar.c = mediaEvents;
        }
        PlayerView playerView = this.p;
        if (playerView != null) {
            playerView.setVideoEvents(mediaEvents);
        }
    }

    public void setVolume(float f, float f2) {
        PlayerView playerView = this.p;
        if (playerView != null) {
            playerView.setVolume(f, f2);
        }
    }

    public void soundOperate(int i, int i2, String str) {
        if (this.h) {
            this.E = i;
            if (i == 1) {
                this.q.setSoundStatus(false);
                this.p.closeSound();
            } else if (i == 2) {
                this.q.setSoundStatus(true);
                this.p.openSound();
            }
            if (i2 == 1) {
                this.q.setVisibility(8);
            } else if (i2 == 2) {
                this.q.setVisibility(0);
            }
            MediaEvents mediaEvents = this.C;
            if (mediaEvents != null) {
                try {
                    mediaEvents.volumeChange(this.p.getVolume());
                } catch (Exception e) {
                    o0.b("omsdk", e.getMessage());
                }
            }
        }
    }

    public void stop() {
        try {
            PlayerView playerView = this.p;
            if (playerView != null) {
                playerView.pause();
                this.p.stop();
                this.G = true;
                WebView webView = this.v;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerStop", this.d);
                }
            }
        } catch (Exception e) {
            o0.b(BTBaseView.TAG, e.getMessage(), e);
        }
    }

    private void d() {
        String str;
        if (this.f6050b.getAdType() == 94 || this.f6050b.getAdType() == 287) {
            str = this.f6050b.getRequestId() + this.f6050b.getId() + this.f6050b.getVideoUrlEncode();
        } else {
            str = this.f6050b.getId() + this.f6050b.getVideoUrlEncode() + this.f6050b.getBidToken();
        }
        com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.c, str);
        if (a2 != null) {
            this.w = a2;
        }
    }

    private boolean e() {
        try {
            this.p = (PlayerView) findViewById(findID("mbridge_vfpv"));
            this.q = (SoundImageView) findViewById(findID("mbridge_sound_switch"));
            this.r = (TextView) findViewById(findID("mbridge_tv_count"));
            this.s = findViewById(findID("mbridge_rl_playing_close"));
            this.N = (RelativeLayout) findViewById(findID("mbridge_top_control"));
            this.O = (ProgressBar) findViewById(findID("mbridge_video_progress_bar"));
            this.p.setIsBTVideo(true);
            this.t = (FeedBackButton) findViewById(findID("mbridge_native_endcard_feed_btn"));
            this.u = (ImageView) findViewById(findID("mbridge_iv_link"));
            return isNotNULL(this.p, this.q, this.r, this.s);
        } catch (Throwable th) {
            o0.b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    public void b() {
        super.b();
        if (this.h) {
            this.q.setOnClickListener(new a());
            this.s.setOnClickListener(new b());
            setOnClickListener(new c());
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.c, false).w();
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.c, false).w();
    }

    /* access modifiers changed from: private */
    public static String b(int i, int i2) {
        if (i2 != 0) {
            double d2 = (double) (((float) i) / ((float) i2));
            try {
                return t0.a(Double.valueOf(d2)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return OooOOO0.DxDJysLV5r(i2, "");
    }

    public MBridgeBTVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
