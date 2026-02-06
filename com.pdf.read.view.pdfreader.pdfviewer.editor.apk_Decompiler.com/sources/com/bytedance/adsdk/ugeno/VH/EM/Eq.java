package com.bytedance.adsdk.ugeno.VH.EM;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.Is;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.bTR.EM;
import com.bytedance.adsdk.ugeno.core.PLq;
import com.bytedance.adsdk.ugeno.core.rJU;
import com.bytedance.adsdk.ugeno.eV;

public class Eq extends com.bytedance.adsdk.ugeno.vDE.Eq<Is> {
    protected String Is;
    protected ImageView.ScaleType YOp = ImageView.ScaleType.FIT_XY;
    private int Zs = -1;
    /* access modifiers changed from: private */
    public float eC = -1.0f;
    /* access modifiers changed from: private */
    public float ob = -1.0f;
    protected boolean qd;
    protected String rQ;

    public Eq(Context context) {
        super(context);
    }

    private ImageView.ScaleType PLq(String str) {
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
            case 101393:
                if (str.equals("fit")) {
                    c = 4;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c = 5;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 6;
                    break;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    c = 7;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c = 8;
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c = 9;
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
            case 4:
            case 8:
                return ImageView.ScaleType.FIT_CENTER;
            case 5:
            case 9:
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private void VH() {
        if (!TextUtils.isEmpty(this.Is)) {
            ((Is) this.eV).setImageDrawable((Drawable) null);
            if (this.Is.startsWith("local://")) {
                try {
                    String replace = this.Is.replace("local://", "");
                    if (TextUtils.equals(Eq(), "raw")) {
                        ((Is) this.eV).setImageResource(EM.Is(this.vDE, replace));
                    } else {
                        ((Is) this.eV).setImageResource(EM.vDE(this.vDE, replace));
                    }
                } catch (Throwable unused) {
                }
            } else if (this.Is.startsWith("@")) {
                try {
                    ((Is) this.eV).setImageResource(Integer.parseInt(this.Is.substring(1)));
                } catch (Exception unused2) {
                }
            } else {
                nO();
            }
        }
    }

    private void nO() {
        if (this.ob > 0.0f) {
            eV.Is().vDE().Is(this.VH, this.Is, new Is.C0035Is() {
                public void Is(Bitmap bitmap) {
                    if (bitmap != null) {
                        if (Eq.this.uiI != null) {
                            rJU unused = Eq.this.uiI;
                        }
                        final Bitmap Is2 = Da.Is(Eq.this.vDE, bitmap, (int) Eq.this.ob);
                        if (Is2 != null) {
                            Da.Is(new Runnable() {
                                public void run() {
                                    ((Is) Eq.this.eV).setImageBitmap(Is2);
                                }
                            });
                        }
                        Eq eq = Eq.this;
                        if (eq.qd || eq.eC > 0.0f) {
                            Bitmap Is3 = Da.Is(Eq.this.vDE, bitmap, Eq.this.eC > 0.0f ? (int) Eq.this.eC : 10);
                            if (Is3 != null) {
                                final BitmapDrawable bitmapDrawable = new BitmapDrawable(Eq.this.vDE.getResources(), Is3);
                                Da.Is(new Runnable() {
                                    public void run() {
                                        ((Is) Eq.this.eV).setBackground(bitmapDrawable);
                                    }
                                });
                            }
                        }
                    } else if (Eq.this.uiI != null) {
                        rJU unused2 = Eq.this.uiI;
                    }
                }
            });
            return;
        }
        Is vDE = eV.Is().vDE();
        PLq pLq = this.VH;
        String str = this.Is;
        T t = this.eV;
        vDE.Is(pLq, str, (ImageView) t, ((Is) t).getWidth(), ((Is) this.eV).getHeight(), new Is.C0035Is() {
            public void Is(Bitmap bitmap) {
                if (bitmap == null) {
                    if (Eq.this.uiI != null) {
                        rJU unused = Eq.this.uiI;
                    }
                } else if (Eq.this.uiI != null) {
                    rJU unused2 = Eq.this.uiI;
                }
            }
        });
        if (this.qd || this.eC > 0.0f) {
            eV.Is().vDE().Is(this.VH, this.Is, new Is.C0035Is() {
                public void Is(Bitmap bitmap) {
                    if (bitmap != null) {
                        final Bitmap Is2 = Da.Is(Eq.this.vDE, bitmap, Eq.this.eC > 0.0f ? (int) Eq.this.eC : 10);
                        Da.Is(new Runnable() {
                            public void run() {
                                if (Is2 != null) {
                                    ((Is) Eq.this.eV).setBackground(new BitmapDrawable(Eq.this.vDE.getResources(), Is2));
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    public void Da() {
        super.Da();
        Drawable drawable = ((Is) this.eV).getDrawable();
        if (drawable instanceof AnimatedImageDrawable) {
            ((AnimatedImageDrawable) drawable).stop();
        }
    }

    /* renamed from: EM */
    public Is Is() {
        Is is = new Is(this.vDE);
        is.Is((com.bytedance.adsdk.ugeno.EM) this);
        return is;
    }

    public String Eq() {
        return this.rQ;
    }

    public void bTR() {
        super.bTR();
        ((Is) this.eV).post(new Runnable() {
            public void run() {
                Drawable drawable = ((Is) Eq.this.eV).getDrawable();
                if (drawable instanceof AnimatedImageDrawable) {
                    ((AnimatedImageDrawable) drawable).start();
                }
            }
        });
    }

    public void eAq(String str) {
        this.Is = str;
    }

    public void vDE() {
        super.vDE();
        VH();
        ((Is) this.eV).setScaleType(this.YOp);
        ((Is) this.eV).setBorderColor(this.pM);
        ((Is) this.eV).setCornerRadius(this.OD);
        ((Is) this.eV).setBorderWidth(this.UJ);
        int i = this.Zs;
        if (i != -1) {
            ((Is) this.eV).setColorFilter(i);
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
                case -878696350:
                    if (str.equals("imageBlur")) {
                        c = 2;
                        break;
                    }
                    break;
                case -372324943:
                    if (str.equals("isBgGaussianBlur")) {
                        c = 3;
                        break;
                    }
                    break;
                case 114148:
                    if (str.equals("src")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1327599912:
                    if (str.equals("tintColor")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1675225991:
                    if (str.equals("imageBgBlur")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    this.YOp = PLq(str2);
                    return;
                case 2:
                    this.ob = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, -1.0f);
                    return;
                case 3:
                    this.qd = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, false);
                    return;
                case 4:
                    this.Is = str2;
                    return;
                case 5:
                    this.Zs = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2);
                    return;
                case 6:
                    this.eC = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, -1.0f);
                    return;
                default:
                    return;
            }
        }
    }
}
