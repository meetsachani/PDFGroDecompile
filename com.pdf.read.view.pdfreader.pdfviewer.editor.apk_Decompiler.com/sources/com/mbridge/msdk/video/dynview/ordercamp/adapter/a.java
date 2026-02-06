package com.mbridge.msdk.video.dynview.ordercamp.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.util.List;
import java.util.Locale;

public class a extends BaseAdapter {
    private boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private b f6072b;
    private List<CampaignEx> c;

    /* renamed from: com.mbridge.msdk.video.dynview.ordercamp.adapter.a$a  reason: collision with other inner class name */
    public class C0244a implements c {
        final /* synthetic */ ImageView a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f6073b;

        public C0244a(ImageView imageView, boolean z) {
            this.a = imageView;
            this.f6073b = z;
        }

        public void onFailedLoad(String str, String str2) {
            if (this.f6073b) {
                this.a.setVisibility(8);
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (!bitmap.isRecycled()) {
                    this.a.setImageBitmap(bitmap);
                }
            } catch (Throwable th) {
                o0.b("OrderCampAdapter", th.getMessage());
            }
        }
    }

    public static class b {
        RelativeLayout a;

        /* renamed from: b  reason: collision with root package name */
        MBRotationView f6074b;
        MBridgeImageView c;
        RoundImageView d;
        TextView e;
        TextView f;
        TextView g;
        TextView h;
        MBridgeLevelLayoutView i;
        ImageView j;
        ImageView k;
        MBCusRoundImageView l;
        MBCusRoundImageView m;
        MBStarLevelLayoutView n;
        MBHeatLevelLayoutView o;
        MBFrameLayout p;
    }

    public a(List<CampaignEx> list) {
        this.c = list;
    }

    private void a(int i, ViewGroup viewGroup) {
        List<CampaignEx> list = this.c;
        if (list != null && this.f6072b != null && list.size() != 0) {
            MBridgeImageView mBridgeImageView = this.f6072b.c;
            if (mBridgeImageView != null) {
                a(mBridgeImageView, this.c.get(i).getImageUrl(), false);
            }
            ImageView imageView = this.f6072b.k;
            if (imageView != null) {
                a(imageView, this.c.get(i).getImageUrl(), false);
            }
            RoundImageView roundImageView = this.f6072b.d;
            if (roundImageView != null) {
                roundImageView.setBorderRadius(25);
                a(this.f6072b.d, this.c.get(i).getIconUrl(), true);
            }
            double rating = this.c.get(i).getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            MBridgeLevelLayoutView mBridgeLevelLayoutView = this.f6072b.i;
            if (mBridgeLevelLayoutView != null) {
                mBridgeLevelLayoutView.setRatingAndUser(rating, this.c.get(i).getNumberRating());
                this.f6072b.i.setOrientation(0);
            }
            MBRotationView mBRotationView = this.f6072b.f6074b;
            if (mBRotationView != null) {
                mBRotationView.setWidthRatio(1.0f);
                this.f6072b.f6074b.setHeightRatio(1.0f);
                this.f6072b.f6074b.setAutoscroll(false);
            }
            MBridgeImageView mBridgeImageView2 = this.f6072b.c;
            if (mBridgeImageView2 != null) {
                mBridgeImageView2.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041 A[Catch:{ Exception -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0046 A[Catch:{ Exception -> 0x0036 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.view.View b(int r8) {
        /*
            r7 = this;
            java.lang.String r0 = "template_"
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r7.c     // Catch:{ Exception -> 0x0036 }
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x0039
            java.lang.Object r1 = r1.get(r8)     // Catch:{ Exception -> 0x0036 }
            if (r1 == 0) goto L_0x0039
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0036 }
            r1.<init>()     // Catch:{ Exception -> 0x0036 }
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r3 = r7.c     // Catch:{ Exception -> 0x0036 }
            java.lang.Object r3 = r3.get(r8)     // Catch:{ Exception -> 0x0036 }
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = (com.mbridge.msdk.foundation.entity.CampaignEx) r3     // Catch:{ Exception -> 0x0036 }
            int r3 = r3.getMof_tplid()     // Catch:{ Exception -> 0x0036 }
            r1.append(r3)     // Catch:{ Exception -> 0x0036 }
            r1.append(r2)     // Catch:{ Exception -> 0x0036 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0036 }
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r7.c     // Catch:{ Exception -> 0x0036 }
            java.lang.Object r2 = r2.get(r8)     // Catch:{ Exception -> 0x0036 }
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch:{ Exception -> 0x0036 }
            java.lang.String r2 = r2.getCMPTEntryUrl()     // Catch:{ Exception -> 0x0036 }
            goto L_0x003b
        L_0x0036:
            r8 = move-exception
            goto L_0x00b8
        L_0x0039:
            java.lang.String r1 = "501"
        L_0x003b:
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0036 }
            if (r3 == 0) goto L_0x0046
            android.view.View r8 = r7.a()     // Catch:{ Exception -> 0x0036 }
            return r8
        L_0x0046:
            com.mbridge.msdk.foundation.controller.c r3 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0036 }
            android.content.Context r3 = r3.d()     // Catch:{ Exception -> 0x0036 }
            int r3 = com.mbridge.msdk.foundation.tools.k0.F(r3)     // Catch:{ Exception -> 0x0036 }
            r4 = 0
            java.lang.String r2 = com.mbridge.msdk.foundation.tools.x.a(r4, r1, r2)     // Catch:{ Exception -> 0x0036 }
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0036 }
            if (r4 == 0) goto L_0x0062
            android.view.View r8 = r7.a()     // Catch:{ Exception -> 0x0036 }
            return r8
        L_0x0062:
            java.io.File r4 = new java.io.File     // Catch:{ Exception -> 0x0036 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0036 }
            r5.<init>()     // Catch:{ Exception -> 0x0036 }
            r5.append(r2)     // Catch:{ Exception -> 0x0036 }
            java.lang.String r6 = java.io.File.separator     // Catch:{ Exception -> 0x0036 }
            r5.append(r6)     // Catch:{ Exception -> 0x0036 }
            java.lang.String r6 = "template_config.json"
            r5.append(r6)     // Catch:{ Exception -> 0x0036 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0036 }
            r4.<init>(r5)     // Catch:{ Exception -> 0x0036 }
            boolean r5 = r4.isFile()     // Catch:{ Exception -> 0x0036 }
            if (r5 == 0) goto L_0x00b3
            boolean r4 = r4.exists()     // Catch:{ Exception -> 0x0036 }
            if (r4 != 0) goto L_0x008a
            goto L_0x00b3
        L_0x008a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0036 }
            r4.<init>(r0)     // Catch:{ Exception -> 0x0036 }
            r4.append(r1)     // Catch:{ Exception -> 0x0036 }
            java.lang.String r0 = "_"
            r4.append(r0)     // Catch:{ Exception -> 0x0036 }
            r4.append(r3)     // Catch:{ Exception -> 0x0036 }
            java.lang.String r0 = "_item"
            r4.append(r0)     // Catch:{ Exception -> 0x0036 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0036 }
            java.util.List r0 = com.mbridge.msdk.foundation.tools.m0.a((java.lang.String) r2, (java.lang.String) r0)     // Catch:{ Exception -> 0x0036 }
            if (r0 != 0) goto L_0x00ae
            android.view.View r8 = r7.a()     // Catch:{ Exception -> 0x0036 }
            return r8
        L_0x00ae:
            android.view.View r8 = r7.a((int) r8, (java.util.List<java.lang.String>) r0)     // Catch:{ Exception -> 0x0036 }
            goto L_0x00c2
        L_0x00b3:
            android.view.View r8 = r7.a()     // Catch:{ Exception -> 0x0036 }
            return r8
        L_0x00b8:
            java.lang.String r8 = r8.getMessage()
            java.lang.String r0 = "OrderCampAdapter"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r8)
            r8 = 0
        L_0x00c2:
            boolean r0 = r7.a
            if (r0 == 0) goto L_0x00c7
            goto L_0x00cb
        L_0x00c7:
            android.view.View r8 = r7.a()
        L_0x00cb:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.ordercamp.adapter.a.b(int):android.view.View");
    }

    private int c(String str) {
        return g0.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), str, "id");
    }

    public int d(String str) {
        return g0.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public int getCount() {
        List<CampaignEx> list = this.c;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.c.size();
    }

    public Object getItem(int i) {
        List<CampaignEx> list = this.c;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    public long getItemId(int i) {
        return (long) i;
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            try {
                view = b(i);
            } catch (Exception e) {
                o0.b("OrderCampAdapter", e.getMessage());
            }
        } else {
            this.f6072b = (b) view.getTag();
        }
        a(view);
        if (this.a) {
            b(i, viewGroup);
        } else {
            a(i, viewGroup);
        }
        a(i);
        return view;
    }

    private void b(int i, ViewGroup viewGroup) {
        List<CampaignEx> list = this.c;
        if (list != null && this.f6072b != null && list.size() != 0) {
            MBCusRoundImageView mBCusRoundImageView = this.f6072b.l;
            if (mBCusRoundImageView != null) {
                mBCusRoundImageView.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
                a(this.f6072b.l, this.c.get(i).getImageUrl(), false);
            }
            ImageView imageView = this.f6072b.k;
            if (imageView != null) {
                a(imageView, this.c.get(i).getImageUrl(), false);
            }
            MBCusRoundImageView mBCusRoundImageView2 = this.f6072b.m;
            if (mBCusRoundImageView2 != null) {
                mBCusRoundImageView2.setBorder(50, 20, -1);
                a(this.f6072b.m, this.c.get(i).getIconUrl(), true);
            }
            double rating = this.c.get(i).getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            MBStarLevelLayoutView mBStarLevelLayoutView = this.f6072b.n;
            if (mBStarLevelLayoutView != null) {
                mBStarLevelLayoutView.setRating((int) rating);
                this.f6072b.n.setOrientation(0);
            }
            MBHeatLevelLayoutView mBHeatLevelLayoutView = this.f6072b.o;
            if (mBHeatLevelLayoutView != null) {
                mBHeatLevelLayoutView.setHeatCount(this.c.get(i).getNumberRating());
            }
        }
    }

    private View a(int i, List<String> list) {
        int F = k0.F(com.mbridge.msdk.foundation.controller.c.m().d());
        h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        View createDynamicView = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx(this.c.get(i)).fileDirs(list).dyAdType(DyAdType.REWARD).orientation(F).adChoiceLink(t0.a(this.c.get(i))).build());
        if (createDynamicView != null) {
            this.a = true;
            b bVar = new b();
            this.f6072b = bVar;
            bVar.l = (MBCusRoundImageView) createDynamicView.findViewById(b("mbridge_lv_iv"));
            this.f6072b.k = (ImageView) createDynamicView.findViewById(b("mbridge_lv_iv_burl"));
            this.f6072b.m = (MBCusRoundImageView) createDynamicView.findViewById(b("mbridge_lv_icon_iv"));
            this.f6072b.n = (MBStarLevelLayoutView) createDynamicView.findViewById(b("mbridge_lv_sv_starlevel"));
            this.f6072b.p = (MBFrameLayout) createDynamicView.findViewById(b("mbridge_lv_ration"));
            createDynamicView.setTag(this.f6072b);
        }
        return createDynamicView;
    }

    private int b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.hashCode();
        }
        return -1;
    }

    private View a() {
        View inflate = LayoutInflater.from(com.mbridge.msdk.foundation.controller.c.m().d()).inflate(d("mbridge_order_layout_item"), (ViewGroup) null);
        b bVar = new b();
        this.f6072b = bVar;
        bVar.c = (MBridgeImageView) inflate.findViewById(c("mbridge_lv_iv"));
        this.f6072b.k = (ImageView) inflate.findViewById(c("mbridge_lv_iv_burl"));
        this.f6072b.d = (RoundImageView) inflate.findViewById(c("mbridge_lv_icon_iv"));
        this.f6072b.i = (MBridgeLevelLayoutView) inflate.findViewById(c("mbridge_lv_sv_starlevel"));
        this.f6072b.f6074b = (MBRotationView) inflate.findViewById(c("mbridge_lv_ration"));
        inflate.setTag(this.f6072b);
        return inflate;
    }

    private void a(View view) {
        this.f6072b.a = (RelativeLayout) view.findViewById(a("mbridge_lv_item_rl"));
        this.f6072b.e = (TextView) view.findViewById(a("mbridge_lv_title_tv"));
        this.f6072b.g = (TextView) view.findViewById(a("mbridge_lv_tv_install"));
        this.f6072b.o = (MBHeatLevelLayoutView) view.findViewById(a("mbridge_lv_sv_heat_level"));
        this.f6072b.f = (TextView) view.findViewById(a("mbridge_lv_desc_tv"));
        this.f6072b.j = (ImageView) view.findViewById(a("mbridge_iv_flag"));
        this.f6072b.h = (TextView) view.findViewById(a("mbridge_order_viewed_tv"));
    }

    private void a(ImageView imageView, String str, boolean z) {
        if (imageView != null) {
            if (!TextUtils.isEmpty(str)) {
                com.mbridge.msdk.foundation.same.image.b.a(imageView.getContext()).a(str, new C0244a(imageView, z));
            } else if (z) {
                imageView.setVisibility(8);
            }
        }
    }

    private void a(int i) {
        b bVar = this.f6072b;
        if (bVar != null) {
            if (bVar.e != null) {
                this.f6072b.e.setText(this.c.get(i).getAppName());
            }
            if (this.f6072b.f != null) {
                this.f6072b.f.setText(this.c.get(i).getAppDesc());
            }
            if (this.f6072b.g != null) {
                String adCall = this.c.get(i).getAdCall();
                if (this.f6072b.g instanceof MBridgeTextView) {
                    ((MBridgeTextView) this.f6072b.g).setObjectAnimator(new com.mbridge.msdk.video.dynview.ui.b().a(this.f6072b.g));
                }
                this.f6072b.g.setText(adCall);
            }
            if (this.f6072b.j != null) {
                try {
                    String language = Locale.getDefault().getLanguage();
                    Context d = com.mbridge.msdk.foundation.controller.c.m().d();
                    if (d != null) {
                        if (!TextUtils.isEmpty(language)) {
                            if (language.equals("zh")) {
                                this.f6072b.j.setImageDrawable(d.getResources().getDrawable(d.getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
                            }
                        }
                        this.f6072b.j.setImageDrawable(d.getResources().getDrawable(d.getResources().getIdentifier("mbridge_reward_flag_en", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
                    }
                } catch (Exception e) {
                    o0.b("OrderCampAdapter", e.getMessage());
                }
                t0.a(2, this.f6072b.j, this.c.get(i), com.mbridge.msdk.foundation.controller.c.m().d(), false, (com.mbridge.msdk.foundation.feedback.a) null);
            }
            if (this.f6072b.h != null) {
                try {
                    this.f6072b.h.setText(com.mbridge.msdk.foundation.controller.c.m().d().getResources().getString(com.mbridge.msdk.foundation.controller.c.m().d().getResources().getIdentifier("mbridge_reward_viewed_text_str", "string", com.mbridge.msdk.foundation.controller.c.m().h())));
                    this.f6072b.h.setVisibility(0);
                } catch (Exception e2) {
                    o0.b("OrderCampAdapter", e2.getMessage());
                }
            }
        }
    }

    private int a(String str) {
        if (this.a) {
            return b(str);
        }
        return c(str);
    }
}
