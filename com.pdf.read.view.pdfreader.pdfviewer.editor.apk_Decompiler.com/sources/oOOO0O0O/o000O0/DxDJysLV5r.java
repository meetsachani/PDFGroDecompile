package oOOO0O0O.o000O0;

import androidx.constraintlayout.core.SolverVariable$Type;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.util.Arrays;
import java.util.HashMap;

public final class DxDJysLV5r {
    private static final boolean DEBUG_CONSTRAINTS = false;
    private static final boolean DO_NOT_USE = false;
    public static boolean SJowARcXwM = false;
    public int BsUTWEAMAI = 1;
    public boolean DxDJysLV5r = false;
    public boolean HISPj7KHQ7 = false;
    public int R7N8DF4OVS = 0;
    public int Wja3o2vx62 = 0;
    public final R7N8DF4OVS cWbN6pumKk;
    public Wja3o2vx62[] eyd3OXAZgV = new Wja3o2vx62[32];
    private boolean[] mAlreadyTestedCandidates = new boolean[32];
    private eyd3OXAZgV mGoal;
    private int mMaxColumns = 32;
    private int mMaxRows = 32;
    private int mPoolSize = 1000;
    private SJowARcXwM[] mPoolVariables = new SJowARcXwM[1000];
    private int mPoolVariablesCount = 0;
    private int mTableSize = 32;
    private eyd3OXAZgV mTempGoal;
    private HashMap<String, SJowARcXwM> mVariables = null;

    public DxDJysLV5r() {
        OooOO0();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(3);
        r7n8df4ovs.o0000OO = new R7N8DF4OVS();
        r7n8df4ovs.o0000OOO = new R7N8DF4OVS();
        r7n8df4ovs.o0000OOo = new SJowARcXwM[32];
        this.cWbN6pumKk = r7n8df4ovs;
        this.mGoal = new cWbN6pumKk(r7n8df4ovs);
        this.mTempGoal = new Wja3o2vx62(r7n8df4ovs);
    }

    public static int OooO0o0(Object obj) {
        SJowARcXwM sJowARcXwM = ((oOOO0O0O.o000O0o0.DxDJysLV5r) obj).R7N8DF4OVS;
        if (sJowARcXwM != null) {
            return (int) (sJowARcXwM.o0000Oo0 + 0.5f);
        }
        return 0;
    }

    public final void BsUTWEAMAI(SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, int i, int i2) {
        if (i2 == 8 && sJowARcXwM2.o0000Oo && sJowARcXwM.o0000OOO == -1) {
            sJowARcXwM.BsUTWEAMAI(this, sJowARcXwM2.o0000Oo0 + ((float) i));
            return;
        }
        Wja3o2vx62 OooO0OO = OooO0OO();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            OooO0OO.Wja3o2vx62 = (float) i;
        }
        if (!z) {
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM, -1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM2, 1.0f);
        } else {
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM, 1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM2, -1.0f);
        }
        if (i2 != 8) {
            OooO0OO.eyd3OXAZgV(this, i2);
        }
        eyd3OXAZgV(OooO0OO);
    }

    public final void DxDJysLV5r(SJowARcXwM sJowARcXwM, int i) {
        int i2 = sJowARcXwM.o0000OOO;
        if (i2 == -1) {
            sJowARcXwM.BsUTWEAMAI(this, (float) i);
            for (int i3 = 0; i3 < this.Wja3o2vx62 + 1; i3++) {
                SJowARcXwM sJowARcXwM2 = ((SJowARcXwM[]) this.cWbN6pumKk.o0000OOo)[i3];
            }
        } else if (i2 != -1) {
            Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV[i2];
            if (wja3o2vx62.BsUTWEAMAI) {
                wja3o2vx62.Wja3o2vx62 = (float) i;
            } else if (wja3o2vx62.DxDJysLV5r.R7N8DF4OVS() == 0) {
                wja3o2vx62.BsUTWEAMAI = true;
                wja3o2vx62.Wja3o2vx62 = (float) i;
            } else {
                Wja3o2vx62 OooO0OO = OooO0OO();
                if (i < 0) {
                    OooO0OO.Wja3o2vx62 = (float) (i * -1);
                    OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM, 1.0f);
                } else {
                    OooO0OO.Wja3o2vx62 = (float) i;
                    OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM, -1.0f);
                }
                eyd3OXAZgV(OooO0OO);
            }
        } else {
            Wja3o2vx62 OooO0OO2 = OooO0OO();
            OooO0OO2.HISPj7KHQ7 = sJowARcXwM;
            float f = (float) i;
            sJowARcXwM.o0000Oo0 = f;
            OooO0OO2.Wja3o2vx62 = f;
            OooO0OO2.BsUTWEAMAI = true;
            eyd3OXAZgV(OooO0OO2);
        }
    }

    public final SJowARcXwM HISPj7KHQ7(SolverVariable$Type solverVariable$Type) {
        SJowARcXwM sJowARcXwM = (SJowARcXwM) ((R7N8DF4OVS) this.cWbN6pumKk.o0000OOO).HISPj7KHQ7();
        if (sJowARcXwM == null) {
            sJowARcXwM = new SJowARcXwM(solverVariable$Type);
            sJowARcXwM.o0000o0O = solverVariable$Type;
        } else {
            sJowARcXwM.DxDJysLV5r();
            sJowARcXwM.o0000o0O = solverVariable$Type;
        }
        int i = this.mPoolVariablesCount;
        int i2 = this.mPoolSize;
        if (i >= i2) {
            int i3 = i2 * 2;
            this.mPoolSize = i3;
            this.mPoolVariables = (SJowARcXwM[]) Arrays.copyOf(this.mPoolVariables, i3);
        }
        SJowARcXwM[] sJowARcXwMArr = this.mPoolVariables;
        int i4 = this.mPoolVariablesCount;
        this.mPoolVariablesCount = i4 + 1;
        sJowARcXwMArr[i4] = sJowARcXwM;
        return sJowARcXwM;
    }

    public final void OooO(eyd3OXAZgV eyd3oxazgv) {
        for (int i = 0; i < this.BsUTWEAMAI; i++) {
            this.mAlreadyTestedCandidates[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 < this.BsUTWEAMAI * 2) {
                SJowARcXwM sJowARcXwM = ((Wja3o2vx62) eyd3oxazgv).HISPj7KHQ7;
                if (sJowARcXwM != null) {
                    this.mAlreadyTestedCandidates[sJowARcXwM.o0000OO] = true;
                }
                SJowARcXwM Wja3o2vx622 = eyd3oxazgv.Wja3o2vx62(this.mAlreadyTestedCandidates);
                if (Wja3o2vx622 != null) {
                    boolean[] zArr = this.mAlreadyTestedCandidates;
                    int i3 = Wja3o2vx622.o0000OO;
                    if (!zArr[i3]) {
                        zArr[i3] = true;
                    } else {
                        return;
                    }
                }
                if (Wja3o2vx622 != null) {
                    float f = Float.MAX_VALUE;
                    int i4 = -1;
                    for (int i5 = 0; i5 < this.R7N8DF4OVS; i5++) {
                        Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV[i5];
                        if (wja3o2vx62.HISPj7KHQ7.o0000o0O != SolverVariable$Type.UNRESTRICTED && !wja3o2vx62.BsUTWEAMAI && wja3o2vx62.DxDJysLV5r.eyd3OXAZgV(Wja3o2vx622)) {
                            float BsUTWEAMAI2 = wja3o2vx62.DxDJysLV5r.BsUTWEAMAI(Wja3o2vx622);
                            if (BsUTWEAMAI2 < 0.0f) {
                                float f2 = (-wja3o2vx62.Wja3o2vx62) / BsUTWEAMAI2;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    if (i4 > -1) {
                        Wja3o2vx62 wja3o2vx622 = this.eyd3OXAZgV[i4];
                        wja3o2vx622.HISPj7KHQ7.o0000OOO = -1;
                        wja3o2vx622.cWbN6pumKk(Wja3o2vx622);
                        SJowARcXwM sJowARcXwM2 = wja3o2vx622.HISPj7KHQ7;
                        sJowARcXwM2.o0000OOO = i4;
                        sJowARcXwM2.R7N8DF4OVS(this, wja3o2vx622);
                    }
                } else {
                    z = true;
                }
            } else {
                return;
            }
        }
    }

    public final SJowARcXwM OooO00o(int i) {
        if (this.BsUTWEAMAI + 1 >= this.mMaxColumns) {
            OooO0o();
        }
        SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7(SolverVariable$Type.ERROR);
        int i2 = this.Wja3o2vx62 + 1;
        this.Wja3o2vx62 = i2;
        this.BsUTWEAMAI++;
        HISPj7KHQ72.o0000OO = i2;
        HISPj7KHQ72.o0000OOo = i;
        ((SJowARcXwM[]) this.cWbN6pumKk.o0000OOo)[i2] = HISPj7KHQ72;
        this.mGoal.HISPj7KHQ7(HISPj7KHQ72);
        return HISPj7KHQ72;
    }

    public final SJowARcXwM OooO0O0(Object obj) {
        SJowARcXwM sJowARcXwM = null;
        if (obj == null) {
            return null;
        }
        if (this.BsUTWEAMAI + 1 >= this.mMaxColumns) {
            OooO0o();
        }
        if (obj instanceof oOOO0O0O.o000O0o0.DxDJysLV5r) {
            oOOO0O0O.o000O0o0.DxDJysLV5r dxDJysLV5r = (oOOO0O0O.o000O0o0.DxDJysLV5r) obj;
            sJowARcXwM = dxDJysLV5r.R7N8DF4OVS;
            if (sJowARcXwM == null) {
                dxDJysLV5r.OooO0o();
                sJowARcXwM = dxDJysLV5r.R7N8DF4OVS;
            }
            int i = sJowARcXwM.o0000OO;
            R7N8DF4OVS r7n8df4ovs = this.cWbN6pumKk;
            if (i == -1 || i > this.Wja3o2vx62 || ((SJowARcXwM[]) r7n8df4ovs.o0000OOo)[i] == null) {
                if (i != -1) {
                    sJowARcXwM.DxDJysLV5r();
                }
                int i2 = this.Wja3o2vx62 + 1;
                this.Wja3o2vx62 = i2;
                this.BsUTWEAMAI++;
                sJowARcXwM.o0000OO = i2;
                sJowARcXwM.o0000o0O = SolverVariable$Type.UNRESTRICTED;
                ((SJowARcXwM[]) r7n8df4ovs.o0000OOo)[i2] = sJowARcXwM;
            }
        }
        return sJowARcXwM;
    }

    public final Wja3o2vx62 OooO0OO() {
        R7N8DF4OVS r7n8df4ovs = this.cWbN6pumKk;
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) ((R7N8DF4OVS) r7n8df4ovs.o0000OO).HISPj7KHQ7();
        if (wja3o2vx62 == null) {
            wja3o2vx62 = new Wja3o2vx62(r7n8df4ovs);
        } else {
            wja3o2vx62.HISPj7KHQ7 = null;
            wja3o2vx62.DxDJysLV5r.Wja3o2vx62();
            wja3o2vx62.Wja3o2vx62 = 0.0f;
            wja3o2vx62.BsUTWEAMAI = false;
        }
        SJowARcXwM.Wja3o2vx62();
        return wja3o2vx62;
    }

    public final SJowARcXwM OooO0Oo() {
        if (this.BsUTWEAMAI + 1 >= this.mMaxColumns) {
            OooO0o();
        }
        SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7(SolverVariable$Type.SLACK);
        int i = this.Wja3o2vx62 + 1;
        this.Wja3o2vx62 = i;
        this.BsUTWEAMAI++;
        HISPj7KHQ72.o0000OO = i;
        ((SJowARcXwM[]) this.cWbN6pumKk.o0000OOo)[i] = HISPj7KHQ72;
        return HISPj7KHQ72;
    }

    public final void OooO0o() {
        int i = this.mTableSize * 2;
        this.mTableSize = i;
        this.eyd3OXAZgV = (Wja3o2vx62[]) Arrays.copyOf(this.eyd3OXAZgV, i);
        R7N8DF4OVS r7n8df4ovs = this.cWbN6pumKk;
        r7n8df4ovs.o0000OOo = (SJowARcXwM[]) Arrays.copyOf((SJowARcXwM[]) r7n8df4ovs.o0000OOo, this.mTableSize);
        int i2 = this.mTableSize;
        this.mAlreadyTestedCandidates = new boolean[i2];
        this.mMaxColumns = i2;
        this.mMaxRows = i2;
    }

    public final void OooO0oO() {
        if (this.mGoal.isEmpty()) {
            OyIbF7L6XB();
        } else if (this.DxDJysLV5r) {
            for (int i = 0; i < this.R7N8DF4OVS; i++) {
                if (!this.eyd3OXAZgV[i].BsUTWEAMAI) {
                    OooO0oo(this.mGoal);
                    return;
                }
            }
            OyIbF7L6XB();
        } else {
            OooO0oo(this.mGoal);
        }
    }

    public final void OooO0oo(eyd3OXAZgV eyd3oxazgv) {
        int i = 0;
        while (true) {
            if (i >= this.R7N8DF4OVS) {
                break;
            }
            Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV[i];
            if (wja3o2vx62.HISPj7KHQ7.o0000o0O != SolverVariable$Type.UNRESTRICTED) {
                float f = 0.0f;
                if (wja3o2vx62.Wja3o2vx62 < 0.0f) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        i2++;
                        float f2 = Float.MAX_VALUE;
                        int i3 = -1;
                        int i4 = -1;
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < this.R7N8DF4OVS) {
                            Wja3o2vx62 wja3o2vx622 = this.eyd3OXAZgV[i5];
                            if (wja3o2vx622.HISPj7KHQ7.o0000o0O != SolverVariable$Type.UNRESTRICTED && !wja3o2vx622.BsUTWEAMAI && wja3o2vx622.Wja3o2vx62 < f) {
                                int R7N8DF4OVS2 = wja3o2vx622.DxDJysLV5r.R7N8DF4OVS();
                                int i7 = 0;
                                while (i7 < R7N8DF4OVS2) {
                                    SJowARcXwM cWbN6pumKk2 = wja3o2vx622.DxDJysLV5r.cWbN6pumKk(i7);
                                    float BsUTWEAMAI2 = wja3o2vx622.DxDJysLV5r.BsUTWEAMAI(cWbN6pumKk2);
                                    if (BsUTWEAMAI2 > f) {
                                        for (int i8 = 0; i8 < 9; i8++) {
                                            float f3 = cWbN6pumKk2.o0000OoO[i8] / BsUTWEAMAI2;
                                            if ((f3 < f2 && i8 == i6) || i8 > i6) {
                                                i6 = i8;
                                                i4 = cWbN6pumKk2.o0000OO;
                                                i3 = i5;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i7++;
                                    f = 0.0f;
                                }
                            }
                            i5++;
                            f = 0.0f;
                        }
                        if (i3 != -1) {
                            Wja3o2vx62 wja3o2vx623 = this.eyd3OXAZgV[i3];
                            wja3o2vx623.HISPj7KHQ7.o0000OOO = -1;
                            wja3o2vx623.cWbN6pumKk(((SJowARcXwM[]) this.cWbN6pumKk.o0000OOo)[i4]);
                            SJowARcXwM sJowARcXwM = wja3o2vx623.HISPj7KHQ7;
                            sJowARcXwM.o0000OOO = i3;
                            sJowARcXwM.R7N8DF4OVS(this, wja3o2vx623);
                        } else {
                            z = true;
                        }
                        if (i2 > this.BsUTWEAMAI / 2) {
                            z = true;
                        }
                        f = 0.0f;
                    }
                }
            }
            i++;
        }
        OooO(eyd3oxazgv);
        OyIbF7L6XB();
    }

    public final void OooOO0() {
        for (int i = 0; i < this.R7N8DF4OVS; i++) {
            Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV[i];
            if (wja3o2vx62 != null) {
                ((R7N8DF4OVS) this.cWbN6pumKk.o0000OO).Wja3o2vx62(wja3o2vx62);
            }
            this.eyd3OXAZgV[i] = null;
        }
    }

    public final void OooOO0O() {
        R7N8DF4OVS r7n8df4ovs;
        int i = 0;
        while (true) {
            r7n8df4ovs = this.cWbN6pumKk;
            SJowARcXwM[] sJowARcXwMArr = (SJowARcXwM[]) r7n8df4ovs.o0000OOo;
            if (i >= sJowARcXwMArr.length) {
                break;
            }
            SJowARcXwM sJowARcXwM = sJowARcXwMArr[i];
            if (sJowARcXwM != null) {
                sJowARcXwM.DxDJysLV5r();
            }
            i++;
        }
        ((R7N8DF4OVS) r7n8df4ovs.o0000OOO).eyd3OXAZgV(this.mPoolVariablesCount, this.mPoolVariables);
        this.mPoolVariablesCount = 0;
        Arrays.fill((SJowARcXwM[]) r7n8df4ovs.o0000OOo, (Object) null);
        HashMap<String, SJowARcXwM> hashMap = this.mVariables;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.Wja3o2vx62 = 0;
        this.mGoal.clear();
        this.BsUTWEAMAI = 1;
        for (int i2 = 0; i2 < this.R7N8DF4OVS; i2++) {
            Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV[i2];
            if (wja3o2vx62 != null) {
                wja3o2vx62.getClass();
            }
        }
        OooOO0();
        this.R7N8DF4OVS = 0;
        this.mTempGoal = new Wja3o2vx62(r7n8df4ovs);
    }

    public final void OyIbF7L6XB() {
        for (int i = 0; i < this.R7N8DF4OVS; i++) {
            Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV[i];
            wja3o2vx62.HISPj7KHQ7.o0000Oo0 = wja3o2vx62.Wja3o2vx62;
        }
    }

    public final void R7N8DF4OVS(SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, int i, int i2) {
        Wja3o2vx62 OooO0OO = OooO0OO();
        SJowARcXwM OooO0Oo = OooO0Oo();
        OooO0Oo.o0000OOo = 0;
        OooO0OO.DxDJysLV5r(sJowARcXwM, sJowARcXwM2, OooO0Oo, i);
        if (i2 != 8) {
            OooO0OO.DxDJysLV5r.OooO00o(OooO00o(i2), (float) ((int) (OooO0OO.DxDJysLV5r.BsUTWEAMAI(OooO0Oo) * -1.0f)));
        }
        eyd3OXAZgV(OooO0OO);
    }

    public final void SJowARcXwM(Wja3o2vx62 wja3o2vx62) {
        int i;
        if (wja3o2vx62.BsUTWEAMAI) {
            wja3o2vx62.HISPj7KHQ7.BsUTWEAMAI(this, wja3o2vx62.Wja3o2vx62);
        } else {
            Wja3o2vx62[] wja3o2vx62Arr = this.eyd3OXAZgV;
            int i2 = this.R7N8DF4OVS;
            wja3o2vx62Arr[i2] = wja3o2vx62;
            SJowARcXwM sJowARcXwM = wja3o2vx62.HISPj7KHQ7;
            sJowARcXwM.o0000OOO = i2;
            this.R7N8DF4OVS = i2 + 1;
            sJowARcXwM.R7N8DF4OVS(this, wja3o2vx62);
        }
        if (this.HISPj7KHQ7) {
            int i3 = 0;
            while (i3 < this.R7N8DF4OVS) {
                if (this.eyd3OXAZgV[i3] == null) {
                    System.out.println("WTF");
                }
                Wja3o2vx62 wja3o2vx622 = this.eyd3OXAZgV[i3];
                if (wja3o2vx622 != null && wja3o2vx622.BsUTWEAMAI) {
                    wja3o2vx622.HISPj7KHQ7.BsUTWEAMAI(this, wja3o2vx622.Wja3o2vx62);
                    ((R7N8DF4OVS) this.cWbN6pumKk.o0000OO).Wja3o2vx62(wja3o2vx622);
                    this.eyd3OXAZgV[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.R7N8DF4OVS;
                        if (i4 >= i) {
                            break;
                        }
                        Wja3o2vx62[] wja3o2vx62Arr2 = this.eyd3OXAZgV;
                        int i6 = i4 - 1;
                        Wja3o2vx62 wja3o2vx623 = wja3o2vx62Arr2[i4];
                        wja3o2vx62Arr2[i6] = wja3o2vx623;
                        SJowARcXwM sJowARcXwM2 = wja3o2vx623.HISPj7KHQ7;
                        if (sJowARcXwM2.o0000OOO == i4) {
                            sJowARcXwM2.o0000OOO = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.eyd3OXAZgV[i5] = null;
                    }
                    this.R7N8DF4OVS = i - 1;
                    i3--;
                }
                i3++;
            }
            this.HISPj7KHQ7 = false;
        }
    }

    public final void Wja3o2vx62(SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, int i, float f, SJowARcXwM sJowARcXwM3, SJowARcXwM sJowARcXwM4, int i2, int i3) {
        Wja3o2vx62 OooO0OO = OooO0OO();
        if (sJowARcXwM2 == sJowARcXwM3) {
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM, 1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM4, 1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM2, -2.0f);
        } else if (f == 0.5f) {
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM, 1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM2, -1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM3, -1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM4, 1.0f);
            if (i > 0 || i2 > 0) {
                OooO0OO.Wja3o2vx62 = (float) ((-i) + i2);
            }
        } else if (f <= 0.0f) {
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM, -1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM2, 1.0f);
            OooO0OO.Wja3o2vx62 = (float) i;
        } else if (f >= 1.0f) {
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM4, -1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM3, 1.0f);
            OooO0OO.Wja3o2vx62 = (float) (-i2);
        } else {
            float f2 = 1.0f - f;
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM, f2 * 1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM2, f2 * -1.0f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM3, -1.0f * f);
            OooO0OO.DxDJysLV5r.OooO00o(sJowARcXwM4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                OooO0OO.Wja3o2vx62 = (((float) i2) * f) + (((float) (-i)) * f2);
            }
        }
        if (i3 != 8) {
            OooO0OO.eyd3OXAZgV(this, i3);
        }
        eyd3OXAZgV(OooO0OO);
    }

    public final void cWbN6pumKk(SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, int i, int i2) {
        Wja3o2vx62 OooO0OO = OooO0OO();
        SJowARcXwM OooO0Oo = OooO0Oo();
        OooO0Oo.o0000OOo = 0;
        OooO0OO.BsUTWEAMAI(sJowARcXwM, sJowARcXwM2, OooO0Oo, i);
        if (i2 != 8) {
            OooO0OO.DxDJysLV5r.OooO00o(OooO00o(i2), (float) ((int) (OooO0OO.DxDJysLV5r.BsUTWEAMAI(OooO0Oo) * -1.0f)));
        }
        eyd3OXAZgV(OooO0OO);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ba, code lost:
        if (r4.o0000oO0 <= 1) goto L_0x00d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00c7, code lost:
        if (r4.o0000oO0 <= 1) goto L_0x00d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00dc, code lost:
        if (r4.o0000oO0 <= 1) goto L_0x00f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00e9, code lost:
        if (r4.o0000oO0 <= 1) goto L_0x00f2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:136:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(oOOO0O0O.o000O0.Wja3o2vx62 r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r0.R7N8DF4OVS
            r3 = 1
            int r2 = r2 + r3
            int r4 = r0.mMaxRows
            if (r2 >= r4) goto L_0x0013
            int r2 = r0.BsUTWEAMAI
            int r2 = r2 + r3
            int r4 = r0.mMaxColumns
            if (r2 < r4) goto L_0x0016
        L_0x0013:
            r16.OooO0o()
        L_0x0016:
            boolean r2 = r1.BsUTWEAMAI
            if (r2 != 0) goto L_0x01ae
            oOOO0O0O.o000O0.Wja3o2vx62[] r2 = r0.eyd3OXAZgV
            int r2 = r2.length
            r5 = -1
            if (r2 != 0) goto L_0x0021
            goto L_0x007d
        L_0x0021:
            r2 = 0
        L_0x0022:
            if (r2 != 0) goto L_0x006d
            oOOO0O0O.o000O0.HISPj7KHQ7 r6 = r1.DxDJysLV5r
            int r6 = r6.R7N8DF4OVS()
            r7 = 0
        L_0x002b:
            java.util.ArrayList r8 = r1.eyd3OXAZgV
            if (r7 >= r6) goto L_0x0044
            oOOO0O0O.o000O0.HISPj7KHQ7 r9 = r1.DxDJysLV5r
            oOOO0O0O.o000O0.SJowARcXwM r9 = r9.cWbN6pumKk(r7)
            int r10 = r9.o0000OOO
            if (r10 != r5) goto L_0x003e
            boolean r10 = r9.o0000Oo
            if (r10 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r8.add(r9)
        L_0x0041:
            int r7 = r7 + 1
            goto L_0x002b
        L_0x0044:
            int r6 = r8.size()
            if (r6 <= 0) goto L_0x006b
            r7 = 0
        L_0x004b:
            if (r7 >= r6) goto L_0x0067
            java.lang.Object r9 = r8.get(r7)
            oOOO0O0O.o000O0.SJowARcXwM r9 = (oOOO0O0O.o000O0.SJowARcXwM) r9
            boolean r10 = r9.o0000Oo
            if (r10 == 0) goto L_0x005b
            r1.SJowARcXwM(r0, r9, r3)
            goto L_0x0064
        L_0x005b:
            oOOO0O0O.o000O0.Wja3o2vx62[] r10 = r0.eyd3OXAZgV
            int r9 = r9.o0000OOO
            r9 = r10[r9]
            r1.OyIbF7L6XB(r0, r9, r3)
        L_0x0064:
            int r7 = r7 + 1
            goto L_0x004b
        L_0x0067:
            r8.clear()
            goto L_0x0022
        L_0x006b:
            r2 = r3
            goto L_0x0022
        L_0x006d:
            oOOO0O0O.o000O0.SJowARcXwM r2 = r1.HISPj7KHQ7
            if (r2 == 0) goto L_0x007d
            oOOO0O0O.o000O0.HISPj7KHQ7 r2 = r1.DxDJysLV5r
            int r2 = r2.R7N8DF4OVS()
            if (r2 != 0) goto L_0x007d
            r1.BsUTWEAMAI = r3
            r0.HISPj7KHQ7 = r3
        L_0x007d:
            boolean r2 = r17.isEmpty()
            if (r2 == 0) goto L_0x0084
            return
        L_0x0084:
            float r2 = r1.Wja3o2vx62
            r6 = 0
            int r7 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r7 >= 0) goto L_0x0095
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r2 * r7
            r1.Wja3o2vx62 = r2
            oOOO0O0O.o000O0.HISPj7KHQ7 r2 = r1.DxDJysLV5r
            r2.OyIbF7L6XB()
        L_0x0095:
            oOOO0O0O.o000O0.HISPj7KHQ7 r2 = r1.DxDJysLV5r
            int r2 = r2.R7N8DF4OVS()
            r11 = r6
            r13 = r11
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
        L_0x00a2:
            if (r8 >= r2) goto L_0x00f8
            oOOO0O0O.o000O0.HISPj7KHQ7 r15 = r1.DxDJysLV5r
            float r15 = r15.SJowARcXwM(r8)
            oOOO0O0O.o000O0.HISPj7KHQ7 r4 = r1.DxDJysLV5r
            oOOO0O0O.o000O0.SJowARcXwM r4 = r4.cWbN6pumKk(r8)
            androidx.constraintlayout.core.SolverVariable$Type r5 = r4.o0000o0O
            androidx.constraintlayout.core.SolverVariable$Type r7 = androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED
            if (r5 != r7) goto L_0x00d2
            if (r9 != 0) goto L_0x00c1
            int r5 = r4.o0000oO0
            if (r5 > r3) goto L_0x00bd
            goto L_0x00d0
        L_0x00bd:
            r12 = 0
        L_0x00be:
            r9 = r4
            r11 = r15
            goto L_0x00f4
        L_0x00c1:
            int r5 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r5 <= 0) goto L_0x00ca
            int r5 = r4.o0000oO0
            if (r5 > r3) goto L_0x00bd
            goto L_0x00d0
        L_0x00ca:
            if (r12 != 0) goto L_0x00f4
            int r5 = r4.o0000oO0
            if (r5 > r3) goto L_0x00f4
        L_0x00d0:
            r12 = r3
            goto L_0x00be
        L_0x00d2:
            if (r9 != 0) goto L_0x00f4
            int r5 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r5 >= 0) goto L_0x00f4
            if (r10 != 0) goto L_0x00e3
            int r5 = r4.o0000oO0
            if (r5 > r3) goto L_0x00df
            goto L_0x00f2
        L_0x00df:
            r14 = 0
        L_0x00e0:
            r10 = r4
            r13 = r15
            goto L_0x00f4
        L_0x00e3:
            int r5 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r5 <= 0) goto L_0x00ec
            int r5 = r4.o0000oO0
            if (r5 > r3) goto L_0x00df
            goto L_0x00f2
        L_0x00ec:
            if (r14 != 0) goto L_0x00f4
            int r5 = r4.o0000oO0
            if (r5 > r3) goto L_0x00f4
        L_0x00f2:
            r14 = r3
            goto L_0x00e0
        L_0x00f4:
            int r8 = r8 + 1
            r5 = -1
            goto L_0x00a2
        L_0x00f8:
            if (r9 == 0) goto L_0x00fb
            goto L_0x00fc
        L_0x00fb:
            r9 = r10
        L_0x00fc:
            if (r9 != 0) goto L_0x0100
            r2 = r3
            goto L_0x0104
        L_0x0100:
            r1.cWbN6pumKk(r9)
            r2 = 0
        L_0x0104:
            oOOO0O0O.o000O0.HISPj7KHQ7 r4 = r1.DxDJysLV5r
            int r4 = r4.R7N8DF4OVS()
            if (r4 != 0) goto L_0x010e
            r1.BsUTWEAMAI = r3
        L_0x010e:
            if (r2 == 0) goto L_0x019a
            int r2 = r0.BsUTWEAMAI
            int r2 = r2 + r3
            int r4 = r0.mMaxColumns
            if (r2 < r4) goto L_0x011a
            r16.OooO0o()
        L_0x011a:
            androidx.constraintlayout.core.SolverVariable$Type r2 = androidx.constraintlayout.core.SolverVariable$Type.SLACK
            oOOO0O0O.o000O0.SJowARcXwM r2 = r0.HISPj7KHQ7(r2)
            int r4 = r0.Wja3o2vx62
            int r4 = r4 + r3
            r0.Wja3o2vx62 = r4
            int r5 = r0.BsUTWEAMAI
            int r5 = r5 + r3
            r0.BsUTWEAMAI = r5
            r2.o0000OO = r4
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r5 = r0.cWbN6pumKk
            java.lang.Object r7 = r5.o0000OOo
            oOOO0O0O.o000O0.SJowARcXwM[] r7 = (oOOO0O0O.o000O0.SJowARcXwM[]) r7
            r7[r4] = r2
            r1.HISPj7KHQ7 = r2
            int r4 = r0.R7N8DF4OVS
            r16.SJowARcXwM(r17)
            int r7 = r0.R7N8DF4OVS
            int r4 = r4 + r3
            if (r7 != r4) goto L_0x019a
            oOOO0O0O.o000O0.eyd3OXAZgV r4 = r0.mTempGoal
            oOOO0O0O.o000O0.Wja3o2vx62 r4 = (oOOO0O0O.o000O0.Wja3o2vx62) r4
            r4.getClass()
            r7 = 0
            r4.HISPj7KHQ7 = r7
            oOOO0O0O.o000O0.HISPj7KHQ7 r7 = r4.DxDJysLV5r
            r7.Wja3o2vx62()
            r7 = 0
        L_0x0150:
            oOOO0O0O.o000O0.HISPj7KHQ7 r8 = r1.DxDJysLV5r
            int r8 = r8.R7N8DF4OVS()
            if (r7 >= r8) goto L_0x016c
            oOOO0O0O.o000O0.HISPj7KHQ7 r8 = r1.DxDJysLV5r
            oOOO0O0O.o000O0.SJowARcXwM r8 = r8.cWbN6pumKk(r7)
            oOOO0O0O.o000O0.HISPj7KHQ7 r9 = r1.DxDJysLV5r
            float r9 = r9.SJowARcXwM(r7)
            oOOO0O0O.o000O0.HISPj7KHQ7 r10 = r4.DxDJysLV5r
            r10.HISPj7KHQ7(r8, r9, r3)
            int r7 = r7 + 1
            goto L_0x0150
        L_0x016c:
            oOOO0O0O.o000O0.eyd3OXAZgV r4 = r0.mTempGoal
            r0.OooO(r4)
            int r4 = r2.o0000OOO
            r7 = -1
            if (r4 != r7) goto L_0x019b
            oOOO0O0O.o000O0.SJowARcXwM r4 = r1.HISPj7KHQ7
            if (r4 != r2) goto L_0x0184
            r4 = 0
            oOOO0O0O.o000O0.SJowARcXwM r2 = r1.R7N8DF4OVS(r4, r2)
            if (r2 == 0) goto L_0x0184
            r1.cWbN6pumKk(r2)
        L_0x0184:
            boolean r2 = r1.BsUTWEAMAI
            if (r2 != 0) goto L_0x018d
            oOOO0O0O.o000O0.SJowARcXwM r2 = r1.HISPj7KHQ7
            r2.R7N8DF4OVS(r0, r1)
        L_0x018d:
            java.lang.Object r2 = r5.o0000OO
            oOOO0O0O.o000O0.R7N8DF4OVS r2 = (oOOO0O0O.o000O0.R7N8DF4OVS) r2
            r2.Wja3o2vx62(r1)
            int r2 = r0.R7N8DF4OVS
            int r2 = r2 - r3
            r0.R7N8DF4OVS = r2
            goto L_0x019b
        L_0x019a:
            r3 = 0
        L_0x019b:
            oOOO0O0O.o000O0.SJowARcXwM r2 = r1.HISPj7KHQ7
            if (r2 == 0) goto L_0x01ad
            androidx.constraintlayout.core.SolverVariable$Type r2 = r2.o0000o0O
            androidx.constraintlayout.core.SolverVariable$Type r4 = androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED
            if (r2 == r4) goto L_0x01ab
            float r2 = r1.Wja3o2vx62
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x01ad
        L_0x01ab:
            r4 = r3
            goto L_0x01af
        L_0x01ad:
            return
        L_0x01ae:
            r4 = 0
        L_0x01af:
            if (r4 != 0) goto L_0x01b4
            r16.SJowARcXwM(r17)
        L_0x01b4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0.DxDJysLV5r.eyd3OXAZgV(oOOO0O0O.o000O0.Wja3o2vx62):void");
    }
}
