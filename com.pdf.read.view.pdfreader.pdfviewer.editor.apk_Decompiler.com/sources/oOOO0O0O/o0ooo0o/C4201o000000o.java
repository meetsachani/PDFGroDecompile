package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOo0O.o000000o  reason: case insensitive filesystem */
public final class C4201o000000o extends o0OO00O {
    private static final int FIELD_MAX_STARS = 1;
    private static final int FIELD_STAR_RATING = 2;
    private static final int MAX_STARS_DEFAULT = 5;
    private static final int TYPE = 2;
    private final int maxStars;
    private final float starRating;

    public C4201o000000o(int i) {
        C3607eyd3OXAZgV.OooO0O0(i > 0, "maxStars must be a positive integer");
        this.maxStars = i;
        this.starRating = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4201o000000o)) {
            return false;
        }
        C4201o000000o o000000o = (C4201o000000o) obj;
        return this.maxStars == o000000o.maxStars && this.starRating == o000000o.starRating;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.maxStars), Float.valueOf(this.starRating)});
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), 2);
        bundle.putInt(Integer.toString(1, 36), this.maxStars);
        bundle.putFloat(Integer.toString(2, 36), this.starRating);
        return bundle;
    }

    public C4201o000000o(int i, float f) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO0O0(i > 0, "maxStars must be a positive integer");
        if (f >= 0.0f && f <= ((float) i)) {
            z = true;
        }
        C3607eyd3OXAZgV.OooO0O0(z, "starRating is out of range [0, maxStars]");
        this.maxStars = i;
        this.starRating = f;
    }
}
