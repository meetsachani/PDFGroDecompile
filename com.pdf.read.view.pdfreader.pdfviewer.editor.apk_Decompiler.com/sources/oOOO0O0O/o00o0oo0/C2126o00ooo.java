package oOOO0O0O.o00O0OO0;

import com.google.common.collect.C4924OoooOoO;
import com.google.common.collect.ImmutableList;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00o0.C1964OooOO0o;

/* renamed from: oOOO0O0O.o00O0OO0.o00ooo  reason: case insensitive filesystem */
public final class C2126o00ooo {
    private static final String FIELD_TRACK_GROUPS = Integer.toString(0, 36);
    private static final String TAG = "TrackGroupArray";
    public static final C2126o00ooo Wja3o2vx62 = new C2126o00ooo(new o000oOoO[0]);
    public final int HISPj7KHQ7;
    private int hashCode;
    private final ImmutableList<o000oOoO> trackGroups;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C2126o00ooo(o000oOoO... o000ooooArr) {
        this.trackGroups = ImmutableList.copyOf((E[]) o000ooooArr);
        this.HISPj7KHQ7 = o000ooooArr.length;
        int i = 0;
        while (i < this.trackGroups.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.trackGroups.size(); i3++) {
                if (this.trackGroups.get(i).equals(this.trackGroups.get(i3))) {
                    OooO.DxDJysLV5r(TAG, "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final o000oOoO HISPj7KHQ7(int i) {
        return this.trackGroups.get(i);
    }

    public final ImmutableList Wja3o2vx62() {
        return ImmutableList.copyOf(C4924OoooOoO.OooOo0(this.trackGroups, new C1964OooOO0o(3)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2126o00ooo.class != obj.getClass()) {
            return false;
        }
        C2126o00ooo o00ooo = (C2126o00ooo) obj;
        return this.HISPj7KHQ7 == o00ooo.HISPj7KHQ7 && this.trackGroups.equals(o00ooo.trackGroups);
    }

    public final int eyd3OXAZgV(o000oOoO o000oooo) {
        int indexOf = this.trackGroups.indexOf(o000oooo);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = this.trackGroups.hashCode();
        }
        return this.hashCode;
    }
}
