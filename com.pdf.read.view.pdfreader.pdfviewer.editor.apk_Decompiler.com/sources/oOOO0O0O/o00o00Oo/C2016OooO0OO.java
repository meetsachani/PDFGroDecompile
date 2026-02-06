package oOOO0O0O.o00O00oO;

/* renamed from: oOOO0O0O.o00O00oO.OooO0OO  reason: case insensitive filesystem */
public final class C2016OooO0OO {
    /* access modifiers changed from: private */
    public boolean isFormatSupported;
    /* access modifiers changed from: private */
    public boolean isGaplessSupported;
    /* access modifiers changed from: private */
    public boolean isSpeedChangeSupported;

    public final void BsUTWEAMAI() {
        this.isFormatSupported = true;
    }

    public final C2017OooO0Oo DxDJysLV5r() {
        if (this.isFormatSupported || (!this.isGaplessSupported && !this.isSpeedChangeSupported)) {
            return new C2017OooO0Oo(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }

    public final void R7N8DF4OVS(boolean z) {
        this.isGaplessSupported = z;
    }

    public final void cWbN6pumKk(boolean z) {
        this.isSpeedChangeSupported = z;
    }
}
