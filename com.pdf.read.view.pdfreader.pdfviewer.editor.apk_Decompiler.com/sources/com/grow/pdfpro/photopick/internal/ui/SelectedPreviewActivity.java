package com.grow.pdfpro.photopick.internal.ui;

import android.os.Bundle;
import com.grow.pdfpro.photopick.internal.ui.widget.CheckView;
import java.util.ArrayList;
import oOOO0O0O.o0oOoOoO.C6406eyd3OXAZgV;
import oOOO0O0O.o0oOooo0.C6432DxDJysLV5r;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.o0oo0000.OooO00o;

public final class SelectedPreviewActivity extends BasePreviewActivity {
    public final void onBackPressedCallback(boolean z) {
    }

    public final void onCreate(Bundle bundle) {
        CheckView checkView;
        CheckView checkView2;
        OooO00o OooO0oO;
        super.onCreate(bundle);
        if (!C6435eyd3OXAZgV.INSTANCE.eyd3OXAZgV) {
            setResult(0);
            finish();
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra("extra_default_bundle");
        ArrayList parcelableArrayList = bundleExtra != null ? bundleExtra.getParcelableArrayList("state_selection") : null;
        if (!(parcelableArrayList == null || (OooO0oO = OooO0oO()) == null)) {
            OooO0oO.Wja3o2vx62(parcelableArrayList);
        }
        OooO00o OooO0oO2 = OooO0oO();
        if (OooO0oO2 != null) {
            OooO0oO2.notifyDataSetChanged();
        }
        C6432DxDJysLV5r OooO = OooO();
        if (OooO == null || !OooO.HISPj7KHQ7) {
            C6406eyd3OXAZgV OooO0o = OooO0o();
            if (!(OooO0o == null || (checkView = OooO0o.DxDJysLV5r) == null)) {
                checkView.setChecked(true);
            }
        } else {
            C6406eyd3OXAZgV OooO0o2 = OooO0o();
            if (!(OooO0o2 == null || (checkView2 = OooO0o2.DxDJysLV5r) == null)) {
                checkView2.setCheckedNum(1);
            }
        }
        OooOO0O(0);
    }
}
