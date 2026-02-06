package oOOO0O0O.o0ooOOoo;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Path;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import oOOO0O0O.o000Oo00.BsUTWEAMAI;
import oOOO0O0O.o000Oo00.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0ooOOoo.OooO0O0  reason: case insensitive filesystem */
public abstract class C5654OooO0O0 {
    private static final String EASING_TYPE_CUBIC_BEZIER = "cubic-bezier";
    private static final String EASING_TYPE_FORMAT_END = ")";
    private static final String EASING_TYPE_FORMAT_START = "(";
    private static final String EASING_TYPE_PATH = "path";

    public static TimeInterpolator DxDJysLV5r(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type == 3) {
            String valueOf = String.valueOf(typedValue.string);
            if (!Wja3o2vx62(valueOf, EASING_TYPE_CUBIC_BEZIER) && !Wja3o2vx62(valueOf, "path")) {
                return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
            }
            if (Wja3o2vx62(valueOf, EASING_TYPE_CUBIC_BEZIER)) {
                String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
                if (split.length == 4) {
                    return new PathInterpolator(HISPj7KHQ7(0, split), HISPj7KHQ7(1, split), HISPj7KHQ7(2, split), HISPj7KHQ7(3, split));
                }
                throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
            } else if (Wja3o2vx62(valueOf, "path")) {
                String substring = valueOf.substring(5, valueOf.length() - 1);
                Path path = new Path();
                try {
                    BsUTWEAMAI.BsUTWEAMAI(R7N8DF4OVS.Wja3o2vx62(substring), path);
                    return new PathInterpolator(path);
                } catch (RuntimeException e) {
                    throw new RuntimeException("Error in parsing ".concat(substring), e);
                }
            } else {
                throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
            }
        } else {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
    }

    public static float HISPj7KHQ7(int i, String[] strArr) {
        float parseFloat = Float.parseFloat(strArr[i]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    public static boolean Wja3o2vx62(String str, String str2) {
        return str.startsWith(str2.concat(EASING_TYPE_FORMAT_START)) && str.endsWith(EASING_TYPE_FORMAT_END);
    }

    public static int eyd3OXAZgV(Context context, int i, int i2) {
        TypedValue OoooO0O = C8255OooO0o0.OoooO0O(i, context);
        return (OoooO0O == null || OoooO0O.type != 16) ? i2 : OoooO0O.data;
    }
}
