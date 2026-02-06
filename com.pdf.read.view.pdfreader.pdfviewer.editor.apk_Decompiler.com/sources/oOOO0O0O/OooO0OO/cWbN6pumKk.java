package oOOO0O0O.OooO0oo;

import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class cWbN6pumKk extends DxDJysLV5r {
    public static final /* synthetic */ int eyd3OXAZgV = 0;
    private static final int[] f = {R.attr.colorSurfaceDim};
    private final AccessibilityManager d;
    private boolean e;

    public static void DxDJysLV5r(View view) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    viewGroup = (ViewGroup) view;
                    break;
                }
                viewGroup2 = (ViewGroup) view;
            }
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                    continue;
                } else {
                    view = null;
                    continue;
                }
            }
            if (view == null) {
                viewGroup = viewGroup2;
                break;
            }
        }
        if (viewGroup != null) {
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            TypedArray obtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes(f);
            int resourceId = obtainStyledAttributes.getResourceId(0, -1);
            obtainStyledAttributes.recycle();
            C2371HISPj7KHQ7.OooOOo(from.inflate(resourceId != -1 ? 2131492922 : 2131492910, viewGroup, false));
            new DxDJysLV5r(viewGroup);
            throw null;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    public final int HISPj7KHQ7() {
        if (!this.e || !this.d.isTouchExplorationEnabled()) {
            return super.HISPj7KHQ7();
        }
        return -2;
    }
}
