package com.mbridge.msdk.video.dynview.moffer;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.video.dynview.listener.g;
import com.mbridge.msdk.video.module.MBridgeNativeEndCardView;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class a {
    private static volatile a c;
    private Map<String, SoftReference<MOfferModel>> a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    private int f6068b = 500;

    public class b implements Runnable {
        final /* synthetic */ MOfferModel a;

        public b(MOfferModel mOfferModel) {
            this.a = mOfferModel;
        }

        public void run() {
            MOfferModel mOfferModel = this.a;
            if (mOfferModel != null) {
                mOfferModel.checkViewVisiableState();
            }
        }
    }

    public class c implements g {
        final /* synthetic */ MOfferModel a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f6071b;

        public c(MOfferModel mOfferModel, ViewGroup viewGroup) {
            this.a = mOfferModel;
            this.f6071b = viewGroup;
        }

        public void a(int i, String str) {
        }

        public void a(ViewGroup viewGroup, CampaignUnit campaignUnit) {
            if (viewGroup != null && campaignUnit != null) {
                try {
                    a.this.a(this.a, this.f6071b, viewGroup, campaignUnit);
                } catch (Exception e) {
                    o0.b("MOfferEnergize", e.getMessage());
                }
            }
        }
    }

    private a() {
    }

    public boolean b(String str) {
        if (this.a == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.a.containsKey(str);
    }

    public static a a() {
        a aVar;
        if (c != null) {
            return c;
        }
        synchronized (a.class) {
            try {
                if (c == null) {
                    c = new a();
                }
                aVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    /* renamed from: com.mbridge.msdk.video.dynview.moffer.a$a  reason: collision with other inner class name */
    public class C0243a implements g {
        final /* synthetic */ ViewGroup a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MOfferModel f6069b;

        public C0243a(ViewGroup viewGroup, MOfferModel mOfferModel) {
            this.a = viewGroup;
            this.f6069b = mOfferModel;
        }

        public void a(ViewGroup viewGroup, CampaignUnit campaignUnit) {
            ViewGroup viewGroup2;
            if (viewGroup != null && (viewGroup2 = this.a) != null) {
                try {
                    a.this.a(this.f6069b, viewGroup2, viewGroup, campaignUnit);
                } catch (Exception e) {
                    o0.b("MOfferEnergize", e.getMessage());
                }
            }
        }

        public void a(int i, String str) {
            o0.b("MOfferEnergize", str);
        }
    }

    public void b() {
        MOfferModel mOfferModel;
        try {
            Map<String, SoftReference<MOfferModel>> map = this.a;
            if (map != null) {
                for (SoftReference next : map.values()) {
                    if (!(next == null || (mOfferModel = (MOfferModel) next.get()) == null)) {
                        mOfferModel.mofDestroy();
                    }
                }
                this.a.clear();
            }
        } catch (Exception e) {
            o0.b("MOfferEnergize", e.getMessage());
        }
    }

    public void a(ViewGroup viewGroup, String str, com.mbridge.msdk.video.module.listener.a aVar) {
        if (viewGroup != null && aVar != null && this.a != null && !TextUtils.isEmpty(str) && this.a.containsKey(str)) {
            SoftReference softReference = this.a.get(str);
            MOfferModel mOfferModel = (softReference == null || softReference.get() == null) ? null : (MOfferModel) softReference.get();
            if (mOfferModel != null) {
                a(mOfferModel, viewGroup, aVar);
            }
        }
    }

    private void a(MOfferModel mOfferModel, ViewGroup viewGroup, com.mbridge.msdk.video.module.listener.a aVar) {
        if (mOfferModel != null) {
            mOfferModel.setMoreOfferListener(new C0243a(viewGroup, mOfferModel), aVar);
            mOfferModel.showView();
        }
    }

    /* access modifiers changed from: private */
    public void a(MOfferModel mOfferModel, ViewGroup viewGroup, ViewGroup viewGroup2, CampaignUnit campaignUnit) {
        if (mOfferModel != null && viewGroup != null && viewGroup2 != null && campaignUnit != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            }
            layoutParams.addRule(12, -1);
            int a2 = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 5.0f);
            layoutParams.setMargins(a2, a2, a2, a2);
            a(viewGroup2);
            viewGroup2.setLayoutParams(layoutParams);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 != null) {
                viewGroup3.removeAllViews();
            }
            if (mOfferModel.getECParentTemplateCode() == 1302) {
                a(mOfferModel, viewGroup, viewGroup2);
            } else {
                a(viewGroup, viewGroup2);
            }
            new com.mbridge.msdk.video.dynview.ui.b().a(viewGroup2, 0, t0.g(com.mbridge.msdk.foundation.controller.c.m().d()), 0, C5436HISPj7KHQ7.HISPj7KHQ7(100.0f), 0);
            if (viewGroup instanceof MBridgeNativeEndCardView) {
                ((MBridgeNativeEndCardView) viewGroup).setMoreOfferCampaignUnit(campaignUnit);
            }
            viewGroup.postDelayed(new b(mOfferModel), (long) (this.f6068b + 500));
        }
    }

    private void a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        RelativeLayout relativeLayout;
        try {
            if (viewGroup instanceof MBridgeNativeEndCardView) {
                if (((MBridgeNativeEndCardView) viewGroup).isDyXmlSuccess()) {
                    relativeLayout = (RelativeLayout) viewGroup.findViewById(-1642631508);
                } else {
                    relativeLayout = (RelativeLayout) viewGroup.findViewById(a("mbridge_native_ec_layout"));
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(relativeLayout);
                new com.mbridge.msdk.video.dynview.ui.b().a((List<View>) arrayList, 0, t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 100.0f), (long) this.f6068b);
            }
            RelativeLayout relativeLayout2 = (RelativeLayout) viewGroup.findViewById(a("mbridge_reward_moreoffer_layout"));
            if (relativeLayout2 == null) {
                relativeLayout2 = (RelativeLayout) viewGroup.findViewById(-82036151);
            }
            if (relativeLayout2 == null) {
                viewGroup.addView(viewGroup2);
            } else if (viewGroup.isShown()) {
                relativeLayout2.setVisibility(0);
                relativeLayout2.addView(viewGroup2);
            }
        } catch (Exception e) {
            o0.b("MOfferEnergize", e.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0041 A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004b A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0087 A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00f6 A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0106 A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.mbridge.msdk.video.dynview.moffer.MOfferModel r8, android.view.ViewGroup r9, android.view.ViewGroup r10) {
        /*
            r7 = this;
            r0 = 1
            if (r8 == 0) goto L_0x0031
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r8.getmMainOfferCampaignEx()     // Catch:{ Exception -> 0x002e }
            if (r1 == 0) goto L_0x0031
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r8.getmMainOfferCampaignEx()     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.entity.CampaignEx$c r1 = r1.getRewardTemplateMode()     // Catch:{ Exception -> 0x002e }
            if (r1 == 0) goto L_0x0031
            com.mbridge.msdk.foundation.entity.CampaignEx r8 = r8.getmMainOfferCampaignEx()     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.entity.CampaignEx$c r8 = r8.getRewardTemplateMode()     // Catch:{ Exception -> 0x002e }
            int r8 = r8.b()     // Catch:{ Exception -> 0x002e }
            if (r8 != 0) goto L_0x0032
            com.mbridge.msdk.foundation.controller.c r8 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002e }
            android.content.Context r8 = r8.d()     // Catch:{ Exception -> 0x002e }
            int r8 = com.mbridge.msdk.foundation.tools.k0.F(r8)     // Catch:{ Exception -> 0x002e }
            goto L_0x0032
        L_0x002e:
            r8 = move-exception
            goto L_0x010a
        L_0x0031:
            r8 = r0
        L_0x0032:
            if (r8 == r0) goto L_0x0083
            boolean r8 = r9 instanceof com.mbridge.msdk.video.module.MBridgeNativeEndCardView     // Catch:{ Exception -> 0x002e }
            if (r8 == 0) goto L_0x0083
            r8 = r9
            com.mbridge.msdk.video.module.MBridgeNativeEndCardView r8 = (com.mbridge.msdk.video.module.MBridgeNativeEndCardView) r8     // Catch:{ Exception -> 0x002e }
            boolean r8 = r8.isDyXmlSuccess()     // Catch:{ Exception -> 0x002e }
            if (r8 == 0) goto L_0x004b
            r8 = -1803557032(0xffffffff947fe758, float:-1.29198345E-26)
            android.view.View r8 = r9.findViewById(r8)     // Catch:{ Exception -> 0x002e }
            android.widget.ImageView r8 = (android.widget.ImageView) r8     // Catch:{ Exception -> 0x002e }
            goto L_0x0057
        L_0x004b:
            java.lang.String r8 = "mbridge_iv_adbanner"
            int r8 = r7.a((java.lang.String) r8)     // Catch:{ Exception -> 0x002e }
            android.view.View r8 = r9.findViewById(r8)     // Catch:{ Exception -> 0x002e }
            android.widget.ImageView r8 = (android.widget.ImageView) r8     // Catch:{ Exception -> 0x002e }
        L_0x0057:
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002e }
            android.content.Context r0 = r0.d()     // Catch:{ Exception -> 0x002e }
            int r0 = com.mbridge.msdk.foundation.tools.t0.h((android.content.Context) r0)     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002e }
            android.content.Context r1 = r1.d()     // Catch:{ Exception -> 0x002e }
            r2 = 1130102784(0x435c0000, float:220.0)
            int r1 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)     // Catch:{ Exception -> 0x002e }
            int r0 = r0 - r1
            int r1 = r0 * 16
            int r1 = r1 / 9
            android.view.ViewGroup$LayoutParams r2 = r8.getLayoutParams()     // Catch:{ Exception -> 0x002e }
            android.widget.RelativeLayout$LayoutParams r2 = (android.widget.RelativeLayout.LayoutParams) r2     // Catch:{ Exception -> 0x002e }
            r2.height = r0     // Catch:{ Exception -> 0x002e }
            r2.width = r1     // Catch:{ Exception -> 0x002e }
            r8.setLayoutParams(r2)     // Catch:{ Exception -> 0x002e }
        L_0x0083:
            boolean r8 = r9 instanceof com.mbridge.msdk.video.module.MBridgeNativeEndCardView     // Catch:{ Exception -> 0x002e }
            if (r8 == 0) goto L_0x00f6
            r8 = r9
            com.mbridge.msdk.video.module.MBridgeNativeEndCardView r8 = (com.mbridge.msdk.video.module.MBridgeNativeEndCardView) r8     // Catch:{ Exception -> 0x002e }
            boolean r8 = r8.isDyXmlSuccess()     // Catch:{ Exception -> 0x002e }
            if (r8 == 0) goto L_0x00ac
            r8 = -1642631508(0xffffffff9e176eac, float:-8.01676E-21)
            android.view.View r8 = r9.findViewById(r8)     // Catch:{ Exception -> 0x002e }
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8     // Catch:{ Exception -> 0x002e }
            r0 = 389008949(0x172fce35, float:5.680582E-25)
            android.view.View r0 = r9.findViewById(r0)     // Catch:{ Exception -> 0x002e }
            android.widget.ImageView r0 = (android.widget.ImageView) r0     // Catch:{ Exception -> 0x002e }
            r1 = 1561614848(0x5d145a00, float:6.6811604E17)
            android.view.View r9 = r9.findViewById(r1)     // Catch:{ Exception -> 0x002e }
            android.widget.TextView r9 = (android.widget.TextView) r9     // Catch:{ Exception -> 0x002e }
            goto L_0x00d0
        L_0x00ac:
            java.lang.String r8 = "mbridge_native_ec_layout"
            int r8 = r7.a((java.lang.String) r8)     // Catch:{ Exception -> 0x002e }
            android.view.View r8 = r9.findViewById(r8)     // Catch:{ Exception -> 0x002e }
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8     // Catch:{ Exception -> 0x002e }
            java.lang.String r0 = "mbridge_iv_flag"
            int r0 = r7.a((java.lang.String) r0)     // Catch:{ Exception -> 0x002e }
            android.view.View r0 = r9.findViewById(r0)     // Catch:{ Exception -> 0x002e }
            android.widget.ImageView r0 = (android.widget.ImageView) r0     // Catch:{ Exception -> 0x002e }
            java.lang.String r1 = "mbridge_tv_flag"
            int r1 = r7.a((java.lang.String) r1)     // Catch:{ Exception -> 0x002e }
            android.view.View r9 = r9.findViewById(r1)     // Catch:{ Exception -> 0x002e }
            android.widget.TextView r9 = (android.widget.TextView) r9     // Catch:{ Exception -> 0x002e }
        L_0x00d0:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ Exception -> 0x002e }
            r2.<init>()     // Catch:{ Exception -> 0x002e }
            r2.add(r0)     // Catch:{ Exception -> 0x002e }
            r2.add(r9)     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.video.dynview.ui.b r1 = new com.mbridge.msdk.video.dynview.ui.b     // Catch:{ Exception -> 0x002e }
            r1.<init>()     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.controller.c r9 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002e }
            android.content.Context r9 = r9.d()     // Catch:{ Exception -> 0x002e }
            r0 = 1120403456(0x42c80000, float:100.0)
            int r4 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r9, (float) r0)     // Catch:{ Exception -> 0x002e }
            int r9 = r7.f6068b     // Catch:{ Exception -> 0x002e }
            long r5 = (long) r9     // Catch:{ Exception -> 0x002e }
            r3 = 0
            r1.a((java.util.List<android.view.View>) r2, (int) r3, (int) r4, (long) r5)     // Catch:{ Exception -> 0x002e }
            goto L_0x00f7
        L_0x00f6:
            r8 = 0
        L_0x00f7:
            android.view.ViewGroup$LayoutParams r9 = r10.getLayoutParams()     // Catch:{ Exception -> 0x002e }
            android.widget.RelativeLayout$LayoutParams r9 = (android.widget.RelativeLayout.LayoutParams) r9     // Catch:{ Exception -> 0x002e }
            r0 = 0
            r9.setMargins(r0, r0, r0, r0)     // Catch:{ Exception -> 0x002e }
            r10.setLayoutParams(r9)     // Catch:{ Exception -> 0x002e }
            if (r8 == 0) goto L_0x0111
            r8.addView(r10)     // Catch:{ Exception -> 0x002e }
            goto L_0x0111
        L_0x010a:
            boolean r9 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r9 == 0) goto L_0x0111
            r8.printStackTrace()
        L_0x0111:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.moffer.a.a(com.mbridge.msdk.video.dynview.moffer.MOfferModel, android.view.ViewGroup, android.view.ViewGroup):void");
    }

    private void a(ViewGroup viewGroup) {
        View findViewById;
        if (viewGroup != null && viewGroup.getBackground() == null) {
            try {
                Drawable drawable = com.mbridge.msdk.foundation.controller.c.m().d().getResources().getDrawable(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_more_offer_default_bg", "drawable"));
                if (drawable != null && (findViewById = viewGroup.findViewById(a("mbridge_moreoffer_hls"))) != null) {
                    findViewById.setBackground(drawable);
                }
            } catch (Exception e) {
                o0.b("MOfferEnergize", e.getMessage());
            }
        }
    }

    public void a(CampaignEx campaignEx, int i) {
        if (campaignEx != null) {
            String str = campaignEx.getRequestId() + "_" + campaignEx.getId();
            if (this.a == null) {
                this.a = new ConcurrentHashMap();
            }
            if (!this.a.containsKey(str)) {
                try {
                    MOfferModel mOfferModel = new MOfferModel();
                    mOfferModel.setFromType(i);
                    SoftReference softReference = new SoftReference(mOfferModel);
                    if (softReference.get() != null) {
                        this.a.put(str, softReference);
                        ((MOfferModel) softReference.get()).buildMofferAd(campaignEx);
                    }
                } catch (Exception e) {
                    o0.b("MOfferEnergize", e.getMessage());
                }
            }
        }
    }

    public void a(CampaignEx campaignEx, ViewGroup viewGroup, com.mbridge.msdk.video.module.listener.a aVar, int i) {
        if (campaignEx != null) {
            String str = campaignEx.getRequestId() + "_" + campaignEx.getId();
            if (this.a == null) {
                this.a = new ConcurrentHashMap();
            }
            try {
                MOfferModel mOfferModel = new MOfferModel();
                mOfferModel.setFromType(i);
                SoftReference softReference = new SoftReference(mOfferModel);
                if (softReference.get() != null) {
                    this.a.put(str, softReference);
                    MOfferModel mOfferModel2 = (MOfferModel) softReference.get();
                    mOfferModel2.setMoreOfferListener(new c(mOfferModel2, viewGroup), aVar);
                    mOfferModel2.setIsRetry(true);
                    mOfferModel2.buildMofferAd(campaignEx);
                }
            } catch (Exception e) {
                o0.b("MOfferEnergize", e.getMessage());
            }
        }
    }

    private int a(String str) {
        return g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, "id");
    }
}
