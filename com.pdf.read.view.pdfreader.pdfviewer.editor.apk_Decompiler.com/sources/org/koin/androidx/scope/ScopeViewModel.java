package org.koin.androidx.scope;

import androidx.lifecycle.ViewModel;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO00.C9240HISPj7KHQ7;
import oOOO0O0O.oOOOO000.C9242Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

public abstract class ScopeViewModel extends ViewModel implements C9242Wja3o2vx62 {
    @NotNull
    private final HISPj7KHQ7 scope = C9240HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7().Wja3o2vx62(C8255OooO0o0.Oooo0OO(this), C8255OooO0o0.Oooo0o0(this), this);

    public final oOOO0O0O.oOOOO0OO.HISPj7KHQ7 HISPj7KHQ7() {
        return C9240HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7();
    }

    public final HISPj7KHQ7 Wja3o2vx62() {
        return this.scope;
    }

    public final void onCleared() {
        super.onCleared();
        this.scope.eyd3OXAZgV();
    }
}
