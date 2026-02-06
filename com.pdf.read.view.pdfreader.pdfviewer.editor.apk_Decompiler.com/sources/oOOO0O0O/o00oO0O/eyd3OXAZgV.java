package oOOO0O0O.o00OO0O;

public abstract class eyd3OXAZgV {
    public final /* synthetic */ int HISPj7KHQ7;
    public final int Wja3o2vx62;

    public /* synthetic */ eyd3OXAZgV(int i, int i2) {
        this.HISPj7KHQ7 = i2;
        this.Wja3o2vx62 = i;
    }

    public static int DxDJysLV5r(int i) {
        return (i >> 24) & 255;
    }

    public static String HISPj7KHQ7(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static String Wja3o2vx62(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static int eyd3OXAZgV(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return HISPj7KHQ7(this.Wja3o2vx62);
            default:
                return Wja3o2vx62(this.Wja3o2vx62);
        }
    }
}
