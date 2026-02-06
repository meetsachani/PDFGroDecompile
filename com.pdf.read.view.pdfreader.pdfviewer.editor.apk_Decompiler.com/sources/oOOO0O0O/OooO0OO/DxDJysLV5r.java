package oOOO0O0O.OooO0oo;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import oOOO0O0O.OooO0o.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class DxDJysLV5r {
    public static final Handler Wja3o2vx62 = new Handler(Looper.getMainLooper(), new C0402HISPj7KHQ7(0));
    private static final boolean d = false;
    private static final int[] e = {R.attr.colorSurfaceInverse};
    public final Wja3o2vx62 HISPj7KHQ7 = new Wja3o2vx62(this);
    private final ViewGroup f;
    private final Context g;
    private final HISPj7KHQ7 h;
    private int i;
    private List<Object> j;
    private eyd3OXAZgV k;
    private final AccessibilityManager l;

    public DxDJysLV5r(ViewGroup viewGroup) {
        throw new IllegalArgumentException("Transient bottom bar must have non-null content");
    }

    public int HISPj7KHQ7() {
        return this.i;
    }

    public final void Wja3o2vx62() {
        int size;
        OooO0O0.HISPj7KHQ7().eyd3OXAZgV(this.HISPj7KHQ7);
        List<Object> list = this.j;
        if (list == null || list.size() - 1 < 0) {
            throw null;
        }
        C2371HISPj7KHQ7.OooOo00(this.j.get(size));
        throw null;
    }

    public final boolean eyd3OXAZgV() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.l.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }
}
