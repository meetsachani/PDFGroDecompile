package com.google.ads.mediation.mintegral;

import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.d9;
import com.mbridge.msdk.out.MBSplashHandler;
import com.mbridge.msdk.out.MBSplashLoadWithCodeListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class MintegralFactory$createSplashAdWrapper$1 implements MintegralSplashAdWrapper {
    private MBSplashHandler instance;

    public void createAd(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        this.instance = new MBSplashHandler(str, str2, true, 5);
    }

    public void onDestroy() {
        MBSplashHandler mBSplashHandler = this.instance;
        if (mBSplashHandler != null) {
            mBSplashHandler.onDestroy();
        }
    }

    public void preLoad() {
        MBSplashHandler mBSplashHandler = this.instance;
        if (mBSplashHandler != null) {
            mBSplashHandler.preLoad();
        }
    }

    public void preLoadByToken(String str) {
        C8255OooO0o0.OooOOO0(str, "token");
        MBSplashHandler mBSplashHandler = this.instance;
        if (mBSplashHandler != null) {
            mBSplashHandler.preLoadByToken(str);
        }
    }

    public void setExtraInfo(JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        MBSplashHandler mBSplashHandler = this.instance;
        if (mBSplashHandler != null) {
            mBSplashHandler.setExtraInfo(jSONObject);
        }
    }

    public void setSplashLoadListener(MBSplashLoadWithCodeListener mBSplashLoadWithCodeListener) {
        C8255OooO0o0.OooOOO0(mBSplashLoadWithCodeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        MBSplashHandler mBSplashHandler = this.instance;
        if (mBSplashHandler != null) {
            mBSplashHandler.setSplashLoadListener(mBSplashLoadWithCodeListener);
        }
    }

    public void setSplashShowListener(MBSplashShowListener mBSplashShowListener) {
        C8255OooO0o0.OooOOO0(mBSplashShowListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        MBSplashHandler mBSplashHandler = this.instance;
        if (mBSplashHandler != null) {
            mBSplashHandler.setSplashShowListener(mBSplashShowListener);
        }
    }

    public void show(ViewGroup viewGroup) {
        C8255OooO0o0.OooOOO0(viewGroup, "group");
        MBSplashHandler mBSplashHandler = this.instance;
        if (mBSplashHandler != null) {
            mBSplashHandler.show(viewGroup);
        }
    }

    public void show(ViewGroup viewGroup, String str) {
        C8255OooO0o0.OooOOO0(viewGroup, "group");
        C8255OooO0o0.OooOOO0(str, "bidToken");
        MBSplashHandler mBSplashHandler = this.instance;
        if (mBSplashHandler != null) {
            mBSplashHandler.show(viewGroup, str);
        }
    }
}
