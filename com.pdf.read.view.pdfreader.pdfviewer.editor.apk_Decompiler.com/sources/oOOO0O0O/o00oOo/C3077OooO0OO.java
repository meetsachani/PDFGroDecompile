package oOOO0O0O.o00oOO;

import coil.decode.ExifOrientationPolicy;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oO0.C8179OooO0oO;

/* renamed from: oOOO0O0O.o00oOO.OooO0OO  reason: case insensitive filesystem */
public abstract class C3077OooO0OO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Set<String> RESPECT_PERFORMANCE_MIME_TYPES = C8179OooO0oO.o00000O0(new String[]{"image/jpeg", "image/webp", "image/heic", "image/heif"});

    public static final boolean HISPj7KHQ7(C3085SJowARcXwM sJowARcXwM) {
        return sJowARcXwM.HISPj7KHQ7() == 90 || sJowARcXwM.HISPj7KHQ7() == 270;
    }

    public static final boolean Wja3o2vx62(ExifOrientationPolicy exifOrientationPolicy, String str) {
        int i = C3076OooO0O0.HISPj7KHQ7[exifOrientationPolicy.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (str == null || !RESPECT_PERFORMANCE_MIME_TYPES.contains(str)) {
            return false;
        }
        return true;
    }
}
