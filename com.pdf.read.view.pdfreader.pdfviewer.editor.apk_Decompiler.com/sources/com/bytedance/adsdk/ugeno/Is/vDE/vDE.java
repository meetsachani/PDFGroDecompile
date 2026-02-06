package com.bytedance.adsdk.ugeno.Is.vDE;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.Is.eV;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.TreeMap;

public class vDE extends Is {

    /* renamed from: com.bytedance.adsdk.ugeno.Is.vDE.vDE$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.bytedance.adsdk.ugeno.Is.eV[] r0 = com.bytedance.adsdk.ugeno.Is.eV.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.TRANSLATE_X     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.TRANSLATE_Y     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.SCALE_X     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.SCALE_Y     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x003e }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.ROTATE_X     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.ROTATE_Y     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.ROTATE_Z     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.ALPHA     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x006c }
                com.bytedance.adsdk.ugeno.Is.eV r1 = com.bytedance.adsdk.ugeno.Is.eV.BORDER_RADIUS     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Is.vDE.vDE.AnonymousClass1.<clinit>():void");
        }
    }

    public vDE(Context context, Eq eq, String str, TreeMap<Float, String> treeMap) {
        super(context, eq, str, treeMap);
    }

    public void Is(float f, String str) {
        this.eV.add(Keyframe.ofFloat(f, (this.vDE.startsWith(eV.TRANSLATE.Is()) || this.EM == eV.BORDER_RADIUS) ? Da.Is(this.Is, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str, 0.0f)) : com.bytedance.adsdk.ugeno.bTR.Eq.Is(str, 0.0f)));
    }

    public TypeEvaluator rJU() {
        return new FloatEvaluator();
    }

    public void vDE() {
        float f;
        switch (AnonymousClass1.Is[this.EM.ordinal()]) {
            case 1:
                f = this.bTR.sWS();
                break;
            case 2:
                f = this.bTR.YWK();
                break;
            case 3:
                f = this.bTR.uQ();
                break;
            case 4:
                f = this.bTR.ID();
                break;
            case 5:
                f = this.bTR.Dv();
                if (this.bTR.PLq() != null) {
                    this.bTR.PLq().setCameraDistance(10000.0f);
                    break;
                }
                break;
            case 6:
                f = this.bTR.ySz();
                if (this.bTR.PLq() != null) {
                    this.bTR.PLq().setCameraDistance(10000.0f);
                    break;
                }
                break;
            case 7:
                f = this.bTR.feP();
                break;
            case 8:
                f = this.bTR.HO();
                break;
            case 9:
                f = this.bTR.iEF();
                break;
            default:
                f = 0.0f;
                break;
        }
        this.eV.add(Keyframe.ofFloat(0.0f, f));
    }
}
