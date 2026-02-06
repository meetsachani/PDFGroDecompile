package oOOO0O0O.o0o0OO;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.ads.nativead.AdChoicesView;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.ironsource.sdk.controller.f;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.io.File;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0oOoo.C6415eyd3OXAZgV;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooo00.C7108HISPj7KHQ7;
import oOOO0O0O.oO0000O.HISPj7KHQ7;
import oOOO0O0O.oO000O0O.OooO00o;
import oOOO0O0O.oO000Ooo.C7226OooOo0o;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o0o0OO.OyIbF7L6XB  reason: case insensitive filesystem */
public final /* synthetic */ class C6259OyIbF7L6XB implements Function1 {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C6259OyIbF7L6XB(MasterDocsEntity masterDocsEntity, Context context, C7226OooOo0o oooOo0o, C6415eyd3OXAZgV eyd3oxazgv, C7108HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = 1;
        this.o0000OOO = masterDocsEntity;
        this.o0000OO = context;
        this.o0000OOo = oooOo0o;
        this.o0000Oo0 = eyd3oxazgv;
        this.o0000Oo = hISPj7KHQ7;
    }

    public final Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        boolean z = false;
        Object obj2 = this.o0000Oo;
        Context context = this.o0000OO;
        Object obj3 = this.o0000Oo0;
        Object obj4 = this.o0000OOo;
        Object obj5 = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                AdDataModel adDataModel = (AdDataModel) obj;
                C6256HISPj7KHQ7 hISPj7KHQ7 = (C6256HISPj7KHQ7) obj5;
                NativeAdListener nativeAdListener = (NativeAdListener) obj4;
                if ((adDataModel != null ? adDataModel.getMNativeAd() : null) == null) {
                    hISPj7KHQ7.eyd3OXAZgV();
                    if (nativeAdListener == null) {
                        return null;
                    }
                    nativeAdListener.onAdFailToLoad();
                    return Unit.INSTANCE;
                }
                if (nativeAdListener != null) {
                    nativeAdListener.onAdLoad();
                }
                ((FrameLayout) obj3).setVisibility(0);
                hISPj7KHQ7.BsUTWEAMAI();
                NativeAd mNativeAd = adDataModel.getMNativeAd();
                C8255OooO0o0.OooOO0(mNativeAd);
                String mNativeAdId = adDataModel.getMNativeAdId();
                String mAdUnitName = adDataModel.getMAdUnitName();
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(mNativeAdId, f.b.c);
                C8255OooO0o0.OooOOO0(mAdUnitName, "mAdUnitName");
                NativeAdView HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
                if (HISPj7KHQ7 != null) {
                    if (mNativeAdId.length() > 0) {
                        AdAutoLogger.INSTANCE.logAdShow(context, AdDebugInfo.TYPE_NATIVE, mNativeAdId, mAdUnitName);
                    }
                    if (!(mNativeAd.getHeadline() == null || (textView4 = (TextView) HISPj7KHQ7.getHeadlineView()) == null)) {
                        textView4.setText(mNativeAd.getHeadline());
                    }
                    if (!(mNativeAd.getStore() == null || (textView3 = (TextView) HISPj7KHQ7.getStoreView()) == null)) {
                        textView3.setText(mNativeAd.getStore());
                    }
                    if (!(mNativeAd.getCallToAction() == null || (textView2 = (TextView) HISPj7KHQ7.getCallToActionView()) == null)) {
                        textView2.setText(mNativeAd.getCallToAction());
                    }
                    if (!(mNativeAd.getBody() == null || (textView = (TextView) HISPj7KHQ7.getBodyView()) == null)) {
                        textView.setText(mNativeAd.getBody());
                    }
                    if (mNativeAd.getStarRating() == null) {
                        View starRatingView = HISPj7KHQ7.getStarRatingView();
                        if (starRatingView != null) {
                            starRatingView.setVisibility(8);
                        }
                    } else {
                        TextView textView5 = (TextView) HISPj7KHQ7.getStarRatingView();
                        if (textView5 != null) {
                            textView5.setText(context.getResources().getString(R.string.ads_lib_rate, new Object[]{String.valueOf(mNativeAd.getStarRating())}));
                        }
                        View starRatingView2 = HISPj7KHQ7.getStarRatingView();
                        if (starRatingView2 != null) {
                            starRatingView2.setVisibility(0);
                        }
                    }
                    if (mNativeAd.getPrice() == null) {
                        View priceView = HISPj7KHQ7.getPriceView();
                        if (priceView != null) {
                            priceView.setVisibility(8);
                        }
                    } else {
                        TextView textView6 = (TextView) HISPj7KHQ7.getPriceView();
                        if (textView6 != null) {
                            textView6.setText(mNativeAd.getPrice());
                        }
                        View priceView2 = HISPj7KHQ7.getPriceView();
                        if (priceView2 != null) {
                            priceView2.setVisibility(0);
                        }
                    }
                    NativeAd.Image icon = mNativeAd.getIcon();
                    if (icon == null) {
                        View iconView = HISPj7KHQ7.getIconView();
                        if (iconView != null) {
                            iconView.setVisibility(4);
                        }
                    } else {
                        ImageView imageView = (ImageView) HISPj7KHQ7.getIconView();
                        if (imageView != null) {
                            imageView.setImageDrawable(icon.getDrawable());
                        }
                        ImageView imageView2 = (ImageView) HISPj7KHQ7.getIconView();
                        if (imageView2 != null) {
                            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        }
                        View iconView2 = HISPj7KHQ7.getIconView();
                        if (iconView2 != null) {
                            iconView2.setVisibility(0);
                        }
                    }
                    if (mNativeAd.getAdvertiser() == null) {
                        View advertiserView = HISPj7KHQ7.getAdvertiserView();
                        if (advertiserView != null) {
                            advertiserView.setVisibility(4);
                        }
                    } else {
                        TextView textView7 = (TextView) HISPj7KHQ7.getAdvertiserView();
                        if (textView7 != null) {
                            textView7.setText(mNativeAd.getAdvertiser());
                        }
                        View advertiserView2 = HISPj7KHQ7.getAdvertiserView();
                        if (advertiserView2 != null) {
                            advertiserView2.setVisibility(0);
                        }
                    }
                    if (HISPj7KHQ7.getMediaView() != null) {
                        MediaView mediaView = HISPj7KHQ7.getMediaView();
                        if (mediaView != null) {
                            mediaView.setImageScaleType(ImageView.ScaleType.FIT_CENTER);
                        }
                        MediaView mediaView2 = HISPj7KHQ7.getMediaView();
                        if (mediaView2 != null) {
                            mediaView2.setVisibility(0);
                        }
                    }
                    if (mNativeAd.getAdChoicesInfo() != null) {
                        HISPj7KHQ7.setAdChoicesView(new AdChoicesView(context));
                    }
                    HISPj7KHQ7.setNativeAd(mNativeAd);
                    Pair pair = (Pair) obj2;
                    if (pair != null) {
                        int i = -2;
                        int intValue = ((Number) pair.getFirst()).intValue() == -1 ? -2 : ((Number) pair.getFirst()).intValue() == -2 ? -1 : ((Number) pair.getFirst()).intValue();
                        if (((Number) pair.getSecond()).intValue() != -1) {
                            i = ((Number) pair.getSecond()).intValue() == -2 ? -1 : ((Number) pair.getSecond()).intValue();
                        }
                        HISPj7KHQ7.setLayoutParams(new FrameLayout.LayoutParams(intValue, i));
                    }
                }
                return Unit.INSTANCE;
            case 1:
                View view = (View) obj;
                C8255OooO0o0.OooOOO0(view, "it");
                int i2 = C8065Wja3o2vx62.HISPj7KHQ7;
                C8065Wja3o2vx62.DxDJysLV5r(view);
                MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj5;
                if (C8259OooOO0O.Oooo0oo(new File(masterDocsEntity.getFilePath()))) {
                    new OooO00o(context, masterDocsEntity.getName()).show();
                } else {
                    if (masterDocsEntity.isChecked()) {
                        masterDocsEntity.setPassword("");
                    } else {
                        z = true;
                    }
                    masterDocsEntity.setChecked(z);
                    ((C7226OooOo0o) obj4).HISPj7KHQ7.setChecked(masterDocsEntity.isChecked());
                    ((C7108HISPj7KHQ7) obj2).getAbsoluteAdapterPosition();
                    MergeChooseFileActivity.OooO0oo((MergeChooseFileActivity) ((C3471R7N8DF4OVS) ((C6415eyd3OXAZgV) obj3)).o0000OO);
                }
                return Unit.INSTANCE;
            default:
                return HISPj7KHQ7.HISPj7KHQ7((AppCompatActivity) obj5, (HISPj7KHQ7) obj4, (Function0) obj3, (AppCompatActivity) context, (Function3) obj2, ((Boolean) obj).booleanValue());
        }
    }

    public /* synthetic */ C6259OyIbF7L6XB(Object obj, Object obj2, Object obj3, Context context, Object obj4, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
        this.o0000OO = context;
        this.o0000Oo = obj4;
    }
}
