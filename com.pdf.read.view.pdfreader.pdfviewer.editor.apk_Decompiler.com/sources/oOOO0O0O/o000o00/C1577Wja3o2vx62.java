package oOOO0O0O.o000o00;

import android.content.ClipData;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import com.facebook.gamingservices.Wja3o2vx62;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1563R7N8DF4OVS;

/* renamed from: oOOO0O0O.o000o00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1577Wja3o2vx62 extends InputConnectionWrapper {
    public final /* synthetic */ Wja3o2vx62 HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1577Wja3o2vx62(InputConnection inputConnection, Wja3o2vx62 wja3o2vx62) {
        super(inputConnection, false);
        this.HISPj7KHQ7 = wja3o2vx62;
    }

    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Bundle bundle2;
        C1575DxDJysLV5r dxDJysLV5r = inputContentInfo == null ? null : new C1575DxDJysLV5r(new eyd3OXAZgV(inputContentInfo));
        Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        wja3o2vx62.getClass();
        if ((i & 1) != 0) {
            try {
                dxDJysLV5r.DxDJysLV5r();
                Parcelable parcelable = (Parcelable) dxDJysLV5r.BsUTWEAMAI();
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
            }
        } else {
            bundle2 = bundle;
        }
        C1563R7N8DF4OVS r7n8df4ovs = new C1563R7N8DF4OVS(new ClipData(dxDJysLV5r.Wja3o2vx62(), new ClipData.Item(dxDJysLV5r.HISPj7KHQ7())), 2);
        r7n8df4ovs.DxDJysLV5r(dxDJysLV5r.eyd3OXAZgV());
        r7n8df4ovs.Wja3o2vx62(bundle2);
        if (C1550OoooOo0.OooO00o((View) wja3o2vx62.o0000OO, r7n8df4ovs.HISPj7KHQ7()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
