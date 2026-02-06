package oOOO0O0O.o00O0OO0;

import androidx.media3.common.Wja3o2vx62;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;

public final class Oooo000 implements C2135OooOO0o {
    private final o000oOoO trackGroup;
    private final C2135OooOO0o trackSelection;

    public Oooo000(C2135OooOO0o oooOO0o, o000oOoO o000oooo) {
        this.trackSelection = oooOO0o;
        this.trackGroup = o000oooo;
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
        if (!(obj instanceof Oooo000)) {
            return false;
        }
        Oooo000 oooo000 = (Oooo000) obj;
        return this.trackSelection.equals(oooo000.trackSelection) && this.trackGroup.equals(oooo000.trackGroup);
    }

    public final void eyd3OXAZgV() {
        this.trackSelection.eyd3OXAZgV();
    }

    public final Wja3o2vx62 getFormat(int i) {
        return this.trackGroup.HISPj7KHQ7(this.trackSelection.getIndexInTrackGroup(i));
    }

    public final int getIndexInTrackGroup(int i) {
        return this.trackSelection.getIndexInTrackGroup(i);
    }

    public final Wja3o2vx62 getSelectedFormat() {
        return this.trackGroup.HISPj7KHQ7(this.trackSelection.getSelectedIndexInTrackGroup());
    }

    public final int getSelectedIndexInTrackGroup() {
        return this.trackSelection.getSelectedIndexInTrackGroup();
    }

    public final o000oOoO getTrackGroup() {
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
