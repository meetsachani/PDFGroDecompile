package oOOO0O0O.o0OOo0o;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.HISPj7KHQ7;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: oOOO0O0O.o0OOo0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4295OyIbF7L6XB implements C4271HISPj7KHQ7 {
    @Nullable
    private HISPj7KHQ7 provisioningSession;
    private final Set<HISPj7KHQ7> sessionsAwaitingProvisioning = new HashSet();

    public final void DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7) {
        this.sessionsAwaitingProvisioning.add(hISPj7KHQ7);
        if (this.provisioningSession == null) {
            this.provisioningSession = hISPj7KHQ7;
            hISPj7KHQ7.OooO();
        }
    }

    public final void HISPj7KHQ7() {
        this.provisioningSession = null;
        ImmutableList<HISPj7KHQ7> copyOf = ImmutableList.copyOf(this.sessionsAwaitingProvisioning);
        this.sessionsAwaitingProvisioning.clear();
        oOO00O it2 = copyOf.iterator();
        while (it2.hasNext()) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
            if (hISPj7KHQ7.OooO0oO()) {
                hISPj7KHQ7.OooO00o(true);
            }
        }
    }

    public final void Wja3o2vx62(Exception exc, boolean z) {
        this.provisioningSession = null;
        ImmutableList<HISPj7KHQ7> copyOf = ImmutableList.copyOf(this.sessionsAwaitingProvisioning);
        this.sessionsAwaitingProvisioning.clear();
        oOO00O it2 = copyOf.iterator();
        while (it2.hasNext()) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
            hISPj7KHQ7.getClass();
            hISPj7KHQ7.OooO0Oo(exc, z ? 1 : 3);
        }
    }

    public final void eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7) {
        this.sessionsAwaitingProvisioning.remove(hISPj7KHQ7);
        if (this.provisioningSession == hISPj7KHQ7) {
            this.provisioningSession = null;
            if (!this.sessionsAwaitingProvisioning.isEmpty()) {
                HISPj7KHQ7 next = this.sessionsAwaitingProvisioning.iterator().next();
                this.provisioningSession = next;
                next.OooO();
            }
        }
    }
}
