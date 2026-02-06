package com.mbridge.msdk.video.dynview.wrapper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.video.dynview.shape.a;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class a {
    private static boolean m = false;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.dynview.util.time.b a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Map<String, Bitmap> f6093b;
    /* access modifiers changed from: private */
    public volatile boolean c;
    private String d = "#FFFFFFFF";
    private String e = "#60000000";
    /* access modifiers changed from: private */
    public String f = "#FF5F5F5F";
    private String g = "#90ECECEC";
    /* access modifiers changed from: private */
    public volatile long h = 0;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.dynview.util.time.a i = null;
    /* access modifiers changed from: private */
    public boolean j = false;
    /* access modifiers changed from: private */
    public int k = 0;
    public com.mbridge.msdk.video.dynview.inter.a l = new c();

    /* renamed from: com.mbridge.msdk.video.dynview.wrapper.a$a  reason: collision with other inner class name */
    public class C0251a implements com.mbridge.msdk.video.dynview.util.time.a {
        final /* synthetic */ TextView a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6094b;
        final /* synthetic */ CampaignEx c;
        final /* synthetic */ Map d;

        public C0251a(TextView textView, String str, CampaignEx campaignEx, Map map) {
            this.a = textView;
            this.f6094b = str;
            this.c = campaignEx;
            this.d = map;
        }

        public void onFinish() {
            this.c.setShowType(com.mbridge.msdk.foundation.same.report.metrics.a.c);
            a.this.b(this.d);
        }

        public void onTick(long j) {
            int unused = a.this.k = (int) (j / 1000);
            this.a.setText(com.mbridge.msdk.video.dynview.util.a.a((long) a.this.k, this.a.getContext()));
            a aVar = a.this;
            long unused2 = aVar.h = aVar.h + 1;
            if (!TextUtils.isEmpty(this.f6094b) && this.f6094b.equals("1")) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", "choseFromTwoHeartbeat");
                eVar.a("xtSecond", "countTimeForReport");
                eVar.a("autoPlayCountDownTime", "mLeftOverCountTime");
                com.mbridge.msdk.video.module.report.a.a("2000103", this.c, eVar);
            }
        }
    }

    public class c implements com.mbridge.msdk.video.dynview.inter.a {
        public c() {
        }

        public void a() {
            if (a.this.j && a.this.a != null) {
                a.this.a.a((long) (a.this.k * 1000), a.this.i);
                boolean unused = a.this.j = false;
            }
        }

        public void b() {
            if (a.this.a != null) {
                a.this.a.a();
                boolean unused = a.this.j = true;
            }
        }

        public void c() {
            if (a.this.a != null) {
                a.this.a.a();
                boolean unused = a.this.j = true;
            }
        }
    }

    public class d extends com.mbridge.msdk.widget.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f6095b;
        final /* synthetic */ List c;

        public d(Map map, List list) {
            this.f6095b = map;
            this.c = list;
        }

        public void a(View view) {
            if (!a.this.c) {
                boolean unused = a.this.c = true;
                a.this.a(this.f6095b, (List<CampaignEx>) this.c, 0);
            }
        }
    }

    public class e extends com.mbridge.msdk.widget.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f6096b;
        final /* synthetic */ List c;

        public e(Map map, List list) {
            this.f6096b = map;
            this.c = list;
        }

        public void a(View view) {
            if (!a.this.c) {
                boolean unused = a.this.c = true;
                a.this.a(this.f6096b, (List<CampaignEx>) this.c, 1);
            }
        }
    }

    public class f implements AdapterView.OnItemClickListener {
        final /* synthetic */ Map a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f6097b;

        public f(Map map, List list) {
            this.a = map;
            this.f6097b = list;
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            a.this.a(this.a, (List<CampaignEx>) this.f6097b, i);
        }
    }

    public class g implements AdapterView.OnItemClickListener {
        final /* synthetic */ Map a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f6098b;

        public g(Map map, List list) {
            this.a = map;
            this.f6098b = list;
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            a.this.a(this.a, (List<CampaignEx>) this.f6098b, i);
        }
    }

    public class h implements View.OnClickListener {
        final /* synthetic */ Map a;

        public h(Map map) {
            this.a = map;
        }

        public void onClick(View view) {
            a.this.a(this.a);
        }
    }

    public class i implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ImageView f6100b;

        /* renamed from: com.mbridge.msdk.video.dynview.wrapper.a$i$a  reason: collision with other inner class name */
        public class C0252a implements Runnable {
            final /* synthetic */ Bitmap a;

            /* renamed from: com.mbridge.msdk.video.dynview.wrapper.a$i$a$a  reason: collision with other inner class name */
            public class C0253a implements Runnable {
                final /* synthetic */ Bitmap a;

                public C0253a(Bitmap bitmap) {
                    this.a = bitmap;
                }

                public void run() {
                    i.this.f6100b.setImageBitmap(this.a);
                }
            }

            public C0252a(Bitmap bitmap) {
                this.a = bitmap;
            }

            public void run() {
                try {
                    i.this.f6100b.post(new C0253a(y.a(this.a, 10)));
                } catch (Exception e) {
                    o0.b("DataEnergizeWrapper", e.getMessage());
                }
            }
        }

        public i(int i, ImageView imageView) {
            this.a = i;
            this.f6100b = imageView;
        }

        public void onFailedLoad(String str, String str2) {
            try {
                int a2 = g0.a(this.f6100b.getContext(), "mbridge_icon_play_bg", "drawable");
                this.f6100b.setBackgroundColor(Color.parseColor(a.this.f));
                this.f6100b.setImageResource(a2);
                this.f6100b.setScaleType(ImageView.ScaleType.CENTER);
            } catch (Exception e) {
                o0.a("DataEnergizeWrapper", e.getMessage());
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                int a2 = g0.a(this.f6100b.getContext(), "mbridge_icon_play_bg", "drawable");
                this.f6100b.setBackgroundColor(Color.parseColor(a.this.f));
                this.f6100b.setImageResource(a2);
                this.f6100b.setScaleType(ImageView.ScaleType.CENTER);
                return;
            }
            int i = this.a;
            if (i == 501 || i == 802) {
                com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new C0252a(bitmap));
                return;
            }
            this.f6100b.setImageBitmap(bitmap);
        }
    }

    public class j implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ ImageView a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6103b;
        final /* synthetic */ com.mbridge.msdk.video.dynview.c c;
        final /* synthetic */ View d;

        public j(ImageView imageView, String str, com.mbridge.msdk.video.dynview.c cVar, View view) {
            this.a = imageView;
            this.f6103b = str;
            this.c = cVar;
            this.d = view;
        }

        public void onFailedLoad(String str, String str2) {
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            ImageView imageView;
            if (bitmap != null && !bitmap.isRecycled() && (imageView = this.a) != null) {
                imageView.setImageBitmap(bitmap);
                if (a.this.f6093b != null) {
                    a.this.f6093b.put(SameMD5.getMD5(this.f6103b), bitmap);
                    a.this.a(this.c, this.d);
                }
            }
        }
    }

    public class k extends com.mbridge.msdk.widget.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f6104b;
        final /* synthetic */ Map c;

        public k(CampaignEx campaignEx, Map map) {
            this.f6104b = campaignEx;
            this.c = map;
        }

        public void a(View view) {
            if (!a.this.c) {
                boolean unused = a.this.c = true;
                this.f6104b.setShowType(com.mbridge.msdk.foundation.same.report.metrics.a.d);
                a.this.b(this.c);
            }
        }
    }

    public void c(com.mbridge.msdk.video.dynview.c cVar, View view, Map map, com.mbridge.msdk.video.dynview.listener.e eVar) {
        try {
            if (this.f6093b == null) {
                this.f6093b = new HashMap();
            }
            List<CampaignEx> b2 = cVar.b();
            if (view.getContext() == null) {
                eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_CONTEXT);
                return;
            }
            if (map != null && map.containsKey("is_dy_success")) {
                m = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            for (CampaignEx next : b2) {
                if (next != null) {
                    next.setECTemplateRenderSucc(m);
                }
            }
            ListView listView = (ListView) view.findViewById(a(m, "mbridge_order_view_lv"));
            GridView gridView = (GridView) view.findViewById(a(m, "mbridge_order_view_h_lv"));
            ImageView imageView = (ImageView) view.findViewById(a(m, "mbridge_order_view_iv_close"));
            com.mbridge.msdk.video.dynview.ordercamp.adapter.a aVar = new com.mbridge.msdk.video.dynview.ordercamp.adapter.a(b2);
            if (cVar.h() == 1) {
                if (listView != null) {
                    a(listView, cVar);
                    listView.setAdapter(aVar);
                    listView.setOnItemClickListener(new f(map, b2));
                }
            } else if (gridView != null) {
                int m2 = (int) cVar.m();
                int size = m2 / b2.size();
                int i2 = size / 9;
                int i3 = i2 / 2;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gridView.getLayoutParams();
                layoutParams.width = m2 - (i2 * 2);
                gridView.setLayoutParams(layoutParams);
                gridView.setColumnWidth((size - i2) - (i3 / 2));
                gridView.setHorizontalSpacing(i3);
                gridView.setStretchMode(0);
                gridView.setNumColumns(b2.size());
                gridView.setAdapter(aVar);
                gridView.setOnItemClickListener(new g(map, b2));
            }
            if (imageView != null) {
                imageView.setOnClickListener(new h(map));
            }
            if (eVar != null) {
                eVar.a(view, (List<View>) null);
            }
        } catch (Exception unused) {
            if (eVar != null) {
                eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
            }
        }
    }

    public class b implements com.mbridge.msdk.foundation.feedback.a {
        public b() {
        }

        public void a() {
            if (a.this.a != null) {
                a.this.a.a();
                boolean unused = a.this.j = true;
            }
        }

        public void close() {
            if (a.this.j && a.this.a != null) {
                a.this.a.a((long) (a.this.k * 1000), a.this.i);
                boolean unused = a.this.j = false;
            }
        }

        public void a(String str) {
            if (a.this.j && a.this.a != null) {
                a.this.a.a((long) (a.this.k * 1000), a.this.i);
                boolean unused = a.this.j = false;
            }
        }
    }

    public void b(com.mbridge.msdk.video.dynview.c cVar, View view, Map map, com.mbridge.msdk.video.dynview.listener.e eVar) {
        View view2 = view;
        Map map2 = map;
        com.mbridge.msdk.video.dynview.listener.e eVar2 = eVar;
        if (eVar2 != null) {
            if (cVar == null) {
                eVar2.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
                return;
            }
            if (map2 != null && map2.containsKey("is_dy_success")) {
                m = ((Boolean) map2.get("is_dy_success")).booleanValue();
            }
            boolean z = m;
            LinearLayout linearLayout = z ? (LinearLayout) view2.findViewById(a(z, "mbridge_reward_heat_mllv")) : null;
            ImageView imageView = (ImageView) view2.findViewById(a(m, "mbridge_reward_icon_riv"));
            TextView textView = (TextView) view2.findViewById(a(m, "mbridge_reward_title_tv"));
            LinearLayout linearLayout2 = (LinearLayout) view2.findViewById(a(m, "mbridge_reward_stars_mllv"));
            TextView textView2 = (TextView) view2.findViewById(a(m, "mbridge_reward_click_tv"));
            ImageView imageView2 = (ImageView) view2.findViewById(a(m, "mbridge_videoview_bg"));
            TextView textView3 = (TextView) view2.findViewById(a(m, "mbridge_reward_desc_tv"));
            RelativeLayout relativeLayout = (RelativeLayout) view2.findViewById(a(m, "mbridge_reward_bottom_layout"));
            ArrayList arrayList = new ArrayList();
            List<CampaignEx> b2 = cVar.b();
            if (b2 == null || b2.size() <= 0) {
                eVar2.a(com.mbridge.msdk.video.dynview.error.a.CAMPAIGNEX_IS_NULL);
                return;
            }
            CampaignEx campaignEx = b2.get(0);
            if (campaignEx != null) {
                if (imageView != null) {
                    if (!m) {
                        ((RoundImageView) imageView).setBorderRadius(10);
                    } else if (imageView instanceof MBCusRoundImageView) {
                        ((MBCusRoundImageView) imageView).setCustomBorder(30, 30, 30, 30, 10, -1);
                    }
                    a(campaignEx.getIconUrl(), imageView);
                }
                if (textView != null) {
                    textView.setText(campaignEx.getAppName());
                }
                if (textView3 != null) {
                    textView3.setText(campaignEx.getAppDesc());
                }
                if (linearLayout2 != null) {
                    double rating = campaignEx.getRating();
                    if (rating <= 0.0d) {
                        rating = 5.0d;
                    }
                    if (m) {
                        if (linearLayout2 instanceof MBStarLevelLayoutView) {
                            MBStarLevelLayoutView mBStarLevelLayoutView = (MBStarLevelLayoutView) linearLayout2;
                            mBStarLevelLayoutView.setRating((int) rating);
                            mBStarLevelLayoutView.setOrientation(0);
                        }
                        if (linearLayout instanceof MBHeatLevelLayoutView) {
                            ((MBHeatLevelLayoutView) linearLayout).setHeatCount(campaignEx.getNumberRating());
                        }
                    } else {
                        ((MBridgeLevelLayoutView) linearLayout2).setRatingAndUser(rating, campaignEx.getNumberRating());
                    }
                }
                if (textView2 != null) {
                    textView2.setText(campaignEx.getAdCall());
                }
                int l2 = cVar.l();
                if (l2 == 102 || l2 == 202 || l2 == 302) {
                    if (textView2 != null) {
                        arrayList.add(textView2);
                    }
                } else if (l2 == 802) {
                    if (imageView != null) {
                        arrayList.add(imageView);
                    }
                    if (textView2 != null) {
                        arrayList.add(textView2);
                    }
                    a(imageView2, campaignEx.getImageUrl(), l2);
                } else if (l2 != 902) {
                    if (l2 != 904) {
                        if (l2 == 5002010) {
                            if (!cVar.p() || relativeLayout == null || relativeLayout.getVisibility() != 0) {
                                if (imageView != null) {
                                    arrayList.add(imageView);
                                }
                                if (textView2 != null) {
                                    arrayList.add(textView2);
                                }
                            } else {
                                arrayList.add(relativeLayout);
                            }
                        }
                    } else if (cVar.p()) {
                        arrayList.add(view2);
                    }
                } else if (TextUtils.isEmpty(cVar.n()) || !cVar.n().equals("dsp") || !TextUtils.isEmpty(campaignEx.getClickURL())) {
                    arrayList.add(view2);
                }
                eVar2.a(view2, arrayList);
                return;
            }
            eVar2.a(com.mbridge.msdk.video.dynview.error.a.CAMPAIGNEX_IS_NULL);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x020e  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x023a  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x02c9  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x02ce  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x02dc  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x02e7  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0305  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0337  */
    /* JADX WARNING: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.mbridge.msdk.video.dynview.c r35, android.view.View r36, java.util.Map r37, com.mbridge.msdk.video.dynview.listener.e r38) {
        /*
            r34 = this;
            r7 = r34
            r8 = r35
            r9 = r36
            r5 = r37
            r10 = r38
            java.util.Map<java.lang.String, android.graphics.Bitmap> r0 = r7.f6093b
            if (r0 != 0) goto L_0x0015
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r7.f6093b = r0
        L_0x0015:
            java.util.List r0 = r35.b()
            if (r9 != 0) goto L_0x0021
            com.mbridge.msdk.video.dynview.error.a r0 = com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_ROOTVIEW
            r10.a(r0)
            return
        L_0x0021:
            android.content.Context r11 = r36.getContext()
            if (r11 != 0) goto L_0x002d
            com.mbridge.msdk.video.dynview.error.a r0 = com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_CONTEXT
            r10.a(r0)
            return
        L_0x002d:
            r12 = 1
            r1 = 0
            if (r0 == 0) goto L_0x004f
            int r2 = r0.size()
            if (r2 <= r12) goto L_0x004f
            java.lang.Object r2 = r0.get(r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2
            int r3 = com.mbridge.msdk.foundation.same.report.metrics.a.a
            r2.setShowIndex(r3)
            java.lang.Object r3 = r0.get(r12)
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = (com.mbridge.msdk.foundation.entity.CampaignEx) r3
            int r4 = com.mbridge.msdk.foundation.same.report.metrics.a.f5606b
            r3.setShowIndex(r4)
            r6 = r2
            goto L_0x0051
        L_0x004f:
            r3 = 0
            r6 = 0
        L_0x0051:
            if (r6 != 0) goto L_0x005b
            if (r10 == 0) goto L_0x005b
            com.mbridge.msdk.video.dynview.error.a r0 = com.mbridge.msdk.video.dynview.error.a.CAMPAIGNEX_IS_NULL
            r10.a(r0)
            return
        L_0x005b:
            if (r3 != 0) goto L_0x0065
            if (r10 == 0) goto L_0x0065
            com.mbridge.msdk.video.dynview.error.a r0 = com.mbridge.msdk.video.dynview.error.a.CAMPAIGNEX_IS_NULL
            r10.a(r0)
            return
        L_0x0065:
            if (r5 == 0) goto L_0x007b
            java.lang.String r2 = "is_dy_success"
            boolean r4 = r5.containsKey(r2)
            if (r4 == 0) goto L_0x007b
            java.lang.Object r2 = r5.get(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            m = r2
        L_0x007b:
            boolean r2 = m
            java.lang.String r4 = "mbridge_top_item_rl"
            int r2 = r7.a((boolean) r2, (java.lang.String) r4)
            android.view.View r2 = r9.findViewById(r2)
            android.widget.RelativeLayout r2 = (android.widget.RelativeLayout) r2
            boolean r4 = m
            java.lang.String r14 = "mbridge_top_iv"
            int r4 = r7.a((boolean) r4, (java.lang.String) r14)
            android.view.View r4 = r9.findViewById(r4)
            com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView r4 = (com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView) r4
            boolean r14 = m
            java.lang.String r15 = "mbridge_top_ration"
            int r14 = r7.a((boolean) r14, (java.lang.String) r15)
            android.view.View r14 = r9.findViewById(r14)
            r15 = r14
            com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView r15 = (com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView) r15
            boolean r14 = m
            java.lang.String r13 = "mbridge_top_title_tv"
            int r13 = r7.a((boolean) r14, (java.lang.String) r13)
            android.view.View r13 = r9.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            boolean r14 = m
            java.lang.String r1 = "mbridge_bottom_item_rl"
            int r1 = r7.a((boolean) r14, (java.lang.String) r1)
            android.view.View r1 = r9.findViewById(r1)
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            boolean r14 = m
            java.lang.String r12 = "mbridge_bottom_ration"
            int r12 = r7.a((boolean) r14, (java.lang.String) r12)
            android.view.View r12 = r9.findViewById(r12)
            com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView r12 = (com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView) r12
            boolean r14 = m
            r16 = r15
            java.lang.String r15 = "mbridge_bottom_iv"
            int r14 = r7.a((boolean) r14, (java.lang.String) r15)
            android.view.View r14 = r9.findViewById(r14)
            r15 = r14
            com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView r15 = (com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView) r15
            boolean r14 = m
            r17 = r15
            java.lang.String r15 = "mbridge_bottom_icon_iv"
            java.lang.String r10 = "mbridge_top_icon_iv"
            if (r14 == 0) goto L_0x0108
            int r10 = r7.a((boolean) r14, (java.lang.String) r10)
            android.view.View r10 = r9.findViewById(r10)
            com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView r10 = (com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView) r10
            boolean r14 = m
            int r14 = r7.a((boolean) r14, (java.lang.String) r15)
            android.view.View r14 = r9.findViewById(r14)
            com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView r14 = (com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView) r14
            r15 = r10
            r28 = r14
            r10 = 0
            r18 = 0
            goto L_0x0123
        L_0x0108:
            int r10 = r7.a((boolean) r14, (java.lang.String) r10)
            android.view.View r10 = r9.findViewById(r10)
            com.mbridge.msdk.videocommon.view.RoundImageView r10 = (com.mbridge.msdk.videocommon.view.RoundImageView) r10
            boolean r14 = m
            int r14 = r7.a((boolean) r14, (java.lang.String) r15)
            android.view.View r14 = r9.findViewById(r14)
            com.mbridge.msdk.videocommon.view.RoundImageView r14 = (com.mbridge.msdk.videocommon.view.RoundImageView) r14
            r18 = r14
            r15 = 0
            r28 = 0
        L_0x0123:
            boolean r14 = m
            r19 = r15
            java.lang.String r15 = "mbridge_bottom_title_tv"
            int r14 = r7.a((boolean) r14, (java.lang.String) r15)
            android.view.View r14 = r9.findViewById(r14)
            r15 = r14
            android.widget.TextView r15 = (android.widget.TextView) r15
            boolean r14 = m
            r20 = r15
            java.lang.String r15 = "mbridge_reward_choice_one_like_iv"
            int r14 = r7.a((boolean) r14, (java.lang.String) r15)
            android.view.View r14 = r9.findViewById(r14)
            r15 = r14
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            if (r2 == 0) goto L_0x014f
            com.mbridge.msdk.video.dynview.wrapper.a$d r14 = new com.mbridge.msdk.video.dynview.wrapper.a$d
            r14.<init>(r5, r0)
            r2.setOnClickListener(r14)
        L_0x014f:
            r14 = 1055286886(0x3ee66666, float:0.45)
            if (r4 == 0) goto L_0x01f1
            r21 = 10
            r22 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r23 = 20
            r24 = 20
            r25 = 0
            r26 = 0
            r2 = r14
            r29 = r18
            r14 = r4
            r30 = r11
            r31 = r12
            r33 = r15
            r2 = r16
            r11 = r17
            r12 = r19
            r32 = r20
            r15 = r23
            r16 = r24
            r17 = r25
            r18 = r26
            r19 = r21
            r20 = r22
            r14.setCustomBorder(r15, r16, r17, r18, r19, r20)
            java.lang.String r14 = r6.getImageUrl()
            r7.a((java.lang.String) r14, (android.widget.ImageView) r4, (com.mbridge.msdk.video.dynview.c) r8, (android.view.View) r9)
            if (r2 == 0) goto L_0x01d5
            boolean r4 = r6.getCanStart2C1Anim()
            if (r4 == 0) goto L_0x01e4
            java.lang.String r4 = r6.getIconUrl()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x01d7
            android.widget.ImageView r4 = new android.widget.ImageView
            android.content.Context r14 = r35.c()
            r4.<init>(r14)
            android.widget.FrameLayout$LayoutParams r14 = new android.widget.FrameLayout$LayoutParams
            android.content.Context r15 = r35.c()
            r8 = 1128792064(0x43480000, float:200.0)
            int r15 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r15, (float) r8)
            r8 = -1
            r14.<init>(r8, r15)
            r4.setLayoutParams(r14)
            android.widget.ImageView$ScaleType r8 = android.widget.ImageView.ScaleType.CENTER_CROP
            r4.setScaleType(r8)
            r2.addView(r4)
            java.lang.String r8 = r6.getIconUrl()
            r7.a((java.lang.String) r8, (android.widget.ImageView) r4)
            r4 = 1055286886(0x3ee66666, float:0.45)
            r2.setWidthRatio(r4)
            r4 = 1063675494(0x3f666666, float:0.9)
            r2.setHeightRatio(r4)
            r4 = 1
            r2.setAutoscroll(r4)
        L_0x01d5:
            r8 = 0
            goto L_0x0200
        L_0x01d7:
            r4 = 1065353216(0x3f800000, float:1.0)
            r2.setWidthRatio(r4)
            r2.setHeightRatio(r4)
            r8 = 0
            r2.setAutoscroll(r8)
            goto L_0x0200
        L_0x01e4:
            r4 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r2.setWidthRatio(r4)
            r2.setHeightRatio(r4)
            r2.setAutoscroll(r8)
            goto L_0x0200
        L_0x01f1:
            r30 = r11
            r31 = r12
            r33 = r15
            r11 = r17
            r29 = r18
            r12 = r19
            r32 = r20
            goto L_0x01d5
        L_0x0200:
            if (r10 == 0) goto L_0x020c
            r10.setType(r8)
            java.lang.String r2 = r6.getIconUrl()
            r7.a((java.lang.String) r2, (android.widget.ImageView) r10)
        L_0x020c:
            if (r12 == 0) goto L_0x0215
            java.lang.String r2 = r6.getIconUrl()
            r7.a((java.lang.String) r2, (android.widget.ImageView) r12)
        L_0x0215:
            if (r13 == 0) goto L_0x022e
            java.lang.String r2 = r6.getAppName()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x0229
            java.lang.String r2 = r6.getAppName()
            r13.setText(r2)
            goto L_0x022e
        L_0x0229:
            r2 = 8
            r13.setVisibility(r2)
        L_0x022e:
            if (r1 == 0) goto L_0x0238
            com.mbridge.msdk.video.dynview.wrapper.a$e r2 = new com.mbridge.msdk.video.dynview.wrapper.a$e
            r2.<init>(r5, r0)
            r1.setOnClickListener(r2)
        L_0x0238:
            if (r11 == 0) goto L_0x02c9
            r26 = 10
            r27 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r22 = 20
            r23 = 20
            r24 = 0
            r25 = 0
            r21 = r11
            r21.setCustomBorder(r22, r23, r24, r25, r26, r27)
            java.lang.String r0 = r3.getImageUrl()
            r8 = r35
            r7.a((java.lang.String) r0, (android.widget.ImageView) r11, (com.mbridge.msdk.video.dynview.c) r8, (android.view.View) r9)
            if (r31 == 0) goto L_0x02c7
            boolean r0 = r3.getCanStart2C1Anim()
            if (r0 == 0) goto L_0x02b8
            java.lang.String r0 = r3.getIconUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x02a7
            android.widget.ImageView r0 = new android.widget.ImageView
            android.content.Context r1 = r35.c()
            r0.<init>(r1)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            android.content.Context r2 = r35.c()
            r4 = 1128792064(0x43480000, float:200.0)
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r2, (float) r4)
            r4 = -1
            r1.<init>(r4, r2)
            r0.setLayoutParams(r1)
            android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP
            r0.setScaleType(r1)
            r12 = r31
            r12.addView(r0)
            java.lang.String r1 = r3.getIconUrl()
            r7.a((java.lang.String) r1, (android.widget.ImageView) r0)
            r0 = 1055286886(0x3ee66666, float:0.45)
            r12.setWidthRatio(r0)
            r0 = 1063675494(0x3f666666, float:0.9)
            r12.setHeightRatio(r0)
            r0 = 1
            r12.setAutoscroll(r0)
            r14 = r29
            r1 = 0
            goto L_0x02cc
        L_0x02a7:
            r12 = r31
            r0 = 1065353216(0x3f800000, float:1.0)
            r12.setWidthRatio(r0)
            r12.setHeightRatio(r0)
            r1 = 0
            r12.setAutoscroll(r1)
        L_0x02b5:
            r14 = r29
            goto L_0x02cc
        L_0x02b8:
            r12 = r31
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            r12.setWidthRatio(r0)
            r12.setHeightRatio(r0)
            r12.setAutoscroll(r1)
            goto L_0x02b5
        L_0x02c7:
            r1 = 0
            goto L_0x02b5
        L_0x02c9:
            r8 = r35
            goto L_0x02c7
        L_0x02cc:
            if (r14 == 0) goto L_0x02d8
            r14.setType(r1)
            java.lang.String r0 = r3.getIconUrl()
            r7.a((java.lang.String) r0, (android.widget.ImageView) r14)
        L_0x02d8:
            r14 = r28
            if (r14 == 0) goto L_0x02e3
            java.lang.String r0 = r3.getIconUrl()
            r7.a((java.lang.String) r0, (android.widget.ImageView) r14)
        L_0x02e3:
            r14 = r32
            if (r14 == 0) goto L_0x02ee
            java.lang.String r0 = r3.getAppName()
            r14.setText(r0)
        L_0x02ee:
            java.lang.String r1 = r6.getCMPTEntryUrl()
            int r4 = r35.h()
            r0 = r34
            r2 = r30
            r3 = r36
            r5 = r37
            r0.a(r1, r2, r3, r4, r5, r6)
            r14 = r33
            if (r14 == 0) goto L_0x031f
            int r0 = r35.h()
            java.lang.String r1 = "drawable"
            r2 = 1
            if (r0 != r2) goto L_0x0322
            r0 = r30
            java.lang.String r2 = com.mbridge.msdk.video.dynview.util.a.a((android.content.Context) r0, (int) r2)
            android.content.Context r0 = r0.getApplicationContext()
            int r0 = com.mbridge.msdk.foundation.tools.g0.a(r0, r2, r1)
            r14.setImageResource(r0)
        L_0x031f:
            r0 = r38
            goto L_0x0335
        L_0x0322:
            r0 = r30
            r2 = 2
            java.lang.String r2 = com.mbridge.msdk.video.dynview.util.a.a((android.content.Context) r0, (int) r2)
            android.content.Context r0 = r0.getApplicationContext()
            int r0 = com.mbridge.msdk.foundation.tools.g0.a(r0, r2, r1)
            r14.setImageResource(r0)
            goto L_0x031f
        L_0x0335:
            if (r0 == 0) goto L_0x033b
            r1 = 0
            r0.a(r9, r1)
        L_0x033b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.wrapper.a.a(com.mbridge.msdk.video.dynview.c, android.view.View, java.util.Map, com.mbridge.msdk.video.dynview.listener.e):void");
    }

    /* access modifiers changed from: private */
    public void b(Map map) {
        if (map != null) {
            try {
                if (map.containsKey("choice_one_callback") && (map.get("choice_one_callback") instanceof com.mbridge.msdk.video.dynview.listener.d)) {
                    ((com.mbridge.msdk.video.dynview.listener.d) map.get("choice_one_callback")).a();
                    b();
                }
            } catch (Exception e2) {
                o0.b("DataEnergizeWrapper", e2.getMessage());
            }
        }
    }

    private void b(com.mbridge.msdk.video.dynview.c cVar, View view) {
        a.b a2 = com.mbridge.msdk.video.dynview.shape.a.a();
        a2.a(cVar.h()).a(true);
        if (cVar.h() != 2) {
            a2.b(cVar.m()).a(cVar.k());
        } else if (cVar.m() > cVar.k()) {
            a2.b(cVar.m()).a(cVar.k());
        } else {
            a2.b(cVar.k()).a(cVar.m());
        }
        if (view.getBackground() == null) {
            view.setBackground(a2.a());
        }
    }

    private void b() {
        com.mbridge.msdk.video.dynview.util.draw.a.a().b();
        com.mbridge.msdk.video.dynview.util.time.b bVar = this.a;
        if (bVar != null) {
            bVar.a();
            this.a = null;
        }
        com.mbridge.msdk.video.dynview.energize.a.a().a = null;
        if (this.l != null) {
            this.l = null;
        }
        Map<String, Bitmap> map = this.f6093b;
        if (map != null) {
            if (map.entrySet() != null) {
                try {
                    Iterator<Map.Entry<String, Bitmap>> it2 = this.f6093b.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry next = it2.next();
                        if (!(next == null || next.getValue() == null || ((Bitmap) next.getValue()).isRecycled())) {
                            ((Bitmap) next.getValue()).recycle();
                        }
                        it2.remove();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.f6093b.clear();
        }
    }

    public void a(com.mbridge.msdk.video.dynview.c cVar, View view, com.mbridge.msdk.video.dynview.listener.e eVar) {
        if (eVar != null) {
            if (cVar == null) {
                eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
                return;
            }
            try {
                ImageView imageView = (ImageView) view.findViewById(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_iv_adbanner_bg", "id"));
                if (imageView != null) {
                    imageView.setBackgroundColor(Color.parseColor(this.g));
                }
                ImageView imageView2 = (ImageView) view.findViewById(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_iv_adbanner", "id"));
                if (imageView2 != null) {
                    imageView2.setBackgroundColor(Color.parseColor(this.g));
                }
                eVar.a(view, new ArrayList());
            } catch (Exception e2) {
                o0.a("DataEnergizeWrapper", e2.getMessage());
                eVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
            }
        }
    }

    private void a(String str, ImageView imageView) {
        if (!TextUtils.isEmpty(str) && imageView != null) {
            a(imageView, str, -1);
        }
    }

    private void a(ImageView imageView, String str, int i2) {
        if (!TextUtils.isEmpty(str) && imageView != null) {
            com.mbridge.msdk.foundation.same.image.b.a(imageView.getContext()).a(str, new i(i2, imageView));
        }
    }

    private void a(String str, ImageView imageView, com.mbridge.msdk.video.dynview.c cVar, View view) {
        com.mbridge.msdk.foundation.same.image.b.a(imageView.getContext()).a(str, new j(imageView, str, cVar, view));
        try {
            Bitmap a2 = a();
            if (a2 != null && !a2.isRecycled()) {
                b(cVar, view);
            }
        } catch (Exception e2) {
            o0.b("DataEnergizeWrapper", e2.getMessage());
        }
    }

    private void a(String str, Context context, View view, int i2, Map map, CampaignEx campaignEx) {
        String a2 = z0.a(str, "cltp");
        String a3 = z0.a(str, "xt");
        long parseLong = !TextUtils.isEmpty(a2) ? Long.parseLong(a2) : 0;
        if (parseLong != 0) {
            if (map != null && map.containsKey("is_dy_success")) {
                m = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            TextView textView = (TextView) view.findViewById(a(m, "mbridge_choice_one_countdown_tv"));
            if (textView != null) {
                textView.setTextSize(11.0f);
                textView.setTextColor(Color.parseColor(this.d));
                String str2 = this.e;
                com.mbridge.msdk.video.dynview.util.drawable.a.a(textView, 1, 12, str2, str2);
                textView.setVisibility(0);
                textView.setOnClickListener(new k(campaignEx, map));
                this.i = new C0251a(textView, a3, campaignEx, map);
                com.mbridge.msdk.video.dynview.util.time.b a4 = new com.mbridge.msdk.video.dynview.util.time.b().b(parseLong * 1000).a(1000).a(this.i);
                this.a = a4;
                a4.c();
            }
            ImageView imageView = (ImageView) view.findViewById(a(m, "mbridge_iv_link"));
            if (campaignEx != null) {
                if (campaignEx.getAdchoice() != null) {
                    campaignEx.getAdchoice().g("");
                }
                t0.a(4, imageView, campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), false, new b());
            }
        }
    }

    private void a(ListView listView, com.mbridge.msdk.video.dynview.c cVar) {
        if (listView != null && cVar != null) {
            try {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) listView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -1;
                    int a2 = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 10.0f);
                    int k2 = (int) ((cVar.k() - ((float) t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 720.0f))) / 2.0f);
                    layoutParams.setMargins(a2, k2, a2, k2);
                    listView.setLayoutParams(layoutParams);
                }
            } catch (Exception e2) {
                o0.b("DataEnergizeWrapper", e2.getMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(Map map, List<CampaignEx> list, int i2) {
        if (map != null && list != null && list.size() > 1) {
            if (map.containsKey("choice_one_callback") && (map.get("choice_one_callback") instanceof com.mbridge.msdk.video.dynview.listener.d)) {
                com.mbridge.msdk.video.dynview.listener.d dVar = (com.mbridge.msdk.video.dynview.listener.d) map.get("choice_one_callback");
                if (dVar != null) {
                    dVar.a(list.get(i2));
                    try {
                        CampaignEx campaignEx = list.get(i2);
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("click", "0");
                        eVar.a("time", Long.valueOf(this.h));
                        eVar.a("choose_cid", campaignEx.getId());
                        eVar.a(d9.h.L, Integer.valueOf(i2));
                        eVar.a("type", "choseFromTwoSelect");
                        com.mbridge.msdk.video.module.report.a.a("2000103", campaignEx, eVar);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                        }
                    }
                }
                b();
            } else if (map.containsKey("order_view_callback") && (map.get("order_view_callback") instanceof com.mbridge.msdk.video.dynview.listener.c)) {
                com.mbridge.msdk.video.dynview.listener.c cVar = (com.mbridge.msdk.video.dynview.listener.c) map.get("order_view_callback");
                if (cVar != null) {
                    cVar.a(list.get(i2), i2);
                }
                b();
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(Map map) {
        if (map != null) {
            try {
                if (map.containsKey("order_view_callback") && (map.get("order_view_callback") instanceof com.mbridge.msdk.video.dynview.listener.c)) {
                    ((com.mbridge.msdk.video.dynview.listener.c) map.get("order_view_callback")).close();
                    b();
                }
            } catch (Exception e2) {
                o0.b("DataEnergizeWrapper", e2.getMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.video.dynview.c cVar, View view) {
        Map<String, Bitmap> map = this.f6093b;
        if (map != null && map.size() > 1) {
            new com.mbridge.msdk.video.dynview.ui.b().a(this.f6093b, cVar, view);
        }
    }

    private int a(boolean z, String str) {
        if (!z) {
            return g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, "id");
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                return str.hashCode();
            }
            return -1;
        } catch (Exception e2) {
            o0.b("DataEnergizeWrapper", e2.getMessage());
            return -1;
        }
    }

    private Bitmap a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_4444);
            bitmap.eraseColor(Color.parseColor(this.g));
            return bitmap;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return bitmap;
            }
            e2.printStackTrace();
            return bitmap;
        }
    }
}
