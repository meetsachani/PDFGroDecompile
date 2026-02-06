package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import java.util.Arrays;

public final class o00000OO extends o0OO00O {
    private static final int FIELD_IS_THUMBS_UP = 2;
    private static final int FIELD_RATED = 1;
    private static final int TYPE = 3;
    private final boolean isThumbsUp;
    private final boolean rated;

    public o00000OO() {
        this.rated = false;
        this.isThumbsUp = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o00000OO)) {
            return false;
        }
        o00000OO o00000oo = (o00000OO) obj;
        return this.isThumbsUp == o00000oo.isThumbsUp && this.rated == o00000oo.rated;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.rated), Boolean.valueOf(this.isThumbsUp)});
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), 3);
        bundle.putBoolean(Integer.toString(1, 36), this.rated);
        bundle.putBoolean(Integer.toString(2, 36), this.isThumbsUp);
        return bundle;
    }

    public o00000OO(boolean z) {
        this.rated = true;
        this.isThumbsUp = z;
    }
}
