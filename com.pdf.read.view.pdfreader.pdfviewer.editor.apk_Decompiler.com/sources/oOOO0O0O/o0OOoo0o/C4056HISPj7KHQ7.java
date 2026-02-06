package oOOO0O0O.o0OOOo0o;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.AppEventsLogger;
import com.google.ads.mediation.moloco.MolocoInterstitialAd;
import com.google.ads.mediation.moloco.MolocoNativeAd;
import com.google.ads.mediation.moloco.MolocoRewardedAd;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.grow.pdfpro.photopick.ui.MatisseActivity;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import com.grow.pdfpro.ui.activities.ShareImageActivity;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oOo0o.C6363HISPj7KHQ7;
import oOOO0O0O.o0oo000O.C6448HISPj7KHQ7;
import oOOO0O0O.o0oo00O0.C6453HISPj7KHQ7;
import oOOO0O0O.oO000O0O.C7208OooOo0;
import oOOO0O0O.oO000o0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0OOOo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4056HISPj7KHQ7 implements Function2 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4056HISPj7KHQ7(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return MolocoInterstitialAd.loadAd$lambda$0((MolocoInterstitialAd) obj3, (InterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 1:
                return MolocoNativeAd.loadAd$lambda$0((MolocoNativeAd) obj3, (NativeAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 2:
                return MolocoRewardedAd.loadAd$lambda$0((MolocoRewardedAd) obj3, (RewardedInterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 3:
                return C6363HISPj7KHQ7.HISPj7KHQ7((C6363HISPj7KHQ7) obj3, (String) obj, (String) obj2);
            case 4:
                return C6448HISPj7KHQ7.OooO0oo((C6448HISPj7KHQ7) obj3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            case 5:
                return C6453HISPj7KHQ7.Wja3o2vx62((C6453HISPj7KHQ7) obj3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            case 6:
                Integer num = (Integer) obj2;
                MatisseActivity.OooO0o((MatisseActivity) obj3, (Item) obj);
                return null;
            case 7:
                MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj;
                String str = (String) obj2;
                int i = PdfViewActivity.o0000OO;
                C8255OooO0o0.OooOOO0(masterDocsEntity, "document");
                C8255OooO0o0.OooOOO0(str, "pass");
                C2516DxDJysLV5r dxDJysLV5r = new C2516DxDJysLV5r(17, masterDocsEntity, str);
                PdfViewActivity pdfViewActivity = (PdfViewActivity) obj3;
                Intent intent = new Intent(pdfViewActivity, ShareImageActivity.class);
                dxDJysLV5r.invoke(intent);
                pdfViewActivity.startActivity(intent, (Bundle) null);
                return Unit.INSTANCE;
            case 8:
                String str2 = (String) obj;
                long longValue = ((Long) obj2).longValue();
                C8255OooO0o0.OooOOO0(str2, "currencyCode");
                AppEventsLogger newLogger = AppEventsLogger.Companion.newLogger((Context) obj3);
                Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r(AppEventsConstants.EVENT_PARAM_CURRENCY, str2);
                Unit unit = Unit.INSTANCE;
                newLogger.logEvent(AppEventsConstants.EVENT_NAME_AD_IMPRESSION, ((double) longValue) / 1000000.0d, DxDJysLV5r);
                return Unit.INSTANCE;
            case 9:
                return C7208OooOo0.OooO((C7208OooOo0) obj3, (String) obj, (String) obj2);
            default:
                return DxDJysLV5r.OooO0oo((DxDJysLV5r) obj3, (String) obj, (String) obj2);
        }
    }
}
