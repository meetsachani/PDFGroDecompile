package oOOO0O0O.o00o0O0;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00o0O00.C2785HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o00o0O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2772HISPj7KHQ7 {
    private final C2785HISPj7KHQ7 activityComponentInfo;
    private final String intentAction = null;

    public C2772HISPj7KHQ7(ComponentName componentName) {
        C2785HISPj7KHQ7 hISPj7KHQ7 = new C2785HISPj7KHQ7(componentName);
        this.activityComponentInfo = hISPj7KHQ7;
        String Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
        String HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(Wja3o2vx62, "packageName");
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "className");
        if (Wja3o2vx62.length() <= 0) {
            throw new IllegalArgumentException("Package name must not be empty".toString());
        } else if (HISPj7KHQ7.length() <= 0) {
            throw new IllegalArgumentException("Activity class name must not be empty".toString());
        } else if (OooOO0.o0Oo0oo(Wja3o2vx62, Marker.ANY_MARKER, false) && OooOO0.o00000Oo(Wja3o2vx62, Marker.ANY_MARKER, 0, false, 6) != Wja3o2vx62.length() - 1) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.".toString());
        } else if (OooOO0.o0Oo0oo(HISPj7KHQ7, Marker.ANY_MARKER, false) && OooOO0.o00000Oo(HISPj7KHQ7, Marker.ANY_MARKER, 0, false, 6) != HISPj7KHQ7.length() - 1) {
            throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.".toString());
        }
    }

    public final boolean HISPj7KHQ7(Activity activity) {
        boolean z;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C2785HISPj7KHQ7 hISPj7KHQ7 = this.activityComponentInfo;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "ruleComponent");
        ComponentName componentName = activity.getComponentName();
        C8255OooO0o0.OooOO0o(componentName, "activity.componentName");
        if (C3595DxDJysLV5r.OooO0oo(new C2785HISPj7KHQ7(componentName), hISPj7KHQ7)) {
            z = true;
        } else {
            Intent intent = activity.getIntent();
            z = intent != null ? C3595DxDJysLV5r.OooOooO(intent, hISPj7KHQ7) : false;
        }
        if (!z) {
            return false;
        }
        String str = this.intentAction;
        if (str != null) {
            Intent intent2 = activity.getIntent();
            if (!str.equals(intent2 != null ? intent2.getAction() : null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean Wja3o2vx62(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        if (!C3595DxDJysLV5r.OooOooO(intent, this.activityComponentInfo)) {
            return false;
        }
        String str = this.intentAction;
        return str == null || str.equals(intent.getAction());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2772HISPj7KHQ7)) {
            return false;
        }
        C2772HISPj7KHQ7 hISPj7KHQ7 = (C2772HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.activityComponentInfo, hISPj7KHQ7.activityComponentInfo) && C8255OooO0o0.OooO0o(this.intentAction, hISPj7KHQ7.intentAction);
    }

    public final int hashCode() {
        int hashCode = this.activityComponentInfo.hashCode() * 31;
        String str = this.intentAction;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityFilter(componentName=");
        sb.append(this.activityComponentInfo);
        sb.append(", intentAction=");
        return OooOOO0.OooO0OO(sb, this.intentAction, ')');
    }
}
