package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.VH;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.component.eV.Da;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.eV.nO;
import com.bytedance.sdk.component.utils.DaZ;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class rJU extends eV {
    private static String ySz = "";
    protected VH Dv;
    private Runnable Is;
    /* access modifiers changed from: private */
    public volatile boolean feP = true;
    private Runnable vDE;

    public static class Eq implements Da {
        private final WeakReference<Context> Is;
        private final int vDE;

        public Eq(Context context, int i) {
            this.Is = new WeakReference<>(context);
            this.vDE = i;
        }

        public Bitmap Is(Bitmap bitmap) {
            Context context = this.Is.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.EM.Is.Is(context, bitmap, this.vDE);
            }
            return null;
        }
    }

    public static class Is implements YWK {
        private final com.bytedance.sdk.component.adexpress.dynamic.EM.Da Eq;
        private final WeakReference<View> Is;
        private final WeakReference<DynamicRootView> vDE;

        public Is(View view, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.EM.Da da) {
            this.Is = new WeakReference<>(view);
            this.vDE = new WeakReference<>(dynamicRootView);
            this.Eq = da;
        }

        public void Is(int i, String str, @Nullable Throwable th) {
        }

        public void Is(PLq pLq) {
            Drawable drawable;
            View view = this.Is.get();
            Object vDE2 = pLq.vDE();
            if (vDE2 instanceof Bitmap) {
                drawable = new BitmapDrawable((Bitmap) vDE2);
            } else if (vDE2 instanceof Drawable) {
                if (vDE2 instanceof AnimatedImageDrawable) {
                    ((AnimatedImageDrawable) vDE2).start();
                }
                drawable = (Drawable) vDE2;
            } else {
                drawable = null;
            }
            if (!EM.vDE()) {
                DynamicRootView dynamicRootView = this.vDE.get();
                if (dynamicRootView != null) {
                    if ("open_ad".equals(dynamicRootView.getRenderRequest().EM()) || "splash_ad".equals(dynamicRootView.getRenderRequest().EM())) {
                        view.setBackground(drawable);
                    } else {
                        view.setBackground(drawable);
                    }
                }
            } else if (view != null) {
                view.setBackground(drawable);
                com.bytedance.sdk.component.adexpress.dynamic.EM.Da da = this.Eq;
                if (da != null && da.nO() != null && 6 == this.Eq.nO().Is() && view.getBackground() != null) {
                    view.getBackground().setAutoMirrored(true);
                }
            }
        }
    }

    public static class vDE implements YWK {
        private final WeakReference<View> Is;
        private final WeakReference<eV> vDE;

        public vDE(View view, eV eVVar) {
            this.Is = new WeakReference<>(view);
            this.vDE = new WeakReference<>(eVVar);
        }

        public void Is(int i, String str, @Nullable Throwable th) {
        }

        public void Is(PLq pLq) {
            Object vDE2;
            eV eVVar;
            View view = this.Is.get();
            if (view != null && (vDE2 = pLq.vDE()) != null && pLq.Eq() != null && (eVVar = this.vDE.get()) != null && (vDE2 instanceof Bitmap)) {
                view.setBackground(eVVar.Is((Bitmap) vDE2));
            }
        }
    }

    public rJU(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.EM.Da da) {
        super(context, dynamicRootView, da);
        setTag(Integer.valueOf(getClickArea()));
        String vDE2 = da.nO().vDE();
        if ("logo-union".equals(vDE2)) {
            dynamicRootView.setLogoUnionHeight(this.Da - ((int) bTR.Is(context, (float) (this.eAq.Is() + this.eAq.vDE()))));
        } else if ("scoreCountWithIcon".equals(vDE2)) {
            dynamicRootView.setScoreCountWithIcon(this.Da - ((int) bTR.Is(context, (float) (this.eAq.Is() + this.eAq.vDE()))));
        }
    }

    /* access modifiers changed from: private */
    public Drawable Eq(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String str2 = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i));
                } else if (jSONArray.getString(i).endsWith("deg")) {
                    str2 = jSONArray.getString(i);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = com.bytedance.sdk.component.adexpress.dynamic.EM.bTR.Is(((String) arrayList.get(i2)).substring(0, 7));
            }
            GradientDrawable Is2 = Is(Is(str2), iArr);
            Is2.setShape(0);
            Is2.setCornerRadius(bTR.Is(this.PLq, this.eAq.sWS()));
            return Is2;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String getBuildModel() {
        try {
            ySz = DaZ.Is();
        } catch (Throwable unused) {
            ySz = Build.MODEL;
        }
        if (TextUtils.isEmpty(ySz)) {
            ySz = Build.MODEL;
        }
        return ySz;
    }

    private String vDE(String str) {
        try {
            Map<String, String> PLq = this.Bm.getRenderRequest().PLq();
            if (PLq != null) {
                if (PLq.size() > 0) {
                    return PLq.get(str);
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0037, code lost:
        r2 = r11.Bm.getRenderRequest().Eq().optJSONObject("creative");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0021, code lost:
        r2 = r11.Bm;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean VH() {
        /*
            r11 = this;
            android.view.View r0 = r11.sWS
            if (r0 != 0) goto L_0x0005
            r0 = r11
        L_0x0005:
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r1 = r11.vZ
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r2 = r11.eAq
            int r2 = r2.hi()
            java.lang.String r1 = r1.Is((int) r2)
            r11.setContentDescription(r1)
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r1 = r11.eAq
            java.lang.String r1 = r1.sY()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r3 = 0
            if (r2 != 0) goto L_0x0052
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r2 = r11.Bm
            if (r2 == 0) goto L_0x0052
            com.bytedance.sdk.component.adexpress.vDE.vZ r2 = r2.getRenderRequest()
            if (r2 == 0) goto L_0x0052
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r2 = r11.Bm
            com.bytedance.sdk.component.adexpress.vDE.vZ r2 = r2.getRenderRequest()
            org.json.JSONObject r2 = r2.Eq()
            if (r2 == 0) goto L_0x0052
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r2 = r11.Bm
            com.bytedance.sdk.component.adexpress.vDE.vZ r2 = r2.getRenderRequest()
            org.json.JSONObject r2 = r2.Eq()
            java.lang.String r4 = "creative"
            org.json.JSONObject r2 = r2.optJSONObject(r4)
            if (r2 == 0) goto L_0x0052
            java.lang.Object r1 = r2.opt(r1)
            java.lang.String r1 = r11.Is((java.lang.Object) r1)
            goto L_0x0053
        L_0x0052:
            r1 = r3
        L_0x0053:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x005f
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r1 = r11.eAq
            java.lang.String r1 = r1.feP()
        L_0x005f:
            com.bytedance.sdk.component.adexpress.Is.Is.Is r2 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()
            com.bytedance.sdk.component.adexpress.Is.Is.Eq r2 = r2.Eq()
            if (r2 == 0) goto L_0x0072
            int r4 = r2.sWS()
            int r2 = r2.YWK()
            goto L_0x0074
        L_0x0072:
            r4 = 0
            r2 = r4
        L_0x0074:
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r5 = r11.eAq
            boolean r5 = r5.ySz()
            r6 = 1
            if (r5 == 0) goto L_0x00c8
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r1 = r11.eAq
            int r1 = r1.Dv()
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r3 = r11.eAq
            java.lang.String r3 = r3.vDE
            com.bytedance.sdk.component.adexpress.Is.Is.Is r5 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()
            com.bytedance.sdk.component.eV.sWS r5 = r5.eV()
            com.bytedance.sdk.component.eV.nO r5 = r5.Is(r3)
            int r7 = r11.bTR
            com.bytedance.sdk.component.eV.nO r5 = r5.Is((int) r7)
            int r7 = r11.Da
            com.bytedance.sdk.component.eV.nO r5 = r5.vDE((int) r7)
            com.bytedance.sdk.component.eV.nO r4 = r5.EM(r4)
            com.bytedance.sdk.component.eV.nO r2 = r4.eV(r2)
            java.lang.String r3 = r11.vDE(r3)
            com.bytedance.sdk.component.eV.nO r2 = r2.Is((java.lang.String) r3)
            r3 = 2
            com.bytedance.sdk.component.eV.nO r2 = r2.Eq(r3)
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU$Eq r3 = new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU$Eq
            android.content.Context r4 = r11.PLq
            r3.<init>(r4, r1)
            com.bytedance.sdk.component.eV.nO r1 = r2.Is((com.bytedance.sdk.component.eV.Da) r3)
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU$vDE r2 = new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU$vDE
            r2.<init>(r0, r11)
            r1.Is((com.bytedance.sdk.component.eV.YWK) r2)
            goto L_0x0131
        L_0x00c8:
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 != 0) goto L_0x0131
            java.lang.String r5 = "http:"
            boolean r5 = r1.startsWith(r5)
            if (r5 != 0) goto L_0x00f6
            java.lang.String r5 = "https:"
            boolean r5 = r1.startsWith(r5)
            if (r5 != 0) goto L_0x00f6
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r5 = r11.Bm
            if (r5 == 0) goto L_0x00f2
            com.bytedance.sdk.component.adexpress.vDE.vZ r5 = r5.getRenderRequest()
            if (r5 == 0) goto L_0x00f2
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r3 = r11.Bm
            com.bytedance.sdk.component.adexpress.vDE.vZ r3 = r3.getRenderRequest()
            java.lang.String r3 = r3.Xfp()
        L_0x00f2:
            java.lang.String r1 = com.bytedance.sdk.component.adexpress.dynamic.eV.VH.vDE(r1, r3)
        L_0x00f6:
            com.bytedance.sdk.component.adexpress.Is.Is.Is r3 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()
            com.bytedance.sdk.component.eV.sWS r3 = r3.eV()
            com.bytedance.sdk.component.eV.nO r3 = r3.Is(r1)
            int r5 = r11.bTR
            com.bytedance.sdk.component.eV.nO r3 = r3.Is((int) r5)
            int r5 = r11.Da
            com.bytedance.sdk.component.eV.nO r3 = r3.vDE((int) r5)
            com.bytedance.sdk.component.eV.nO r3 = r3.EM(r4)
            com.bytedance.sdk.component.eV.nO r2 = r3.eV(r2)
            java.lang.String r1 = r11.vDE(r1)
            com.bytedance.sdk.component.eV.nO r1 = r2.Is((java.lang.String) r1)
            com.bytedance.sdk.component.eV.nO r1 = r1.Eq(r6)
            Is((com.bytedance.sdk.component.eV.nO) r1)
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU$Is r2 = new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU$Is
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r3 = r11.Bm
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r4 = r11.vZ
            r2.<init>(r0, r3, r4)
            r1.Is((com.bytedance.sdk.component.eV.YWK) r2)
        L_0x0131:
            android.graphics.drawable.Drawable r1 = r11.getBackground()
            if (r1 != 0) goto L_0x0140
            android.graphics.drawable.Drawable r1 = r11.getBackgroundDrawable()
            if (r1 == 0) goto L_0x0140
            r0.setBackground(r1)
        L_0x0140:
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r1 = r11.eAq
            double r1 = r1.aW()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0161
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU$1 r1 = new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU$1
            r1.<init>(r0)
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r2 = r11.eAq
            double r7 = r2.aW()
            r9 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r7 = r7 * r9
            long r7 = (long) r7
            r11.postDelayed(r1, r7)
        L_0x0161:
            android.view.View r1 = r11.sWS
            if (r1 == 0) goto L_0x01a0
            android.content.Context r2 = r11.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r5 = r11.eAq
            int r5 = r5.Eq()
            float r5 = (float) r5
            float r2 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r2, r5)
            int r2 = (int) r2
            android.content.Context r5 = r11.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r7 = r11.eAq
            int r7 = r7.vDE()
            float r7 = (float) r7
            float r5 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r5, r7)
            int r5 = (int) r5
            android.content.Context r7 = r11.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r8 = r11.eAq
            int r8 = r8.EM()
            float r8 = (float) r8
            float r7 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r7, r8)
            int r7 = (int) r7
            android.content.Context r8 = r11.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r9 = r11.eAq
            int r9 = r9.Is()
            float r9 = (float) r9
            float r8 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r8, r9)
            int r8 = (int) r8
            r1.setPadding(r2, r5, r7, r8)
        L_0x01a0:
            boolean r1 = r11.YWK
            if (r1 != 0) goto L_0x01ae
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r1 = r11.eAq
            double r1 = r1.Bm()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x01b8
        L_0x01ae:
            r11.setShouldInvisible(r6)
            r1 = 4
            r0.setVisibility(r1)
            r11.setVisibility(r1)
        L_0x01b8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU.VH():boolean");
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.bTR, this.Da);
    }

    public void onAttachedToWindow() {
        View view = this.sWS;
        if (view == null) {
            view = this;
        }
        double ySz2 = this.vZ.nO().eV().ySz();
        if (ySz2 < 90.0d && ySz2 > 0.0d) {
            com.bytedance.sdk.component.utils.VH.vDE().postDelayed(new Runnable() {
                public void run() {
                    rJU.this.setVisibility(8);
                }
            }, (long) (ySz2 * 1000.0d));
        }
        Is(this.vZ.nO().eV().Dv(), view);
        if (!TextUtils.isEmpty(this.eAq.oGK())) {
            Is();
        }
        super.onAttachedToWindow();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.Is);
            removeCallbacks(this.vDE);
        } catch (Exception unused) {
        }
    }

    private String Is(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return Is(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return Is((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private static void Is(nO nOVar) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            nOVar.Is(Bitmap.Config.ARGB_8888);
        }
    }

    private void Is(double d, final View view) {
        if (d > 0.0d) {
            com.bytedance.sdk.component.utils.VH.vDE().postDelayed(new Runnable() {
                public void run() {
                    if (rJU.this.vZ.nO().eV().Zs() == null) {
                        view.setVisibility(0);
                        rJU.this.setVisibility(0);
                    }
                }
            }, (long) (d * 1000.0d));
        }
    }

    /* access modifiers changed from: private */
    public void Is(ViewGroup viewGroup) {
        if (viewGroup != null && viewGroup.getChildCount() > 0) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (viewGroup.getChildAt(i) instanceof VH) {
                    viewGroup.removeViewAt(i);
                }
            }
        }
    }

    private void Is() {
        if (this.feP) {
            int vNj = this.eAq.vNj();
            int qeX = this.eAq.qeX();
            AnonymousClass4 r2 = new Runnable() {
                public void run() {
                    DynamicRootView dynamicRootView = rJU.this.Bm;
                    if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                        rJU rju = rJU.this;
                        rJU rju2 = rJU.this;
                        rju.Dv = new VH(rju2.PLq, rju2, rju2.eAq);
                    } else {
                        vZ renderRequest = rJU.this.Bm.getRenderRequest();
                        com.bytedance.sdk.component.adexpress.dynamic.EM.nO nOVar = new com.bytedance.sdk.component.adexpress.dynamic.EM.nO();
                        nOVar.Is(renderRequest.sWS());
                        nOVar.vDE(renderRequest.YWK());
                        nOVar.Eq(renderRequest.uQ());
                        nOVar.Is(renderRequest.ID());
                        nOVar.vDE(renderRequest.Dv());
                        nOVar.Eq(renderRequest.ySz());
                        nOVar.EM(renderRequest.feP());
                        nOVar.eV(renderRequest.HO());
                        rJU rju3 = rJU.this;
                        rJU rju4 = rJU.this;
                        rju3.Dv = new VH(rju4.PLq, rju4, rju4.eAq, nOVar, renderRequest);
                    }
                    rJU rju5 = rJU.this;
                    rju5.vDE((View) rju5.Dv);
                    if (rJU.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) rJU.this.getParent()).setClipChildren(false);
                    }
                    rJU.this.setClipChildren(false);
                    rJU.this.Dv.setTag(2);
                    rJU rju6 = rJU.this;
                    rju6.Is((ViewGroup) rju6);
                    rJU rju7 = rJU.this;
                    rju7.addView(rju7.Dv, new FrameLayout.LayoutParams(-1, -1));
                    rJU.this.Dv.Eq();
                }
            };
            this.Is = r2;
            postDelayed(r2, ((long) vNj) * 1000);
            if (!this.eAq.Dr() && qeX < Integer.MAX_VALUE && vNj < qeX) {
                AnonymousClass5 r0 = new Runnable() {
                    public void run() {
                        rJU rju = rJU.this;
                        if (rju.Dv != null) {
                            boolean unused = rju.feP = false;
                            rJU.this.Dv.EM();
                            rJU.this.Dv.setVisibility(4);
                            rJU rju2 = rJU.this;
                            rju2.removeView(rju2.Dv);
                        }
                    }
                };
                this.vDE = r0;
                postDelayed(r0, ((long) qeX) * 1000);
            }
        }
    }
}
