package oOOO0O0O.o00O000;

public final class OooO0O0 {
    private int chromaBitdepth;
    private int colorRange;
    private int colorSpace;
    private int colorTransfer;
    private byte[] hdrStaticInfo;
    private int lumaBitdepth;

    public OooO0O0() {
        this.colorSpace = -1;
        this.colorRange = -1;
        this.colorTransfer = -1;
        this.lumaBitdepth = -1;
        this.chromaBitdepth = -1;
    }

    public final void BsUTWEAMAI(int i) {
        this.colorTransfer = i;
    }

    public final void DxDJysLV5r(int i) {
        this.colorSpace = i;
    }

    public final OooO0OO HISPj7KHQ7() {
        return new OooO0OO(this.colorSpace, this.colorRange, this.colorTransfer, this.lumaBitdepth, this.chromaBitdepth, this.hdrStaticInfo);
    }

    public final void R7N8DF4OVS(byte[] bArr) {
        this.hdrStaticInfo = bArr;
    }

    public final void Wja3o2vx62(int i) {
        this.chromaBitdepth = i;
    }

    public final void cWbN6pumKk(int i) {
        this.lumaBitdepth = i;
    }

    public final void eyd3OXAZgV(int i) {
        this.colorRange = i;
    }

    public OooO0O0(OooO0OO oooO0OO) {
        this.colorSpace = oooO0OO.HISPj7KHQ7;
        this.colorRange = oooO0OO.Wja3o2vx62;
        this.colorTransfer = oooO0OO.eyd3OXAZgV;
        this.hdrStaticInfo = oooO0OO.DxDJysLV5r;
        this.lumaBitdepth = oooO0OO.BsUTWEAMAI;
        this.chromaBitdepth = oooO0OO.R7N8DF4OVS;
    }
}
