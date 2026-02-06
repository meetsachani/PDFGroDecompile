package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0OoO0.BsUTWEAMAI;
import oOOO0O0O.o0OoO0o.C3459BsUTWEAMAI;

@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {
    @Nullable
    private Map<View, Integer> importantForAccessibilityMap;

    public FabTransformationSheetBehavior() {
    }

    public final void OooOOO(View view, View view2, boolean z, boolean z2) {
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                this.importantForAccessibilityMap = new HashMap(childCount);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                boolean z3 = (childAt.getLayoutParams() instanceof C3459BsUTWEAMAI) && (((C3459BsUTWEAMAI) childAt.getLayoutParams()).HISPj7KHQ7 instanceof FabTransformationScrimBehavior);
                if (childAt != view2 && !z3) {
                    if (!z) {
                        Map<View, Integer> map = this.importantForAccessibilityMap;
                        if (map != null && map.containsKey(childAt)) {
                            int intValue = this.importantForAccessibilityMap.get(childAt).intValue();
                            int i2 = C1550OoooOo0.HISPj7KHQ7;
                            childAt.setImportantForAccessibility(intValue);
                        }
                    } else {
                        this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        int i3 = C1550OoooOo0.HISPj7KHQ7;
                        childAt.setImportantForAccessibility(4);
                    }
                }
            }
            if (!z) {
                this.importantForAccessibilityMap = null;
            }
        }
        super.OooOOO(view, view2, z, z2);
    }

    public final C4022HISPj7KHQ7 OooOo0O(Context context, boolean z) {
        int i = z ? R.animator.mtrl_fab_transformation_sheet_expand_spec : R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        C4022HISPj7KHQ7 hISPj7KHQ7 = new C4022HISPj7KHQ7(2, false);
        hISPj7KHQ7.o0000OO = BsUTWEAMAI.Wja3o2vx62(i, context);
        hISPj7KHQ7.o0000OOO = new C4456OooO0O0(9);
        return hISPj7KHQ7;
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
