package oOOO0O0O.o0ooooO0;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.CharDirectionality;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.o0ooooO0.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C7139DxDJysLV5r implements Function0 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7139DxDJysLV5r(int i) {
        this.o0000OO0 = i;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                return SplashAdController.initializeVariablesFromRemoteConfig$lambda$0();
            case 1:
                return AdsCacheController.allTogetherRequested$lambda$0();
            case 2:
                return AdsCacheController.getAdMobMainID$lambda$3();
            case 3:
                return AdsCacheController.getExpireTime$lambda$1();
            case 4:
                return AdsCacheController.getAdmobBackUpID$lambda$6();
            case 5:
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            case 6:
                return JsonUtils.EMPTY_JSON;
            case 7:
                return "[0]";
            case 8:
                int i = PaywallActivity.o0000OOO;
                return Unit.INSTANCE;
            case 9:
                return Unit.INSTANCE;
            case 10:
                return Unit.INSTANCE;
            case 11:
                return Unit.INSTANCE;
            case 12:
                return Unit.INSTANCE;
            case 13:
                return Unit.INSTANCE;
            case 14:
                return Unit.INSTANCE;
            case 15:
                int i2 = AppLanguageActivity.o0000OOO;
                return Unit.INSTANCE;
            case 16:
                int i3 = AppLanguageActivity.o0000OOO;
                return Unit.INSTANCE;
            case 17:
                return Unit.INSTANCE;
            case 18:
                int i4 = CustomViewReceiver.HISPj7KHQ7;
                return Unit.INSTANCE;
            case 19:
                int i5 = CustomViewReceiver.HISPj7KHQ7;
                return Unit.INSTANCE;
            case 20:
                int i6 = CustomViewReceiver.HISPj7KHQ7;
                return Unit.INSTANCE;
            case 21:
                int i7 = CustomViewReceiver.HISPj7KHQ7;
                return Unit.INSTANCE;
            case 22:
                int i8 = DeviceExtKt.HISPj7KHQ7;
                return "";
            case 23:
                return "";
            default:
                return CharDirectionality.directionalityMap_delegate$lambda$1();
        }
    }
}
