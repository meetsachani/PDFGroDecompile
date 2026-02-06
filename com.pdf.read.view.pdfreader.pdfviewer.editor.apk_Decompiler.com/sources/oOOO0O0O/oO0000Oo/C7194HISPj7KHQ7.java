package oOOO0O0O.oO0000oo;

import android.app.Dialog;
import android.content.Context;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0000oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7194HISPj7KHQ7 extends Dialog {
    @Nullable
    private C2695HISPj7KHQ7 mBinding;
    private int typeOfGuide;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7194HISPj7KHQ7(Context context, int i) {
        super(context, R.style.GuideDialog);
        C8255OooO0o0.OooOOO0(context, "context");
        this.typeOfGuide = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: oOOO0O0O.o0oooooo.OooOO0O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: oOOO0O0O.o0oooooo.OooO0Oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: oOOO0O0O.o0oooooo.OooO0OO} */
    /* JADX WARNING: type inference failed for: r7v0 */
    /* JADX WARNING: type inference failed for: r7v10 */
    /* JADX WARNING: type inference failed for: r7v11 */
    /* JADX WARNING: type inference failed for: r7v12 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r11) {
        /*
            r10 = this;
            super.onCreate(r11)
            r11 = 1
            r10.requestWindowFeature(r11)
            com.grow.common.utilities.ads.AdModuleController$Companion r0 = com.grow.common.utilities.ads.AdModuleController.Companion
            com.grow.common.utilities.ads.AdModuleController r0 = r0.with()
            r0.setControlOnPreventOpenAdForSystemDialogAndShare(r11)
            int r0 = r10.typeOfGuide
            r1 = 0
            r2 = 2131362859(0x7f0a042b, float:1.834551E38)
            java.lang.String r3 = "This type of guide is not supported"
            r4 = 2
            java.lang.String r5 = "Missing required view with ID: "
            r6 = 2131361933(0x7f0a008d, float:1.8343632E38)
            r7 = 0
            if (r0 == 0) goto L_0x009b
            if (r0 == r11) goto L_0x0062
            if (r0 != r4) goto L_0x005c
            android.view.LayoutInflater r0 = r10.getLayoutInflater()
            r8 = 2131558535(0x7f0d0087, float:1.8742389E38)
            android.view.View r0 = r0.inflate(r8, r7, r1)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r0)
            com.airbnb.lottie.LottieAnimationView r8 = (com.airbnb.lottie.LottieAnimationView) r8
            if (r8 == 0) goto L_0x0049
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r0)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            if (r6 == 0) goto L_0x004a
            oOOO0O0O.o0oooooo.OooO0OO r2 = new oOOO0O0O.o0oooooo.OooO0OO
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r2.<init>(r0, r8)
            goto L_0x00f4
        L_0x0049:
            r2 = r6
        L_0x004a:
            android.content.res.Resources r11 = r0.getResources()
            java.lang.String r11 = r11.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r11 = r5.concat(r11)
            r0.<init>(r11)
            throw r0
        L_0x005c:
            java.lang.Throwable r11 = new java.lang.Throwable
            r11.<init>(r3)
            throw r11
        L_0x0062:
            android.view.LayoutInflater r0 = r10.getLayoutInflater()
            r2 = 2131558536(0x7f0d0088, float:1.874239E38)
            android.view.View r0 = r0.inflate(r2, r7, r1)
            android.view.View r2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r0)
            com.airbnb.lottie.LottieAnimationView r2 = (com.airbnb.lottie.LottieAnimationView) r2
            if (r2 == 0) goto L_0x0089
            r6 = 2131363513(0x7f0a06b9, float:1.8346837E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r0)
            androidx.appcompat.widget.AppCompatTextView r8 = (androidx.appcompat.widget.AppCompatTextView) r8
            if (r8 == 0) goto L_0x0089
            oOOO0O0O.o0oooooo.OooO0Oo r5 = new oOOO0O0O.o0oooooo.OooO0Oo
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r5.<init>(r0, r2)
            r2 = r5
            goto L_0x00f4
        L_0x0089:
            android.content.res.Resources r11 = r0.getResources()
            java.lang.String r11 = r11.getResourceName(r6)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r11 = r5.concat(r11)
            r0.<init>(r11)
            throw r0
        L_0x009b:
            android.view.LayoutInflater r0 = r10.getLayoutInflater()
            r8 = 2131558549(0x7f0d0095, float:1.8742417E38)
            android.view.View r0 = r0.inflate(r8, r7, r1)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r0)
            com.airbnb.lottie.LottieAnimationView r8 = (com.airbnb.lottie.LottieAnimationView) r8
            if (r8 == 0) goto L_0x0204
            r6 = 2131362556(0x7f0a02fc, float:1.8344896E38)
            android.view.View r9 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r0)
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            if (r9 == 0) goto L_0x0204
            r6 = 2131362599(0x7f0a0327, float:1.8344983E38)
            android.view.View r9 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r0)
            androidx.appcompat.widget.AppCompatImageView r9 = (androidx.appcompat.widget.AppCompatImageView) r9
            if (r9 == 0) goto L_0x0204
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r0)
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            if (r6 == 0) goto L_0x0205
            r2 = 2131363518(0x7f0a06be, float:1.8346847E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r0)
            androidx.appcompat.widget.AppCompatTextView r6 = (androidx.appcompat.widget.AppCompatTextView) r6
            if (r6 == 0) goto L_0x0205
            r2 = 2131363570(0x7f0a06f2, float:1.8346953E38)
            android.view.View r9 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r0)
            androidx.appcompat.widget.AppCompatImageView r9 = (androidx.appcompat.widget.AppCompatImageView) r9
            if (r9 == 0) goto L_0x0205
            r2 = 2131363736(0x7f0a0798, float:1.834729E38)
            android.view.View r9 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r0)
            androidx.appcompat.widget.AppCompatTextView r9 = (androidx.appcompat.widget.AppCompatTextView) r9
            if (r9 == 0) goto L_0x0205
            oOOO0O0O.o0oooooo.OooOO0O r2 = new oOOO0O0O.o0oooooo.OooOO0O
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r2.<init>(r0, r8, r6, r9)
        L_0x00f4:
            r10.mBinding = r2
            android.view.View r0 = r2.Wja3o2vx62()
            r10.setContentView(r0)
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r10.mBinding
            if (r0 == 0) goto L_0x0110
            android.view.View r0 = r0.Wja3o2vx62()
            if (r0 == 0) goto L_0x0110
            oOOO0O0O.o0oOoOoo.cWbN6pumKk r2 = new oOOO0O0O.o0oOoOoo.cWbN6pumKk
            r5 = 1
            r2.<init>(r10, r5)
            r0.setOnTouchListener(r2)
        L_0x0110:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r10.mBinding
            if (r0 == 0) goto L_0x0140
            android.view.View r0 = r0.Wja3o2vx62()
            if (r0 == 0) goto L_0x0140
            android.view.Window r2 = r10.getWindow()
            if (r2 == 0) goto L_0x0137
            r5 = -1
            r6 = -2
            r2.setLayout(r5, r6)
            android.graphics.drawable.ColorDrawable r5 = new android.graphics.drawable.ColorDrawable
            r5.<init>(r1)
            r2.setBackgroundDrawable(r5)
            r5 = 80
            r2.setGravity(r5)
            r5 = 1056964608(0x3f000000, float:0.5)
            r2.setDimAmount(r5)
        L_0x0137:
            android.view.Window r2 = r10.getWindow()
            if (r2 == 0) goto L_0x0140
            oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.DxDJysLV5r(r0, r2)
        L_0x0140:
            int r0 = r10.typeOfGuide
            java.lang.String r2 = "getContext(...)"
            if (r0 == 0) goto L_0x018a
            if (r0 == r11) goto L_0x016d
            if (r0 != r4) goto L_0x0167
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r10.mBinding
            boolean r3 = r0 instanceof oOOO0O0O.o0oooooo.C7154OooO0OO
            if (r3 == 0) goto L_0x0153
            r7 = r0
            oOOO0O0O.o0oooooo.OooO0OO r7 = (oOOO0O0O.o0oooooo.C7154OooO0OO) r7
        L_0x0153:
            if (r7 != 0) goto L_0x0157
            goto L_0x0203
        L_0x0157:
            android.content.Context r0 = r10.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            com.airbnb.lottie.LottieAnimationView r2 = r7.HISPj7KHQ7
            java.lang.String r3 = "caller_anim"
            oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.Wja3o2vx62(r2, r0, r3, r1, r11)
            goto L_0x0203
        L_0x0167:
            java.lang.Throwable r11 = new java.lang.Throwable
            r11.<init>(r3)
            throw r11
        L_0x016d:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r10.mBinding
            boolean r3 = r0 instanceof oOOO0O0O.o0oooooo.C7155OooO0Oo
            if (r3 == 0) goto L_0x0176
            r7 = r0
            oOOO0O0O.o0oooooo.OooO0Oo r7 = (oOOO0O0O.o0oooooo.C7155OooO0Oo) r7
        L_0x0176:
            if (r7 != 0) goto L_0x017a
            goto L_0x0203
        L_0x017a:
            android.content.Context r0 = r10.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            com.airbnb.lottie.LottieAnimationView r2 = r7.HISPj7KHQ7
            java.lang.String r3 = "anime_overlay"
            oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.Wja3o2vx62(r2, r0, r3, r1, r11)
            goto L_0x0203
        L_0x018a:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r10.mBinding
            boolean r3 = r0 instanceof oOOO0O0O.o0oooooo.C7161OooOO0O
            if (r3 == 0) goto L_0x0193
            r7 = r0
            oOOO0O0O.o0oooooo.OooOO0O r7 = (oOOO0O0O.o0oooooo.C7161OooOO0O) r7
        L_0x0193:
            if (r7 != 0) goto L_0x0196
            goto L_0x0203
        L_0x0196:
            android.content.Context r0 = r10.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            java.lang.String r0 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOooO(r0)
            int r0 = r0.length()
            androidx.appcompat.widget.AppCompatTextView r3 = r7.eyd3OXAZgV
            if (r0 <= 0) goto L_0x01e7
            android.content.Context r0 = r10.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            android.content.Context r4 = r10.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)
            java.lang.String r4 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOooO(r4)
            r5 = 2131952890(0x7f1304fa, float:1.9542236E38)
            java.lang.Object[] r6 = new java.lang.Object[r1]
            java.lang.String r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.DxDJysLV5r(r0, r4, r5, r6)
            androidx.appcompat.widget.AppCompatTextView r4 = r7.Wja3o2vx62
            r4.setText(r0)
            android.content.Context r0 = r10.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            android.content.Context r4 = r10.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)
            java.lang.String r4 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOooO(r4)
            r5 = 2131953949(0x7f13091d, float:1.9544383E38)
            java.lang.Object[] r6 = new java.lang.Object[r1]
            java.lang.String r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.DxDJysLV5r(r0, r4, r5, r6)
            r3.setText(r0)
        L_0x01e7:
            android.content.Context r0 = r10.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            com.airbnb.lottie.LottieAnimationView r2 = r7.HISPj7KHQ7
            java.lang.String r4 = "anime_storage"
            oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.Wja3o2vx62(r2, r0, r4, r1, r11)
            android.content.Context r11 = r10.getContext()
            r0 = 2130771987(0x7f010013, float:1.714708E38)
            android.view.animation.Animation r11 = android.view.animation.AnimationUtils.loadAnimation(r11, r0)
            r3.startAnimation(r11)
        L_0x0203:
            return
        L_0x0204:
            r2 = r6
        L_0x0205:
            android.content.res.Resources r11 = r0.getResources()
            java.lang.String r11 = r11.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r11 = r5.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0000oo.C7194HISPj7KHQ7.onCreate(android.os.Bundle):void");
    }
}
