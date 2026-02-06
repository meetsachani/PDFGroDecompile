package com.applovin.impl.adview.activity;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.a7;
import com.applovin.impl.h2;
import com.applovin.impl.l2;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinAd;

public class FullscreenAdService extends Service {
    public static final String DATA_KEY_RAW_FULL_AD_RESPONSE = "raw_full_ad_response";
    private static final String TAG = "FullscreenAdService";

    public static class b extends Handler {
        private b() {
        }

        public void handleMessage(Message message) {
            try {
                h2 h2Var = AppLovinFullscreenActivity.parentInterstitialWrapper;
                if (h2Var != null) {
                    com.applovin.impl.sdk.ad.b f = h2Var.f();
                    int i = message.what;
                    c cVar = c.AD;
                    if (i == cVar.b()) {
                        Bundle bundle = new Bundle();
                        bundle.putString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE, f.getRawFullResponse());
                        Message obtain = Message.obtain((Handler) null, cVar.b());
                        obtain.setData(bundle);
                        message.replyTo.send(obtain);
                    } else if (message.what == c.AD_DISPLAYED.b()) {
                        l2.a(h2Var.c(), (AppLovinAd) f);
                    } else if (message.what == c.AD_CLICKED.b()) {
                        l2.a(h2Var.b(), (AppLovinAd) f);
                    } else if (message.what == c.AD_VIDEO_STARTED.b()) {
                        l2.a(h2Var.d(), (AppLovinAd) f);
                    } else if (message.what == c.AD_VIDEO_ENDED.b()) {
                        Bundle data = message.getData();
                        l2.a(h2Var.d(), (AppLovinAd) f, data.getDouble("percent_viewed"), data.getBoolean("fully_watched"));
                    } else if (message.what == c.AD_HIDDEN.b()) {
                        l2.b(h2Var.c(), (AppLovinAd) f);
                    } else {
                        super.handleMessage(message);
                    }
                } else if (!a7.a(1.0d)) {
                    super.handleMessage(message);
                } else {
                    throw new RuntimeException("parentWrapper is null for " + message.what);
                }
            } catch (RemoteException e) {
                o.c(FullscreenAdService.TAG, "Failed to respond to Fullscreen Activity in another process with ad", e);
            } catch (Throwable unused) {
            }
        }
    }

    public enum c {
        AD(0),
        AD_DISPLAYED(1),
        AD_CLICKED(2),
        AD_VIDEO_STARTED(3),
        AD_VIDEO_ENDED(4),
        AD_HIDDEN(5);
        
        private final int a;

        private c(int i) {
            this.a = i;
        }

        public int b() {
            return this.a;
        }
    }

    public IBinder onBind(Intent intent) {
        return new Messenger(new b()).getBinder();
    }
}
