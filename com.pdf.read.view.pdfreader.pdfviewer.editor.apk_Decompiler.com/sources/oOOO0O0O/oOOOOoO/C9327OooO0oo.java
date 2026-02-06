package oOOO0O0O.oOOOOoo;

import zendesk.core.BlipsGroup;

/* renamed from: oOOO0O0O.oOOOOoo.OooO0oo  reason: case insensitive filesystem */
public final class C9327OooO0oo {
    private boolean behavioural = false;
    private boolean pathfinder = false;
    private boolean required = false;

    public final boolean HISPj7KHQ7(BlipsGroup blipsGroup) {
        int i = C9326OooO0oO.HISPj7KHQ7[blipsGroup.ordinal()];
        if (i == 1) {
            return this.required;
        }
        if (i == 2) {
            return this.behavioural;
        }
        if (i != 3) {
            return false;
        }
        return this.pathfinder;
    }
}
