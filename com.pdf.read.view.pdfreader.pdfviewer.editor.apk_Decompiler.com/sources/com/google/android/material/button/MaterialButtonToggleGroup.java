package com.google.android.material.button;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import com.google.android.material.timepicker.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO0o0.C5016DxDJysLV5r;
import oOOO0O0O.o0OoO0oO.C5024BsUTWEAMAI;
import oOOO0O0O.o0OoO0oO.C5025DxDJysLV5r;
import oOOO0O0O.o0OoO0oO.C5026HISPj7KHQ7;
import oOOO0O0O.o0OoO0oO.C5028eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5147OooO0O0;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

public class MaterialButtonToggleGroup extends LinearLayout {
    private static final int DEF_STYLE_RES = 2132018464;
    private static final String LOG_TAG = "MButtonToggleGroup";
    public static final /* synthetic */ int o0000OO0 = 0;
    private Set<Integer> checkedIds = new HashSet();
    private Integer[] childOrder;
    private final Comparator<MaterialButton> childOrderComparator = new C5028eyd3OXAZgV(this, 0);
    private final int defaultCheckId;
    private final LinkedHashSet<R7N8DF4OVS> onButtonCheckedListeners = new LinkedHashSet<>();
    private final List<C5025DxDJysLV5r> originalCornerData = new ArrayList();
    private final C5024BsUTWEAMAI pressedStateTracker = new C5024BsUTWEAMAI(this);
    private boolean selectionRequired;
    private boolean singleSelection;
    private boolean skipCheckedStateTracker = false;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialButtonToggleGroup(@androidx.annotation.NonNull android.content.Context r8, @androidx.annotation.Nullable android.util.AttributeSet r9) {
        /*
            r7 = this;
            r0 = 0
            int r5 = DEF_STYLE_RES
            r4 = 2130969488(0x7f040390, float:1.754766E38)
            android.content.Context r8 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r8, r9, r4, r5)
            r7.<init>(r8, r9, r4)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.originalCornerData = r8
            oOOO0O0O.o0OoO0oO.BsUTWEAMAI r8 = new oOOO0O0O.o0OoO0oO.BsUTWEAMAI
            r8.<init>(r7)
            r7.pressedStateTracker = r8
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.onButtonCheckedListeners = r8
            oOOO0O0O.o0OoO0oO.eyd3OXAZgV r8 = new oOOO0O0O.o0OoO0oO.eyd3OXAZgV
            r8.<init>(r7, r0)
            r7.childOrderComparator = r8
            r7.skipCheckedStateTracker = r0
            java.util.HashSet r8 = new java.util.HashSet
            r8.<init>()
            r7.checkedIds = r8
            android.content.Context r1 = r7.getContext()
            int[] r3 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooO0oO
            int[] r6 = new int[r0]
            r2 = r9
            android.content.res.TypedArray r8 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r1, r2, r3, r4, r5, r6)
            r9 = 3
            boolean r9 = r8.getBoolean(r9, r0)
            r7.setSingleSelection((boolean) r9)
            r9 = -1
            r1 = 1
            int r9 = r8.getResourceId(r1, r9)
            r7.defaultCheckId = r9
            r9 = 2
            boolean r9 = r8.getBoolean(r9, r0)
            r7.selectionRequired = r9
            r7.setChildrenDrawingOrderEnabled(r1)
            boolean r9 = r8.getBoolean(r0, r1)
            r7.setEnabled(r9)
            r8.recycle()
            int r8 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r7.setImportantForAccessibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButtonToggleGroup.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (DxDJysLV5r(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (DxDJysLV5r(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && DxDJysLV5r(i2)) {
                i++;
            }
        }
        return i;
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.pressedStateTracker);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void BsUTWEAMAI(MaterialButton materialButton, boolean z) {
        if (!this.skipCheckedStateTracker) {
            eyd3OXAZgV(materialButton.getId(), z);
        }
    }

    public final boolean DxDJysLV5r(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    public final void HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        this.onButtonCheckedListeners.add(r7n8df4ovs);
    }

    public final void R7N8DF4OVS(Set set) {
        Set<Integer> set2 = this.checkedIds;
        this.checkedIds = new HashSet(set);
        for (int i = 0; i < getChildCount(); i++) {
            int id = ((MaterialButton) getChildAt(i)).getId();
            boolean contains = set.contains(Integer.valueOf(id));
            View findViewById = findViewById(id);
            if (findViewById instanceof MaterialButton) {
                this.skipCheckedStateTracker = true;
                ((MaterialButton) findViewById).setChecked(contains);
                this.skipCheckedStateTracker = false;
            }
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                set.contains(Integer.valueOf(id));
                Iterator<R7N8DF4OVS> it2 = this.onButtonCheckedListeners.iterator();
                while (it2.hasNext()) {
                    it2.next().HISPj7KHQ7();
                }
            }
        }
        invalidate();
    }

    public final void Wja3o2vx62() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i);
                int min = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i - 1)).getStrokeWidth());
                ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
                if (getOrientation() == 0) {
                    layoutParams2.setMarginEnd(0);
                    layoutParams2.setMarginStart(-min);
                    layoutParams2.topMargin = 0;
                } else {
                    layoutParams2.bottomMargin = 0;
                    layoutParams2.topMargin = -min;
                    layoutParams2.setMarginStart(0);
                }
                materialButton.setLayoutParams(layoutParams2);
            }
            if (getChildCount() != 0 && firstVisibleChildIndex != -1) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
                if (getOrientation() == 1) {
                    layoutParams3.topMargin = 0;
                    layoutParams3.bottomMargin = 0;
                    return;
                }
                layoutParams3.setMarginEnd(0);
                layoutParams3.setMarginStart(0);
                layoutParams3.leftMargin = 0;
                layoutParams3.rightMargin = 0;
            }
        }
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(LOG_TAG, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        eyd3OXAZgV(materialButton.getId(), materialButton.isChecked());
        C5148OooO0OO shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.originalCornerData.add(new C5025DxDJysLV5r(shapeAppearanceModel.BsUTWEAMAI, shapeAppearanceModel.SJowARcXwM, shapeAppearanceModel.R7N8DF4OVS, shapeAppearanceModel.cWbN6pumKk));
        materialButton.setEnabled(isEnabled());
        C1550OoooOo0.OooO0o0(materialButton, new C5016DxDJysLV5r(this, 1));
    }

    public final void cWbN6pumKk() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        int i = 0;
        while (i < childCount) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            if (materialButton.getVisibility() != 8) {
                C5148OooO0OO shapeAppearanceModel = materialButton.getShapeAppearanceModel();
                shapeAppearanceModel.getClass();
                C5147OooO0O0 oooO0O0 = new C5147OooO0O0(shapeAppearanceModel);
                C5025DxDJysLV5r dxDJysLV5r = this.originalCornerData.get(i);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z = getOrientation() == 0;
                    dxDJysLV5r = i == firstVisibleChildIndex ? z ? C8252OooO0OO.OooOOo(this) ? C5025DxDJysLV5r.eyd3OXAZgV(dxDJysLV5r) : C5025DxDJysLV5r.Wja3o2vx62(dxDJysLV5r) : C5025DxDJysLV5r.DxDJysLV5r(dxDJysLV5r) : i == lastVisibleChildIndex ? z ? C8252OooO0OO.OooOOo(this) ? C5025DxDJysLV5r.Wja3o2vx62(dxDJysLV5r) : C5025DxDJysLV5r.eyd3OXAZgV(dxDJysLV5r) : C5025DxDJysLV5r.HISPj7KHQ7(dxDJysLV5r) : null;
                }
                if (dxDJysLV5r == null) {
                    oooO0O0.eyd3OXAZgV(0.0f);
                } else {
                    oooO0O0.OooO0oO(dxDJysLV5r.HISPj7KHQ7);
                    oooO0O0.SJowARcXwM(dxDJysLV5r.DxDJysLV5r);
                    oooO0O0.OooOO0O(dxDJysLV5r.Wja3o2vx62);
                    oooO0O0.OooO0OO(dxDJysLV5r.eyd3OXAZgV);
                }
                materialButton.setShapeAppearanceModel(oooO0O0.HISPj7KHQ7());
            }
            i++;
        }
    }

    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.childOrderComparator);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put((MaterialButton) getChildAt(i), Integer.valueOf(i));
        }
        this.childOrder = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void eyd3OXAZgV(int i, boolean z) {
        if (i == -1) {
            Log.e(LOG_TAG, "Button ID is not valid: " + i);
            return;
        }
        HashSet hashSet = new HashSet(this.checkedIds);
        if (z && !hashSet.contains(Integer.valueOf(i))) {
            if (this.singleSelection && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i));
        } else if (!z && hashSet.contains(Integer.valueOf(i))) {
            if (!this.selectionRequired || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i));
            }
        } else {
            return;
        }
        R7N8DF4OVS(hashSet);
    }

    public int getCheckedButtonId() {
        if (!this.singleSelection || this.checkedIds.isEmpty()) {
            return -1;
        }
        return this.checkedIds.iterator().next().intValue();
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            int id = ((MaterialButton) getChildAt(i)).getId();
            if (this.checkedIds.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    public final int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.childOrder;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w(LOG_TAG, "Child order wasn't updated");
        return i2;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.defaultCheckId;
        if (i != -1) {
            R7N8DF4OVS(Collections.singleton(Integer.valueOf(i)));
        }
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        new oOOO0O0O.o000o000.R7N8DF4OVS(accessibilityNodeInfo).OooOoo(C9206OooO00o.Wja3o2vx62(1, getVisibleButtonCount(), this.singleSelection ? 1 : 2, false));
    }

    public final void onMeasure(int i, int i2) {
        cWbN6pumKk();
        Wja3o2vx62();
        super.onMeasure(i, i2);
    }

    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal((C5026HISPj7KHQ7) null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.originalCornerData.remove(indexOfChild);
        }
        cWbN6pumKk();
        Wja3o2vx62();
    }

    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setEnabled(z);
        }
    }

    public void setSelectionRequired(boolean z) {
        this.selectionRequired = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.singleSelection != z) {
            this.singleSelection = z;
            R7N8DF4OVS(new HashSet());
        }
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setA11yClassName((this.singleSelection ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
