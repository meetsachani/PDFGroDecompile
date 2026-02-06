package org.koin.androidx.scope;

import androidx.lifecycle.ViewModel;
import oOOO0O0O.oOOOO0O0.Wja3o2vx62;
import org.jetbrains.annotations.Nullable;
import org.koin.core.scope.HISPj7KHQ7;

public final class ScopeHandlerViewModel extends ViewModel {
    @Nullable
    private HISPj7KHQ7 scope;

    public final void DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7) {
        this.scope = hISPj7KHQ7;
    }

    public final HISPj7KHQ7 Wja3o2vx62() {
        return this.scope;
    }

    public final void onCleared() {
        super.onCleared();
        HISPj7KHQ7 hISPj7KHQ7 = this.scope;
        if (hISPj7KHQ7 != null && hISPj7KHQ7.OooO00o()) {
            Wja3o2vx62 R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS();
            R7N8DF4OVS.HISPj7KHQ7("Closing scope " + this.scope);
            hISPj7KHQ7.eyd3OXAZgV();
        }
        this.scope = null;
    }
}
