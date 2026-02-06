package oOOO0O0O.oO00ooOo;

/* renamed from: oOOO0O0O.oO00ooOo.ooOO  reason: case insensitive filesystem */
public abstract class C7629ooOO {
    public static final C7614Wja3o2vx62 DxDJysLV5r = new C7614Wja3o2vx62("io.grpc.IS_PETIOLE_POLICY");
    public static final C7614Wja3o2vx62 HISPj7KHQ7 = new C7614Wja3o2vx62("internal:health-checking-config");
    public static final C7600OoooOoO Wja3o2vx62 = new C7600OoooOoO();
    public static final C7614Wja3o2vx62 eyd3OXAZgV = new C7614Wja3o2vx62("internal:has-health-check-producer-listener");
    private int recursionCount;

    public void BsUTWEAMAI() {
    }

    public void DxDJysLV5r(C7607Oooooo oooooo) {
        int i = this.recursionCount;
        this.recursionCount = i + 1;
        if (i == 0) {
            HISPj7KHQ7(oooooo);
        }
        this.recursionCount = 0;
    }

    public C7622o0000oO HISPj7KHQ7(C7607Oooooo oooooo) {
        if (!oooooo.HISPj7KHQ7().isEmpty() || Wja3o2vx62()) {
            int i = this.recursionCount;
            this.recursionCount = i + 1;
            if (i == 0) {
                DxDJysLV5r(oooooo);
            }
            this.recursionCount = 0;
            return C7622o0000oO.HISPj7KHQ7;
        }
        C7622o0000oO o0000oo = C7622o0000oO.OooO00o;
        C7622o0000oO OooO0OO = o0000oo.OooO0OO("NameResolver returned no usable address. addrs=" + oooooo.HISPj7KHQ7() + ", attrs=" + oooooo.Wja3o2vx62());
        eyd3OXAZgV(OooO0OO);
        return OooO0OO;
    }

    public abstract void R7N8DF4OVS();

    public boolean Wja3o2vx62() {
        return false;
    }

    public abstract void eyd3OXAZgV(C7622o0000oO o0000oo);
}
