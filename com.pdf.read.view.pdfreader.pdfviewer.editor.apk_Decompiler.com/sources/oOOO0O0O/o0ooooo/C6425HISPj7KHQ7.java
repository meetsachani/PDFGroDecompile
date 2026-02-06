package oOOO0O0O.o0oOooO;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6425HISPj7KHQ7 {
    @NotNull
    private final WeakReference<Activity> mContext;
    @Nullable
    private final WeakReference<Fragment> mFragment;

    public C6425HISPj7KHQ7(Activity activity, Fragment fragment) {
        this.mContext = new WeakReference<>(activity);
        this.mFragment = new WeakReference<>(fragment);
    }

    public final Activity HISPj7KHQ7() {
        return this.mContext.get();
    }

    public final Fragment Wja3o2vx62() {
        WeakReference<Fragment> weakReference = this.mFragment;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
