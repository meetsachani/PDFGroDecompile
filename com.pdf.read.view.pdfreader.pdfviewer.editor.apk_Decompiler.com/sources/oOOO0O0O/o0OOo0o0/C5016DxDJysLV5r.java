package oOOO0O0O.o0OoO0o0;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o0Ooo00.C5308OooO0OO;
import oOOO0O0O.o0Ooo00.OooO;
import oOOO0O0O.o0Ooo00.OooO0o;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

/* renamed from: oOOO0O0O.o0OoO0o0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5016DxDJysLV5r extends C1565Wja3o2vx62 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C5016DxDJysLV5r(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.HISPj7KHQ7) {
            case 3:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.Wja3o2vx62).isChecked());
                return;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        int i;
        int i2 = 0;
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
                if (((C5020SJowARcXwM) obj).o0000OO0) {
                    r7n8df4ovs.HISPj7KHQ7(1048576);
                    r7n8df4ovs.Oooo00O(true);
                    return;
                }
                r7n8df4ovs.Oooo00O(false);
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
                int i3 = MaterialButtonToggleGroup.o0000OO0;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                materialButtonToggleGroup.getClass();
                if (view instanceof MaterialButton) {
                    int i4 = 0;
                    while (true) {
                        if (i2 < materialButtonToggleGroup.getChildCount()) {
                            if (materialButtonToggleGroup.getChildAt(i2) == view) {
                                i = i4;
                            } else {
                                if ((materialButtonToggleGroup.getChildAt(i2) instanceof MaterialButton) && materialButtonToggleGroup.DxDJysLV5r(i2)) {
                                    i4++;
                                }
                                i2++;
                            }
                        }
                    }
                    r7n8df4ovs.OooOooO(C9206OooO00o.HISPj7KHQ7(0, 1, i, 1, false, ((MaterialButton) view).isChecked()));
                    return;
                }
                i = -1;
                r7n8df4ovs.OooOooO(C9206OooO00o.HISPj7KHQ7(0, 1, i, 1, false, ((MaterialButton) view).isChecked()));
                return;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
                MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                r7n8df4ovs.Oooo0oO(materialCalendar.dayFrame.getVisibility() == 0 ? materialCalendar.getString(R.string.mtrl_picker_toggle_to_year_selection) : materialCalendar.getString(R.string.mtrl_picker_toggle_to_day_selection));
                return;
            case 3:
                super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                r7n8df4ovs.OooOoO0(checkableImageButton.HISPj7KHQ7());
                r7n8df4ovs.OooOoO(checkableImageButton.isChecked());
                return;
            case 4:
                super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
                r7n8df4ovs.OooOoO0(((NavigationMenuItemView) obj).o0000OOO);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
                r7n8df4ovs.HISPj7KHQ7(1048576);
                r7n8df4ovs.Oooo00O(true);
                return;
        }
    }

    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (i == 1048576) {
                    C5020SJowARcXwM sJowARcXwM = (C5020SJowARcXwM) this.Wja3o2vx62;
                    if (sJowARcXwM.o0000OO0) {
                        sJowARcXwM.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view, i, bundle);
            case 5:
                if (i != 1048576) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                OooO0o oooO0o = (OooO0o) ((C5308OooO0OO) this.Wja3o2vx62);
                oooO0o.getClass();
                OooO.eyd3OXAZgV().Wja3o2vx62(3, oooO0o.Wja3o2vx62);
                return true;
            default:
                return super.performAccessibilityAction(view, i, bundle);
        }
    }
}
