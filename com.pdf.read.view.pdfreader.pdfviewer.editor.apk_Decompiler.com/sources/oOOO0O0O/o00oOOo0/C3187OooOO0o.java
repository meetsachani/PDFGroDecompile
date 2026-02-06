package oOOO0O0O.o00oOoo0;

import android.os.Build;
import com.airbnb.lottie.LottieFeatureFlag;
import java.util.HashSet;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;

/* renamed from: oOOO0O0O.o00oOoo0.OooOO0o  reason: case insensitive filesystem */
public final class C3187OooOO0o {
    private final HashSet<LottieFeatureFlag> enabledFlags = new HashSet<>();

    public final boolean HISPj7KHQ7(LottieFeatureFlag lottieFeatureFlag, boolean z) {
        if (!z) {
            return this.enabledFlags.remove(lottieFeatureFlag);
        }
        if (Build.VERSION.SDK_INT >= lottieFeatureFlag.minRequiredSdkVersion) {
            return this.enabledFlags.add(lottieFeatureFlag);
        }
        C3316DxDJysLV5r.eyd3OXAZgV(String.format("%s is not supported pre SDK %d", new Object[]{lottieFeatureFlag.name(), Integer.valueOf(lottieFeatureFlag.minRequiredSdkVersion)}));
        return false;
    }

    public final boolean Wja3o2vx62(LottieFeatureFlag lottieFeatureFlag) {
        return this.enabledFlags.contains(lottieFeatureFlag);
    }
}
