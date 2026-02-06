package oOOO0O0O.oOo00oO0;

import android.os.Bundle;
import com.vungle.ads.internal.task.CleanupJob;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00oO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9892HISPj7KHQ7 {
    private C9892HISPj7KHQ7() {
    }

    public static /* synthetic */ C9890BsUTWEAMAI makeJobInfo$default(C9892HISPj7KHQ7 hISPj7KHQ7, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return hISPj7KHQ7.makeJobInfo(str);
    }

    @NotNull
    public final C9890BsUTWEAMAI makeJobInfo(@Nullable String str) {
        boolean z = false;
        C9890BsUTWEAMAI priority = new C9890BsUTWEAMAI(CleanupJob.TAG).setPriority(0);
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("AD_ID_KEY", str);
        }
        C9890BsUTWEAMAI extras = priority.setExtras(bundle);
        if (str == null) {
            z = true;
        }
        return extras.setUpdateCurrent(z);
    }

    public /* synthetic */ C9892HISPj7KHQ7(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
