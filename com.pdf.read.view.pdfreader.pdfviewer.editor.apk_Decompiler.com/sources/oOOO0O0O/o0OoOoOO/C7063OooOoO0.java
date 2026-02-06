package oOOO0O0O.o0oooOoO;

import android.view.ViewTreeObserver;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooOoO.OooOoO0  reason: case insensitive filesystem */
public final class C7063OooOoO0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ C2695HISPj7KHQ7 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C7063OooOoO0(C2695HISPj7KHQ7 hISPj7KHQ7, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = hISPj7KHQ7;
        this.o0000OOO = obj;
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r1v25, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onGlobalLayout() {
        /*
            r6 = this;
            int r0 = r6.o0000OO0
            switch(r0) {
                case 0: goto L_0x00d7;
                case 1: goto L_0x006e;
                default: goto L_0x0005;
            }
        L_0x0005:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r6.o0000OO
            oOOO0O0O.oO000Ooo.OooOOO0 r0 = (oOOO0O0O.oO000Ooo.OooOOO0) r0
            androidx.appcompat.widget.AppCompatTextView r1 = r0.BsUTWEAMAI
            int r1 = r1.getLineCount()
            if (r1 <= 0) goto L_0x006d
            androidx.appcompat.widget.AppCompatTextView r2 = r0.BsUTWEAMAI
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r2.removeOnGlobalLayoutListener(r6)
            r2 = 2
            if (r1 < r2) goto L_0x006d
            com.airbnb.lottie.LottieAnimationView r1 = r0.eyd3OXAZgV
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r2 = r1 instanceof oOOO0O0O.o000O.R7N8DF4OVS
            r3 = 0
            if (r2 == 0) goto L_0x002b
            oOOO0O0O.o000O.R7N8DF4OVS r1 = (oOOO0O0O.o000O.R7N8DF4OVS) r1
            goto L_0x002c
        L_0x002b:
            r1 = r3
        L_0x002c:
            java.lang.Object r2 = r6.o0000OOO
            oOOO0O0O.oO0OO0OO.Wja3o2vx62 r2 = (oOOO0O0O.oO0OO0OO.Wja3o2vx62) r2
            if (r1 == 0) goto L_0x0043
            androidx.appcompat.app.AppCompatActivity r4 = r2.activity
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131165329(0x7f070091, float:1.7944872E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r1.topMargin = r4
        L_0x0043:
            com.airbnb.lottie.LottieAnimationView r4 = r0.eyd3OXAZgV
            r4.setLayoutParams(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.R7N8DF4OVS
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r4 = r1 instanceof oOOO0O0O.o000O.R7N8DF4OVS
            if (r4 == 0) goto L_0x0055
            r3 = r1
            oOOO0O0O.o000O.R7N8DF4OVS r3 = (oOOO0O0O.o000O.R7N8DF4OVS) r3
        L_0x0055:
            if (r3 == 0) goto L_0x0068
            androidx.appcompat.app.AppCompatActivity r1 = r2.activity
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165317(0x7f070085, float:1.7944848E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r3.topMargin = r1
        L_0x0068:
            androidx.appcompat.widget.AppCompatTextView r0 = r0.R7N8DF4OVS
            r0.setLayoutParams(r3)
        L_0x006d:
            return
        L_0x006e:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r6.o0000OO
            oOOO0O0O.oO000Ooo.OooOOO0 r0 = (oOOO0O0O.oO000Ooo.OooOOO0) r0
            androidx.appcompat.widget.AppCompatTextView r1 = r0.BsUTWEAMAI
            int r1 = r1.getLineCount()
            if (r1 <= 0) goto L_0x00d6
            androidx.appcompat.widget.AppCompatTextView r2 = r0.BsUTWEAMAI
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r2.removeOnGlobalLayoutListener(r6)
            r2 = 2
            if (r1 < r2) goto L_0x00d6
            com.airbnb.lottie.LottieAnimationView r1 = r0.eyd3OXAZgV
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r2 = r1 instanceof oOOO0O0O.o000O.R7N8DF4OVS
            r3 = 0
            if (r2 == 0) goto L_0x0094
            oOOO0O0O.o000O.R7N8DF4OVS r1 = (oOOO0O0O.o000O.R7N8DF4OVS) r1
            goto L_0x0095
        L_0x0094:
            r1 = r3
        L_0x0095:
            java.lang.Object r2 = r6.o0000OOO
            oOOO0O0O.oO000o0.OooO00o r2 = (oOOO0O0O.oO000o0.OooO00o) r2
            if (r1 == 0) goto L_0x00ac
            androidx.appcompat.app.AppCompatActivity r4 = r2.activity
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131165329(0x7f070091, float:1.7944872E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r1.topMargin = r4
        L_0x00ac:
            com.airbnb.lottie.LottieAnimationView r4 = r0.eyd3OXAZgV
            r4.setLayoutParams(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.R7N8DF4OVS
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r4 = r1 instanceof oOOO0O0O.o000O.R7N8DF4OVS
            if (r4 == 0) goto L_0x00be
            r3 = r1
            oOOO0O0O.o000O.R7N8DF4OVS r3 = (oOOO0O0O.o000O.R7N8DF4OVS) r3
        L_0x00be:
            if (r3 == 0) goto L_0x00d1
            androidx.appcompat.app.AppCompatActivity r1 = r2.activity
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165317(0x7f070085, float:1.7944848E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r3.topMargin = r1
        L_0x00d1:
            androidx.appcompat.widget.AppCompatTextView r0 = r0.R7N8DF4OVS
            r0.setLayoutParams(r3)
        L_0x00d6:
            return
        L_0x00d7:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r0 = r6.o0000OO
            oOOO0O0O.oO000Ooo.OooO0OO r0 = (oOOO0O0O.oO000Ooo.OooO0OO) r0
            androidx.appcompat.widget.AppCompatTextView r1 = r0.BsUTWEAMAI
            int r1 = r1.getLineCount()
            if (r1 <= 0) goto L_0x0115
            androidx.appcompat.widget.AppCompatTextView r2 = r0.BsUTWEAMAI
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r2.removeOnGlobalLayoutListener(r6)
            r2 = 2
            if (r1 < r2) goto L_0x0115
            com.airbnb.lottie.LottieAnimationView r1 = r0.DxDJysLV5r
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r2 = r1 instanceof oOOO0O0O.o000O.R7N8DF4OVS
            if (r2 == 0) goto L_0x00fc
            oOOO0O0O.o000O.R7N8DF4OVS r1 = (oOOO0O0O.o000O.R7N8DF4OVS) r1
            goto L_0x00fd
        L_0x00fc:
            r1 = 0
        L_0x00fd:
            if (r1 == 0) goto L_0x0110
            java.lang.Object r2 = r6.o0000OOO
            com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OverlayPermissionActivity r2 = (com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OverlayPermissionActivity) r2
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165329(0x7f070091, float:1.7944872E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r1.topMargin = r2
        L_0x0110:
            com.airbnb.lottie.LottieAnimationView r0 = r0.DxDJysLV5r
            r0.setLayoutParams(r1)
        L_0x0115:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oooOoO.C7063OooOoO0.onGlobalLayout():void");
    }
}
