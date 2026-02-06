package oOOO0O0O.oO0O0oOo;

import io.ktor.util.pipeline.HISPj7KHQ7;
import io.ktor.util.pipeline.InvalidPhaseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0o0O.C7724Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0O0oOo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7729Wja3o2vx62 {
    @NotNull
    private volatile /* synthetic */ Object _interceptors;
    @NotNull
    private final C7724Wja3o2vx62 attributes = new BsUTWEAMAI();
    private final boolean developmentMode;
    private boolean interceptorsListShared;
    @Nullable
    private BsUTWEAMAI interceptorsListSharedPhase;
    private int interceptorsQuantity;
    @NotNull
    private final List<Object> phasesRaw;

    public C7729Wja3o2vx62(BsUTWEAMAI... bsUTWEAMAIArr) {
        this.phasesRaw = OooOO0O.o00o0O(Arrays.copyOf(bsUTWEAMAIArr, bsUTWEAMAIArr.length));
        this._interceptors = null;
    }

    public final boolean BsUTWEAMAI(BsUTWEAMAI bsUTWEAMAI) {
        List<Object> list = this.phasesRaw;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (obj == bsUTWEAMAI) {
                return true;
            }
            if ((obj instanceof C7728HISPj7KHQ7) && ((C7728HISPj7KHQ7) obj).eyd3OXAZgV() == bsUTWEAMAI) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean DxDJysLV5r();

    public final Object HISPj7KHQ7(Object obj, Object obj2, C9872eyd3OXAZgV eyd3oxazgv) {
        int o00Oo0;
        C9869SJowARcXwM context = eyd3oxazgv.getContext();
        if (((List) this._interceptors) == null) {
            int i = this.interceptorsQuantity;
            if (i == 0) {
                this._interceptors = EmptyList.INSTANCE;
                this.interceptorsListShared = false;
                this.interceptorsListSharedPhase = null;
            } else {
                List<Object> list = this.phasesRaw;
                if (i == 1 && (o00Oo0 = OooOO0O.o00Oo0(list)) >= 0) {
                    int i2 = 0;
                    while (true) {
                        Object obj3 = list.get(i2);
                        C7728HISPj7KHQ7 hISPj7KHQ7 = obj3 instanceof C7728HISPj7KHQ7 ? (C7728HISPj7KHQ7) obj3 : null;
                        if (hISPj7KHQ7 == null || hISPj7KHQ7.BsUTWEAMAI()) {
                            if (i2 == o00Oo0) {
                                break;
                            }
                            i2++;
                        } else {
                            hISPj7KHQ7.R7N8DF4OVS();
                            this._interceptors = hISPj7KHQ7.R7N8DF4OVS();
                            this.interceptorsListShared = false;
                            this.interceptorsListSharedPhase = hISPj7KHQ7.eyd3OXAZgV();
                            break;
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                int o00Oo02 = OooOO0O.o00Oo0(list);
                if (o00Oo02 >= 0) {
                    int i3 = 0;
                    while (true) {
                        Object obj4 = list.get(i3);
                        C7728HISPj7KHQ7 hISPj7KHQ72 = obj4 instanceof C7728HISPj7KHQ7 ? (C7728HISPj7KHQ7) obj4 : null;
                        if (hISPj7KHQ72 != null) {
                            hISPj7KHQ72.Wja3o2vx62(arrayList);
                        }
                        if (i3 == o00Oo02) {
                            break;
                        }
                        i3++;
                    }
                }
                this._interceptors = arrayList;
                this.interceptorsListShared = false;
                this.interceptorsListSharedPhase = null;
            }
        }
        this.interceptorsListShared = true;
        List list2 = (List) this._interceptors;
        C8255OooO0o0.OooOO0(list2);
        boolean DxDJysLV5r = DxDJysLV5r();
        C8255OooO0o0.OooOOO0(obj, "context");
        C8255OooO0o0.OooOOO0(obj2, "subject");
        C8255OooO0o0.OooOOO0(context, "coroutineContext");
        return ((DxDJysLV5r.HISPj7KHQ7() || DxDJysLV5r) ? new HISPj7KHQ7(obj, list2, obj2, context) : new OooO0OO(obj2, obj, list2)).HISPj7KHQ7(obj2, eyd3oxazgv);
    }

    public final void R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, BsUTWEAMAI bsUTWEAMAI2) {
        OyIbF7L6XB DxDJysLV5r;
        BsUTWEAMAI HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "reference");
        if (!BsUTWEAMAI(bsUTWEAMAI2)) {
            int eyd3OXAZgV = eyd3OXAZgV(bsUTWEAMAI);
            if (eyd3OXAZgV != -1) {
                int i = eyd3OXAZgV + 1;
                int o00Oo0 = OooOO0O.o00Oo0(this.phasesRaw);
                if (i <= o00Oo0) {
                    while (true) {
                        Object obj = this.phasesRaw.get(i);
                        R7N8DF4OVS r7n8df4ovs = null;
                        C7728HISPj7KHQ7 hISPj7KHQ7 = obj instanceof C7728HISPj7KHQ7 ? (C7728HISPj7KHQ7) obj : null;
                        if (hISPj7KHQ7 != null && (DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r()) != null) {
                            if (DxDJysLV5r instanceof R7N8DF4OVS) {
                                r7n8df4ovs = (R7N8DF4OVS) DxDJysLV5r;
                            }
                            if (!(r7n8df4ovs == null || (HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7()) == null || !HISPj7KHQ7.equals(bsUTWEAMAI))) {
                                eyd3OXAZgV = i;
                            }
                            if (i == o00Oo0) {
                                break;
                            }
                            i++;
                        } else {
                            break;
                        }
                    }
                }
                this.phasesRaw.add(eyd3OXAZgV + 1, new C7728HISPj7KHQ7(bsUTWEAMAI2, new R7N8DF4OVS(bsUTWEAMAI)));
                return;
            }
            throw new InvalidPhaseException("Phase " + bsUTWEAMAI + " was not registered for this pipeline");
        }
    }

    public final void SJowARcXwM(BsUTWEAMAI bsUTWEAMAI, Function3 function3) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "phase");
        C7728HISPj7KHQ7 Wja3o2vx62 = Wja3o2vx62(bsUTWEAMAI);
        if (Wja3o2vx62 != null) {
            C8259OooOO0O.OooO0OO(3, function3);
            List list = (List) this._interceptors;
            if (!this.phasesRaw.isEmpty() && list != null && !this.interceptorsListShared && C8259OooOO0O.OoooO0(list)) {
                if (C8255OooO0o0.OooO0o(this.interceptorsListSharedPhase, bsUTWEAMAI)) {
                    list.add(function3);
                } else if (bsUTWEAMAI.equals(OooOO0.o000OO(this.phasesRaw)) || eyd3OXAZgV(bsUTWEAMAI) == OooOO0O.o00Oo0(this.phasesRaw)) {
                    C7728HISPj7KHQ7 Wja3o2vx622 = Wja3o2vx62(bsUTWEAMAI);
                    C8255OooO0o0.OooOO0(Wja3o2vx622);
                    Wja3o2vx622.HISPj7KHQ7(function3);
                    list.add(function3);
                }
                this.interceptorsQuantity++;
                return;
            }
            Wja3o2vx62.HISPj7KHQ7(function3);
            this.interceptorsQuantity++;
            this._interceptors = null;
            this.interceptorsListShared = false;
            this.interceptorsListSharedPhase = null;
            return;
        }
        throw new InvalidPhaseException("Phase " + bsUTWEAMAI + " was not registered for this pipeline");
    }

    public final C7728HISPj7KHQ7 Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI) {
        List<Object> list = this.phasesRaw;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (obj == bsUTWEAMAI) {
                C7728HISPj7KHQ7 hISPj7KHQ7 = new C7728HISPj7KHQ7(bsUTWEAMAI, SJowARcXwM.HISPj7KHQ7);
                list.set(i, hISPj7KHQ7);
                return hISPj7KHQ7;
            }
            if (obj instanceof C7728HISPj7KHQ7) {
                C7728HISPj7KHQ7 hISPj7KHQ72 = (C7728HISPj7KHQ7) obj;
                if (hISPj7KHQ72.eyd3OXAZgV() == bsUTWEAMAI) {
                    return hISPj7KHQ72;
                }
            }
        }
        return null;
    }

    public final void cWbN6pumKk(BsUTWEAMAI bsUTWEAMAI, BsUTWEAMAI bsUTWEAMAI2) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "reference");
        if (!BsUTWEAMAI(bsUTWEAMAI2)) {
            int eyd3OXAZgV = eyd3OXAZgV(bsUTWEAMAI);
            if (eyd3OXAZgV != -1) {
                this.phasesRaw.add(eyd3OXAZgV, new C7728HISPj7KHQ7(bsUTWEAMAI2, new cWbN6pumKk(bsUTWEAMAI)));
                return;
            }
            throw new InvalidPhaseException("Phase " + bsUTWEAMAI + " was not registered for this pipeline");
        }
    }

    public final int eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI) {
        List<Object> list = this.phasesRaw;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (obj == bsUTWEAMAI || ((obj instanceof C7728HISPj7KHQ7) && ((C7728HISPj7KHQ7) obj).eyd3OXAZgV() == bsUTWEAMAI)) {
                return i;
            }
        }
        return -1;
    }
}
