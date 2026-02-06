package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.adsdk.vDE.EM;
import com.bytedance.adsdk.vDE.rJU;
import com.bytedance.sdk.component.eV.Da;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class nO extends rJU {
    /* access modifiers changed from: private */
    public Map<String, Bitmap> Is = new HashMap();
    private String vDE;

    public static class Is implements YWK {
        private final Map<String, Bitmap> EM;
        private final String Eq;
        private final WeakReference<nO> Is;
        private final com.bytedance.adsdk.vDE.nO vDE;

        public Is(nO nOVar, com.bytedance.adsdk.vDE.nO nOVar2, String str, Map<String, Bitmap> map) {
            this.Is = new WeakReference<>(nOVar);
            this.vDE = nOVar2;
            this.Eq = str;
            this.EM = map;
        }

        public void Is(int i, String str, Throwable th) {
        }

        public void Is(PLq pLq) {
            Object vDE2 = pLq.vDE();
            if (vDE2 instanceof Bitmap) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap((Bitmap) vDE2, this.vDE.Is(), this.vDE.vDE(), false);
                this.EM.put(this.Eq, createScaledBitmap);
                nO nOVar = this.Is.get();
                if (nOVar != null) {
                    nOVar.Is(this.vDE.Da(), createScaledBitmap);
                }
            }
        }
    }

    public nO(Context context) {
        super(context);
    }

    public void Da() {
        if (!TextUtils.isEmpty(this.vDE)) {
            setProgress(0.0f);
            Is(true);
            setAnimationFromUrl(this.vDE);
            setImageAssetDelegate(new EM() {
                public Bitmap Is(final com.bytedance.adsdk.vDE.nO nOVar) {
                    final String Da = nOVar.Da();
                    String nO = nOVar.nO();
                    String VH = nOVar.VH();
                    if (TextUtils.equals(Da, "image_0") && TextUtils.equals(VH, "Lark20201123-180048_2.png")) {
                        VH = "hand.png";
                    }
                    Bitmap bitmap = (Bitmap) nO.this.Is.get(Da);
                    if (bitmap != null) {
                        return bitmap;
                    }
                    if (TextUtils.isEmpty(nO) || !TextUtils.isEmpty(VH)) {
                        nO = (TextUtils.isEmpty(VH) || !TextUtils.isEmpty(nO)) ? (TextUtils.isEmpty(VH) || TextUtils.isEmpty(nO)) ? "" : C2371HISPj7KHQ7.OyIbF7L6XB(nO, VH) : VH;
                    }
                    if (TextUtils.isEmpty(nO)) {
                        return null;
                    }
                    com.bytedance.sdk.component.eV.nO Is2 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().eV().Is(nO).Eq(2).Is((Da) new Da() {
                        public Bitmap Is(Bitmap bitmap) {
                            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, nOVar.Is(), nOVar.vDE(), false);
                            nO.this.Is.put(Da, createScaledBitmap);
                            return createScaledBitmap;
                        }
                    });
                    nO nOVar2 = nO.this;
                    Is2.Is((YWK) new Is(nOVar2, nOVar, Da, nOVar2.Is));
                    return (Bitmap) nO.this.Is.get(Da);
                }
            });
            Is();
        }
    }

    public void setAnimationsLoop(boolean z) {
    }

    public void setData(Map<String, String> map) {
    }

    public void setImageLottieTosPath(String str) {
        this.vDE = str;
    }

    public void setLottieAdDescMaxLength(int i) {
    }

    public void setLottieAdTitleMaxLength(int i) {
    }

    public void setLottieAppNameMaxLength(int i) {
    }
}
