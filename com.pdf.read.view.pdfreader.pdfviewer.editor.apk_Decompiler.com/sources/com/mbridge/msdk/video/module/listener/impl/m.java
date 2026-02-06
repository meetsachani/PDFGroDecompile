package com.mbridge.msdk.video.module.listener.impl;

import android.os.Handler;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.ironsource.e4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.video.bt.module.orglistener.f;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.videocommon.entity.c;
import java.util.Timer;
import java.util.TimerTask;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class m extends o {
    private Timer A;
    /* access modifiers changed from: private */
    public Handler B = new Handler();
    private boolean C = false;
    private boolean D = false;
    private boolean E = false;
    private int F;
    private int G;
    private MBridgeVideoView.u H;
    /* access modifiers changed from: private */
    public MBridgeVideoView x;
    /* access modifiers changed from: private */
    public MBridgeContainerView y;
    private int z;

    public class a extends TimerTask {

        /* renamed from: com.mbridge.msdk.video.module.listener.impl.m$a$a  reason: collision with other inner class name */
        public class C0255a implements Runnable {
            public C0255a() {
            }

            public void run() {
                m.this.y.showVideoClickView(-1);
                m.this.x.soundOperate(0, 2);
            }
        }

        public a() {
        }

        public void run() {
            try {
                m.this.B.post(new C0255a());
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, int i, int i2, com.mbridge.msdk.video.module.listener.a aVar2, int i3, boolean z2, int i4) {
        super(campaignEx, cVar, aVar, str, str2, aVar2, i3, z2);
        MBridgeVideoView mBridgeVideoView2 = mBridgeVideoView;
        MBridgeContainerView mBridgeContainerView2 = mBridgeContainerView;
        this.x = mBridgeVideoView2;
        this.y = mBridgeContainerView2;
        this.G = i;
        this.z = i2;
        this.F = i4;
        if (mBridgeVideoView2 != null) {
            this.C = mBridgeVideoView.getVideoSkipTime() == 0;
        }
        if (mBridgeVideoView2 == null || mBridgeContainerView2 == null) {
            this.a = false;
        }
    }

    private void n() {
        try {
            Timer timer = this.A;
            if (timer != null) {
                timer.cancel();
                this.A = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void o() {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r4.f6136b
            if (r0 == 0) goto L_0x0070
            int r0 = r0.getDynamicTempCode()
            r1 = 5
            if (r0 != r1) goto L_0x0070
            com.mbridge.msdk.video.module.MBridgeVideoView r0 = r4.x
            if (r0 == 0) goto L_0x005c
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r0.mCampOrderViewData
            if (r0 == 0) goto L_0x005c
            r0 = 0
            r1 = r0
        L_0x0015:
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.x
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            int r2 = r2.size()
            if (r1 >= r2) goto L_0x0045
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.x
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto L_0x0042
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.x
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2
            java.lang.String r2 = r2.getId()
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = r4.f6136b
            java.lang.String r3 = r3.getId()
            if (r2 != r3) goto L_0x0042
            int r0 = r1 + -1
            goto L_0x0045
        L_0x0042:
            int r1 = r1 + 1
            goto L_0x0015
        L_0x0045:
            if (r0 < 0) goto L_0x005c
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.x
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r1.mCampOrderViewData
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L_0x005c
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.x
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r1.mCampOrderViewData
            java.lang.Object r0 = r1.get(r0)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0
            goto L_0x005d
        L_0x005c:
            r0 = 0
        L_0x005d:
            if (r0 == 0) goto L_0x0070
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.x
            if (r1 == 0) goto L_0x0066
            r1.setCampaign(r0)
        L_0x0066:
            com.mbridge.msdk.video.module.MBridgeContainerView r1 = r4.y
            if (r1 == 0) goto L_0x006d
            r1.setCampaign(r0)
        L_0x006d:
            r4.a((com.mbridge.msdk.foundation.entity.CampaignEx) r0)
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.listener.impl.m.o():void");
    }

    private void p() {
        try {
            n();
            this.A = new Timer();
            this.A.schedule(new a(), 3000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(int i, Object obj) {
        Integer num;
        int i2;
        String str;
        int i3;
        if (this.a) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i == 8) {
                                MBridgeContainerView mBridgeContainerView = this.y;
                                if (mBridgeContainerView == null) {
                                    MBridgeVideoView mBridgeVideoView = this.x;
                                    if (mBridgeVideoView != null) {
                                        mBridgeVideoView.showAlertView();
                                    }
                                } else if (!mBridgeContainerView.showAlertWebView()) {
                                    MBridgeVideoView mBridgeVideoView2 = this.x;
                                    if (mBridgeVideoView2 != null) {
                                        mBridgeVideoView2.showAlertView();
                                    }
                                } else {
                                    MBridgeVideoView mBridgeVideoView3 = this.x;
                                    if (mBridgeVideoView3 != null) {
                                        mBridgeVideoView3.alertWebViewShowed();
                                    }
                                }
                            } else if (i != 20) {
                                switch (i) {
                                    case 10:
                                        this.D = true;
                                        this.x.soundOperate(0, 2);
                                        this.x.progressOperate(0, 2);
                                        break;
                                    case 11:
                                        this.x.videoOperate(3);
                                        this.x.dismissAllAlert();
                                        CampaignEx campaignEx = this.f6136b;
                                        if (campaignEx == null || campaignEx.getVideo_end_type() == 3 || this.f6136b.getRewardTemplateMode() == null || this.f6136b.getRewardTemplateMode().f() == 5002010) {
                                            this.x.setVisibility(0);
                                        } else if (this.f6136b.getAdSpaceT() != 2) {
                                            this.x.setVisibility(8);
                                        }
                                        CampaignEx campaignEx2 = this.f6136b;
                                        if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5) {
                                            MBridgeVideoView mBridgeVideoView4 = this.x;
                                            if (mBridgeVideoView4.mCurrPlayNum == mBridgeVideoView4.mCampaignSize) {
                                                MBridgeContainerView mBridgeContainerView2 = this.y;
                                                if (mBridgeContainerView2 != null) {
                                                    mBridgeContainerView2.setRewardStatus(true);
                                                    this.y.showOrderCampView();
                                                    break;
                                                }
                                            }
                                        }
                                        CampaignEx campaignEx3 = this.f6136b;
                                        if (campaignEx3 == null || campaignEx3.getRewardTemplateMode() == null || this.f6136b.getRewardTemplateMode().f() != 5002010) {
                                            if (this.f6136b.getAdSpaceT() != 2) {
                                                this.y.showEndcard(this.f6136b.getVideo_end_type());
                                                break;
                                            } else {
                                                this.y.showVideoEndCover();
                                                break;
                                            }
                                        }
                                        break;
                                    case 12:
                                        k();
                                        this.x.videoOperate(3);
                                        this.x.dismissAllAlert();
                                        if (this.f6136b.getVideo_end_type() != 3) {
                                            this.x.setVisibility(8);
                                        } else {
                                            this.x.setVisibility(0);
                                        }
                                        if (this.D || this.F != 0) {
                                            if (this.f6136b.isDynamicView() && this.f6136b.getDynamicTempCode() == 5 && TextUtils.isEmpty(this.f6136b.getendcard_url())) {
                                                o();
                                                this.F = 0;
                                            }
                                            if (!this.D && this.F == 1) {
                                                j();
                                                h();
                                                i();
                                                if (q0.a().a("i_l_s_t_r_i", false) && !this.E) {
                                                    this.E = true;
                                                    MBridgeVideoView.u uVar = this.H;
                                                    if (uVar != null) {
                                                        uVar.a();
                                                    }
                                                }
                                            }
                                            if (this.f6136b.getAdSpaceT() == 2) {
                                                this.y.showVideoEndCover();
                                                break;
                                            } else {
                                                this.y.showEndcard(this.f6136b.getVideo_end_type());
                                                break;
                                            }
                                        }
                                    case 13:
                                        MBridgeVideoView mBridgeVideoView5 = this.x;
                                        String str2 = "";
                                        if (mBridgeVideoView5 != null) {
                                            mBridgeVideoView5.closeVideoOperate(0, 2);
                                            str = this.x.getPlayURL();
                                            i2 = this.x.getBufferTimeout();
                                        } else {
                                            i2 = -1;
                                            str = str2;
                                        }
                                        CampaignEx campaignEx4 = this.f6136b;
                                        if (campaignEx4 != null) {
                                            str2 = campaignEx4.getVideoUrlEncode();
                                        }
                                        e eVar = new e();
                                        eVar.a("play_url", str);
                                        eVar.a(CampaignEx.JSON_KEY_VIDEO_URL, str2);
                                        eVar.a(e4.f, Integer.valueOf(i2));
                                        d.b().a("m_video_buffer_timeout", this.f6136b, eVar);
                                        break;
                                    case 14:
                                        if (!this.C) {
                                            this.x.closeVideoOperate(0, 1);
                                            break;
                                        }
                                        break;
                                    case 15:
                                        if (obj != null && (obj instanceof MBridgeVideoView.v)) {
                                            MBridgeVideoView.v vVar = (MBridgeVideoView.v) obj;
                                            int videoInteractiveType = this.y.getVideoInteractiveType();
                                            if (this.f6136b.getAdSpaceT() == 2) {
                                                SoundImageView soundImageView = this.x.mSoundImageView;
                                                if (soundImageView != null && (soundImageView.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.mSoundImageView.getLayoutParams();
                                                    layoutParams.setMargins(C5436HISPj7KHQ7.HISPj7KHQ7(5.0f), 0, 0, t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 85.0f));
                                                    this.x.mSoundImageView.setLayoutParams(layoutParams);
                                                }
                                                TextView textView = this.x.tvFlag;
                                                if (textView != null && (textView.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                                                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.x.tvFlag.getLayoutParams();
                                                    layoutParams2.setMargins(C5436HISPj7KHQ7.HISPj7KHQ7(5.0f), 0, 0, t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 85.0f));
                                                    this.x.tvFlag.setVisibility(0);
                                                    this.x.tvFlag.setLayoutParams(layoutParams2);
                                                }
                                                this.y.showVideoClickView(1);
                                            } else if (videoInteractiveType >= 0 && vVar.a >= videoInteractiveType) {
                                                this.y.showVideoClickView(1);
                                                this.x.soundOperate(0, 1);
                                            }
                                            this.C = vVar.c;
                                            if (this.f6136b.getDynamicTempCode() != 5) {
                                                int i4 = this.z;
                                                if (((i4 >= 0 && ((i3 = vVar.a) >= i4 || i3 == vVar.f6130b)) || (this.f6136b.getVideoCompleteTime() > 0 && (vVar.a > this.f6136b.getVideoCompleteTime() || vVar.a == vVar.f6130b))) && !this.C) {
                                                    this.x.closeVideoOperate(0, 2);
                                                    this.C = true;
                                                    break;
                                                }
                                            } else {
                                                a(vVar.a, vVar.f6130b);
                                                break;
                                            }
                                        }
                                }
                            } else if (q0.a().a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.u)) {
                                this.H = (MBridgeVideoView.u) obj;
                            }
                        }
                    } else if (obj != null && (obj instanceof Integer)) {
                        if (((Integer) obj).intValue() == 1) {
                            num = 2;
                        } else {
                            num = 1;
                        }
                        this.x.soundOperate(num.intValue(), -1);
                    }
                }
                this.x.dismissAllAlert();
                this.x.videoOperate(3);
                CampaignEx campaignEx5 = this.f6136b;
                if (campaignEx5 != null && campaignEx5.isDynamicView() && this.f6136b.getDynamicTempCode() == 5) {
                    if (this.y != null) {
                        MBridgeVideoView mBridgeVideoView6 = this.x;
                        if (mBridgeVideoView6.mCurrPlayNum == mBridgeVideoView6.mCampaignSize) {
                            if (this.f6136b.getAdSpaceT() != 2) {
                                this.y.setRewardStatus(true);
                                this.y.showOrderCampView();
                            }
                            i = 16;
                        }
                    }
                    f.a(this.f6136b, this.g, this.x.mCurrentPlayProgressTime);
                }
                if (this.G == 2 && !this.y.endCardShowing() && this.f6136b.getAdSpaceT() != 2) {
                    this.y.showEndcard(this.f6136b.getVideo_end_type());
                }
                i = 16;
            } else if (!this.y.endCardShowing()) {
                int videoInteractiveType2 = this.y.getVideoInteractiveType();
                if (videoInteractiveType2 != -2) {
                    if (videoInteractiveType2 == -1) {
                        if (this.y.isLast()) {
                            this.y.showVideoClickView(1);
                            this.x.soundOperate(0, 1);
                            p();
                        } else {
                            this.y.showVideoClickView(-1);
                            this.x.soundOperate(0, 2);
                            n();
                        }
                    }
                } else if (this.y.miniCardLoaded()) {
                    this.y.showVideoClickView(2);
                }
            }
        }
        super.a(i, obj);
    }

    private void a(int i, int i2) {
        CampaignEx campaignEx;
        if (!this.C && this.x != null && (campaignEx = this.f6136b) != null) {
            int i3 = this.z;
            int i4 = (i3 < 0 || i < i3) ? 1 : 2;
            if (i4 != 2 && (campaignEx.getVideoCompleteTime() != 0 ? i > this.f6136b.getVideoCompleteTime() : this.x.mCurrPlayNum > 1)) {
                i4 = 2;
            }
            if (i4 != 2 && this.x.mCurrPlayNum > 1 && i == i2) {
                i4 = 2;
            }
            if (i4 == 2) {
                this.x.closeVideoOperate(0, i4);
                this.C = true;
            }
        }
    }
}
