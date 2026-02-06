package oOOO0O0O.o0ooO0OO;

import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.o00000o0  reason: case insensitive filesystem */
public final class C6763o00000o0 {
    public ArrayList HISPj7KHQ7 = new ArrayList();
    private Float lastNum;
    private String lastStr;

    public final void HISPj7KHQ7(float f) {
        if (f != 0.0f) {
            Float f2 = this.lastNum;
            ArrayList arrayList = this.HISPj7KHQ7;
            if (f2 != null) {
                Float f3 = new Float(f2.floatValue() + f);
                this.lastNum = f3;
                if (f3.floatValue() != 0.0f) {
                    Float f4 = this.lastNum;
                    ArrayList arrayList2 = this.HISPj7KHQ7;
                    arrayList2.set(arrayList2.size() - 1, f4);
                } else {
                    arrayList.remove(arrayList.size() - 1);
                }
            } else {
                Float f5 = new Float(f);
                this.lastNum = f5;
                arrayList.add(f5);
            }
            this.lastStr = null;
        }
    }

    public final void Wja3o2vx62(String str) {
        if (str.length() > 0) {
            if (this.lastStr != null) {
                String OooO0oO = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.lastStr, str);
                this.lastStr = OooO0oO;
                ArrayList arrayList = this.HISPj7KHQ7;
                arrayList.set(arrayList.size() - 1, OooO0oO);
            } else {
                this.lastStr = str;
                this.HISPj7KHQ7.add(str);
            }
            this.lastNum = null;
        }
    }
}
