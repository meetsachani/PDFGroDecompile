package oOOO0O0O.o0o0OO;

import android.content.Context;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C6254BsUTWEAMAI implements OnPaidEventListener {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Context o0000OOO;
    public final /* synthetic */ String o0000OOo;

    public /* synthetic */ C6254BsUTWEAMAI(Context context, String str, String str2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
        this.o0000OOO = context;
        this.o0000OOo = str2;
    }

    public final void onPaidEvent(AdValue adValue) {
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(adValue, "adValue");
                Function6 eyd3OXAZgV = C6287DxDJysLV5r.eyd3OXAZgV();
                String string = this.o0000OOO.getResources().getString(R.string.ADLIB_CONST_PAID_AD_IMPRESSION);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                Long valueOf = Long.valueOf(adValue.getValueMicros());
                String currencyCode = adValue.getCurrencyCode();
                C8255OooO0o0.OooOO0o(currencyCode, "getCurrencyCode(...)");
                eyd3OXAZgV.invoke(this.o0000OO, string, valueOf, currencyCode, Integer.valueOf(adValue.getPrecisionType()), this.o0000OOo);
                C6287DxDJysLV5r.R7N8DF4OVS().invoke(Long.valueOf(adValue.getValueMicros()));
                Function2 BsUTWEAMAI = C6287DxDJysLV5r.BsUTWEAMAI();
                String currencyCode2 = adValue.getCurrencyCode();
                C8255OooO0o0.OooOO0o(currencyCode2, "getCurrencyCode(...)");
                BsUTWEAMAI.invoke(currencyCode2, Long.valueOf(adValue.getValueMicros()));
                return;
            default:
                C8255OooO0o0.OooOOO0(adValue, "adValue");
                Function6 eyd3OXAZgV2 = C6287DxDJysLV5r.eyd3OXAZgV();
                String string2 = this.o0000OOO.getResources().getString(R.string.ADLIB_CONST_PAID_AD_IMPRESSION);
                C8255OooO0o0.OooOO0o(string2, "getString(...)");
                Long valueOf2 = Long.valueOf(adValue.getValueMicros());
                String currencyCode3 = adValue.getCurrencyCode();
                C8255OooO0o0.OooOO0o(currencyCode3, "getCurrencyCode(...)");
                eyd3OXAZgV2.invoke(this.o0000OO, string2, valueOf2, currencyCode3, Integer.valueOf(adValue.getPrecisionType()), this.o0000OOo);
                C6287DxDJysLV5r.R7N8DF4OVS().invoke(Long.valueOf(adValue.getValueMicros()));
                Function2 BsUTWEAMAI2 = C6287DxDJysLV5r.BsUTWEAMAI();
                String currencyCode4 = adValue.getCurrencyCode();
                C8255OooO0o0.OooOO0o(currencyCode4, "getCurrencyCode(...)");
                BsUTWEAMAI2.invoke(currencyCode4, Long.valueOf(adValue.getValueMicros()));
                return;
        }
    }
}
