package oOOO0O0O.o0Oo0;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0oOoo00.OooO;

/* renamed from: oOOO0O0O.o0Oo0.OooOoOO  reason: case insensitive filesystem */
public final class C4520OooOoOO implements OooO {
    private final C4552Ooooooo trackGroup;
    private final OooO trackSelection;

    public C4520OooOoOO(OooO oooO, C4552Ooooooo ooooooo) {
        this.trackSelection = oooO;
        this.trackGroup = ooooooo;
    }

    public final void HISPj7KHQ7() {
        this.trackSelection.HISPj7KHQ7();
    }

    public final void Wja3o2vx62(boolean z) {
        this.trackSelection.Wja3o2vx62(z);
    }

    public final void disable() {
        this.trackSelection.disable();
    }

    public final void enable() {
        this.trackSelection.enable();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4520OooOoOO)) {
            return false;
        }
        C4520OooOoOO oooOoOO = (C4520OooOoOO) obj;
        return this.trackSelection.equals(oooOoOO.trackSelection) && this.trackGroup.equals(oooOoOO.trackGroup);
    }

    public final void eyd3OXAZgV() {
        this.trackSelection.eyd3OXAZgV();
    }

    public final Oooo000 getFormat(int i) {
        return this.trackSelection.getFormat(i);
    }

    public final int getIndexInTrackGroup(int i) {
        return this.trackSelection.getIndexInTrackGroup(i);
    }

    public final Oooo000 getSelectedFormat() {
        return this.trackSelection.getSelectedFormat();
    }

    public final C4552Ooooooo getTrackGroup() {
        return this.trackGroup;
    }

    public final int hashCode() {
        return this.trackSelection.hashCode() + ((this.trackGroup.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    public final int indexOf(int i) {
        return this.trackSelection.indexOf(i);
    }

    public final int length() {
        return this.trackSelection.length();
    }

    public final void onPlaybackSpeed(float f) {
        this.trackSelection.onPlaybackSpeed(f);
    }
}
