package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.Is.Eq.vDE;
import com.bytedance.sdk.openadsdk.Is.eV.Is;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sWS;

public class TTAdActivity extends TTBaseActivity {
    private vDE Is;

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        vDE vde = this.Is;
        if (vde != null) {
            vde.Is((Activity) this);
        }
    }

    public void onBackPressed() {
        vDE vde = this.Is;
        if (vde == null) {
            super.onBackPressed();
        } else {
            vde.rJU();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Is vDE = DaZ.Is().vDE();
        vDE Eq = DaZ.Is().Eq();
        feP Is2 = com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.eAq.EM.vDE) null);
        if (Is2 != null) {
            vDE vde = new vDE(this, Is2);
            this.Is = vde;
            vde.Is(this, bundle, vDE, Eq);
            com.bytedance.sdk.openadsdk.utils.vDE.Is(Is2);
            return;
        }
        finish();
    }

    public void onDestroy() {
        super.onDestroy();
        vDE vde = this.Is;
        if (vde != null) {
            vde.eV(this);
        }
        DaZ.Is().Is((Is) null);
        DaZ.Is().Is((vDE) null);
        sWS.Is();
    }

    public void onPause() {
        super.onPause();
        vDE vde = this.Is;
        if (vde != null) {
            vde.Eq(this);
        }
    }

    public void onResume() {
        super.onResume();
        vDE vde = this.Is;
        if (vde != null) {
            vde.vDE(this);
        }
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        vDE vde = this.Is;
        if (vde != null) {
            vde.Is(this, bundle);
        }
    }

    public void onStart() {
        super.onStart();
        vDE vde = this.Is;
        if (vde != null) {
            vde.Is(this);
        }
    }

    public void onStop() {
        super.onStop();
        vDE vde = this.Is;
        if (vde != null) {
            vde.EM(this);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        vDE vde = this.Is;
        if (vde != null) {
            vde.Is(z);
        }
    }
}
