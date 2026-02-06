package oOOO0O0O.o00O000;

import com.google.common.collect.ImmutableList;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.Ooooo00  reason: case insensitive filesystem */
public final class C1904Ooooo00 {
    private static final String FIELD_TRACK_GROUPS = Integer.toString(0, 36);
    public static final C1904Ooooo00 HISPj7KHQ7 = new C1904Ooooo00(ImmutableList.of());
    private final ImmutableList<C1903OoooOoo> groups;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1904Ooooo00(ImmutableList immutableList) {
        this.groups = ImmutableList.copyOf(immutableList);
    }

    public final ImmutableList HISPj7KHQ7() {
        return this.groups;
    }

    public final boolean Wja3o2vx62(int i) {
        for (int i2 = 0; i2 < this.groups.size(); i2++) {
            C1903OoooOoo ooooOoo = this.groups.get(i2);
            if (ooooOoo.eyd3OXAZgV() && ooooOoo.Wja3o2vx62() == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1904Ooooo00.class != obj.getClass()) {
            return false;
        }
        return this.groups.equals(((C1904Ooooo00) obj).groups);
    }

    public final int hashCode() {
        return this.groups.hashCode();
    }
}
