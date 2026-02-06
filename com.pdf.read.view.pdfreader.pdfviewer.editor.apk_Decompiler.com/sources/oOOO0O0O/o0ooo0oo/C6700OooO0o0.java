package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.OooO0o0  reason: case insensitive filesystem */
public final class C6700OooO0o0 extends C6698OooO0Oo {
    public final /* synthetic */ int Wja3o2vx62;
    public final Object eyd3OXAZgV;

    public /* synthetic */ C6700OooO0o0(Object obj, int i) {
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = obj;
    }

    public void HISPj7KHQ7(byte[] bArr) {
        switch (this.Wja3o2vx62) {
            case 1:
                int i = 0;
                while (true) {
                    String str = (String) this.eyd3OXAZgV;
                    if (i < str.length()) {
                        bArr[this.HISPj7KHQ7 + i] = (byte) (str.charAt(i) & 255);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                return;
        }
    }

    public void Wja3o2vx62(int[] iArr) {
        switch (this.Wja3o2vx62) {
            case 1:
                int i = iArr[0];
                this.HISPj7KHQ7 = i;
                iArr[0] = ((String) this.eyd3OXAZgV).length() + i;
                return;
            default:
                super.Wja3o2vx62(iArr);
                return;
        }
    }

    public void eyd3OXAZgV() {
        switch (this.Wja3o2vx62) {
            case 0:
                ((C6699OooO0o) this.eyd3OXAZgV).Wja3o2vx62 = this.HISPj7KHQ7;
                return;
            default:
                return;
        }
    }
}
