package oOOO0O0O.o00o0O0;

import android.app.Activity;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r {
    private final List<Activity> activitiesInProcess;
    private final boolean isEmpty;

    public DxDJysLV5r(List list, boolean z) {
        this.activitiesInProcess = list;
        this.isEmpty = z;
    }

    public final boolean HISPj7KHQ7(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        return this.activitiesInProcess.contains(activity);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DxDJysLV5r)) {
            return false;
        }
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.activitiesInProcess, dxDJysLV5r.activitiesInProcess) && this.isEmpty == dxDJysLV5r.isEmpty;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isEmpty) + (this.activitiesInProcess.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityStack{activitiesInProcess=");
        sb.append(this.activitiesInProcess);
        sb.append(", isEmpty=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.isEmpty, '}');
    }
}
