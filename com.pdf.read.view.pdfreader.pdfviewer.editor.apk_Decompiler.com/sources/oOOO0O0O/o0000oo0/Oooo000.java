package oOOO0O0O.o0000Oo0;

import android.os.Parcel;
import android.util.Base64;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000Oo.C1114Oooo0o0;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000o0O.C1302OooO0oo;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1344OooO0oO;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o000O0o.OooO0O0;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000Ooo.C1484OooO00o;
import oOOO0O0O.o000Ooo.C1485OooO0O0;
import oOOO0O0O.o000Ooo.C1486OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Oooo000 {
    private final Parcel parcel;

    public Oooo000(String str) {
        Parcel obtain = Parcel.obtain();
        C8255OooO0o0.OooOO0o(obtain, "obtain()");
        this.parcel = obtain;
        byte[] decode = Base64.decode(str, 0);
        obtain.unmarshall(decode, 0, decode.length);
        obtain.setDataPosition(0);
    }

    public final C1302OooO0oo HISPj7KHQ7() {
        SJowARcXwM sJowARcXwM;
        C1251OoooO0O ooooO0O = new C1251OoooO0O();
        while (this.parcel.dataAvail() > 1) {
            byte readByte = this.parcel.readByte();
            if (readByte != 1) {
                if (readByte != 2) {
                    if (readByte != 3) {
                        if (readByte != 4) {
                            if (readByte != 5) {
                                if (readByte != 6) {
                                    if (readByte != 7) {
                                        if (readByte != 8) {
                                            if (readByte != 9) {
                                                if (readByte != 10) {
                                                    if (readByte != 11) {
                                                        if (readByte == 12) {
                                                            if (this.parcel.dataAvail() < 20) {
                                                                break;
                                                            }
                                                            long readLong = this.parcel.readLong();
                                                            int i = OooOO0O.HISPj7KHQ7;
                                                            ooooO0O.OooO00o(new C1114Oooo0o0(readLong, this.parcel.readFloat(), Wja3o2vx62.BsUTWEAMAI(this.parcel.readFloat(), this.parcel.readFloat())));
                                                        } else {
                                                            continue;
                                                        }
                                                    } else if (this.parcel.dataAvail() < 4) {
                                                        break;
                                                    } else {
                                                        int readInt = this.parcel.readInt();
                                                        boolean z = (SJowARcXwM.LineThrough.BsUTWEAMAI() & readInt) != 0;
                                                        boolean z2 = (readInt & SJowARcXwM.Underline.BsUTWEAMAI()) != 0;
                                                        if (!z || !z2) {
                                                            sJowARcXwM = z ? SJowARcXwM.LineThrough : z2 ? SJowARcXwM.Underline : SJowARcXwM.None;
                                                        } else {
                                                            List o00Ooo = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(SJowARcXwM.LineThrough, SJowARcXwM.Underline);
                                                            C8255OooO0o0.OooOOO0(o00Ooo, "decorations");
                                                            Integer num = 0;
                                                            int size = o00Ooo.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                num = Integer.valueOf(num.intValue() | ((SJowARcXwM) o00Ooo.get(i2)).BsUTWEAMAI());
                                                            }
                                                            sJowARcXwM = new SJowARcXwM(num.intValue());
                                                        }
                                                        ooooO0O.OooO0O0(sJowARcXwM);
                                                    }
                                                } else if (this.parcel.dataAvail() < 8) {
                                                    break;
                                                } else {
                                                    long readLong2 = this.parcel.readLong();
                                                    int i3 = OooOO0O.HISPj7KHQ7;
                                                    ooooO0O.HISPj7KHQ7(readLong2);
                                                }
                                            } else if (this.parcel.dataAvail() < 8) {
                                                break;
                                            } else {
                                                ooooO0O.OooO0OO(new OooO0O0(this.parcel.readFloat(), this.parcel.readFloat()));
                                            }
                                        } else if (this.parcel.dataAvail() < 4) {
                                            break;
                                        } else {
                                            ooooO0O.Wja3o2vx62(new oOOO0O0O.o000O0o.Wja3o2vx62(this.parcel.readFloat()));
                                        }
                                    } else if (this.parcel.dataAvail() < 5) {
                                        break;
                                    } else {
                                        ooooO0O.OyIbF7L6XB(Wja3o2vx62());
                                    }
                                } else {
                                    ooooO0O.DxDJysLV5r(this.parcel.readString());
                                }
                            } else if (this.parcel.dataAvail() < 1) {
                                break;
                            } else {
                                byte readByte2 = this.parcel.readByte();
                                ooooO0O.cWbN6pumKk(new C1344OooO0oO(readByte2 == 0 ? C1344OooO0oO.None : readByte2 == 1 ? C1344OooO0oO.All : readByte2 == 3 ? C1344OooO0oO.Style : readByte2 == 2 ? C1344OooO0oO.Weight : C1344OooO0oO.None));
                            }
                        } else if (this.parcel.dataAvail() < 1) {
                            break;
                        } else {
                            byte readByte3 = this.parcel.readByte();
                            ooooO0O.R7N8DF4OVS(new C1342OooO0o(readByte3 == 0 ? C1342OooO0o.Normal : readByte3 == 1 ? C1342OooO0o.Italic : C1342OooO0o.Normal));
                        }
                    } else if (this.parcel.dataAvail() < 4) {
                        break;
                    } else {
                        ooooO0O.SJowARcXwM(new C1345OooO0oo(this.parcel.readInt()));
                    }
                } else if (this.parcel.dataAvail() < 5) {
                    break;
                } else {
                    ooooO0O.BsUTWEAMAI(Wja3o2vx62());
                }
            } else if (this.parcel.dataAvail() < 8) {
                break;
            } else {
                long readLong3 = this.parcel.readLong();
                int i4 = OooOO0O.HISPj7KHQ7;
                ooooO0O.eyd3OXAZgV(readLong3);
            }
        }
        return ooooO0O.OooO0Oo();
    }

    public final long Wja3o2vx62() {
        byte readByte = this.parcel.readByte();
        long Wja3o2vx62 = readByte == 1 ? C1486OooO0OO.Sp : readByte == 2 ? C1486OooO0OO.Em : C1486OooO0OO.Unspecified;
        if (!C1486OooO0OO.DxDJysLV5r(Wja3o2vx62, C1486OooO0OO.Unspecified)) {
            return C1485OooO0O0.BsUTWEAMAI(Wja3o2vx62, this.parcel.readFloat());
        }
        int i = C1484OooO00o.HISPj7KHQ7;
        return C1484OooO00o.Unspecified;
    }
}
