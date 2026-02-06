package oOOO0O0O.o0o0OoO;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import oOOO0O0O.o00o00O0.C2702SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6307HISPj7KHQ7 extends C2702SJowARcXwM {
    @NotNull
    private final List<Fragment> fragments;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6307HISPj7KHQ7(FragmentActivity fragmentActivity, List list) {
        super(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
        C8255OooO0o0.OooOOO0(fragmentActivity, "fragmentActivity");
        C8255OooO0o0.OooOOO0(list, "fragments");
        this.fragments = list;
    }

    public final Fragment eyd3OXAZgV(int i) {
        return this.fragments.get(i);
    }

    public final int getItemCount() {
        return this.fragments.size();
    }
}
