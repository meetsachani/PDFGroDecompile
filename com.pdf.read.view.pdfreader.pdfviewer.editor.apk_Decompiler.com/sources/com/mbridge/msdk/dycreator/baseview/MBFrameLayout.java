package com.mbridge.msdk.dycreator.baseview;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.baseview.inter.InterEffect;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.utils.a;
import com.mbridge.msdk.dycreator.utils.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class MBFrameLayout extends FrameLayout implements InterBase, InterEffect {
    private Animator a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f5454b;
    private Map<String, Boolean> c;
    private String d = "";

    /* renamed from: com.mbridge.msdk.dycreator.baseview.MBFrameLayout$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.mbridge.msdk.dycreator.engine.c[] r0 = com.mbridge.msdk.dycreator.engine.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.layout_width     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.layout_height     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.layout_gravity     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.layout_marginLeft     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.mbridge.msdk.dycreator.engine.c r1 = com.mbridge.msdk.dycreator.engine.c.layout_margin     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.baseview.MBFrameLayout.AnonymousClass1.<clinit>():void");
        }
    }

    public MBFrameLayout(Context context, AttributeSet attributeSet) {
        super(context);
        try {
            this.f5454b = c.a(context, attributeSet);
            a.a((View) this, attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            c.a(this.f5454b, (View) this);
        } catch (Exception e) {
            o0.b("MBFrameLayout", e.getMessage());
        }
    }

    public String getActionDes() {
        Map<String, String> map = this.f5454b;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f5454b.get("mbridgeAction");
    }

    public String getBindDataDes() {
        Map<String, String> map = this.f5454b;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f5454b.get("mbridgeData");
    }

    public String getEffectDes() {
        Map<String, String> map = this.f5454b;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f5454b.get("mbridgeEffect");
    }

    public String getReportDes() {
        Map<String, String> map = this.f5454b;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f5454b.get("mbridgeReport");
    }

    public String getStrategyDes() {
        Map<String, String> map = this.f5454b;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f5454b.get("mbridgeStrategy");
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            Animator animator = this.a;
            if (animator != null) {
                animator.start();
            }
        } catch (Exception e) {
            o0.b("MBFrameLayout", e.getMessage());
        }
        Map<String, Boolean> map = this.c;
        if (map != null && map.containsKey("mbridgeAttached") && this.c.get("mbridgeAttached").booleanValue()) {
            C5436HISPj7KHQ7.eyd3OXAZgV("mbridgeAttached").b(this.d);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            Animator animator = this.a;
            if (animator != null) {
                animator.cancel();
            }
        } catch (Exception e) {
            o0.b("MBFrameLayout", e.getMessage());
        }
        Map<String, Boolean> map = this.c;
        if (map != null && map.containsKey("mbridgeDetached") && this.c.get("mbridgeDetached").booleanValue()) {
            C5436HISPj7KHQ7.eyd3OXAZgV("mbridgeDetached").b(this.d);
        }
    }

    public void setAnimator(Animator animator) {
        this.a = animator;
    }

    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.c = c.a(str);
        if (campaignEx != null) {
            this.d = campaignEx.getCampaignUnitId();
        }
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        HashMap b2 = b.a().b();
        layoutParams.width = -2;
        layoutParams.height = -2;
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            com.mbridge.msdk.dycreator.engine.c cVar = (com.mbridge.msdk.dycreator.engine.c) b2.get(attributeSet.getAttributeName(i));
            if (cVar != null) {
                int i2 = AnonymousClass1.a[cVar.ordinal()];
                if (i2 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i);
                    if (attributeValue.startsWith("f") || attributeValue.startsWith("m")) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith("w")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = b.a().a(attributeValue);
                    }
                } else if (i2 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i);
                    if (attributeValue2.startsWith("f") || attributeValue2.startsWith("m")) {
                        layoutParams.width = -1;
                    } else if (attributeValue2.startsWith("w")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.height = b.a().a(attributeValue2);
                    }
                } else if (i2 == 3) {
                    layoutParams.gravity = b.a().b(attributeSet.getAttributeValue(i));
                } else if (i2 == 4) {
                    layoutParams.leftMargin = b.a().a(attributeSet.getAttributeValue(i));
                } else if (i2 == 5) {
                    int a2 = b.a().a(attributeSet.getAttributeValue(i));
                    layoutParams.setMargins(a2, a2, a2, a2);
                }
            }
        }
        return layoutParams;
    }
}
