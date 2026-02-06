package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OOo0O.Oooo00o  reason: case insensitive filesystem */
public final class C4169Oooo00o extends o0OO00O {
    private static final int FIELD_IS_HEART = 2;
    private static final int FIELD_RATED = 1;
    private static final int TYPE = 0;
    private final boolean isHeart;
    private final boolean rated;

    public C4169Oooo00o() {
        this.rated = false;
        this.isHeart = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4169Oooo00o)) {
            return false;
        }
        C4169Oooo00o oooo00o = (C4169Oooo00o) obj;
        return this.isHeart == oooo00o.isHeart && this.rated == oooo00o.rated;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.rated), Boolean.valueOf(this.isHeart)});
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), 0);
        bundle.putBoolean(Integer.toString(1, 36), this.rated);
        bundle.putBoolean(Integer.toString(2, 36), this.isHeart);
        return bundle;
    }

    public C4169Oooo00o(boolean z) {
        this.rated = true;
        this.isHeart = z;
    }
}
