package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.vDE.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.EM.nO;
import com.bytedance.sdk.component.utils.Xfp;

public class SSI extends LinearLayout {
    private Is EM;
    private TextView Eq;
    private TextView Is;
    private nO bTR;
    private LinearLayout eV;
    /* access modifiers changed from: private */
    public rJU rJU;
    private Xfp vDE;

    public interface Is {
    }

    public SSI(@NonNull Context context, View view, nO nOVar) {
        super(context);
        this.bTR = nOVar;
        Is(context, view);
    }

    public TextView getTopTextView() {
        return this.Is;
    }

    public LinearLayout getWriggleLayout() {
        return this.eV;
    }

    public View getWriggleProgressIv() {
        return this.rJU;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.vDE == null) {
                this.vDE = new Xfp(getContext().getApplicationContext(), 2);
            }
            new Object() {
            };
            nO nOVar = this.bTR;
            if (nOVar != null) {
                nOVar.Eq();
                this.bTR.eV();
                this.bTR.rJU();
                this.bTR.Da();
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            rJU rju = this.rJU;
            if (rju != null) {
                rju.eV();
            }
        } catch (Exception unused) {
        }
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public void setOnShakeViewListener(Is is) {
        this.EM = is;
    }

    public void setShakeText(String str) {
        this.Eq.setText(str);
    }

    private void Is(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.eV = (LinearLayout) findViewById(2097610722);
        this.Is = (TextView) findViewById(2097610719);
        this.Eq = (TextView) findViewById(2097610718);
        rJU rju = (rJU) findViewById(2097610706);
        this.rJU = rju;
        rju.setAnimation("lottie_json/twist_multi_angle.json");
        this.rJU.setImageAssetsFolder("images/");
        this.rJU.Is(true);
    }

    public void Is() {
        postDelayed(new Runnable() {
            public void run() {
                try {
                    SSI.this.rJU.Is();
                } catch (Throwable unused) {
                }
            }
        }, 500);
    }
}
