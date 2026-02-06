package com.mbridge.msdk.video.dynview.moffer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.video.dynview.endcard.expose.OnItemExposeListener;
import com.mbridge.msdk.video.dynview.widget.MBridgeRelativeLayout;
import com.mbridge.msdk.video.dynview.widget.ObservableScrollView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class MOfferModel implements NoProGuard {
    private static final String MOF_LOAD_RESULT_CODE_OFFER_LESS_THAN_5 = "12930014";
    private static final String MOF_LOAD_RESULT_FAILED = "2";
    private static final String MOF_LOAD_RESULT_SUCCESS = "1";
    private static final String TAG = "MOfferModel";
    private final String AD_NUM = "ad_num";
    private final String API_VERSION = "api_version";
    private final String APP_ID = "app_id";
    private final String CATEGORY = "category";
    private final String COUNTRY_CODE = "country_code";
    private final String CRT_CID = "crt_cid";
    private final String CRT_RID = "crt_rid";
    private final String DEFAULT_PATH_V3 = "/openapi/ad/v3";
    private final int DO_ACTION_IMPRESSION = 0;
    private final int DO_ACTION_ONLY_IMPRESSION = 1;
    private final String DY_VIEW = "dy_view";
    private final String E = "e";
    private final String EC_ID = "ecid";
    private final String H5_T = "h5_t";
    private final String H5_TYPE = "h5_type";
    private final String HTTP_REQ = "http_req";
    private final String I_FMD5 = "i_fmd5";
    private final String K = CampaignEx.JSON_KEY_AD_K;
    private final String MCC = "mcc";
    private final String MNC = "mnc";
    private final String MOF = "mof";
    private final String MOF_CALLBACK_DATE = "mcd";
    private final String MOF_DATA = "mof_data";
    private final String MOF_DOMAIN = "mof_domain";
    private final String MOF_PARENT_ID = "mof_parent_id";
    private final String MOF_T = "mof_t";
    private final String MOF_TEST_UID = "mof_testuid";
    private final String MOF_TYPE = "mof_type";
    private final String MOF_UID = "mof_uid";
    private final String MOF_VER = "mof_ver";
    private final String MORE_OFFER_CLICK = "more offer click";
    private final String MORE_OFFER_DEFAULT_APP_ID = "92762";
    private final String MORE_OFFER_DEFAULT_APP_KEY = "936dcbdd57fe235fd7cf61c2e93da3c4";
    private final String MORE_OFFER_DEFAULT_UNIT_ID = "117361";
    private final String MORE_OFFER_LOAD_FAILED = "more offer load failed";
    private final String MORE_OFFER_LOAD_SUCCESS = "more offer load success";
    private final String MORE_OFFER_SHOW = "more offer show";
    private final String MORE_OFFER_SHOW_FAILED = "more offer show fail";
    private final String OFFER_ID = "offer_id";
    private final String OFF_SET = "offset";
    private final String ONE_ID = "oneId";
    private final String ONLY_IMPRESSION = "only_impression";
    private final String PARENT_AD_TYPE = "parent_ad_type";
    private final String PARENT_EXCHANGE = "parent_exchange";
    private final String PARENT_ID = "parent_id";
    private final String PARENT_TEMPLATE_ID = "parent_template_id";
    private final String PARENT_UNIT = "parent_unit";
    private final String PING_MODE = "ping_mode";
    private final String RV_TID = "rv_tid";
    private final String R_ID = "r_id";
    private final String SIGN = "sign";
    private final String TNUM = "tnum";
    private final String TP_LGP = "tplgp";
    private final String UC_PARENT_UNIT = "uc_parent_unit";
    private final String UNIT_ID = MBridgeConstans.PROPERTIES_UNIT_ID;
    private final String VALUE_AD_NUM = "20";
    private final String VALUE_API_VERSION = "2.3";
    private final String VALUE_CATEGORY = "0";
    private final String VALUE_COUNTRY_CODE = "CN";
    private final String VALUE_DEFAULT_VIDEO_TEMP_ID = "404";
    private final String VALUE_H5_TYPE = "1";
    private final String VALUE_HTTP_REQ = "2";
    private final String VALUE_MOF = "1";
    private final String VALUE_MOF_TYPE = "1";
    private final String VALUE_MOF_VER = "1";
    private final String VALUE_OFF_SET = "0";
    private final String VALUE_ONLY_IMPRESSION = "1";
    private final String VALUE_PING_MODE = "1";
    private final String VALUE_TNUM = "20";
    private final String V_FMD5 = "v_fmd5";
    /* access modifiers changed from: private */
    public int admf;
    /* access modifiers changed from: private */
    public int admftm;
    /* access modifiers changed from: private */
    public int bitmapSuccessCount = 0;
    /* access modifiers changed from: private */
    public List<Integer> cacheImpressionReportList;
    /* access modifiers changed from: private */
    public List<Integer> cacheOnlyImpressionReportList;
    /* access modifiers changed from: private */
    public volatile boolean hasReportMoreOfferLoad = false;
    /* access modifiers changed from: private */
    public volatile boolean hasReportMoreOfferShow = false;
    /* access modifiers changed from: private */
    public boolean isOnlyImpShow = false;
    /* access modifiers changed from: private */
    public boolean isShowMoreOffer;
    /* access modifiers changed from: private */
    public CampaignUnit mCampaignUnit;
    /* access modifiers changed from: private */
    public Context mContext;
    private int mControlShowSize = 0;
    private int mFromType = 0;
    private boolean mHasReportMofScenes = false;
    private List<Integer> mImpressionId = new ArrayList();
    /* access modifiers changed from: private */
    public boolean mIsRetry = false;
    /* access modifiers changed from: private */
    public LinearLayout mLinearLayout;
    /* access modifiers changed from: private */
    public CampaignEx mMainOfferCampaignEx;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.dynview.listener.g mMoreOfferLayoutListener;
    /* access modifiers changed from: private */
    public c mMoreOfferShowCallBack = new b();
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.module.listener.a mNotifyListener;
    /* access modifiers changed from: private */
    public ObservableScrollView mObservableScrollView;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.net.wrapper.e mParam;
    /* access modifiers changed from: private */
    public String mRid;
    /* access modifiers changed from: private */
    public String mUnitId;
    private OnItemExposeListener onItemExposeListener = new a();
    /* access modifiers changed from: private */
    public MBridgeRelativeLayout viewMofferLayout;

    public class a implements OnItemExposeListener {
        public a() {
        }

        public void onItemViewFirstVisible() {
            if (MOfferModel.this.viewMofferLayout != null && MOfferModel.this.isOnlyImpShow) {
                if (MOfferModel.this.viewMofferLayout.getVisibility() == 0) {
                    try {
                        com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mCampaignUnit, 0, 1, "117361");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    if (MOfferModel.this.cacheOnlyImpressionReportList == null) {
                        List unused = MOfferModel.this.cacheOnlyImpressionReportList = new ArrayList();
                    }
                    MOfferModel.this.cacheOnlyImpressionReportList.add(0);
                }
            }
        }

        public void onItemViewVisible(boolean z, int i) {
            if (MOfferModel.this.viewMofferLayout != null) {
                if (MOfferModel.this.viewMofferLayout.getVisibility() == 0) {
                    if (!MOfferModel.this.hasReportMoreOfferShow) {
                        com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mMainOfferCampaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), "more offer show", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                        boolean unused = MOfferModel.this.hasReportMoreOfferShow = true;
                    }
                    try {
                        com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mCampaignUnit, i, 0, "117361");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    if (MOfferModel.this.cacheImpressionReportList == null) {
                        List unused2 = MOfferModel.this.cacheImpressionReportList = new ArrayList();
                    }
                    if (!MOfferModel.this.cacheImpressionReportList.contains(Integer.valueOf(i))) {
                        MOfferModel.this.cacheImpressionReportList.add(Integer.valueOf(i));
                    }
                }
            }
        }
    }

    public class b implements c {
        public b() {
        }

        public void a(List<View> list) {
            TextView textView;
            if (MOfferModel.this.viewMofferLayout != null && (textView = (TextView) MOfferModel.this.viewMofferLayout.findViewById(MOfferModel.this.findID("mbridge_reward_end_card_like_tv"))) != null) {
                textView.setVisibility(0);
            }
        }
    }

    public class d implements b {
        public d() {
        }

        public void a() {
            try {
                if (MOfferModel.this.cacheImpressionReportList != null) {
                    for (int i = 0; i < MOfferModel.this.cacheImpressionReportList.size(); i++) {
                        if (!MOfferModel.this.hasReportMoreOfferShow) {
                            com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mMainOfferCampaignEx, MOfferModel.this.mContext, "more offer show", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                            boolean unused = MOfferModel.this.hasReportMoreOfferShow = true;
                        }
                        com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mCampaignUnit, ((Integer) MOfferModel.this.cacheImpressionReportList.get(i)).intValue(), 0, "117361");
                    }
                }
                if (!MOfferModel.this.isOnlyImpShow && MOfferModel.this.cacheOnlyImpressionReportList != null) {
                    for (int i2 = 0; i2 < MOfferModel.this.cacheOnlyImpressionReportList.size(); i2++) {
                        com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mCampaignUnit, ((Integer) MOfferModel.this.cacheOnlyImpressionReportList.get(i2)).intValue(), 1, "117361");
                    }
                }
                MOfferModel.this.release();
            } catch (Exception e) {
                o0.b(MOfferModel.TAG, e.getMessage());
            }
        }
    }

    public class e implements d {
        public e() {
        }

        public void a() {
            if (!(MOfferModel.this.viewMofferLayout == null || MOfferModel.this.viewMofferLayout.getVisibility() == 0)) {
                com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mMainOfferCampaignEx, MOfferModel.this.mContext, "more offer show fail", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
            }
            MOfferModel.this.release();
        }
    }

    public class f implements View.OnTouchListener {
        public f() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 1) {
                return false;
            }
            MOfferModel.this.checkViewVisiableState();
            return false;
        }
    }

    public class g implements View.OnClickListener {
        final /* synthetic */ int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f6066b;

        public g(int i, View view) {
            this.a = i;
            this.f6066b = view;
        }

        public void onClick(View view) {
            CampaignEx campaignEx;
            try {
                if (MOfferModel.this.mCampaignUnit != null && MOfferModel.this.mCampaignUnit.ads != null && MOfferModel.this.mCampaignUnit.ads.size() > 0 && (campaignEx = MOfferModel.this.mCampaignUnit.ads.get(this.a)) != null) {
                    if (MOfferModel.this.mNotifyListener != null) {
                        MOfferModel mOfferModel = MOfferModel.this;
                        mOfferModel.callBackClick(mOfferModel.mNotifyListener);
                    }
                    com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mMainOfferCampaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), "more offer click", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                    com.mbridge.msdk.video.dynview.request.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, MOfferModel.this.mUnitId, this.f6066b);
                }
            } catch (Exception e) {
                o0.b(MOfferModel.TAG, e.getMessage());
            }
        }
    }

    public class h implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ RoundImageView a;

        public h(RoundImageView roundImageView) {
            this.a = roundImageView;
        }

        public void onFailedLoad(String str, String str2) {
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (!(this.a == null || bitmap == null || bitmap.isRecycled())) {
                    this.a.setBorderRadius(13);
                    this.a.setImageBitmap(bitmap);
                }
                MOfferModel.access$2208(MOfferModel.this);
                if (!MOfferModel.this.isShowMoreOffer && MOfferModel.this.bitmapSuccessCount >= 5 && MOfferModel.this.mMoreOfferShowCallBack != null) {
                    boolean unused = MOfferModel.this.isShowMoreOffer = true;
                    MOfferModel.this.mMoreOfferShowCallBack.a((List<View>) null);
                }
            } catch (Exception e) {
                o0.b(MOfferModel.TAG, e.getMessage());
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        public void onClick(View view) {
            if (MOfferModel.this.mObservableScrollView != null) {
                if (MOfferModel.this.mObservableScrollView.getVisibility() == 0) {
                    MOfferModel.this.mObservableScrollView.setVisibility(8);
                } else {
                    MOfferModel.this.mObservableScrollView.setVisibility(0);
                }
            }
            try {
                new com.mbridge.msdk.video.dynview.ui.b().c((View) MOfferModel.this.mLinearLayout, 300);
            } catch (Exception e) {
                o0.b(MOfferModel.TAG, e.getMessage());
            }
        }
    }

    public static /* synthetic */ int access$2208(MOfferModel mOfferModel) {
        int i2 = mOfferModel.bitmapSuccessCount;
        mOfferModel.bitmapSuccessCount = i2 + 1;
        return i2;
    }

    private void addLikeTextView() {
        TextView textView;
        MBridgeRelativeLayout mBridgeRelativeLayout = this.viewMofferLayout;
        if (mBridgeRelativeLayout != null && (textView = (TextView) mBridgeRelativeLayout.findViewById(findID("mbridge_reward_end_card_like_tv"))) != null) {
            textView.setTextColor(Color.parseColor("#FF000000"));
            textView.setTextSize(10.0f);
            if (k0.p(com.mbridge.msdk.foundation.controller.c.m().d()).contains("zh")) {
                textView.setEms(1);
                textView.getLayoutParams().width = C5436HISPj7KHQ7.HISPj7KHQ7(30.0f);
                textView.setText("猜你喜欢");
            } else {
                textView.setText("Just\nfor\nYou");
            }
            textView.setOnClickListener(new i());
        }
    }

    private View buildItemView(int i2) {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        View inflate = LayoutInflater.from(this.mContext).inflate(g0.a(context, "mbridge_reward_end_card_more_offer_item", TtmlNode.TAG_LAYOUT), (ViewGroup) null, false);
        int a2 = g0.a(this.mContext, "mbridge_reward_end_card_item_iv", "id");
        if (inflate == null) {
            return null;
        }
        setOfferData(this.mCampaignUnit.getAds(), i2, (RoundImageView) inflate.findViewById(a2), (TextView) inflate.findViewById(g0.a(this.mContext, "mbridge_reward_end_card_item_title_tv", "id")));
        inflate.setOnClickListener(new g(i2, inflate));
        return inflate;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0185  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0241  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void buildRequestParams(com.mbridge.msdk.foundation.entity.CampaignEx r28) {
        /*
            r27 = this;
            r1 = r27
            java.lang.String r0 = "CN"
            if (r28 != 0) goto L_0x0007
            return
        L_0x0007:
            com.mbridge.msdk.foundation.same.net.wrapper.e r2 = new com.mbridge.msdk.foundation.same.net.wrapper.e
            r2.<init>()
            r1.mParam = r2
            java.lang.String r2 = r28.getCampaignUnitId()
            java.lang.String r3 = r28.getId()
            java.lang.String r4 = r28.getRequestIdNotice()
            r28.getRequestId()
            java.lang.String r5 = r28.getendcard_url()
            java.lang.String r6 = "mof_testuid"
            java.lang.String r5 = com.mbridge.msdk.foundation.tools.z0.a(r5, r6)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L_0x0037
            java.lang.String r5 = r28.getendcard_url()
            java.lang.String r6 = "mof_uid"
            java.lang.String r5 = com.mbridge.msdk.foundation.tools.z0.a(r5, r6)
        L_0x0037:
            com.mbridge.msdk.foundation.controller.c r6 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r6 = r6.b()
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x005c }
            if (r7 != 0) goto L_0x005c
            com.mbridge.msdk.setting.h r7 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x005c }
            com.mbridge.msdk.setting.g r7 = r7.d(r6)     // Catch:{ Exception -> 0x005c }
            if (r7 == 0) goto L_0x005c
            com.mbridge.msdk.setting.h r7 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x005c }
            com.mbridge.msdk.setting.g r7 = r7.d(r6)     // Catch:{ Exception -> 0x005c }
            java.lang.String r7 = r7.k()     // Catch:{ Exception -> 0x005c }
            goto L_0x005d
        L_0x005c:
            r7 = r0
        L_0x005d:
            java.lang.String r8 = r28.getendcard_url()
            java.lang.String r9 = "mcc"
            java.lang.String r8 = com.mbridge.msdk.foundation.tools.z0.a(r8, r9)
            java.lang.String r10 = r28.getendcard_url()
            java.lang.String r11 = "mnc"
            java.lang.String r10 = com.mbridge.msdk.foundation.tools.z0.a(r10, r11)
            java.lang.String r12 = r28.getendcard_url()
            java.lang.String r13 = "rv_tid"
            java.lang.String r12 = com.mbridge.msdk.foundation.tools.z0.a(r12, r13)
            java.lang.String r14 = r28.getendcard_url()
            java.lang.String r15 = "ecid"
            boolean r14 = r14.contains(r15)
            if (r14 == 0) goto L_0x0092
            java.lang.String r14 = r28.getendcard_url()
            java.lang.String r14 = com.mbridge.msdk.foundation.tools.z0.a(r14, r15)
        L_0x008f:
            r16 = r0
            goto L_0x009b
        L_0x0092:
            long r16 = r28.getEcTemplateId()
            java.lang.String r14 = java.lang.String.valueOf(r16)
            goto L_0x008f
        L_0x009b:
            java.lang.String r0 = r28.getendcard_url()
            r17 = r15
            java.lang.String r15 = "tplgp"
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.z0.a(r0, r15)
            r18 = r0
            java.lang.String r0 = r28.getendcard_url()
            r19 = r15
            java.lang.String r15 = "v_fmd5"
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.z0.a(r0, r15)
            r20 = r0
            java.lang.String r0 = r28.getendcard_url()
            r21 = r15
            java.lang.String r15 = "i_fmd5"
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.z0.a(r0, r15)
            r22 = r0
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            com.mbridge.msdk.foundation.controller.c r23 = com.mbridge.msdk.foundation.controller.c.m()
            r24 = r15
            java.lang.String r15 = r23.b()
            r23 = r12
            java.lang.String r12 = "app_id"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r12, r15)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.StringBuilder r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r6)
            com.mbridge.msdk.foundation.controller.c r15 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r15 = r15.c()
            r6.append(r15)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r6)
            java.lang.String r15 = "sign"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r15, r6)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            r25 = r15
            java.lang.String r15 = ""
            if (r6 == 0) goto L_0x0106
            r26 = r12
            r6 = r15
            goto L_0x0109
        L_0x0106:
            r6 = r4
            r26 = r12
        L_0x0109:
            java.lang.String r12 = "r_id"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r12, r6)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String[] r6 = new java.lang.String[]{r3}
            java.lang.String r6 = java.util.Arrays.toString(r6)
            java.lang.String r12 = "e"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r12, r6)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = "mof_type"
            java.lang.String r12 = "1"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r6, r12)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = "h5_type"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r6, r12)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = "mof"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r6, r12)
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L_0x013d
            r0 = r16
            goto L_0x013e
        L_0x013d:
            r0 = r7
        L_0x013e:
            com.mbridge.msdk.foundation.same.net.wrapper.e r6 = r1.mParam
            java.lang.String r7 = "country_code"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r6, r7, r0)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = "mof_ver"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r6, r12)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = "parent_exchange"
            r0.a(r6, r15)
            int r0 = r28.getAdType()
            r6 = 94
            if (r0 == r6) goto L_0x0163
            r6 = 287(0x11f, float:4.02E-43)
            if (r0 == r6) goto L_0x0160
            goto L_0x0165
        L_0x0160:
            java.lang.String r15 = "interstitial_video"
            goto L_0x0165
        L_0x0163:
            java.lang.String r15 = "rewarded_video"
        L_0x0165:
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = "parent_ad_type"
            r0.a(r6, r15)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = r28.getReq_ext_data()
            java.lang.String r7 = "oneId"
            r0.a(r7, r6)
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            java.lang.String r6 = "parent_template_id"
            if (r0 != 0) goto L_0x0185
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            r0.a(r6, r14)
            goto L_0x018c
        L_0x0185:
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r7 = "404"
            r0.a(r6, r7)
        L_0x018c:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L_0x019a
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = "uc_parent_unit"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r6, r2)
            goto L_0x01a1
        L_0x019a:
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r6 = "parent_unit"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r6, r2)
        L_0x01a1:
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r11, r10)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r9, r8)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "crt_cid"
            r2.put(r0, r3)     // Catch:{ Exception -> 0x01e5 }
            java.lang.String r0 = "crt_rid"
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01e5 }
            r0 = r23
            r2.put(r13, r0)     // Catch:{ Exception -> 0x01e5 }
            r0 = r17
            r2.put(r0, r14)     // Catch:{ Exception -> 0x01e5 }
            r4 = r18
            r0 = r19
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01e5 }
            r4 = r20
            r0 = r21
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01e5 }
            r4 = r22
            r0 = r24
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01e5 }
            java.lang.String r0 = "h5_t"
            r4 = 1
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01e5 }
            java.lang.String r0 = "mof_t"
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01e5 }
            goto L_0x01e9
        L_0x01e5:
            r0 = move-exception
            r0.printStackTrace()
        L_0x01e9:
            java.lang.String r0 = r2.toString()
            com.mbridge.msdk.foundation.same.net.wrapper.e r2 = r1.mParam
            java.lang.String r4 = "mof_data"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r2, r4, r0)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "offer_id"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r3)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "offset"
            java.lang.String r3 = "0"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r3)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "category"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r3)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "only_impression"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r12)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "ping_mode"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r12)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "http_req"
            java.lang.String r3 = "2"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r3)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "ad_num"
            java.lang.String r3 = "20"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r3)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "tnum"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r3)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "api_version"
            java.lang.String r3 = "2.3"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r3)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L_0x0259
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "92762"
            r3 = r26
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r3, r2)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "92762936dcbdd57fe235fd7cf61c2e93da3c4"
            java.lang.String r2 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r2)
            r3 = r25
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r3, r2)
            java.lang.String r5 = "117361"
        L_0x0259:
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "unit_id"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r5)
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = r1.mParam
            java.lang.String r2 = "dy_view"
            com.mbridge.msdk.foundation.same.net.utils.b.a(r0, r2, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.moffer.MOfferModel.buildRequestParams(com.mbridge.msdk.foundation.entity.CampaignEx):void");
    }

    private void buildScrollViewGroup() {
        if (this.mContext != null && this.viewMofferLayout != null && this.mMainOfferCampaignEx != null) {
            this.mLinearLayout = new LinearLayout(this.mContext);
            this.mLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
            this.mLinearLayout.setOrientation(0);
            this.mLinearLayout.setGravity(17);
            for (int i2 = 0; i2 < this.mCampaignUnit.ads.size(); i2++) {
                View buildItemView = buildItemView(i2);
                if (buildItemView != null) {
                    this.mLinearLayout.addView(buildItemView);
                }
            }
            this.mObservableScrollView.addView(this.mLinearLayout);
            this.mObservableScrollView.setOnTouchListener(new f());
        }
    }

    /* access modifiers changed from: private */
    public void callBackClick(com.mbridge.msdk.video.module.listener.a aVar) {
        if (aVar != null) {
            aVar.a(128, "");
        }
    }

    private void createMoreOfferList() {
        MBridgeRelativeLayout mBridgeRelativeLayout = this.viewMofferLayout;
        if (mBridgeRelativeLayout != null) {
            this.mObservableScrollView = (ObservableScrollView) mBridgeRelativeLayout.findViewById(findID("mbridge_moreoffer_hls"));
            buildScrollViewGroup();
            addLikeTextView();
            showView();
        }
    }

    /* access modifiers changed from: private */
    public void createMoreOfferView() {
        CampaignUnit campaignUnit = this.mCampaignUnit;
        if (campaignUnit != null && this.mContext != null && campaignUnit.getAds() != null && this.mCampaignUnit.getAds().size() != 0) {
            setMoreOfferLayoutCallBack();
            createMoreOfferList();
        }
    }

    private void doAdmfContorl() {
        try {
            CampaignEx campaignEx = this.mMainOfferCampaignEx;
            if (campaignEx == null) {
                return;
            }
            if (!TextUtils.isEmpty(campaignEx.getMoreOfferJsonData())) {
                JSONObject jSONObject = new JSONObject(this.mMainOfferCampaignEx.getMoreOfferJsonData());
                int i2 = this.mFromType;
                JSONObject jSONObject2 = i2 != 1 ? i2 != 2 ? null : jSONObject.getJSONObject(CampaignEx.ENDCARD_URL) : jSONObject.getJSONObject("template_url");
                if (jSONObject2 != null) {
                    if (jSONObject2.has(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM)) {
                        this.admftm = jSONObject2.getInt(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM);
                    }
                    if (jSONObject2.has(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF)) {
                        this.admf = jSONObject2.getInt(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF);
                    }
                }
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void doControllableImpOnRequest() {
        CampaignUnit campaignUnit = this.mCampaignUnit;
        if (campaignUnit != null) {
            try {
                com.mbridge.msdk.video.dynview.request.a.a(campaignUnit, 0, 1, "117361");
                this.isOnlyImpShow = true;
                if (this.mCampaignUnit.getAds() != null) {
                    int size = this.mCampaignUnit.getAds().size();
                    if (this.admf >= size) {
                        this.admf = size;
                    }
                    if (this.mImpressionId == null) {
                        this.mImpressionId = new ArrayList();
                    }
                    for (int i2 = 0; i2 < this.admf; i2++) {
                        if (!this.mImpressionId.contains(Integer.valueOf(i2))) {
                            com.mbridge.msdk.video.dynview.request.a.a(this.mCampaignUnit, i2, 0, "117361");
                            this.mImpressionId.add(Integer.valueOf(i2));
                        }
                    }
                }
            } catch (Exception e2) {
                o0.b(TAG, e2.getMessage());
            }
        }
    }

    private void doControllableImpOnShow(int i2) {
        CampaignUnit campaignUnit = this.mCampaignUnit;
        if (campaignUnit != null && campaignUnit.getAds() != null) {
            try {
                int size = this.mCampaignUnit.getAds().size();
                if (this.mControlShowSize == 0) {
                    this.mControlShowSize = this.admf + i2;
                }
                if (this.mControlShowSize >= size) {
                    this.mControlShowSize = size;
                }
                while (i2 < this.mControlShowSize) {
                    if (!this.mImpressionId.contains(Integer.valueOf(i2))) {
                        com.mbridge.msdk.video.dynview.request.a.a(this.mCampaignUnit, i2, 0, "117361");
                        this.mImpressionId.add(Integer.valueOf(i2));
                    }
                    i2++;
                }
            } catch (Exception e2) {
                o0.b(TAG, e2.getMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    public int findID(String str) {
        return g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, "id");
    }

    private void initData() {
        String str;
        CampaignEx campaignEx = this.mMainOfferCampaignEx;
        if (campaignEx != null && this.mContext != null) {
            buildRequestParams(campaignEx);
            if (this.mParam != null) {
                com.mbridge.msdk.video.dynview.request.b bVar = new com.mbridge.msdk.video.dynview.request.b(this.mContext);
                c cVar = new c();
                String str2 = com.mbridge.msdk.foundation.same.net.utils.d.h().Z;
                if (!TextUtils.isEmpty(this.mMainOfferCampaignEx.getReq_ext_data())) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.mMainOfferCampaignEx.getReq_ext_data());
                        String optString = jSONObject.optString("mof_domain");
                        if (!TextUtils.isEmpty(optString)) {
                            str2 = optString + "/openapi/ad/v3";
                        }
                        String optString2 = jSONObject.optString("parent_id");
                        if (!TextUtils.isEmpty(optString2)) {
                            com.mbridge.msdk.foundation.same.net.utils.b.a(this.mParam, "mof_parent_id", optString2);
                        }
                        String optString3 = jSONObject.optString("oneId");
                        if (!TextUtils.isEmpty(optString3)) {
                            com.mbridge.msdk.foundation.same.net.utils.b.a(this.mParam, "oneId", optString3);
                        }
                        String optString4 = jSONObject.optString("mcd");
                        if (!TextUtils.isEmpty(optString4)) {
                            com.mbridge.msdk.foundation.same.net.utils.b.a(this.mParam, "mcd", optString4);
                        }
                        cVar.setUnitId(this.mMainOfferCampaignEx.getCampaignUnitId());
                    } catch (Exception e2) {
                        o0.b(TAG, e2.getMessage());
                        str = com.mbridge.msdk.foundation.same.net.utils.d.h().Z;
                    }
                }
                str = str2;
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                if (this.mIsRetry) {
                    eVar.a("retry", "1");
                }
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_mof_initiate", this.mMainOfferCampaignEx, eVar);
                bVar.getLoadOrSetting(1, str, this.mParam, cVar, true, "more_offer", CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
                doAdmfContorl();
            }
        }
    }

    private void initView() {
        Context context = this.mContext;
        if (context != null) {
            this.viewMofferLayout = (MBridgeRelativeLayout) LayoutInflater.from(this.mContext).inflate(g0.a(context, "mbridge_reward_more_offer_view", TtmlNode.TAG_LAYOUT), (ViewGroup) null, false);
        }
    }

    /* access modifiers changed from: private */
    public void release() {
        List<Integer> list = this.cacheImpressionReportList;
        if (list != null) {
            list.clear();
            this.cacheImpressionReportList = null;
        }
        List<Integer> list2 = this.cacheOnlyImpressionReportList;
        if (list2 != null) {
            list2.clear();
            this.cacheOnlyImpressionReportList = null;
        }
    }

    private void setCallbackForLogicVisibleView(View view, int i2) {
        if (view != null) {
            try {
                Rect rect = new Rect();
                boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
                boolean z = rect.width() > view.getMeasuredWidth() / 5;
                if (globalVisibleRect && z) {
                    List<Integer> list = this.mImpressionId;
                    if (list != null && this.onItemExposeListener != null && !list.contains(Integer.valueOf(i2))) {
                        this.mImpressionId.add(Integer.valueOf(i2));
                        this.onItemExposeListener.onItemViewVisible(true, i2);
                    }
                } else if (this.admf != 0) {
                    doControllableImpOnShow(i2);
                }
            } catch (Exception e2) {
                o0.b(TAG, e2.getMessage());
            }
        }
    }

    private void setMoreOfferLayoutCallBack() {
        MBridgeRelativeLayout mBridgeRelativeLayout = this.viewMofferLayout;
        if (mBridgeRelativeLayout != null) {
            mBridgeRelativeLayout.setMoreOfferCacheReportCallBack(new d());
            this.viewMofferLayout.setMoreOfferShowFailedCallBack(new e());
        }
    }

    private void setOfferData(List<CampaignEx> list, int i2, RoundImageView roundImageView, TextView textView) {
        CampaignEx campaignEx;
        if (roundImageView != null && textView != null && list != null && this.mContext != null && this.mMainOfferCampaignEx != null && list.size() > 0 && (campaignEx = list.get(i2)) != null) {
            roundImageView.setImageDrawable((Drawable) null);
            com.mbridge.msdk.foundation.same.image.b.a(this.mContext).a(campaignEx.getIconUrl(), new h(roundImageView));
            if (!TextUtils.isEmpty(campaignEx.getAppName())) {
                String a2 = z0.a(this.mMainOfferCampaignEx.getendcard_url(), "mof_textmod");
                if (TextUtils.isEmpty(a2) || !a2.equals("1")) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(campaignEx.getAppName());
                }
            }
        }
    }

    public void buildMofferAd(CampaignEx campaignEx) {
        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
        this.mContext = d2;
        if (d2 != null) {
            this.mMainOfferCampaignEx = campaignEx;
            initView();
            initData();
        }
    }

    public void checkViewVisiableState() {
        if (this.mLinearLayout != null) {
            int i2 = 0;
            while (i2 < this.mLinearLayout.getChildCount()) {
                try {
                    setCallbackForLogicVisibleView(this.mLinearLayout.getChildAt(i2), i2);
                    i2++;
                } catch (Exception e2) {
                    o0.b(TAG, e2.getMessage());
                    return;
                }
            }
        }
    }

    public long getECParentTemplateCode() {
        String str = "";
        try {
            com.mbridge.msdk.foundation.same.net.wrapper.e eVar = this.mParam;
            if (eVar != null) {
                str = eVar.a().get("parent_template_id");
            }
            if (TextUtils.isEmpty(str)) {
                return 404;
            }
            return Long.parseLong(str);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return 404;
        }
    }

    public CampaignEx getmMainOfferCampaignEx() {
        return this.mMainOfferCampaignEx;
    }

    public void mofDestroy() {
        if (this.mMoreOfferLayoutListener != null) {
            this.mMoreOfferLayoutListener = null;
        }
        if (this.onItemExposeListener != null) {
            this.onItemExposeListener = null;
        }
        if (this.mMoreOfferShowCallBack != null) {
            this.mMoreOfferShowCallBack = null;
        }
        if (this.mNotifyListener != null) {
            this.mNotifyListener = null;
        }
    }

    public void setFromType(int i2) {
        this.mFromType = i2;
    }

    public void setIsRetry(boolean z) {
        this.mIsRetry = z;
    }

    public void setMoreOfferListener(com.mbridge.msdk.video.dynview.listener.g gVar, com.mbridge.msdk.video.module.listener.a aVar) {
        this.mMoreOfferLayoutListener = gVar;
        this.mNotifyListener = aVar;
    }

    public void showView() {
        CampaignUnit campaignUnit;
        com.mbridge.msdk.video.dynview.listener.g gVar = this.mMoreOfferLayoutListener;
        if (gVar != null) {
            MBridgeRelativeLayout mBridgeRelativeLayout = this.viewMofferLayout;
            if (mBridgeRelativeLayout == null || (campaignUnit = this.mCampaignUnit) == null) {
                gVar.a(-1, "more Offer create fail");
                return;
            }
            gVar.a((ViewGroup) mBridgeRelativeLayout, campaignUnit);
            if (!this.isOnlyImpShow) {
                com.mbridge.msdk.video.dynview.request.a.a(this.mCampaignUnit, 0, 1, "117361");
            }
            if (!this.mHasReportMofScenes) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("scene", this.mFromType + "");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_mof_scenes", this.mMainOfferCampaignEx, eVar);
            }
        }
    }

    public class c extends com.mbridge.msdk.video.dynview.request.abs.a {
        public c() {
        }

        public void a(List<com.mbridge.msdk.tracker.network.g> list, CampaignUnit campaignUnit) {
            if (MOfferModel.this.mParam == null || campaignUnit == null) {
                a.a().b();
                return;
            }
            try {
                MOfferModel mOfferModel = MOfferModel.this;
                String unused = mOfferModel.mUnitId = mOfferModel.mParam.a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
                MOfferModel mOfferModel2 = MOfferModel.this;
                String unused2 = mOfferModel2.mRid = mOfferModel2.mParam.a().get("r_id");
                if (campaignUnit.getAds() != null) {
                    if (campaignUnit.getAds().size() >= 5) {
                        CampaignUnit unused3 = MOfferModel.this.mCampaignUnit = campaignUnit;
                        if (MOfferModel.this.admf > 0 && MOfferModel.this.admftm == 1) {
                            MOfferModel.this.doControllableImpOnRequest();
                        }
                        if (!MOfferModel.this.hasReportMoreOfferLoad) {
                            com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mMainOfferCampaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), "more offer load success", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                            boolean unused4 = MOfferModel.this.hasReportMoreOfferLoad = true;
                        }
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("result", "1");
                        if (MOfferModel.this.mIsRetry) {
                            eVar.a("retry", "1");
                        }
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_mof_req_result", MOfferModel.this.mMainOfferCampaignEx, eVar);
                        MOfferModel.this.createMoreOfferView();
                        return;
                    }
                }
                if (!MOfferModel.this.hasReportMoreOfferLoad) {
                    com.mbridge.msdk.video.dynview.request.a.a(MOfferModel.this.mMainOfferCampaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), "more offer load failed errorCode: -999 errorMsg: The campaign quantity less than 5.", MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                    boolean unused5 = MOfferModel.this.hasReportMoreOfferLoad = true;
                }
                com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar2.a("result", "2");
                eVar2.a("code", MOfferModel.MOF_LOAD_RESULT_CODE_OFFER_LESS_THAN_5);
                if (MOfferModel.this.mIsRetry) {
                    eVar2.a("retry", "1");
                }
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_mof_req_result", MOfferModel.this.mMainOfferCampaignEx, eVar2);
                a.a().b();
            } catch (Exception e) {
                o0.b(MOfferModel.TAG, e.getMessage());
                a.a().b();
            }
        }

        public void a(int i, String str) {
            if (MOfferModel.this.mParam == null) {
                a.a().b();
                return;
            }
            try {
                MOfferModel mOfferModel = MOfferModel.this;
                String unused = mOfferModel.mUnitId = mOfferModel.mParam.a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
                MOfferModel mOfferModel2 = MOfferModel.this;
                String unused2 = mOfferModel2.mRid = mOfferModel2.mParam.a().get("r_id");
                if (!MOfferModel.this.hasReportMoreOfferLoad) {
                    CampaignEx access$200 = MOfferModel.this.mMainOfferCampaignEx;
                    Context d = com.mbridge.msdk.foundation.controller.c.m().d();
                    com.mbridge.msdk.video.dynview.request.a.a(access$200, d, "more offer load failed errorCode:" + i + "errorMsg:" + str, MOfferModel.this.mUnitId, MOfferModel.this.mRid);
                    boolean unused3 = MOfferModel.this.hasReportMoreOfferLoad = true;
                }
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", "2");
                eVar.a("code", i + "");
                if (MOfferModel.this.mIsRetry) {
                    eVar.a("retry", "1");
                }
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_mof_req_result", MOfferModel.this.mMainOfferCampaignEx, eVar);
                a.a().b();
            } catch (Exception e) {
                o0.b(MOfferModel.TAG, e.getMessage());
                a.a().b();
            }
        }
    }
}
