package oOOO0O0O.o00oo0o0;

import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo00O.C3245DxDJysLV5r;
import oOOO0O0O.o00oo00O.C3248OooO0o0;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;

/* renamed from: oOOO0O0O.o00oo0o0.SJowARcXwM  reason: case insensitive filesystem */
public final class C3301SJowARcXwM implements C3304eyd3OXAZgV {
    private final boolean hidden;
    private final MergePaths$MergePathsMode mode;
    private final String name;

    public C3301SJowARcXwM(String str, MergePaths$MergePathsMode mergePaths$MergePathsMode, boolean z) {
        this.name = str;
        this.mode = mergePaths$MergePathsMode;
        this.hidden = z;
    }

    public final boolean DxDJysLV5r() {
        return this.hidden;
    }

    public final C3245DxDJysLV5r HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk, C3292eyd3OXAZgV eyd3oxazgv) {
        if (wja3o2vx62.OooOoo0(LottieFeatureFlag.MergePathsApi19)) {
            return new C3248OooO0o0(this);
        }
        C3316DxDJysLV5r.eyd3OXAZgV("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final MergePaths$MergePathsMode Wja3o2vx62() {
        return this.mode;
    }

    public final String eyd3OXAZgV() {
        return this.name;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.mode + '}';
    }
}
