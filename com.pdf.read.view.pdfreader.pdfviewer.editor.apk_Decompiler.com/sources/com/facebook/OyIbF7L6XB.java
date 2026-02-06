package com.facebook;

import android.graphics.Bitmap;
import androidx.media3.common.ParserException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.appevents.AppEventsManager;
import com.facebook.appevents.aam.MetadataIndexer;
import com.facebook.appevents.cloudbridge.AppEventsCAPIManager;
import com.facebook.appevents.eventdeactivation.EventDeactivationManager;
import com.facebook.appevents.gps.ara.GpsAraTriggersManager;
import com.facebook.appevents.gps.pa.PACustomAudienceClient;
import com.facebook.appevents.gps.topics.GpsTopicsManager;
import com.facebook.appevents.iap.InAppPurchaseManager;
import com.facebook.appevents.integrity.BannedParamManager;
import com.facebook.appevents.integrity.BlocklistEventsManager;
import com.facebook.appevents.integrity.MACARuleMatchingManager;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.appevents.integrity.RedactedEventsManager;
import com.facebook.appevents.integrity.SensitiveParamsManager;
import com.facebook.appevents.integrity.StdParamsEnforcementManager;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.InstrumentManager;
import java.io.IOException;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000oo0.C1375OooO0o;
import oOOO0O0O.o0000oo0.C1385OooOOOo;
import oOOO0O0O.o0000oo0.C1386OooOOo;
import oOOO0O0O.o000Oooo.C1515OooO0o;
import oOOO0O0O.o000Oooo.C1516OooO0o0;
import oOOO0O0O.o00O.HISPj7KHQ7;
import oOOO0O0O.o00O0.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1908OooO0Oo;
import oOOO0O0O.o00O00o.C1936DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import org.json.JSONObject;

public final /* synthetic */ class OyIbF7L6XB implements FacebookSdk.GraphRequestCreator, FeatureManager.Callback, C1386OooOOo, C1515OooO0o, C1516OooO0o0, HISPj7KHQ7, Wja3o2vx62, C1908OooO0Oo {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OyIbF7L6XB(int i) {
        this.o0000OO0 = i;
    }

    public Bitmap HISPj7KHQ7(int i, byte[] bArr) {
        try {
            return C8258OooOO0.OooOO0o(i, bArr);
        } catch (ParserException e) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i + ")", e);
        } catch (IOException e2) {
            throw new ImageDecoderException((Throwable) e2);
        }
    }

    public C1385OooOOOo Wja3o2vx62(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "text");
        return new C1385OooOOOo(dxDJysLV5r, C1375OooO0o.HISPj7KHQ7());
    }

    public GraphRequest createPostRequest(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.Callback callback) {
        FacebookSdk facebookSdk = FacebookSdk.INSTANCE;
        return GraphRequest.Companion.newPostRequest(accessToken, str, jSONObject, callback);
    }

    public boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public void invoke(Object obj) {
        C1936DxDJysLV5r dxDJysLV5r = (C1936DxDJysLV5r) obj;
        switch (this.o0000OO0) {
            case 27:
                dxDJysLV5r.getClass();
                return;
            case 28:
                dxDJysLV5r.getClass();
                return;
            default:
                dxDJysLV5r.getClass();
                return;
        }
    }

    public void onCompleted(boolean z) {
        switch (this.o0000OO0) {
            case 1:
                FacebookSdk facebookSdk = FacebookSdk.INSTANCE;
                if (z) {
                    InstrumentManager.start();
                    return;
                }
                return;
            case 2:
                FacebookSdk facebookSdk2 = FacebookSdk.INSTANCE;
                if (z) {
                    AppEventsManager.start();
                    return;
                }
                return;
            case 3:
                if (z) {
                    FacebookSdk.hasCustomTabsPrefetching = true;
                    return;
                } else {
                    FacebookSdk facebookSdk3 = FacebookSdk.INSTANCE;
                    return;
                }
            case 4:
                if (z) {
                    FacebookSdk.ignoreAppSwitchToLoggedOut = true;
                    return;
                } else {
                    FacebookSdk facebookSdk4 = FacebookSdk.INSTANCE;
                    return;
                }
            case 5:
                if (z) {
                    FacebookSdk.bypassAppSwitch = true;
                    return;
                } else {
                    FacebookSdk facebookSdk5 = FacebookSdk.INSTANCE;
                    return;
                }
            case 6:
                if (z) {
                    MetadataIndexer.enable();
                    return;
                }
                return;
            case 7:
                if (z) {
                    BannedParamManager.enable();
                    return;
                }
                return;
            case 8:
                if (z) {
                    InAppPurchaseManager.enableAutoLogging();
                    return;
                }
                return;
            case 9:
                if (z) {
                    StdParamsEnforcementManager.enable();
                    return;
                }
                return;
            case 10:
                if (z) {
                    ProtectedModeManager.enable();
                    return;
                }
                return;
            case 11:
                if (z) {
                    MACARuleMatchingManager.enable();
                    return;
                }
                return;
            case 12:
                if (z) {
                    BlocklistEventsManager.enable();
                    return;
                }
                return;
            case 13:
                if (z) {
                    RedactedEventsManager.enable();
                    return;
                }
                return;
            case 14:
                if (z) {
                    SensitiveParamsManager.enable();
                    return;
                }
                return;
            case 15:
                if (z) {
                    AppEventsCAPIManager.enable();
                    return;
                }
                return;
            case 16:
                if (z) {
                    GpsAraTriggersManager.enable();
                    return;
                }
                return;
            case 17:
                if (z) {
                    PACustomAudienceClient.enable();
                    return;
                }
                return;
            case 18:
                if (z) {
                    GpsTopicsManager.enableTopicsObservation();
                    return;
                }
                return;
            case 19:
                if (z) {
                    RestrictiveDataManager.enable();
                    return;
                }
                return;
            case 20:
                if (z) {
                    ModelManager.enable();
                    return;
                }
                return;
            default:
                if (z) {
                    EventDeactivationManager.enable();
                    return;
                }
                return;
        }
    }
}
