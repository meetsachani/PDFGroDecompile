package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vZ;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.Is.vDE.rJU;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.Da.Da;
import com.bytedance.sdk.openadsdk.core.Da.VH;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.bTR;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.widget.eV;
import com.bytedance.sdk.openadsdk.utils.Vf;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;

public class YWK {
    private com.bytedance.sdk.openadsdk.core.vDE.Is Bm;
    private long Da;
    private final PAGNativeAd EM;
    private final Context Eq;
    /* access modifiers changed from: private */
    public final feP Is;
    private C3788BsUTWEAMAI PLq;
    private final bTR VH = new bTR();
    /* access modifiers changed from: private */
    public rJU bTR;
    private final AtomicBoolean eAq = new AtomicBoolean(false);
    private List<View> eV = new ArrayList();
    /* access modifiers changed from: private */
    public final com.bytedance.sdk.openadsdk.Is.vDE.Is nO;
    private final String rJU;
    private com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU vDE;
    private vDE vZ;

    public static class Is implements View.OnLayoutChangeListener {
        private final bTR Is;
        private final ViewGroup vDE;

        public Is(bTR btr, ViewGroup viewGroup) {
            this.Is = btr;
            this.vDE = viewGroup;
        }

        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.Is.Is(System.currentTimeMillis(), by.Is(this.vDE));
        }
    }

    public YWK(Context context, PAGNativeAd pAGNativeAd, feP fep, String str, com.bytedance.sdk.openadsdk.Is.vDE.Is is) {
        this.EM = pAGNativeAd;
        this.Is = fep;
        this.Eq = context;
        this.rJU = str;
        this.nO = is;
        if (fep.tm() == 4) {
            this.vDE = com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR.Is(context, str);
        }
    }

    private bTR EM(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof bTR) {
                return (bTR) childAt;
            }
        }
        return null;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0043 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Eq(android.view.ViewGroup r11) {
        /*
            r10 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0047 }
            r0.<init>()     // Catch:{ JSONException -> 0x0047 }
            java.util.List<android.view.View> r1 = r10.eV     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r2 = "alpha"
            java.lang.String r3 = "height"
            java.lang.String r4 = "width"
            if (r1 == 0) goto L_0x0053
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0047 }
            r1.<init>()     // Catch:{ JSONException -> 0x0047 }
            java.util.List<android.view.View> r5 = r10.eV     // Catch:{ JSONException -> 0x0047 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ JSONException -> 0x0047 }
        L_0x001a:
            boolean r6 = r5.hasNext()     // Catch:{ JSONException -> 0x0047 }
            if (r6 == 0) goto L_0x004a
            java.lang.Object r6 = r5.next()     // Catch:{ JSONException -> 0x0047 }
            android.view.View r6 = (android.view.View) r6     // Catch:{ JSONException -> 0x0047 }
            if (r6 == 0) goto L_0x001a
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0047 }
            r7.<init>()     // Catch:{ JSONException -> 0x0047 }
            int r8 = r6.getWidth()     // Catch:{ all -> 0x0043 }
            r7.put(r4, r8)     // Catch:{ all -> 0x0043 }
            int r8 = r6.getHeight()     // Catch:{ all -> 0x0043 }
            r7.put(r3, r8)     // Catch:{ all -> 0x0043 }
            float r6 = r6.getAlpha()     // Catch:{ all -> 0x0043 }
            double r8 = (double) r6     // Catch:{ all -> 0x0043 }
            r7.put(r2, r8)     // Catch:{ all -> 0x0043 }
        L_0x0043:
            r1.put(r7)     // Catch:{ JSONException -> 0x0047 }
            goto L_0x001a
        L_0x0047:
            r11 = move-exception
            goto L_0x00da
        L_0x004a:
            java.lang.String r5 = "image_view"
            java.lang.String r1 = r1.toString()     // Catch:{ JSONException -> 0x0047 }
            r0.put(r5, r1)     // Catch:{ JSONException -> 0x0047 }
        L_0x0053:
            if (r11 == 0) goto L_0x0079
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0047 }
            r1.<init>()     // Catch:{ JSONException -> 0x0047 }
            int r5 = r11.getWidth()     // Catch:{ all -> 0x0070 }
            r1.put(r4, r5)     // Catch:{ all -> 0x0070 }
            int r5 = r11.getHeight()     // Catch:{ all -> 0x0070 }
            r1.put(r3, r5)     // Catch:{ all -> 0x0070 }
            float r11 = r11.getAlpha()     // Catch:{ all -> 0x0070 }
            double r5 = (double) r11     // Catch:{ all -> 0x0070 }
            r1.put(r2, r5)     // Catch:{ all -> 0x0070 }
        L_0x0070:
            java.lang.String r11 = "root_view"
            java.lang.String r1 = r1.toString()     // Catch:{ JSONException -> 0x0047 }
            r0.put(r11, r1)     // Catch:{ JSONException -> 0x0047 }
        L_0x0079:
            com.bytedance.sdk.openadsdk.Is.vDE.Is r11 = r10.nO     // Catch:{ JSONException -> 0x0047 }
            com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView r11 = r11.Da()     // Catch:{ JSONException -> 0x0047 }
            if (r11 == 0) goto L_0x00b3
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0047 }
            r1.<init>()     // Catch:{ JSONException -> 0x0047 }
            android.content.Context r2 = r10.Eq     // Catch:{ all -> 0x00aa }
            int r5 = r11.getWidth()     // Catch:{ all -> 0x00aa }
            float r5 = (float) r5     // Catch:{ all -> 0x00aa }
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.Eq(r2, r5)     // Catch:{ all -> 0x00aa }
            float r2 = (float) r2     // Catch:{ all -> 0x00aa }
            r5 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r5
            double r6 = (double) r2     // Catch:{ all -> 0x00aa }
            r1.put(r4, r6)     // Catch:{ all -> 0x00aa }
            android.content.Context r2 = r10.Eq     // Catch:{ all -> 0x00aa }
            int r11 = r11.getHeight()     // Catch:{ all -> 0x00aa }
            float r11 = (float) r11     // Catch:{ all -> 0x00aa }
            int r11 = com.bytedance.sdk.openadsdk.utils.Ayh.Eq(r2, r11)     // Catch:{ all -> 0x00aa }
            float r11 = (float) r11     // Catch:{ all -> 0x00aa }
            float r11 = r11 * r5
            double r4 = (double) r11     // Catch:{ all -> 0x00aa }
            r1.put(r3, r4)     // Catch:{ all -> 0x00aa }
        L_0x00aa:
            java.lang.String r11 = "media_view"
            java.lang.String r1 = r1.toString()     // Catch:{ JSONException -> 0x0047 }
            r0.put(r11, r1)     // Catch:{ JSONException -> 0x0047 }
        L_0x00b3:
            com.bytedance.sdk.openadsdk.Is.vDE.Is r11 = r10.nO     // Catch:{ JSONException -> 0x0047 }
            com.bytedance.sdk.openadsdk.core.Da.ySz r11 = r11.vDE()     // Catch:{ JSONException -> 0x0047 }
            if (r11 == 0) goto L_0x00cd
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r10.Is     // Catch:{ JSONException -> 0x0047 }
            if (r1 == 0) goto L_0x00cd
            java.lang.String r2 = "dynamic_show_type"
            int r1 = r1.mKm()     // Catch:{ JSONException -> 0x0047 }
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x0047 }
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r10.Is     // Catch:{ JSONException -> 0x0047 }
            r11.Is((org.json.JSONObject) r0, (com.bytedance.sdk.openadsdk.core.model.feP) r1)     // Catch:{ JSONException -> 0x0047 }
        L_0x00cd:
            com.bytedance.sdk.openadsdk.core.model.feP r11 = r10.Is     // Catch:{ JSONException -> 0x0047 }
            java.lang.String r1 = r10.rJU     // Catch:{ JSONException -> 0x0047 }
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r11, (java.lang.String) r1, (org.json.JSONObject) r0)     // Catch:{ JSONException -> 0x0047 }
            com.bytedance.sdk.openadsdk.core.model.feP r11 = r10.Is     // Catch:{ JSONException -> 0x0047 }
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(r11)     // Catch:{ JSONException -> 0x0047 }
            return
        L_0x00da:
            java.lang.String r0 = "InteractionManager"
            java.lang.String r1 = "onShowFun json error"
            com.bytedance.sdk.component.utils.ySz.Is(r0, r1, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.YWK.Eq(android.view.ViewGroup):void");
    }

    private bTR vDE(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, rJU rju) {
        this.bTR = rju;
        viewGroup.addOnLayoutChangeListener(new Is(this.VH, viewGroup));
        this.eV = list;
        bTR EM2 = EM(viewGroup);
        if (EM2 == null) {
            EM2 = new bTR(this.Eq, viewGroup, false);
            viewGroup.addView(EM2);
        }
        EM2.Is();
        EM2.setRefClickViews(list2);
        if (list != null) {
            for (View next : this.eV) {
                if (next != null) {
                    next.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        EM2.setRefCreativeViews(list3);
        return EM2;
    }

    public bTR Is() {
        return this.VH;
    }

    public void Is(View view, int i) {
        rJU rju = this.bTR;
        if (rju != null) {
            rju.onAdClicked();
        }
    }

    public void Is(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, @Nullable View view, rJU rju) {
        Is(viewGroup, list, list2, list3, rju);
        Is(viewGroup, view);
        Is(viewGroup, list2, list3);
    }

    private void Is(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, rJU rju) {
        this.bTR = rju;
        viewGroup.addOnLayoutChangeListener(new Is(this.VH, viewGroup));
        this.eV = list;
        Is(list2, (Eq) null);
        if (list != null) {
            for (View next : this.eV) {
                if (next != null) {
                    next.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        Is(list3, (Eq) null);
    }

    private void vDE(vDE vde, com.bytedance.sdk.openadsdk.core.vDE.Is is) {
        com.bytedance.sdk.openadsdk.Is.vDE.Is is2 = this.nO;
        if (!(is2 == null || is2.vDE() == null)) {
            ySz vDE2 = this.nO.vDE();
            if ((vde instanceof VH) && (is instanceof Da)) {
                vDE2.setClickListener((VH) vde);
                vDE2.setClickCreativeListener((Da) is);
            }
            vDE2.setJsbLandingPageOpenListener(new eV() {
                public void Is() {
                    if (YWK.this.bTR != null) {
                        YWK.this.bTR.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.Is.vDE.Is is3 = this.nO;
        if (!(is3 == null || is3.Is() == null)) {
            this.nO.Is().setOnClickListener(is);
            this.nO.Is().setOnTouchListener(is);
        }
        com.bytedance.sdk.openadsdk.Is.vDE.Is is4 = this.nO;
        if (is4 != null) {
            is4.Is(is);
            this.nO.Is(vde);
        }
    }

    private void Is(List<View> list, Eq eq) {
        if (vZ.vDE(list)) {
            for (View next : list) {
                if (next != null) {
                    next.setOnClickListener(eq);
                    next.setOnTouchListener(eq);
                }
            }
        }
    }

    public void Is(C3788BsUTWEAMAI bsUTWEAMAI) {
        this.PLq = bsUTWEAMAI;
        vDE vde = this.vZ;
        if (vde != null) {
            vde.Is(bsUTWEAMAI);
        }
        com.bytedance.sdk.openadsdk.core.vDE.Is is = this.Bm;
        if (is != null) {
            is.Is(bsUTWEAMAI);
        }
    }

    /* access modifiers changed from: private */
    public void vDE(ViewGroup viewGroup) {
        this.VH.Is(System.currentTimeMillis(), by.Is(viewGroup));
    }

    /* access modifiers changed from: private */
    public void vDE() {
        if (this.Da > 0) {
            com.bytedance.sdk.openadsdk.EM.Eq.Is(String.valueOf(SystemClock.elapsedRealtime() - this.Da), this.Is, this.rJU, this.VH);
            this.Da = 0;
        }
    }

    private void Is(@NonNull ViewGroup viewGroup, @Nullable View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 1);
        Context Is2 = viewGroup != null ? com.bytedance.sdk.component.utils.vDE.Is((View) viewGroup) : null;
        if (Is2 == null) {
            Is2 = this.Eq;
        }
        if (this.Is.Lv() == 2) {
            feP fep = this.Is;
            String str = this.rJU;
            this.vZ = new VH(Is2, fep, str, sp.Is(str));
        } else {
            feP fep2 = this.Is;
            String str2 = this.rJU;
            this.vZ = new vDE(Is2, fep2, str2, sp.Is(str2));
        }
        this.vZ.Is((View) viewGroup);
        this.vZ.Is(this.PLq);
        this.vZ.vDE(view);
        this.vZ.Is(this.vDE);
        this.vZ.Is(this.EM);
        this.vZ.Is((Map<String, Object>) hashMap);
        this.vZ.Is((vDE.Is) new vDE.Is() {
            public void Is(View view, int i) {
                if (YWK.this.bTR != null) {
                    YWK.this.bTR.onAdClicked();
                }
            }
        });
        if (this.Is.Lv() == 2) {
            Context context = this.Eq;
            feP fep3 = this.Is;
            String str3 = this.rJU;
            this.Bm = new Da(context, fep3, str3, sp.Is(str3));
        } else {
            Context context2 = this.Eq;
            feP fep4 = this.Is;
            String str4 = this.rJU;
            this.Bm = new com.bytedance.sdk.openadsdk.core.vDE.Is(context2, fep4, str4, sp.Is(str4));
        }
        this.Bm.Is((View) viewGroup);
        this.Bm.Is(this.PLq);
        this.Bm.vDE(view);
        this.Bm.Is(this.vDE);
        this.Bm.Is(this.EM);
        this.Bm.Is((Map<String, Object>) hashMap);
        this.Bm.Is((vDE.Is) new vDE.Is() {
            public void Is(View view, int i) {
                if (YWK.this.bTR != null) {
                    YWK.this.bTR.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(YWK.this.Is, 9);
                YWK.this.nO.vZ();
            }
        });
    }

    /* access modifiers changed from: private */
    public void vDE(ViewGroup viewGroup, View view) {
        if (!this.eAq.get()) {
            this.eAq.set(true);
            if (this.EM instanceof com.bytedance.sdk.openadsdk.Is.vDE.Is.Eq) {
                ySz vDE2 = this.nO.vDE();
                if (vDE2 != null) {
                    vDE2.ID();
                }
                ((com.bytedance.sdk.openadsdk.Is.vDE.Is.Eq) this.EM).Is(true);
            }
            this.VH.Is(System.currentTimeMillis(), by.Is(viewGroup));
            this.Da = SystemClock.elapsedRealtime();
            Eq(viewGroup);
            rJU rju = this.bTR;
            if (rju != null) {
                rju.Is(this.EM);
            }
            if (this.Is.slp()) {
                sp.Is(this.Is, view);
            }
            if (this.Is.LCB() != null) {
                this.Is.LCB().Is().Is(0);
            }
        }
    }

    private void Is(@NonNull ViewGroup viewGroup, bTR btr, List<View> list, @Nullable List<View> list2) {
        vDE vde = this.vZ;
        if (vde != null && this.Bm != null) {
            btr.Is(list, (Eq) vde);
            btr.Is(list2, (Eq) this.Bm);
            Is(this.vZ, this.Bm);
            Is(btr, viewGroup);
        }
    }

    private void Is(@NonNull ViewGroup viewGroup, List<View> list, @Nullable List<View> list2) {
        vDE vde = this.vZ;
        if (vde != null && this.Bm != null) {
            Is(list, (Eq) vde);
            Is(list2, (Eq) this.Bm);
            Is(this.vZ, this.Bm);
            Is(viewGroup);
        }
    }

    private void Is(vDE vde, com.bytedance.sdk.openadsdk.core.vDE.Is is) {
        if (this.Is.Lv() == 2) {
            vDE(vde, is);
        } else {
            Is(is);
        }
    }

    private void Is(com.bytedance.sdk.openadsdk.core.vDE.Is is) {
        if (com.bytedance.sdk.openadsdk.core.settings.vZ.eC().Eq(String.valueOf(this.Is.aqf()))) {
            com.bytedance.sdk.openadsdk.Is.vDE.Is is2 = this.nO;
            if (!(is2 == null || is2.Is() == null)) {
                this.nO.Is().setOnClickListener(is);
                this.nO.Is().setOnTouchListener(is);
            }
            com.bytedance.sdk.openadsdk.Is.vDE.Is is3 = this.nO;
            if (is3 != null) {
                is3.Is(is);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.Is.vDE.Is is4 = this.nO;
        if (!(is4 == null || is4.Is() == null)) {
            PAGMediaView Is2 = this.nO.Is();
            AnonymousClass4 r0 = new Eq() {
                public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            Is2.setOnClickListener(r0);
            Is2.setOnTouchListener(r0);
        }
        com.bytedance.sdk.openadsdk.Is.vDE.Is is5 = this.nO;
        if (is5 != null) {
            is5.Is((com.bytedance.sdk.openadsdk.core.vDE.Is) null);
        }
    }

    private void Is(bTR btr, final ViewGroup viewGroup) {
        btr.setCallback(new bTR.Is() {
            public void Is(boolean z) {
                YWK.this.Is(z, viewGroup);
            }

            public void vDE() {
                YWK.this.vDE();
            }

            public void Is() {
                YWK.this.vDE(viewGroup);
            }

            public void Is(View view) {
                YWK.this.vDE(viewGroup, view);
            }
        });
    }

    private void Is(final ViewGroup viewGroup) {
        Vf.Is(viewGroup, true, 5, false, new Vf.vDE() {
            public void Is(boolean z) {
                YWK.this.Is(z, viewGroup);
            }

            public void vDE() {
                YWK.this.vDE();
            }

            public void Is() {
                YWK.this.vDE(viewGroup);
            }

            public void Is(View view, boolean z) {
                if (!z) {
                    com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(YWK.this.Is, 8);
                    return;
                }
                com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(YWK.this.Is, 4);
                YWK.this.vDE(viewGroup, view);
            }
        }, (List<ViewGroup>) null);
    }

    /* access modifiers changed from: private */
    public void Is(boolean z, ViewGroup viewGroup) {
        if (z && this.Is.nQz() && !this.Is.feP()) {
            this.Is.rJU(true);
            feP fep = this.Is;
            com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, this.rJU, fep.VeN());
        }
        if (z || this.Da <= 0) {
            this.VH.Is(System.currentTimeMillis(), by.Is(viewGroup));
            this.Da = SystemClock.elapsedRealtime();
            return;
        }
        String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.Da);
        this.VH.Is(System.currentTimeMillis(), by.Is(viewGroup));
        com.bytedance.sdk.openadsdk.EM.Eq.Is(valueOf, this.Is, this.rJU, this.VH);
        this.Da = 0;
    }
}
