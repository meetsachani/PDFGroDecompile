package oOOO0O0O.o0Oo0;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public final class o0OoOo0 implements C4143OooO0O0 {
    private static final int FIELD_TRACK_GROUPS = 0;
    private static final String TAG = "TrackGroupArray";
    public static final o0OoOo0 o0000OO = new o0OoOo0(new C4552Ooooooo[0]);
    private int hashCode;
    public final int o0000OO0;
    private final ImmutableList<C4552Ooooooo> trackGroups;

    public o0OoOo0(C4552Ooooooo... oooooooArr) {
        this.trackGroups = ImmutableList.copyOf((E[]) oooooooArr);
        this.o0000OO0 = oooooooArr.length;
        int i = 0;
        while (i < this.trackGroups.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.trackGroups.size(); i3++) {
                if (this.trackGroups.get(i).equals(this.trackGroups.get(i3))) {
                    C4632OooOOOo.DxDJysLV5r(TAG, "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final C4552Ooooooo HISPj7KHQ7(int i) {
        return this.trackGroups.get(i);
    }

    public final int Wja3o2vx62(C4552Ooooooo ooooooo) {
        int indexOf = this.trackGroups.indexOf(ooooooo);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0OoOo0.class != obj.getClass()) {
            return false;
        }
        o0OoOo0 o0oooo0 = (o0OoOo0) obj;
        return this.o0000OO0 == o0oooo0.o0000OO0 && this.trackGroups.equals(o0oooo0.trackGroups);
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = this.trackGroups.hashCode();
        }
        return this.hashCode;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(Integer.toString(0, 36), C4651Wja3o2vx62.OoooOoO(this.trackGroups));
        return bundle;
    }
}
