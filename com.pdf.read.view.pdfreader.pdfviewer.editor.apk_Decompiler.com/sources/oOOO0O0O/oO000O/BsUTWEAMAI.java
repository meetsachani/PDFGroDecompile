package oOOO0O0O.oo000o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material.ripple.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI extends ViewGroup {
    private final int MaxRippleHosts = 5;
    private int nextHostIndex;
    private final R7N8DF4OVS rippleHostMap;
    private final List<cWbN6pumKk> rippleHosts;
    private final List<cWbN6pumKk> unusedRippleHosts;

    public BsUTWEAMAI(Context context) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.rippleHosts = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.unusedRippleHosts = arrayList2;
        this.rippleHostMap = new R7N8DF4OVS();
        setClipChildren(false);
        View view = new View(context);
        addView(view);
        arrayList.add(view);
        arrayList2.add(view);
        this.nextHostIndex = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        hISPj7KHQ7.OooO0O0((cWbN6pumKk) null);
        cWbN6pumKk Wja3o2vx62 = this.rippleHostMap.Wja3o2vx62(hISPj7KHQ7);
        if (Wja3o2vx62 != null) {
            Wja3o2vx62.eyd3OXAZgV();
            this.rippleHostMap.eyd3OXAZgV(hISPj7KHQ7);
            this.unusedRippleHosts.add(Wja3o2vx62);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: oOOO0O0O.oo000o.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: android.view.View} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: oOOO0O0O.oo000o.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: oOOO0O0O.oo000o.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: oOOO0O0O.oo000o.cWbN6pumKk} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oo000o.cWbN6pumKk Wja3o2vx62(androidx.compose.material.ripple.HISPj7KHQ7 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            oOOO0O0O.oo000o.R7N8DF4OVS r1 = r4.rippleHostMap
            oOOO0O0O.oo000o.cWbN6pumKk r1 = r1.Wja3o2vx62(r5)
            if (r1 == 0) goto L_0x000e
            return r1
        L_0x000e:
            java.util.List<oOOO0O0O.oo000o.cWbN6pumKk> r1 = r4.unusedRippleHosts
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            boolean r0 = r1.isEmpty()
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x001d
            r0 = r3
            goto L_0x0021
        L_0x001d:
            java.lang.Object r0 = r1.remove(r2)
        L_0x0021:
            oOOO0O0O.oo000o.cWbN6pumKk r0 = (oOOO0O0O.oo000o.cWbN6pumKk) r0
            if (r0 != 0) goto L_0x0074
            int r0 = r4.nextHostIndex
            java.util.List<oOOO0O0O.oo000o.cWbN6pumKk> r1 = r4.rippleHosts
            int r1 = oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(r1)
            if (r0 <= r1) goto L_0x0048
            oOOO0O0O.oo000o.cWbN6pumKk r0 = new oOOO0O0O.oo000o.cWbN6pumKk
            android.content.Context r1 = r4.getContext()
            java.lang.String r3 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
            r0.<init>(r1)
            r4.addView(r0)
            java.util.List<oOOO0O0O.oo000o.cWbN6pumKk> r1 = r4.rippleHosts
            java.util.Collection r1 = (java.util.Collection) r1
            r1.add(r0)
            goto L_0x0065
        L_0x0048:
            java.util.List<oOOO0O0O.oo000o.cWbN6pumKk> r0 = r4.rippleHosts
            int r1 = r4.nextHostIndex
            java.lang.Object r0 = r0.get(r1)
            oOOO0O0O.oo000o.cWbN6pumKk r0 = (oOOO0O0O.oo000o.cWbN6pumKk) r0
            oOOO0O0O.oo000o.R7N8DF4OVS r1 = r4.rippleHostMap
            androidx.compose.material.ripple.HISPj7KHQ7 r1 = r1.HISPj7KHQ7(r0)
            if (r1 == 0) goto L_0x0065
            r1.OooO0O0(r3)
            oOOO0O0O.oo000o.R7N8DF4OVS r3 = r4.rippleHostMap
            r3.eyd3OXAZgV(r1)
            r0.eyd3OXAZgV()
        L_0x0065:
            int r1 = r4.nextHostIndex
            int r3 = r4.MaxRippleHosts
            int r3 = r3 + -1
            if (r1 >= r3) goto L_0x0072
            int r1 = r1 + 1
            r4.nextHostIndex = r1
            goto L_0x0074
        L_0x0072:
            r4.nextHostIndex = r2
        L_0x0074:
            oOOO0O0O.oo000o.R7N8DF4OVS r1 = r4.rippleHostMap
            r1.DxDJysLV5r(r5, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo000o.BsUTWEAMAI.Wja3o2vx62(androidx.compose.material.ripple.HISPj7KHQ7):oOOO0O0O.oo000o.cWbN6pumKk");
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }
}
