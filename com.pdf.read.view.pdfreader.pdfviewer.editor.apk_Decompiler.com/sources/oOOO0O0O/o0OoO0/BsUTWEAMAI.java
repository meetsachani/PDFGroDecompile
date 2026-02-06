package oOOO0O0O.o0OoO0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import java.util.ArrayList;
import oOOO0O0O.OoooOo0.C0787OooOOo;

public final class BsUTWEAMAI {
    private static final String TAG = "MotionSpec";
    private final C0787OooOOo propertyValues = new C0787OooOOo();
    private final C0787OooOOo timings = new C0787OooOOo();

    public static BsUTWEAMAI HISPj7KHQ7(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return Wja3o2vx62(resourceId, context);
    }

    public static BsUTWEAMAI Wja3o2vx62(int i, Context context) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return eyd3OXAZgV(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return eyd3OXAZgV(arrayList);
        } catch (Exception e) {
            Log.w(TAG, "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    public static BsUTWEAMAI eyd3OXAZgV(ArrayList arrayList) {
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Animator animator = (Animator) arrayList.get(i);
            if (animator instanceof ObjectAnimator) {
                ObjectAnimator objectAnimator = (ObjectAnimator) animator;
                bsUTWEAMAI.propertyValues.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
                bsUTWEAMAI.timings.put(objectAnimator.getPropertyName(), R7N8DF4OVS.Wja3o2vx62(objectAnimator));
                i++;
            } else {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
        }
        return bsUTWEAMAI;
    }

    public final R7N8DF4OVS DxDJysLV5r(String str) {
        if (this.timings.get(str) != null) {
            return (R7N8DF4OVS) this.timings.get(str);
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        return this.timings.equals(((BsUTWEAMAI) obj).timings);
    }

    public final int hashCode() {
        return this.timings.hashCode();
    }

    public final String toString() {
        return "\n" + BsUTWEAMAI.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.timings + "}\n";
    }
}
