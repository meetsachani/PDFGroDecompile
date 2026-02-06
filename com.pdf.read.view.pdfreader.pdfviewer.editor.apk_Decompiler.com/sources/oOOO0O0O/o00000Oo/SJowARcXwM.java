package oOOO0O0O.o00000Oo;

import android.graphics.Path;
import android.graphics.PathMeasure;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM implements C1104OooOoo {
    private final PathMeasure internalPathMeasure;

    public SJowARcXwM(PathMeasure pathMeasure) {
        this.internalPathMeasure = pathMeasure;
    }

    public final float HISPj7KHQ7() {
        return this.internalPathMeasure.getLength();
    }

    public final boolean Wja3o2vx62(float f, float f2, C1101OooOoO oooOoO) {
        C8255OooO0o0.OooOOO0(oooOoO, "destination");
        PathMeasure pathMeasure = this.internalPathMeasure;
        if (oooOoO instanceof cWbN6pumKk) {
            return pathMeasure.getSegment(f, f2, ((cWbN6pumKk) oooOoO).SJowARcXwM(), true);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void eyd3OXAZgV(C1101OooOoO oooOoO) {
        Path path;
        PathMeasure pathMeasure = this.internalPathMeasure;
        if (oooOoO == null) {
            path = null;
        } else if (oooOoO instanceof cWbN6pumKk) {
            path = ((cWbN6pumKk) oooOoO).SJowARcXwM();
        } else {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        pathMeasure.setPath(path, false);
    }
}
