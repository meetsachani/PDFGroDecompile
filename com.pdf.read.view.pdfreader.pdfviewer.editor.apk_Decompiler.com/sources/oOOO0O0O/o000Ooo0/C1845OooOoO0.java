package oOOO0O0O.o000ooo0;

import androidx.fragment.app.C0362OooO0oO;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.HISPj7KHQ7;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

/* renamed from: oOOO0O0O.o000ooo0.OooOoO0  reason: case insensitive filesystem */
public abstract class C1845OooOoO0 {
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    public int OooO00o;
    public CharSequence OooO0O0;
    public int OooO0OO;
    public CharSequence OooO0Oo;
    public ArrayList OooO0o;
    public ArrayList OooO0o0;
    public boolean OooO0oO = false;
    public String OyIbF7L6XB;
    public int R7N8DF4OVS;
    public boolean SJowARcXwM = true;
    public int Wja3o2vx62;
    public boolean cWbN6pumKk;
    public int eyd3OXAZgV;
    private final ClassLoader mClassLoader;
    private final C0362OooO0oO mFragmentFactory;

    public C1845OooOoO0(C0362OooO0oO oooO0oO, ClassLoader classLoader) {
        this.mFragmentFactory = oooO0oO;
        this.mClassLoader = classLoader;
    }

    public abstract HISPj7KHQ7 DxDJysLV5r(Fragment fragment, Lifecycle.State state);

    public final void Wja3o2vx62(OooOo oooOo) {
        this.HISPj7KHQ7.add(oooOo);
        oooOo.DxDJysLV5r = this.Wja3o2vx62;
        oooOo.BsUTWEAMAI = this.eyd3OXAZgV;
        oooOo.R7N8DF4OVS = this.DxDJysLV5r;
        oooOo.cWbN6pumKk = this.BsUTWEAMAI;
    }

    public abstract void eyd3OXAZgV(int i, Fragment fragment, String str, int i2);
}
