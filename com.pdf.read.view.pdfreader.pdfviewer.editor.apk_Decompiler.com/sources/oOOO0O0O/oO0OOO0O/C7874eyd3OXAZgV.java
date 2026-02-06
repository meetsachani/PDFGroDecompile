package oOOO0O0O.oO0OOo0O;

import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOo0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7874eyd3OXAZgV {
    @Nullable
    private String indicatorText;
    private boolean isMax;
    private boolean isMin;
    private float value;

    public final void BsUTWEAMAI() {
        this.isMin = true;
    }

    public final void DxDJysLV5r() {
        this.isMax = true;
    }

    public final String HISPj7KHQ7() {
        return this.indicatorText;
    }

    public final void R7N8DF4OVS(float f) {
        this.value = f;
    }

    public final float Wja3o2vx62() {
        return this.value;
    }

    public final void eyd3OXAZgV(String str) {
        this.indicatorText = str;
    }

    public final String toString() {
        String str = this.indicatorText;
        boolean z = this.isMin;
        boolean z2 = this.isMax;
        return "indicatorText: " + str + " ,isMin: " + z + " ,isMax: " + z2;
    }
}
