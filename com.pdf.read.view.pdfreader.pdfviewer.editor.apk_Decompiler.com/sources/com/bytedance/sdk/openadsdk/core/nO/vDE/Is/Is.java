package com.bytedance.sdk.openadsdk.core.nO.vDE.Is;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.bytedance.adsdk.ugeno.Eq.vDE;
import com.bytedance.adsdk.ugeno.Is;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.eV;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.adsdk.vDE.EM;
import com.bytedance.adsdk.vDE.nO;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.HashMap;

public class Is extends Eq<vDE> {
    protected String Is;
    protected HashMap<String, Bitmap> YOp = new HashMap<>();
    private String Zs = "images";
    @Deprecated
    private boolean eC;
    private boolean nr;
    private boolean ob;
    protected ImageView.ScaleType qd = ImageView.ScaleType.FIT_CENTER;
    protected ImageView.ScaleType rQ = ImageView.ScaleType.FIT_XY;
    private float rmy;
    private float sBS = 1.0f;
    private int tm;
    private boolean wt = true;

    public Is(Context context) {
        super(context);
    }

    private String PLq(String str) {
        return (!TextUtils.isEmpty(str) && str.contains(ImagesContract.LOCAL)) ? str.contains("shake_phone") ? "lottie_json/shake_phone.json" : str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "" : "";
    }

    private ImageView.ScaleType eAq(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    c = 0;
                    break;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    c = 1;
                    break;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    c = 2;
                    break;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    c = 3;
                    break;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    c = 4;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c = 5;
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private ImageView.ScaleType vZ(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    c = 0;
                    break;
                }
                break;
            case 101393:
                if (str.equals("fit")) {
                    c = 1;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c = 2;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 3;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 4:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_CENTER;
            case 2:
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    public void EM() {
        T t = this.eV;
        if (t != null && this.wt) {
            ((vDE) t).Is();
        }
    }

    /* renamed from: Eq */
    public vDE Is() {
        vDE vde = new vDE(this.vDE);
        vde.Is(this);
        return vde;
    }

    public void vDE() {
        super.vDE();
        ((vDE) this.eV).setProgress(this.rmy);
        if (this.sBS <= 0.0f) {
            this.sBS = 1.0f;
        }
        ((vDE) this.eV).setSpeed(this.sBS);
        if (this.Is.startsWith(ImagesContract.LOCAL)) {
            ((vDE) this.eV).setAnimation(PLq(this.Is));
            ((vDE) this.eV).setImageAssetsFolder(this.Zs);
        } else {
            ((vDE) this.eV).setAnimationFromUrl(this.Is);
        }
        ((vDE) this.eV).setImageAssetDelegate(new EM() {
            public Bitmap Is(final nO nOVar) {
                final String str;
                if (nOVar == null) {
                    return null;
                }
                String nO = nOVar.nO();
                String VH = nOVar.VH();
                if (!TextUtils.isEmpty(nO) && TextUtils.isEmpty(VH)) {
                    str = vDE.Is(nO, Is.this.EM);
                } else if (!TextUtils.isEmpty(VH) && TextUtils.isEmpty(nO)) {
                    str = vDE.Is(VH, Is.this.EM);
                } else if (TextUtils.isEmpty(VH) || TextUtils.isEmpty(nO)) {
                    str = null;
                } else {
                    str = vDE.Is(nO, Is.this.EM) + vDE.Is(VH, Is.this.EM);
                }
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                Bitmap bitmap = Is.this.YOp.get(str);
                if (bitmap != null) {
                    return bitmap;
                }
                eV.Is().vDE().Is(Is.this.VH, str, new Is.C0035Is() {
                    public void Is(Bitmap bitmap) {
                        if (bitmap != null) {
                            final Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, nOVar.Is(), nOVar.vDE(), false);
                            Is.this.YOp.put(str, createScaledBitmap);
                            Da.Is(new Runnable() {
                                public void run() {
                                    ((vDE) Is.this.eV).Is(nOVar.Da(), createScaledBitmap);
                                }
                            });
                        }
                    }
                });
                return Is.this.YOp.get(str);
            }
        });
        if (vW()) {
            ((vDE) this.eV).setScaleType(this.rQ);
        } else {
            ((vDE) this.eV).setScaleType(this.qd);
        }
        if (vW()) {
            ((vDE) this.eV).setRepeatCount(this.tm);
        } else {
            ((vDE) this.eV).Is(this.eC);
        }
        if (vW()) {
            T t = this.eV;
            if (t != null && this.wt) {
                ((vDE) t).Is();
                return;
            }
            return;
        }
        T t2 = this.eV;
        if (t2 != null) {
            ((vDE) t2).Is();
        }
    }

    public void Is(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            super.Is(str, str2);
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1878130163:
                    if (str.equals("scaleMode")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1877911644:
                    if (str.equals("scaleType")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                        c = 2;
                        break;
                    }
                    break;
                case -878289888:
                    if (str.equals("imagePath")) {
                        c = 3;
                        break;
                    }
                    break;
                case -291235277:
                    if (str.equals("autoReverse")) {
                        c = 4;
                        break;
                    }
                    break;
                case 114148:
                    if (str.equals("src")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3327652:
                    if (str.equals("loop")) {
                        c = 6;
                        break;
                    }
                    break;
                case 109641799:
                    if (str.equals("speed")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1438608771:
                    if (str.equals("autoPlay")) {
                        c = 8;
                        break;
                    }
                    break;
                case 1439562083:
                    if (str.equals("autoplay")) {
                        c = 9;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.rQ = vZ(str2);
                    return;
                case 1:
                    this.qd = eAq(str2);
                    return;
                case 2:
                    this.rmy = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 3:
                    this.Zs = str2;
                    return;
                case 4:
                    this.ob = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, false);
                    return;
                case 5:
                    this.Is = com.bytedance.sdk.openadsdk.core.nO.Eq.Is(str2);
                    return;
                case 6:
                    if (vW()) {
                        this.tm = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0);
                        return;
                    } else {
                        this.eC = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, false);
                        return;
                    }
                case 7:
                    this.sBS = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 1.0f);
                    return;
                case 8:
                    this.nr = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, false);
                    return;
                case 9:
                    this.wt = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, true);
                    return;
                default:
                    return;
            }
        }
    }

    public void Is(AnimatorListenerAdapter animatorListenerAdapter) {
        ((vDE) this.eV).Is((Animator.AnimatorListener) animatorListenerAdapter);
    }
}
