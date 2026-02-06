package com.grow.common.utilities.caller.activity;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.material.card.MaterialCardView;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.caller.CallerBaseActivity;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0o0Oo0o.C6303Wja3o2vx62;
import oOOO0O0O.o0o0OoOO.C6315DxDJysLV5r;
import oOOO0O0O.o0o0OoOO.C6318Wja3o2vx62;
import oOOO0O0O.o0o0OoOo.C6321HISPj7KHQ7;
import oOOO0O0O.o0oOO0Oo.C5587OooO;
import oOOO0O0O.o0oOOoo0.C6330HISPj7KHQ7;
import oOOO0O0O.o0oOOoo0.C6331Wja3o2vx62;
import oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV;
import oOOO0O0O.o0oOooOO.C6428HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CallEndActivity extends CallerBaseActivity {
    public static final /* synthetic */ int o0000OO = 0;
    @Nullable
    private C6318Wja3o2vx62 binding;
    @Nullable
    private C6428HISPj7KHQ7 contactDetail;
    /* access modifiers changed from: private */
    public int currentPage;
    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());
    @NotNull
    private final OooOo00 onBackPressedCallback = new OooOo00(true);
    @Nullable
    private C5587OooO tabLayoutMediator;
    private int unselectIconColor;
    @Nullable
    private Runnable updateTimeRunnable;

    public static Unit OooO0o(CallEndActivity callEndActivity, boolean z) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        if (z) {
            C6318Wja3o2vx62 wja3o2vx62 = callEndActivity.binding;
            if (!(wja3o2vx62 == null || (constraintLayout2 = wja3o2vx62.HISPj7KHQ7) == null)) {
                HISPj7KHQ7.DxDJysLV5r(constraintLayout2);
            }
        } else {
            C6318Wja3o2vx62 wja3o2vx622 = callEndActivity.binding;
            if (!(wja3o2vx622 == null || (constraintLayout = wja3o2vx622.HISPj7KHQ7) == null)) {
                HISPj7KHQ7.HISPj7KHQ7(constraintLayout);
            }
        }
        return Unit.INSTANCE;
    }

    public static void OooO0o0(CallEndActivity callEndActivity, boolean z) {
        MaterialCardView materialCardView;
        MaterialCardView materialCardView2;
        MaterialCardView materialCardView3;
        if (z) {
            C6318Wja3o2vx62 wja3o2vx62 = callEndActivity.binding;
            if (wja3o2vx62 != null && (materialCardView3 = wja3o2vx62.Wja3o2vx62) != null) {
                HISPj7KHQ7.DxDJysLV5r(materialCardView3);
                return;
            }
            return;
        }
        C6318Wja3o2vx62 wja3o2vx622 = callEndActivity.binding;
        if (!(wja3o2vx622 == null || (materialCardView2 = wja3o2vx622.Wja3o2vx62) == null)) {
            materialCardView2.setMinimumHeight(callEndActivity.getResources().getDimensionPixelSize(R.dimen._200sdp));
        }
        C6318Wja3o2vx62 wja3o2vx623 = callEndActivity.binding;
        if (wja3o2vx623 != null && (materialCardView = wja3o2vx623.Wja3o2vx62) != null) {
            HISPj7KHQ7.Wja3o2vx62(materialCardView);
        }
    }

    public static Unit OooO0oO(CallEndActivity callEndActivity, C6428HISPj7KHQ7 hISPj7KHQ7) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "it");
        callEndActivity.contactDetail = hISPj7KHQ7;
        String HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
        if (HISPj7KHQ7.length() == 0) {
            HISPj7KHQ7 = C6887OooO0oo.Oooo0(hISPj7KHQ7.Wja3o2vx62(), new C6303Wja3o2vx62(callEndActivity, 0));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(C3607eyd3OXAZgV.OooOo0o(R.string.duration, callEndActivity));
        sb.append(" · ");
        long HISPj7KHQ72 = (C6330HISPj7KHQ7.callEndTime - C6330HISPj7KHQ7.callReceivedTime) / ((long) 1000);
        long j = (long) 60;
        long j2 = HISPj7KHQ72 % j;
        long j3 = (long) 3600;
        long j4 = (HISPj7KHQ72 % j3) / j;
        long j5 = HISPj7KHQ72 / j3;
        Locale locale = Locale.getDefault();
        if (j4 < 0) {
            j4 = 0;
        }
        Long valueOf = Long.valueOf(j4);
        if (j2 < 0) {
            j2 = 0;
        }
        sb.append(String.format(locale, "%02d:%02d", Arrays.copyOf(new Object[]{valueOf, Long.valueOf(j2)}, 2)));
        C6318Wja3o2vx62 wja3o2vx62 = callEndActivity.binding;
        if (!(wja3o2vx62 == null || (appCompatTextView2 = wja3o2vx62.R7N8DF4OVS) == null)) {
            appCompatTextView2.setText(sb.toString());
        }
        C6318Wja3o2vx62 wja3o2vx622 = callEndActivity.binding;
        if (!(wja3o2vx622 == null || (appCompatTextView = wja3o2vx622.OyIbF7L6XB) == null)) {
            appCompatTextView.setText(HISPj7KHQ7);
        }
        return Unit.INSTANCE;
    }

    public final void OooO() {
        Runnable runnable = this.updateTimeRunnable;
        if (runnable != null) {
            Handler handler2 = this.handler;
            C8255OooO0o0.OooOO0(runnable);
            handler2.removeCallbacks(runnable);
            return;
        }
        this.handler.removeCallbacksAndMessages((Object) null);
    }

    public final void OooOO0(Context context, boolean z) {
        C6318Wja3o2vx62 wja3o2vx62 = this.binding;
        if (wja3o2vx62 != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen._1sdp);
            int color = Wja3o2vx62.getColor(context, 17170445);
            int color2 = z ? Wja3o2vx62.getColor(context, R.color.md_grey_white) : Wja3o2vx62.getColor(context, R.color.search_btn_color);
            int color3 = z ? Wja3o2vx62.getColor(context, R.color.caller_stroke_color_dark) : Wja3o2vx62.getColor(context, R.color.caller_stroke_color_light);
            int color4 = z ? Wja3o2vx62.getColor(context, R.color.caller_card_background_color_dark) : Wja3o2vx62.getColor(context, R.color.caller_card_background_color_light);
            this.unselectIconColor = color2;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setStroke(dimensionPixelSize, z ? Color.parseColor("#3A3A3A") : Color.parseColor("#E6E6E6"));
            gradientDrawable.setColor(color);
            wja3o2vx62.HISPj7KHQ7.setBackground(gradientDrawable);
            MaterialCardView materialCardView = wja3o2vx62.Wja3o2vx62;
            materialCardView.setStrokeColor(color3);
            materialCardView.setStrokeWidth(dimensionPixelSize);
            materialCardView.setCardBackgroundColor(color4);
        }
    }

    public final void OooOO0O(C6315DxDJysLV5r dxDJysLV5r, boolean z) {
        View view = dxDJysLV5r.Wja3o2vx62;
        AppCompatImageView appCompatImageView = dxDJysLV5r.HISPj7KHQ7;
        if (z) {
            appCompatImageView.setColorFilter(Wja3o2vx62.getColor(this, R.color.colorSelected), PorterDuff.Mode.SRC_IN);
            view.setVisibility(0);
            return;
        }
        appCompatImageView.setColorFilter(this.unselectIconColor, PorterDuff.Mode.SRC_IN);
        view.setVisibility(4);
    }

    public final void handleEvents(C6321HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0((Object) null, NotificationCompat.CATEGORY_EVENT);
        super.handleEvents((C6321HISPj7KHQ7) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01e7, code lost:
        r8 = r6.OooO00o;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01eb, code lost:
        r6 = r6.OooO0O0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02a9  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x031e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r23) {
        /*
            r22 = this;
            r0 = r22
            r1 = 2
            r2 = 3
            r3 = 0
            r4 = 1
            super.onCreate(r23)
            r5 = 2131099934(0x7f06011e, float:1.7812235E38)
            int r5 = r0.getColor(r5)
            r0.StatusbarColorUpdate(r5)
            android.view.LayoutInflater r5 = r22.getLayoutInflater()
            r6 = 2131558435(0x7f0d0023, float:1.8742186E38)
            r7 = 0
            android.view.View r5 = r5.inflate(r6, r7, r3)
            r6 = 2131361856(0x7f0a0040, float:1.8343476E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            androidx.appcompat.widget.LinearLayoutCompat r8 = (androidx.appcompat.widget.LinearLayoutCompat) r8
            if (r8 == 0) goto L_0x033f
            r6 = 2131361974(0x7f0a00b6, float:1.8343715E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            androidx.appcompat.widget.AppCompatImageView r8 = (androidx.appcompat.widget.AppCompatImageView) r8
            if (r8 == 0) goto L_0x033f
            r6 = 2131362201(0x7f0a0199, float:1.8344176E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r11 = r8
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            if (r11 == 0) goto L_0x033f
            r6 = 2131362315(0x7f0a020b, float:1.8344407E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r12 = r8
            com.google.android.material.card.MaterialCardView r12 = (com.google.android.material.card.MaterialCardView) r12
            if (r12 == 0) goto L_0x033f
            r6 = 2131362494(0x7f0a02be, float:1.834477E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r13 = r8
            android.widget.FrameLayout r13 = (android.widget.FrameLayout) r13
            if (r13 == 0) goto L_0x033f
            r6 = 2131362497(0x7f0a02c1, float:1.8344776E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r14 = r8
            android.widget.FrameLayout r14 = (android.widget.FrameLayout) r14
            if (r14 == 0) goto L_0x033f
            r6 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x033f
            r6 = 2131362624(0x7f0a0340, float:1.8345034E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r15 = r8
            androidx.appcompat.widget.AppCompatImageView r15 = (androidx.appcompat.widget.AppCompatImageView) r15
            if (r15 == 0) goto L_0x033f
            r6 = 2131362658(0x7f0a0362, float:1.8345103E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r16 = r8
            androidx.appcompat.widget.AppCompatTextView r16 = (androidx.appcompat.widget.AppCompatTextView) r16
            if (r16 == 0) goto L_0x033f
            r6 = 2131362814(0x7f0a03fe, float:1.834542E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r17 = r8
            androidx.appcompat.widget.LinearLayoutCompat r17 = (androidx.appcompat.widget.LinearLayoutCompat) r17
            if (r17 == 0) goto L_0x033f
            r6 = 2131362823(0x7f0a0407, float:1.8345437E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r18 = r8
            androidx.appcompat.widget.LinearLayoutCompat r18 = (androidx.appcompat.widget.LinearLayoutCompat) r18
            if (r18 == 0) goto L_0x033f
            r10 = r5
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            r6 = 2131363267(0x7f0a05c3, float:1.8346338E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r19 = r8
            androidx.appcompat.widget.AppCompatTextView r19 = (androidx.appcompat.widget.AppCompatTextView) r19
            if (r19 == 0) goto L_0x033f
            r6 = 2131363481(0x7f0a0699, float:1.8346772E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r20 = r8
            com.google.android.material.tabs.TabLayout r20 = (com.google.android.material.tabs.TabLayout) r20
            if (r20 == 0) goto L_0x033f
            r6 = 2131363500(0x7f0a06ac, float:1.834681E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            androidx.appcompat.widget.LinearLayoutCompat r8 = (androidx.appcompat.widget.LinearLayoutCompat) r8
            if (r8 == 0) goto L_0x033f
            r6 = 2131363801(0x7f0a07d9, float:1.8347421E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r5)
            r21 = r8
            androidx.viewpager2.widget.ViewPager2 r21 = (androidx.viewpager2.widget.ViewPager2) r21
            if (r21 == 0) goto L_0x033f
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r5 = new oOOO0O0O.o0o0OoOO.Wja3o2vx62
            r9 = r5
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0.binding = r5
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.HISPj7KHQ7()
            r0.setContentView((android.view.View) r5)
            androidx.activity.eyd3OXAZgV.HISPj7KHQ7(r22)
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r5 = r0.binding
            if (r5 == 0) goto L_0x0100
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.HISPj7KHQ7()
            if (r5 == 0) goto L_0x0100
            oOOO0O0O.o0o00OOO.OooO00o r6 = new oOOO0O0O.o0o00OOO.OooO00o
            r8 = 20
            r6.<init>(r8)
            int r8 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            oOOO0O0O.o000Oooo.C1545OoooO00.OooO0Oo(r5, r6)
        L_0x0100:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.eyd3OXAZgV(r0, r7)
            oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV.BsUTWEAMAI(r3)
            r5 = 2131953133(0x7f1305ed, float:1.9542728E38)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(r5, r0)
            boolean r5 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt.OooO00o(r22)
            if (r5 == 0) goto L_0x013a
            android.view.Window r5 = r22.getWindow()
            if (r5 == 0) goto L_0x0122
            r6 = 2131099839(0x7f0600bf, float:1.7812043E38)
            int r6 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r0, r6)
            r5.setNavigationBarColor(r6)
        L_0x0122:
            android.view.Window r5 = r22.getWindow()
            if (r5 == 0) goto L_0x0131
            android.view.View r5 = r5.getDecorView()
            if (r5 == 0) goto L_0x0131
            r5.setSystemUiVisibility(r3)
        L_0x0131:
            oOOO0O0O.o0o0Oo0o.eyd3OXAZgV r5 = new oOOO0O0O.o0o0Oo0o.eyd3OXAZgV
            r5.<init>(r0, r4)
            r0.runOnUiThread(r5)
            goto L_0x0180
        L_0x013a:
            android.view.Window r5 = r22.getWindow()
            if (r5 == 0) goto L_0x014a
            r6 = 2131099840(0x7f0600c0, float:1.7812045E38)
            int r6 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r0, r6)
            r5.setNavigationBarColor(r6)
        L_0x014a:
            android.view.Window r5 = r22.getWindow()
            if (r5 == 0) goto L_0x015b
            android.view.View r5 = r5.getDecorView()
            if (r5 == 0) goto L_0x015b
            r6 = 8192(0x2000, float:1.14794E-41)
            r5.setSystemUiVisibility(r6)
        L_0x015b:
            android.view.Window r5 = r22.getWindow()
            if (r5 == 0) goto L_0x0178
            android.view.View r5 = r5.getDecorView()
            if (r5 == 0) goto L_0x0178
            android.view.Window r6 = r22.getWindow()
            android.view.View r6 = r6.getDecorView()
            int r6 = r6.getSystemUiVisibility()
            r6 = r6 | 16
            r5.setSystemUiVisibility(r6)
        L_0x0178:
            oOOO0O0O.o0o0Oo0o.eyd3OXAZgV r5 = new oOOO0O0O.o0o0Oo0o.eyd3OXAZgV
            r5.<init>(r0, r3)
            r0.runOnUiThread(r5)
        L_0x0180:
            oOOO0O0O.o0o0Ooo0.Wja3o2vx62 r5 = new oOOO0O0O.o0o0Ooo0.Wja3o2vx62
            r5.<init>()
            com.grow.common.utilities.caller.fragment.Wja3o2vx62 r6 = new com.grow.common.utilities.caller.fragment.Wja3o2vx62
            r6.<init>()
            oOOO0O0O.o0o0Ooo0.DxDJysLV5r r8 = new oOOO0O0O.o0o0Ooo0.DxDJysLV5r
            r8.<init>()
            oOOO0O0O.o0oooo0O.eyd3OXAZgV[] r9 = new oOOO0O0O.o0oooo0O.C7136eyd3OXAZgV[r2]
            r9[r3] = r5
            r9[r4] = r6
            r9[r1] = r8
            java.util.List r5 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r9)
            oOOO0O0O.o0o0OoO.HISPj7KHQ7 r6 = new oOOO0O0O.o0o0OoO.HISPj7KHQ7
            r6.<init>(r0, r5)
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r5 = r0.binding
            if (r5 == 0) goto L_0x01ab
            androidx.viewpager2.widget.ViewPager2 r5 = r5.OooO0O0
            if (r5 == 0) goto L_0x01ab
            r5.setAdapter(r6)
        L_0x01ab:
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r5 = r0.binding
            if (r5 == 0) goto L_0x01b6
            androidx.viewpager2.widget.ViewPager2 r5 = r5.OooO0O0
            if (r5 == 0) goto L_0x01b6
            r5.setOffscreenPageLimit(r1)
        L_0x01b6:
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r5 = r0.binding
            if (r5 == 0) goto L_0x01c6
            androidx.viewpager2.widget.ViewPager2 r5 = r5.OooO0O0
            if (r5 == 0) goto L_0x01c6
            oOOO0O0O.o00o00O0.DxDJysLV5r r6 = new oOOO0O0O.o00o00O0.DxDJysLV5r
            r6.<init>(r0, r4)
            r5.eyd3OXAZgV(r6)
        L_0x01c6:
            r5 = 2131231374(0x7f08028e, float:1.8078827E38)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6 = 2131231641(0x7f080399, float:1.8079369E38)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8 = 2131231494(0x7f080306, float:1.807907E38)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer[] r5 = new java.lang.Integer[]{r5, r6, r8}
            java.util.List r5 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r5)
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r6 = r0.binding
            if (r6 == 0) goto L_0x01fb
            com.google.android.material.tabs.TabLayout r8 = r6.OooO00o
            if (r8 == 0) goto L_0x01fb
            androidx.viewpager2.widget.ViewPager2 r6 = r6.OooO0O0
            if (r6 == 0) goto L_0x01fb
            oOOO0O0O.o0oOO0Oo.OooO r9 = new oOOO0O0O.o0oOO0Oo.OooO
            oOOO0O0O.o0o00OOO.OyIbF7L6XB r10 = new oOOO0O0O.o0o00OOO.OyIbF7L6XB
            r11 = 7
            r10.<init>(r11, r0, r5)
            r9.<init>(r8, r6, r10)
            goto L_0x01fc
        L_0x01fb:
            r9 = r7
        L_0x01fc:
            if (r9 == 0) goto L_0x0201
            r9.HISPj7KHQ7()
        L_0x0201:
            r0.tabLayoutMediator = r9
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r5 = r0.binding
            if (r5 == 0) goto L_0x0213
            com.google.android.material.tabs.TabLayout r5 = r5.OooO00o
            if (r5 == 0) goto L_0x0213
            oOOO0O0O.o0o0Oo0o.BsUTWEAMAI r6 = new oOOO0O0O.o0o0Oo0o.BsUTWEAMAI
            r6.<init>(r0, r3)
            r5.cWbN6pumKk(r6)
        L_0x0213:
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r5 = r0.binding
            if (r5 == 0) goto L_0x021e
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.HISPj7KHQ7
            if (r5 == 0) goto L_0x021e
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r5)
        L_0x021e:
            com.grow.common.utilities.caller.helper.CallerDataHelper$Companion r5 = oOOO0O0O.o0oOOoOO.C6326HISPj7KHQ7.HISPj7KHQ7
            oOOO0O0O.o0oOOoOO.HISPj7KHQ7 r5 = r5.with()
            r5.getClass()
            android.net.Uri r9 = android.provider.CallLog.Calls.CONTENT_URI     // Catch:{ Exception -> 0x0289 }
            java.lang.String r5 = "number"
            java.lang.String r6 = "name"
            java.lang.String r8 = "lookup_uri"
            java.lang.String[] r10 = new java.lang.String[]{r5, r6, r8}     // Catch:{ Exception -> 0x0289 }
            android.content.ContentResolver r8 = r22.getContentResolver()     // Catch:{ Exception -> 0x0289 }
            java.lang.String r13 = "date DESC"
            r11 = 0
            r12 = 0
            android.database.Cursor r5 = r8.query(r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x0289 }
            if (r5 == 0) goto L_0x0275
            boolean r6 = r5.moveToFirst()     // Catch:{ Exception -> 0x0289 }
            if (r6 == 0) goto L_0x0275
            java.lang.String r6 = r5.getString(r3)     // Catch:{ Exception -> 0x0289 }
            if (r6 != 0) goto L_0x024f
            java.lang.String r6 = ""
        L_0x024f:
            r10 = r6
            java.lang.String r6 = r5.getString(r4)     // Catch:{ Exception -> 0x0289 }
            r5.getString(r1)     // Catch:{ Exception -> 0x0289 }
            r5.close()     // Catch:{ Exception -> 0x0289 }
            oOOO0O0O.o0oOooOO.Wja3o2vx62 r5 = oOOO0O0O.o0oOOoOO.C6326HISPj7KHQ7.Wja3o2vx62(r0, r10, r6)     // Catch:{ Exception -> 0x0289 }
            oOOO0O0O.o0oOooOO.HISPj7KHQ7 r6 = new oOOO0O0O.o0oOooOO.HISPj7KHQ7     // Catch:{ Exception -> 0x0289 }
            java.lang.String r9 = r5.HISPj7KHQ7()     // Catch:{ Exception -> 0x0289 }
            java.lang.String r11 = r5.Wja3o2vx62()     // Catch:{ Exception -> 0x0289 }
            boolean r12 = r5.eyd3OXAZgV()     // Catch:{ Exception -> 0x0289 }
            r13 = 1
            r8 = r6
            r8.<init>(r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x0289 }
            OooO0oO(r0, r6)     // Catch:{ Exception -> 0x0289 }
            goto L_0x029a
        L_0x0275:
            oOOO0O0O.o0oOooOO.HISPj7KHQ7 r5 = new oOOO0O0O.o0oOooOO.HISPj7KHQ7     // Catch:{ Exception -> 0x0289 }
            java.lang.String r15 = ""
            java.lang.String r16 = ""
            java.lang.String r17 = ""
            r18 = 0
            r19 = 0
            r14 = r5
            r14.<init>(r15, r16, r17, r18, r19)     // Catch:{ Exception -> 0x0289 }
            OooO0oO(r0, r5)     // Catch:{ Exception -> 0x0289 }
            goto L_0x029a
        L_0x0289:
            oOOO0O0O.o0oOooOO.HISPj7KHQ7 r5 = new oOOO0O0O.o0oOooOO.HISPj7KHQ7
            java.lang.String r10 = ""
            java.lang.String r11 = ""
            java.lang.String r9 = ""
            r12 = 0
            r13 = 0
            r8 = r5
            r8.<init>(r9, r10, r11, r12, r13)
            OooO0oO(r0, r5)
        L_0x029a:
            oOOO0O0O.o0o0Oo0o.HISPj7KHQ7 r5 = new oOOO0O0O.o0o0Oo0o.HISPj7KHQ7
            r5.<init>(r0, r4)
            oOOO0O0O.o0oOOoOO.HISPj7KHQ7 r6 = r22.OooO0Oo()
            kotlin.jvm.functions.Function3 r6 = r6.OooO0o()
            if (r6 == 0) goto L_0x02b9
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r8 = r0.binding
            if (r8 == 0) goto L_0x02b0
            android.widget.FrameLayout r8 = r8.eyd3OXAZgV
            goto L_0x02b1
        L_0x02b0:
            r8 = r7
        L_0x02b1:
            oOOO0O0O.o00OoOo.DxDJysLV5r r9 = new oOOO0O0O.o00OoOo.DxDJysLV5r
            r9.<init>(r2, r0, r5)
            r6.invoke(r0, r8, r9)
        L_0x02b9:
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r5 = r0.binding
            if (r5 == 0) goto L_0x0314
            oOOO0O0O.o0oOooOO.HISPj7KHQ7 r6 = r0.contactDetail
            if (r6 != 0) goto L_0x02c2
            goto L_0x0314
        L_0x02c2:
            com.grow.common.utilities.caller.helper.CallerDataHelper$Companion r6 = oOOO0O0O.o0oOOoOO.C6326HISPj7KHQ7.HISPj7KHQ7
            oOOO0O0O.o0oOOoOO.HISPj7KHQ7 r6 = r6.with()
            oOOO0O0O.o0o0Oo0o.Wja3o2vx62 r8 = new oOOO0O0O.o0o0Oo0o.Wja3o2vx62
            r8.<init>(r0, r4)
            r6.OooOOOo(r8)
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r4 = r0.binding
            if (r4 == 0) goto L_0x02e0
            androidx.appcompat.widget.LinearLayoutCompat r4 = r4.cWbN6pumKk
            if (r4 == 0) goto L_0x02e0
            oOOO0O0O.o0o0Oo0o.HISPj7KHQ7 r6 = new oOOO0O0O.o0o0Oo0o.HISPj7KHQ7
            r6.<init>(r0, r1)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r4, r6)
        L_0x02e0:
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r1 = r0.binding
            if (r1 == 0) goto L_0x02f0
            androidx.appcompat.widget.LinearLayoutCompat r1 = r1.SJowARcXwM
            if (r1 == 0) goto L_0x02f0
            oOOO0O0O.o0o0Oo0o.HISPj7KHQ7 r4 = new oOOO0O0O.o0o0Oo0o.HISPj7KHQ7
            r4.<init>(r0, r2)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r4)
        L_0x02f0:
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r1 = r0.binding
            if (r1 == 0) goto L_0x0301
            androidx.appcompat.widget.AppCompatImageView r1 = r1.BsUTWEAMAI
            if (r1 == 0) goto L_0x0301
            oOOO0O0O.o0o0Oo0o.HISPj7KHQ7 r2 = new oOOO0O0O.o0o0Oo0o.HISPj7KHQ7
            r4 = 4
            r2.<init>(r0, r4)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x0301:
            androidx.constraintlayout.widget.ConstraintLayout r1 = r5.HISPj7KHQ7()
            java.lang.String r2 = "getRoot(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            oOOO0O0O.o.HISPj7KHQ7 r2 = new oOOO0O0O.o.HISPj7KHQ7
            r4 = 10
            r2.<init>(r4)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x0314:
            oOOO0O0O.o0oOOoOO.HISPj7KHQ7 r1 = r22.OooO0Oo()
            kotlin.jvm.functions.Function3 r1 = r1.DxDJysLV5r()
            if (r1 == 0) goto L_0x032c
            oOOO0O0O.o0o0OoOO.Wja3o2vx62 r2 = r0.binding
            if (r2 == 0) goto L_0x0324
            android.widget.FrameLayout r7 = r2.DxDJysLV5r
        L_0x0324:
            oOOO0O0O.o0o0Oo0o.HISPj7KHQ7 r2 = new oOOO0O0O.o0o0Oo0o.HISPj7KHQ7
            r2.<init>(r0, r3)
            r1.invoke(r0, r7, r2)
        L_0x032c:
            com.grow.common.utilities.ads.AdModuleController$Companion r1 = com.grow.common.utilities.ads.AdModuleController.Companion
            com.grow.common.utilities.ads.AdModuleController r1 = r1.with()
            r1.setCanShowOpenAd(r3)
            androidx.activity.DxDJysLV5r r1 = r22.getOnBackPressedDispatcher()
            oOOO0O0O.Oooo000.OooOo00 r2 = r0.onBackPressedCallback
            r1.R7N8DF4OVS(r0, r2)
            return
        L_0x033f:
            android.content.res.Resources r1 = r5.getResources()
            java.lang.String r1 = r1.getResourceName(r6)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "Missing required view with ID: "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.caller.activity.CallEndActivity.onCreate(android.os.Bundle):void");
    }

    public final void onDestroy() {
        super.onDestroy();
        AdModuleController.Companion.with().setCanShowOpenAd(true);
        OooO();
        Function1 eyd3OXAZgV = OooO0Oo().eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            eyd3OXAZgV.invoke(this);
        }
        C6332eyd3OXAZgV.BsUTWEAMAI(false);
    }

    public final void onPause() {
        super.onPause();
        C6331Wja3o2vx62.HISPj7KHQ7(false);
        C6332eyd3OXAZgV.R7N8DF4OVS(false);
        C6332eyd3OXAZgV.cWbN6pumKk(false);
        OooO();
    }

    public final void onResume() {
        super.onResume();
        C6331Wja3o2vx62.HISPj7KHQ7(true);
    }
}
