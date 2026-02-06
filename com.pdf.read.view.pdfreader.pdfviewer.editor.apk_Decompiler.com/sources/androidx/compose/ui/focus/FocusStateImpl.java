package androidx.compose.ui.focus;

import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o00000O.OooO;
import oOOO0O0O.o00000O.OooOO0;

public enum FocusStateImpl implements OooO {
    Active,
    ActiveParent,
    Captured,
    Deactivated,
    DeactivatedParent,
    Inactive;

    public boolean getHasFocus() {
        switch (OooOO0.HISPj7KHQ7[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 5:
                return true;
            case 4:
            case 6:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public boolean isCaptured() {
        switch (OooOO0.HISPj7KHQ7[ordinal()]) {
            case 1:
                return true;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isDeactivated() {
        switch (OooOO0.HISPj7KHQ7[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 6:
                return false;
            case 4:
            case 5:
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public boolean isFocused() {
        switch (OooOO0.HISPj7KHQ7[ordinal()]) {
            case 1:
            case 2:
                return true;
            case 3:
            case 4:
            case 5:
            case 6:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
