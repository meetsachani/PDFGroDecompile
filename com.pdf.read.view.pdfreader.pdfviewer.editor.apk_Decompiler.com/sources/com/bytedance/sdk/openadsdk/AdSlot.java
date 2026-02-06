package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.sWS;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Map;
import oOOO0O0O.o0O0OOoO.C3798Wja3o2vx62;
import org.json.JSONObject;

public class AdSlot {
    public static final int ANCHORED_BANNER = 2;
    public static final int FIX_BANNER = 1;
    public static final int INLINE_BANNER = 3;
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    /* access modifiers changed from: private */
    public boolean Bm;
    /* access modifiers changed from: private */
    public String Da;
    private boolean DaZ;
    /* access modifiers changed from: private */
    public String Dv;
    /* access modifiers changed from: private */
    public float EM;
    /* access modifiers changed from: private */
    public int Eq;
    private int HO;
    /* access modifiers changed from: private */
    public String ID;
    /* access modifiers changed from: private */
    public String Is;
    /* access modifiers changed from: private */
    public String PLq;
    /* access modifiers changed from: private */
    public Map<String, Object> SSI;
    /* access modifiers changed from: private */
    public int VH;
    /* access modifiers changed from: private */
    public int Xfp;
    /* access modifiers changed from: private */
    public String YWK;
    /* access modifiers changed from: private */
    public boolean bTR;
    /* access modifiers changed from: private */
    public int eAq;
    /* access modifiers changed from: private */
    public float eV;
    private int feP;
    /* access modifiers changed from: private */
    public int iEF;
    /* access modifiers changed from: private */
    public String nO;
    /* access modifiers changed from: private */
    public int rJU;
    /* access modifiers changed from: private */
    public String sWS;
    /* access modifiers changed from: private */
    public String uQ;
    /* access modifiers changed from: private */
    public int vDE;
    /* access modifiers changed from: private */
    public boolean vZ;
    private int ySz;

    public static class Builder {
        private String Bm;
        private String Da;
        private boolean Dv = true;
        private final boolean EM = true;
        private int Eq = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        private int HO = 1;
        private String ID;
        private String Is;
        private float PLq;
        private String VH = "defaultUser";
        private String YWK;
        private final int bTR = 0;
        private float eAq;
        private int eV = 1;
        private int feP;
        private int nO;
        private final String rJU = "";
        private String sWS;
        private String uQ;
        private int vDE = 640;
        private boolean vZ;
        private Map<String, Object> ySz = null;

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            String unused = adSlot.Is = this.Is;
            int unused2 = adSlot.rJU = this.eV;
            boolean unused3 = adSlot.bTR = true;
            int unused4 = adSlot.vDE = this.vDE;
            int unused5 = adSlot.Eq = this.Eq;
            float f = this.PLq;
            if (f <= 0.0f) {
                float unused6 = adSlot.EM = (float) this.vDE;
                float unused7 = adSlot.eV = (float) this.Eq;
            } else {
                float unused8 = adSlot.EM = f;
                float unused9 = adSlot.eV = this.eAq;
            }
            String unused10 = adSlot.Da = "";
            int unused11 = adSlot.VH = 0;
            String unused12 = adSlot.nO = this.Da;
            String unused13 = adSlot.PLq = this.VH;
            int unused14 = adSlot.eAq = this.nO;
            boolean unused15 = adSlot.vZ = this.Dv;
            boolean unused16 = adSlot.Bm = this.vZ;
            String unused17 = adSlot.sWS = this.Bm;
            String unused18 = adSlot.YWK = this.sWS;
            String unused19 = adSlot.uQ = this.YWK;
            String unused20 = adSlot.ID = this.uQ;
            String unused21 = adSlot.Dv = this.ID;
            Map unused22 = adSlot.SSI = this.ySz;
            int unused23 = adSlot.iEF = this.feP;
            int unused24 = adSlot.Xfp = this.HO;
            return adSlot;
        }

        public Builder isExpressAd(boolean z) {
            this.vZ = z;
            return this;
        }

        public Builder setAdCount(int i) {
            if (i <= 0) {
                i = 1;
            }
            if (i > 20) {
                i = 20;
            }
            this.eV = i;
            return this;
        }

        public Builder setAdId(String str) {
            this.sWS = str;
            return this;
        }

        public Builder setBannerType(int i) {
            this.HO = i;
            return this;
        }

        public Builder setCodeId(String str) {
            this.Is = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.YWK = str;
            return this;
        }

        public Builder setDurationSlotType(int i) {
            this.feP = i;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f, float f2) {
            this.PLq = f;
            this.eAq = f2;
            return this;
        }

        public Builder setExt(String str) {
            this.uQ = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i, int i2) {
            this.vDE = i;
            this.Eq = i2;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.Dv = z;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.Da = str;
            return this;
        }

        public Builder setNativeAdType(int i) {
            this.nO = i;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            this.ySz = map;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int i) {
            return this;
        }

        @Deprecated
        public Builder setRewardName(String str) {
            return this;
        }

        @Deprecated
        public Builder setSupportDeepLink(boolean z) {
            return this;
        }

        public Builder setUserData(String str) {
            this.ID = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.VH = str;
            return this;
        }

        public Builder withBid(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (sWS.EM()) {
                C3798Wja3o2vx62.HISPj7KHQ7(str);
            }
            this.Bm = str;
            return this;
        }
    }

    public static int getPosition(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
        }
        return 4;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            int optInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            int optInt2 = jSONObject.optInt("mImgAcceptedHeight", Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE);
            double optDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double optDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            builder.setCodeId(jSONObject.optString("mCodeId", (String) null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(optInt, optInt2);
            builder.setExpressViewAcceptedSize(Double.valueOf(optDouble).floatValue(), Double.valueOf(optDouble2).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", (String) null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", (String) null));
            builder.setUserID(jSONObject.optString("mUserID", (String) null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
            builder.setBannerType(jSONObject.optInt("mBannerType"));
        } catch (Exception unused) {
        }
        AdSlot build = builder.build();
        build.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return build;
    }

    public int getAdCount() {
        return this.rJU;
    }

    public String getAdId() {
        return this.YWK;
    }

    public int getBannerType() {
        return this.Xfp;
    }

    public String getBidAdm() {
        return this.sWS;
    }

    public String getCodeId() {
        return this.Is;
    }

    public String getCreativeId() {
        return this.uQ;
    }

    public int getDurationSlotType() {
        return this.iEF;
    }

    public float getExpressViewAcceptedHeight() {
        return this.eV;
    }

    public float getExpressViewAcceptedWidth() {
        return this.EM;
    }

    public String getExt() {
        return this.ID;
    }

    public int getImgAcceptedHeight() {
        return this.Eq;
    }

    public int getImgAcceptedWidth() {
        return this.vDE;
    }

    public int getIsRotateBanner() {
        return this.ySz;
    }

    public String getMediaExtra() {
        return this.nO;
    }

    public int getNativeAdType() {
        return this.eAq;
    }

    @Nullable
    public Map<String, Object> getRequestExtraMap() {
        return this.SSI;
    }

    @Deprecated
    public int getRewardAmount() {
        return this.VH;
    }

    @Deprecated
    public String getRewardName() {
        return this.Da;
    }

    public int getRotateOrder() {
        return this.HO;
    }

    public int getRotateTime() {
        return this.feP;
    }

    public String getUserData() {
        return this.Dv;
    }

    public String getUserID() {
        return this.PLq;
    }

    public boolean isAutoPlay() {
        return this.vZ;
    }

    public boolean isExpressAd() {
        return this.Bm;
    }

    public boolean isPreload() {
        return this.DaZ;
    }

    public boolean isSupportDeepLink() {
        return this.bTR;
    }

    public void setAdCount(int i) {
        this.rJU = i;
    }

    public void setDurationSlotType(int i) {
        this.iEF = i;
    }

    public void setExpressViewAccepted(float f, float f2) {
        this.EM = f;
        this.eV = f2;
    }

    public void setIsRotateBanner(int i) {
        this.ySz = i;
    }

    public void setNativeAdType(int i) {
        this.eAq = i;
    }

    public void setPreload(boolean z) {
        this.DaZ = z;
    }

    public void setRotateOrder(int i) {
        this.HO = i;
    }

    public void setRotateTime(int i) {
        this.feP = i;
    }

    public void setUserData(String str) {
        this.Dv = str;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.Is);
            jSONObject.put("mAdCount", this.rJU);
            jSONObject.put("mIsAutoPlay", this.vZ);
            jSONObject.put("mImgAcceptedWidth", this.vDE);
            jSONObject.put("mImgAcceptedHeight", this.Eq);
            jSONObject.put("mExpressViewAcceptedWidth", (double) this.EM);
            jSONObject.put("mExpressViewAcceptedHeight", (double) this.eV);
            jSONObject.put("mSupportDeepLink", this.bTR);
            jSONObject.put("mRewardName", this.Da);
            jSONObject.put("mRewardAmount", this.VH);
            jSONObject.put("mMediaExtra", this.nO);
            jSONObject.put("mUserID", this.PLq);
            jSONObject.put("mNativeAdType", this.eAq);
            jSONObject.put("mIsExpressAd", this.Bm);
            jSONObject.put("mAdId", this.YWK);
            jSONObject.put("mCreativeId", this.uQ);
            jSONObject.put("mExt", this.ID);
            jSONObject.put("mBidAdm", this.sWS);
            jSONObject.put("mUserData", this.Dv);
            jSONObject.put("mDurationSlotType", this.iEF);
            jSONObject.put("mBannerType", this.Xfp);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    private AdSlot() {
        this.vZ = true;
        this.Bm = false;
        this.ySz = 0;
        this.feP = 0;
        this.HO = 0;
        this.Xfp = 1;
    }
}
