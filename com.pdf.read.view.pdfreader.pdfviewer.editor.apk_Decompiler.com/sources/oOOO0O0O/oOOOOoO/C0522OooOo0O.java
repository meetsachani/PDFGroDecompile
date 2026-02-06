package oOOO0O0O.OooOooo;

import android.view.ViewTreeObserver;

/* renamed from: oOOO0O0O.OooOooo.OooOo0O  reason: case insensitive filesystem */
public final class C0522OooOo0O implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0522OooOo0O(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x006a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onGlobalLayout() {
        /*
            r7 = this;
            int r0 = r7.o0000OO0
            switch(r0) {
                case 0: goto L_0x0168;
                case 1: goto L_0x014d;
                case 2: goto L_0x0136;
                case 3: goto L_0x00f0;
                case 4: goto L_0x00c9;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r7.o0000OO
            com.google.android.material.navigation.NavigationView r0 = (com.google.android.material.navigation.NavigationView) r0
            int[] r1 = r0.tmpLocation
            r0.getLocationOnScreen(r1)
            int[] r1 = r0.tmpLocation
            r2 = 1
            r1 = r1[r2]
            r3 = 0
            if (r1 != 0) goto L_0x001c
            r1 = r2
            goto L_0x001d
        L_0x001c:
            r1 = r3
        L_0x001d:
            oOOO0O0O.o0OoOo00.OooO0o r4 = r0.presenter
            boolean r5 = r4.o000O0O
            if (r5 == r1) goto L_0x002a
            r4.o000O0O = r1
            r4.OooOO0()
        L_0x002a:
            if (r1 == 0) goto L_0x0034
            boolean r1 = r0.OooO0OO()
            if (r1 == 0) goto L_0x0034
            r1 = r2
            goto L_0x0035
        L_0x0034:
            r1 = r3
        L_0x0035:
            r0.setDrawTopInsetForeground(r1)
            int[] r1 = r0.tmpLocation
            r1 = r1[r3]
            if (r1 == 0) goto L_0x0050
            int[] r1 = r0.tmpLocation
            r1 = r1[r3]
            int r4 = r0.getWidth()
            int r4 = r4 + r1
            if (r4 != 0) goto L_0x004e
            goto L_0x0050
        L_0x004e:
            r1 = r3
            goto L_0x0051
        L_0x0050:
            r1 = r2
        L_0x0051:
            r0.setDrawLeftInsetForeground(r1)
            android.content.Context r1 = r0.getContext()
        L_0x0058:
            boolean r4 = r1 instanceof android.content.ContextWrapper
            if (r4 == 0) goto L_0x006a
            boolean r4 = r1 instanceof android.app.Activity
            if (r4 == 0) goto L_0x0063
            android.app.Activity r1 = (android.app.Activity) r1
            goto L_0x006b
        L_0x0063:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto L_0x0058
        L_0x006a:
            r1 = 0
        L_0x006b:
            if (r1 == 0) goto L_0x00c8
            android.graphics.Rect r4 = oOOO0O0O.o0OoOo00.OooOo00.HISPj7KHQ7(r1)
            int r5 = r4.height()
            int r6 = r0.getHeight()
            int r5 = r5 - r6
            int[] r6 = r0.tmpLocation
            r6 = r6[r2]
            if (r5 != r6) goto L_0x0084
            r5 = r2
            goto L_0x0085
        L_0x0084:
            r5 = r3
        L_0x0085:
            android.view.Window r1 = r1.getWindow()
            int r1 = r1.getNavigationBarColor()
            int r1 = android.graphics.Color.alpha(r1)
            if (r1 == 0) goto L_0x0095
            r1 = r2
            goto L_0x0096
        L_0x0095:
            r1 = r3
        L_0x0096:
            if (r5 == 0) goto L_0x00a2
            if (r1 == 0) goto L_0x00a2
            boolean r1 = r0.OooO0O0()
            if (r1 == 0) goto L_0x00a2
            r1 = r2
            goto L_0x00a3
        L_0x00a2:
            r1 = r3
        L_0x00a3:
            r0.setDrawBottomInsetForeground(r1)
            int r1 = r4.width()
            int[] r5 = r0.tmpLocation
            r5 = r5[r3]
            if (r1 == r5) goto L_0x00c5
            int r1 = r4.width()
            int r4 = r0.getWidth()
            int r1 = r1 - r4
            int[] r4 = r0.tmpLocation
            r4 = r4[r3]
            if (r1 != r4) goto L_0x00c4
            goto L_0x00c5
        L_0x00c4:
            r2 = r3
        L_0x00c5:
            r0.setDrawRightInsetForeground(r2)
        L_0x00c8:
            return
        L_0x00c9:
            java.lang.Object r0 = r7.o0000OO
            oOOO0O0O.OoooO00.OooOo0 r0 = (oOOO0O0O.OoooO00.C0753OooOo0) r0
            boolean r1 = r0.HISPj7KHQ7()
            if (r1 == 0) goto L_0x00ef
            oOOO0O0O.OoooO0.o0OOO0o r1 = r0.o0000OO0
            boolean r1 = r1.OooOO0()
            if (r1 != 0) goto L_0x00ef
            android.view.View r1 = r0.o0000OOO
            if (r1 == 0) goto L_0x00ec
            boolean r1 = r1.isShown()
            if (r1 != 0) goto L_0x00e6
            goto L_0x00ec
        L_0x00e6:
            oOOO0O0O.OoooO0.o0OOO0o r0 = r0.o0000OO0
            r0.show()
            goto L_0x00ef
        L_0x00ec:
            r0.dismiss()
        L_0x00ef:
            return
        L_0x00f0:
            java.lang.Object r0 = r7.o0000OO
            oOOO0O0O.OoooO00.cWbN6pumKk r0 = (oOOO0O0O.OoooO00.cWbN6pumKk) r0
            boolean r1 = r0.HISPj7KHQ7()
            if (r1 == 0) goto L_0x0135
            java.util.ArrayList r1 = r0.o0000OO
            int r2 = r1.size()
            if (r2 <= 0) goto L_0x0135
            r2 = 0
            java.lang.Object r2 = r1.get(r2)
            oOOO0O0O.OoooO00.R7N8DF4OVS r2 = (oOOO0O0O.OoooO00.R7N8DF4OVS) r2
            oOOO0O0O.OoooO0.o0OOO0o r2 = r2.HISPj7KHQ7
            boolean r2 = r2.OooOO0()
            if (r2 != 0) goto L_0x0135
            android.view.View r2 = r0.o0000OOo
            if (r2 == 0) goto L_0x0132
            boolean r2 = r2.isShown()
            if (r2 != 0) goto L_0x011c
            goto L_0x0132
        L_0x011c:
            java.util.Iterator r0 = r1.iterator()
        L_0x0120:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0135
            java.lang.Object r1 = r0.next()
            oOOO0O0O.OoooO00.R7N8DF4OVS r1 = (oOOO0O0O.OoooO00.R7N8DF4OVS) r1
            oOOO0O0O.OoooO0.o0OOO0o r1 = r1.HISPj7KHQ7
            r1.show()
            goto L_0x0120
        L_0x0132:
            r0.dismiss()
        L_0x0135:
            return
        L_0x0136:
            java.lang.Object r0 = r7.o0000OO
            oOOO0O0O.OoooO0.Oooo00O r0 = (oOOO0O0O.OoooO0.C0695Oooo00O) r0
            androidx.appcompat.widget.eyd3OXAZgV r1 = r0.o0000OoO
            boolean r1 = r0.OooOo0(r1)
            if (r1 != 0) goto L_0x0146
            r0.dismiss()
            goto L_0x014c
        L_0x0146:
            r0.OooOo00()
            r0.show()
        L_0x014c:
            return
        L_0x014d:
            java.lang.Object r0 = r7.o0000OO
            androidx.appcompat.widget.eyd3OXAZgV r0 = (androidx.appcompat.widget.eyd3OXAZgV) r0
            oOOO0O0O.OoooO0.Oooo00o r1 = r0.getInternalPopup()
            boolean r1 = r1.HISPj7KHQ7()
            if (r1 != 0) goto L_0x015e
            r0.Wja3o2vx62()
        L_0x015e:
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            if (r0 == 0) goto L_0x0167
            r0.removeOnGlobalLayoutListener(r7)
        L_0x0167:
            return
        L_0x0168:
            java.lang.Object r0 = r7.o0000OO
            oOOO0O0O.OooOooo.OooOo r0 = (oOOO0O0O.OooOooo.OooOo) r0
            oOOO0O0O.OooOooo.OooOoO0 r1 = r0.cWbN6pumKk
            boolean r1 = r0.OooOOO(r1)
            if (r1 != 0) goto L_0x0178
            r0.dismiss()
            goto L_0x017e
        L_0x0178:
            r0.OooOO0o()
            oOOO0O0O.OooOooo.C0522OooOo0O.super.OooOO0()
        L_0x017e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0522OooOo0O.onGlobalLayout():void");
    }
}
