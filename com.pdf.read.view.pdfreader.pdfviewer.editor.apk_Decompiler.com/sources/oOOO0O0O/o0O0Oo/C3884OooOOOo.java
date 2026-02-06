package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.aw;
import com.dropbox.core.e.g.ax$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.OooOOOo  reason: case insensitive filesystem */
public final class C3884OooOOOo {
    public static final C3884OooOOOo BsUTWEAMAI = DxDJysLV5r(ax$b.TOO_MANY_WRITE_OPERATIONS);
    public static final C3884OooOOOo DxDJysLV5r = DxDJysLV5r(ax$b.TEAM_FOLDER);
    public static final C3884OooOOOo HISPj7KHQ7 = DxDJysLV5r(ax$b.NO_WRITE_PERMISSION);
    public static final C3884OooOOOo R7N8DF4OVS = DxDJysLV5r(ax$b.OTHER);
    public static final C3884OooOOOo Wja3o2vx62 = DxDJysLV5r(ax$b.INSUFFICIENT_SPACE);
    public static final C3884OooOOOo eyd3OXAZgV = DxDJysLV5r(ax$b.DISALLOWED_NAME);
    private ax$b g;
    /* access modifiers changed from: private */
    public String h;
    /* access modifiers changed from: private */
    public aw i;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOOOo] */
    public static C3884OooOOOo BsUTWEAMAI(String str) {
        ax$b ax_b = ax$b.MALFORMED_PATH;
        ? obj = new Object();
        obj.g = ax_b;
        obj.h = str;
        return obj;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOOOo] */
    public static C3884OooOOOo DxDJysLV5r(ax$b ax_b) {
        ? obj = new Object();
        obj.g = ax_b;
        return obj;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOOOo] */
    public static C3884OooOOOo eyd3OXAZgV(aw awVar) {
        if (awVar != null) {
            ax$b ax_b = ax$b.CONFLICT;
            ? obj = new Object();
            obj.g = ax_b;
            obj.i = awVar;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final ax$b HISPj7KHQ7() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3884OooOOOo)) {
            return false;
        }
        C3884OooOOOo oooOOOo = (C3884OooOOOo) obj;
        ax$b ax_b = this.g;
        if (ax_b != oooOOOo.g) {
            return false;
        }
        switch (OooOOOO.HISPj7KHQ7[ax_b.ordinal()]) {
            case 1:
                String str = this.h;
                String str2 = oooOOOo.h;
                if (str != str2) {
                    return str != null && str.equals(str2);
                }
                return true;
            case 2:
                aw awVar = this.i;
                aw awVar2 = oooOOOo.i;
                return awVar == awVar2 || awVar.equals(awVar2);
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.g, this.h, this.i});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.BsUTWEAMAI.eyd3OXAZgV(this, false);
    }
}
