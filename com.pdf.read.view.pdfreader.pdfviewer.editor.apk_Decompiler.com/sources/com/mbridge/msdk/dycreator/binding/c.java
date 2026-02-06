package com.mbridge.msdk.dycreator.binding;

import android.text.TextUtils;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.mbridge.msdk.dycreator.binding.base.BaseStrategy;
import com.mbridge.msdk.dycreator.binding.strategy.a;
import com.mbridge.msdk.dycreator.binding.strategy.b;
import com.mbridge.msdk.dycreator.binding.strategy.d;
import com.mbridge.msdk.dycreator.binding.strategy.e;
import com.mbridge.msdk.dycreator.binding.strategy.f;
import com.mbridge.msdk.dycreator.binding.strategy.g;
import com.vungle.ads.internal.presenter.NativeAdPresenter;

public final class c {
    private static volatile c a;

    private c() {
    }

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                try {
                    if (a == null) {
                        a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public <T extends BaseStrategy> T a(String str) {
        T t = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("close")) {
            t = new com.mbridge.msdk.dycreator.binding.strategy.c();
        } else if (str.equals(NativeAdPresenter.DOWNLOAD)) {
            t = new b();
        } else if (!str.equals(SDKConstants.PARAM_TOURNAMENTS_DEEPLINK) && str.equals("activity")) {
            t = new a();
        }
        if (str.equals("feedback")) {
            t = new d();
        }
        if (str.equals("notice")) {
            t = new e();
        }
        if (str.equals("permissionInfo")) {
            t = new f();
        }
        return str.equals("privateAddress") ? new g() : t;
    }
}
