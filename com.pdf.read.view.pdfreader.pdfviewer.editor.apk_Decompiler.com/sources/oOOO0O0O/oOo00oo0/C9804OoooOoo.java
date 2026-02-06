package oOOO0O0O.oOo00Oo0;

/* renamed from: oOOO0O0O.oOo00Oo0.OoooOoo  reason: case insensitive filesystem */
public abstract class C9804OoooOoo extends C9850o000Ooo {
    public Object[] Wja3o2vx62 = new Object[4];
    public int eyd3OXAZgV = 0;

    public C9804OoooOoo() {
        C9850o000Ooo.OyIbF7L6XB(4, "initialCapacity");
    }

    public final void OooOo00(Object obj) {
        obj.getClass();
        int i = this.eyd3OXAZgV + 1;
        Object[] objArr = this.Wja3o2vx62;
        if (objArr.length < i) {
            this.Wja3o2vx62 = C9850o000Ooo.R7N8DF4OVS(C9850o000Ooo.OooO0Oo(objArr.length, i), objArr);
        }
        Object[] objArr2 = this.Wja3o2vx62;
        int i2 = this.eyd3OXAZgV;
        this.eyd3OXAZgV = i2 + 1;
        objArr2[i2] = obj;
    }
}
