package oOOO0O0O.oO0Oo0oo;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;

/* renamed from: oOOO0O0O.oO0Oo0oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7934DxDJysLV5r implements Runnable {
    public final /* synthetic */ int o0000OO;
    public int o0000OO0 = 0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ boolean o0000OOo = true;
    public final /* synthetic */ SmartRefreshLayout o0000Oo0;

    public C7934DxDJysLV5r(int i, SmartRefreshLayout smartRefreshLayout, boolean z) {
        this.o0000Oo0 = smartRefreshLayout;
        this.o0000OO = i;
        this.o0000OOO = z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008f, code lost:
        if (r2.o0000OoO.HISPj7KHQ7(r2.o0000OO0) != false) goto L_0x0093;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r19 = this;
            r0 = r19
            int r1 = r0.o0000OO0
            boolean r2 = r0.o0000OOO
            r3 = 0
            r5 = 1
            r6 = 0
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout r7 = r0.o0000Oo0
            if (r1 != 0) goto L_0x006e
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r8 = r7.o000oooO
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r9 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.None
            if (r8 != r9) goto L_0x001d
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r10 = r7.o000oooo
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r11 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r10 != r11) goto L_0x001d
            r7.o000oooo = r9
            goto L_0x0067
        L_0x001d:
            android.animation.ValueAnimator r10 = r7.o00O00O
            if (r10 == 0) goto L_0x004a
            boolean r11 = r8.isDragging
            if (r11 != 0) goto L_0x0029
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r11 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.LoadReleased
            if (r8 != r11) goto L_0x004a
        L_0x0029:
            boolean r11 = r8.isFooter
            if (r11 == 0) goto L_0x004a
            r10.setDuration(r3)
            android.animation.ValueAnimator r1 = r7.o00O00O
            r1.cancel()
            r1 = 0
            r7.o00O00O = r1
            oOOO0O0O.o0ooOO.R7N8DF4OVS r1 = r7.o000ooo
            android.animation.ValueAnimator r1 = r1.OooO0oo(r6)
            if (r1 != 0) goto L_0x0044
            r7.OooOO0(r9)
            goto L_0x0067
        L_0x0044:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.PullUpCanceled
            r7.OooOO0(r1)
            goto L_0x0067
        L_0x004a:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.Loading
            if (r8 != r3) goto L_0x0067
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r3 = r7.o000ooO0
            if (r3 == 0) goto L_0x0067
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r3 = r7.o000ooO
            if (r3 == 0) goto L_0x0067
            int r1 = r1 + r5
            r0.o0000OO0 = r1
            android.os.Handler r1 = r7.o000ooo0
            int r2 = r0.o0000OO
            long r2 = (long) r2
            r1.postDelayed(r0, r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState.LoadFinish
            r7.OooOO0(r1)
            return
        L_0x0067:
            if (r2 == 0) goto L_0x0118
            r7.OooOO0o(r5)
            goto L_0x0118
        L_0x006e:
            oOOO0O0O.oO0OO0oo.DxDJysLV5r r1 = r7.o000ooO0
            boolean r8 = r0.o0000OOo
            int r1 = r1.BsUTWEAMAI(r7, r8)
            r8 = 2147483647(0x7fffffff, float:NaN)
            if (r1 >= r8) goto L_0x0118
            if (r2 == 0) goto L_0x0092
            boolean r2 = r7.o000OO0o
            if (r2 == 0) goto L_0x0092
            int r2 = r7.o0000OO
            if (r2 >= 0) goto L_0x0092
            oOOO0O0O.ooOOOOoo.HISPj7KHQ7 r2 = r7.o000ooO
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r8 = r2.o0000OoO
            android.view.View r2 = r2.o0000OO0
            boolean r2 = r8.HISPj7KHQ7(r2)
            if (r2 == 0) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r5 = r6
        L_0x0093:
            int r2 = r7.o0000OO
            if (r5 == 0) goto L_0x009f
            int r5 = r7.o000o0o
            int r5 = -r5
            int r5 = java.lang.Math.max(r2, r5)
            goto L_0x00a0
        L_0x009f:
            r5 = r6
        L_0x00a0:
            int r2 = r2 - r5
            boolean r5 = r7.o0000ooO
            if (r5 != 0) goto L_0x00a9
            boolean r5 = r7.oooo00o
            if (r5 == 0) goto L_0x0108
        L_0x00a9:
            long r16 = java.lang.System.currentTimeMillis()
            boolean r5 = r7.o0000ooO
            if (r5 == 0) goto L_0x00ed
            float r5 = r7.o0000o
            r7.o0000o0O = r5
            int r8 = r7.o0000OO
            int r8 = r8 - r2
            r7.o0000OOo = r8
            r7.o0000ooO = r6
            boolean r8 = r7.o0OoO0o
            if (r8 == 0) goto L_0x00c2
            r8 = r2
            goto L_0x00c3
        L_0x00c2:
            r8 = r6
        L_0x00c3:
            float r13 = r7.o0000o0o
            float r15 = (float) r8
            float r5 = r5 + r15
            int r8 = r7.o0000OO0
            int r8 = r8 * 2
            float r8 = (float) r8
            float r14 = r5 + r8
            r5 = 0
            r12 = 0
            r8 = r16
            r10 = r16
            r18 = r15
            r15 = r5
            android.view.MotionEvent r5 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)
            oOOO0O0O.oO0Oo0oo.C7934DxDJysLV5r.super.dispatchTouchEvent(r5)
            float r13 = r7.o0000o0o
            float r5 = r7.o0000o
            float r14 = r5 + r18
            r15 = 0
            r12 = 2
            android.view.MotionEvent r5 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)
            oOOO0O0O.oO0Oo0oo.C7934DxDJysLV5r.super.dispatchTouchEvent(r5)
        L_0x00ed:
            boolean r5 = r7.oooo00o
            if (r5 == 0) goto L_0x0108
            r7.o000o00o = r6
            float r13 = r7.o0000o0o
            float r14 = r7.o0000o
            r15 = 0
            r12 = 1
            r8 = r16
            r10 = r16
            android.view.MotionEvent r5 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)
            oOOO0O0O.oO0Oo0oo.C7934DxDJysLV5r.super.dispatchTouchEvent(r5)
            r7.oooo00o = r6
            r7.o0000OOo = r6
        L_0x0108:
            android.os.Handler r5 = r7.o000ooo0
            oOOO0O0O.o000OoOo.HISPj7KHQ7 r6 = new oOOO0O0O.o000OoOo.HISPj7KHQ7
            r8 = 4
            r6.<init>(r0, r2, r8)
            int r2 = r7.o0000OO
            if (r2 >= 0) goto L_0x0115
            long r3 = (long) r1
        L_0x0115:
            r5.postDelayed(r6, r3)
        L_0x0118:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0Oo0oo.C7934DxDJysLV5r.run():void");
    }
}
