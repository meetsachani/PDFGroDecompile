package oOOO0O0O.o0000Oo0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.compose.ui.platform.DxDJysLV5r;
import java.util.List;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o000o000.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OooOO0o  reason: case insensitive filesystem */
public final class C1224OooOO0o extends AccessibilityNodeProvider {
    public final /* synthetic */ int HISPj7KHQ7 = 0;
    public final Object Wja3o2vx62;

    public C1224OooOO0o(cWbN6pumKk cwbn6pumkk) {
        this.Wja3o2vx62 = cwbn6pumkk;
    }

    public final void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(accessibilityNodeInfo, "info");
                C8255OooO0o0.OooOOO0(str, "extraDataKey");
                DxDJysLV5r.Wja3o2vx62((DxDJysLV5r) this.Wja3o2vx62, i, accessibilityNodeInfo, str, bundle);
                return;
            default:
                ((cWbN6pumKk) this.Wja3o2vx62).getClass();
                return;
        }
    }

    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return DxDJysLV5r.eyd3OXAZgV((DxDJysLV5r) this.Wja3o2vx62, i);
            default:
                R7N8DF4OVS HISPj7KHQ72 = ((cWbN6pumKk) this.Wja3o2vx62).HISPj7KHQ7(i);
                if (HISPj7KHQ72 == null) {
                    return null;
                }
                return HISPj7KHQ72.o00O0O();
        }
    }

    public List findAccessibilityNodeInfosByText(String str, int i) {
        switch (this.HISPj7KHQ7) {
            case 1:
                ((cWbN6pumKk) this.Wja3o2vx62).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    public AccessibilityNodeInfo findFocus(int i) {
        switch (this.HISPj7KHQ7) {
            case 1:
                R7N8DF4OVS Wja3o2vx622 = ((cWbN6pumKk) this.Wja3o2vx62).Wja3o2vx62(i);
                if (Wja3o2vx622 == null) {
                    return null;
                }
                return Wja3o2vx622.o00O0O();
            default:
                return super.findFocus(i);
        }
    }

    public final boolean performAction(int i, int i2, Bundle bundle) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return DxDJysLV5r.R7N8DF4OVS((DxDJysLV5r) this.Wja3o2vx62, i, i2, bundle);
            default:
                return ((cWbN6pumKk) this.Wja3o2vx62).DxDJysLV5r(i, i2, bundle);
        }
    }

    public C1224OooOO0o(DxDJysLV5r dxDJysLV5r) {
        this.Wja3o2vx62 = dxDJysLV5r;
    }
}
