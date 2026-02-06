package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.VH;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.Is.Is.Eq;
import com.bytedance.sdk.component.adexpress.rJU.DaZ;
import com.bytedance.sdk.component.adexpress.rJU.nO;
import com.bytedance.sdk.component.adexpress.rJU.vZ;
import com.bytedance.sdk.component.eV.Da;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.eV.sWS;
import com.bytedance.sdk.component.utils.iEF;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class PLq extends rJU {
    private String Is;

    public static class Is implements Da {
        private final WeakReference<Context> Is;

        public Is(Context context) {
            this.Is = new WeakReference<>(context);
        }

        public Bitmap Is(Bitmap bitmap) {
            Context context = this.Is.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.EM.Is.Is(context, bitmap, 25);
            }
            return null;
        }
    }

    public static class vDE implements YWK {
        private WeakReference<View> Is;
        private Resources vDE;

        public vDE(View view, Resources resources) {
            this.Is = new WeakReference<>(view);
            this.vDE = resources;
        }

        public void Is(int i, String str, @Nullable Throwable th) {
        }

        public void Is(com.bytedance.sdk.component.eV.PLq pLq) {
            Object vDE2;
            View view = this.Is.get();
            if (view != null && (vDE2 = pLq.vDE()) != null && pLq.Eq() != null) {
                if (vDE2 instanceof Bitmap) {
                    view.setBackground(new BitmapDrawable(this.vDE, (Bitmap) vDE2));
                } else if (vDE2 instanceof Drawable) {
                    if (vDE2 instanceof AnimatedImageDrawable) {
                        ((AnimatedImageDrawable) vDE2).start();
                    }
                    view.setBackground((Drawable) vDE2);
                }
            }
        }
    }

    public PLq(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.EM.Da da) {
        super(context, dynamicRootView, da);
        if (!TextUtils.isEmpty(this.eAq.mKm()) && da.Dv()) {
            nO nOVar = new nO(context);
            nOVar.setAnimationsLoop(this.eAq.AE());
            nOVar.setImageLottieTosPath(this.eAq.mKm());
            nOVar.setLottieAppNameMaxLength(this.eAq.Jx());
            nOVar.setLottieAdTitleMaxLength(this.eAq.ZFE());
            nOVar.setLottieAdDescMaxLength(this.eAq.LD());
            nOVar.setData(da.ySz());
            this.sWS = nOVar;
        } else if (this.eAq.sWS() > 0.0f) {
            DaZ daZ = new DaZ(context);
            this.sWS = daZ;
            daZ.setXRound((int) bTR.Is(context, this.eAq.sWS()));
            ((DaZ) this.sWS).setYRound((int) bTR.Is(context, this.eAq.sWS()));
        } else if (!Da() && "arrowButton".equals(da.nO().vDE())) {
            com.bytedance.sdk.component.adexpress.dynamic.animation.view.vDE vde = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.vDE(context);
            vde.setBrickNativeValue(this.eAq);
            this.sWS = vde;
        } else if (VH.vDE(this.eAq.PLq())) {
            this.sWS = new vZ(context);
        } else {
            this.sWS = new ImageView(context);
        }
        this.Is = getImageKey();
        this.sWS.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(da.nO().vDE())) {
            if (this.eAq.vDE() > 0 || this.eAq.Is() > 0) {
                int min = Math.min(this.bTR, this.Da);
                this.bTR = min;
                this.Da = Math.min(min, this.Da);
                this.VH = (int) (bTR.Is(context, ((float) ((this.eAq.Is() / 2) + this.eAq.vDE())) + 0.5f) + ((float) this.VH));
            } else {
                int max = Math.max(this.bTR, this.Da);
                this.bTR = max;
                this.Da = Math.max(max, this.Da);
            }
            this.eAq.Is((float) (this.bTR / 2));
        }
        addView(this.sWS, new FrameLayout.LayoutParams(this.bTR, this.Da));
    }

    private boolean Is() {
        String eAq = this.eAq.eAq();
        if (this.eAq.ySz()) {
            return true;
        }
        if (TextUtils.isEmpty(eAq)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(eAq);
            return Math.abs((((float) this.bTR) / (((float) this.Da) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private String getImageKey() {
        Map<String, String> PLq = this.Bm.getRenderRequest().PLq();
        if (PLq == null || PLq.size() <= 0) {
            return null;
        }
        return PLq.get(this.eAq.PLq());
    }

    public boolean VH() {
        int i;
        super.VH();
        if (!TextUtils.isEmpty(this.eAq.mKm())) {
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        int i2 = 0;
        if ("arrowButton".equals(this.vZ.nO().vDE())) {
            ((ImageView) this.sWS).setImageResource(iEF.EM(this.PLq, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.sWS).getDrawable() != null) {
                ((ImageView) this.sWS).getDrawable().setAutoMirrored(true);
            }
            this.sWS.setPadding(0, 0, 0, 0);
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.sWS.setBackgroundColor(this.eAq.zN());
        String Eq = this.vZ.nO().Eq();
        if ("user".equals(Eq)) {
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.sWS).setColorFilter(this.eAq.bTR());
            ((ImageView) this.sWS).setImageDrawable(iEF.Eq(getContext(), "tt_user"));
            int i3 = this.bTR;
            ((ImageView) this.sWS).setPadding(i3 / 10, this.Da / 5, i3 / 10, 0);
        } else if (Eq != null && Eq.startsWith("@")) {
            try {
                ((ImageView) this.sWS).setImageResource(Integer.parseInt(Eq.substring(1)));
            } catch (Exception unused) {
            }
        }
        sWS eV = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().eV();
        String PLq = this.eAq.PLq();
        if (!TextUtils.isEmpty(PLq) && !PLq.startsWith("http:") && !PLq.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.Bm;
            PLq = com.bytedance.sdk.component.adexpress.dynamic.eV.VH.vDE(PLq, (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) ? null : this.Bm.getRenderRequest().Xfp());
        }
        Eq Eq2 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq();
        if (Eq2 != null) {
            i2 = Eq2.sWS();
            i = Eq2.YWK();
        } else {
            i = 0;
        }
        com.bytedance.sdk.component.eV.nO eV2 = eV.Is(PLq).Is(this.Is).Is(this.bTR).vDE(this.Da).EM(i2).eV(i);
        String Bm = this.Bm.getRenderRequest().Bm();
        if (!TextUtils.isEmpty(Bm)) {
            eV2.vDE(Bm);
        }
        if (Is()) {
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.FIT_CENTER);
            eV2.Is(Bitmap.Config.ARGB_4444).Eq(2).Is((Da) new Is(this.PLq)).Is((YWK) new vDE(this.sWS, getResources()));
        } else {
            if (EM.vDE()) {
                eV2.Eq(1).Is((ImageView) this.sWS);
            }
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.sWS instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return true;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = ((ImageView) this.sWS).getDrawable();
        if (drawable instanceof AnimatedImageDrawable) {
            ((AnimatedImageDrawable) drawable).start();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = ((ImageView) this.sWS).getDrawable();
        if (drawable instanceof AnimatedImageDrawable) {
            ((AnimatedImageDrawable) drawable).stop();
        }
    }
}
