package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.Wja3o2vx62;
import androidx.compose.ui.focus.cWbN6pumKk;
import androidx.compose.ui.node.R7N8DF4OVS;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.platform.TextToolbarStatus;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000O.OooO0o;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000O00.HISPj7KHQ7;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000Oo0.C1238OooOooo;
import oOOO0O0O.o0000Oo0.C1261OooooOO;
import oOOO0O0O.o0000Oo0.OooO0O0;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o00Oo0.C2356OooO0Oo;
import oOOO0O0O.o00Oo0.C2362SJowARcXwM;
import oOOO0O0O.o00Oo0.C2364cWbN6pumKk;
import oOOO0O0O.o00Oo0.OooO00o;
import oOOO0O0O.o00Oo0.OooOO0;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class BsUTWEAMAI {
    private final C3036Oooo0oO _selection;
    private C1238OooOooo clipboardManager;
    private C1174OooO0Oo containerLayoutCoordinates;
    private final C3036Oooo0oO currentDragPosition$delegate;
    private final C3036Oooo0oO dragBeginPosition$delegate;
    private final C3036Oooo0oO dragTotalDistance$delegate;
    private final C3036Oooo0oO draggingHandle$delegate;
    private final C3036Oooo0oO endHandlePosition$delegate;
    private OooO0o focusRequester = new OooO0o();
    private HISPj7KHQ7 hapticFeedBack;
    private final C3036Oooo0oO hasFocus$delegate;
    private Function1<? super OooO00o, Unit> onSelectionChange = SelectionManager$onSelectionChange$1.INSTANCE;
    private eyd3OXAZgV previousPosition;
    /* access modifiers changed from: private */
    public final OooOO0 selectionRegistrar;
    private final C3036Oooo0oO startHandlePosition$delegate;
    private C1261OooooOO textToolbar;
    private boolean touchMode = true;

    public BsUTWEAMAI(OooOO0 oooOO0) {
        C8255OooO0o0.OooOOO0(oooOO0, "selectionRegistrar");
        this.selectionRegistrar = oooOO0;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this._selection = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.hasFocus$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, oooo00o);
        this.dragBeginPosition$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(new eyd3OXAZgV(eyd3OXAZgV.Zero), oooo00o);
        this.dragTotalDistance$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(new eyd3OXAZgV(eyd3OXAZgV.Zero), oooo00o);
        this.startHandlePosition$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.endHandlePosition$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.draggingHandle$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.currentDragPosition$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        oooOO0.OooO0O0(new SelectionManager$1(this));
        oooOO0.OooO0oO(new SelectionManager$2(this));
        oooOO0.OooO0o(new SelectionManager$3(this));
        oooOO0.OooO0Oo(new SelectionManager$4(this));
        oooOO0.OooO0o0(new SelectionManager$5(this));
        oooOO0.OooO0OO(new SelectionManager$6(this));
        oooOO0.OooO00o(new SelectionManager$7(this));
    }

    public static final void Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI, long j) {
        bsUTWEAMAI.dragBeginPosition$delegate.setValue(new eyd3OXAZgV(j));
    }

    public static final void eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI, long j) {
        bsUTWEAMAI.dragTotalDistance$delegate.setValue(new eyd3OXAZgV(j));
    }

    public final void BsUTWEAMAI() {
        C1238OooOooo oooOooo;
        DxDJysLV5r cWbN6pumKk;
        List OooO = this.selectionRegistrar.OooO(OooOO0o());
        OooO00o OooO0oo = OooO0oo();
        DxDJysLV5r dxDJysLV5r = null;
        if (OooO0oo != null) {
            int size = OooO.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                C2364cWbN6pumKk cwbn6pumkk = (C2364cWbN6pumKk) ((C2362SJowARcXwM) OooO.get(i));
                if (cwbn6pumkk.R7N8DF4OVS() == OooO0oo.DxDJysLV5r().eyd3OXAZgV() || cwbn6pumkk.R7N8DF4OVS() == OooO0oo.Wja3o2vx62().eyd3OXAZgV() || dxDJysLV5r != null) {
                    cWbN6pumKk = cwbn6pumkk.cWbN6pumKk();
                    if (cwbn6pumkk.R7N8DF4OVS() == OooO0oo.DxDJysLV5r().eyd3OXAZgV() || cwbn6pumkk.R7N8DF4OVS() == OooO0oo.Wja3o2vx62().eyd3OXAZgV()) {
                        cWbN6pumKk = (cwbn6pumkk.R7N8DF4OVS() == OooO0oo.DxDJysLV5r().eyd3OXAZgV() && cwbn6pumkk.R7N8DF4OVS() == OooO0oo.Wja3o2vx62().eyd3OXAZgV()) ? OooO0oo.eyd3OXAZgV() ? cWbN6pumKk.subSequence(OooO0oo.Wja3o2vx62().Wja3o2vx62(), OooO0oo.DxDJysLV5r().Wja3o2vx62()) : cWbN6pumKk.subSequence(OooO0oo.DxDJysLV5r().Wja3o2vx62(), OooO0oo.Wja3o2vx62().Wja3o2vx62()) : cwbn6pumkk.R7N8DF4OVS() == OooO0oo.DxDJysLV5r().eyd3OXAZgV() ? OooO0oo.eyd3OXAZgV() ? cWbN6pumKk.subSequence(0, OooO0oo.DxDJysLV5r().Wja3o2vx62()) : cWbN6pumKk.subSequence(OooO0oo.DxDJysLV5r().Wja3o2vx62(), cWbN6pumKk.length()) : OooO0oo.eyd3OXAZgV() ? cWbN6pumKk.subSequence(OooO0oo.Wja3o2vx62().Wja3o2vx62(), cWbN6pumKk.length()) : cWbN6pumKk.subSequence(0, OooO0oo.Wja3o2vx62().Wja3o2vx62());
                    }
                    if (dxDJysLV5r != null) {
                        cWbN6pumKk = dxDJysLV5r.cWbN6pumKk(cWbN6pumKk);
                    }
                    if ((cwbn6pumkk.R7N8DF4OVS() != OooO0oo.Wja3o2vx62().eyd3OXAZgV() || OooO0oo.eyd3OXAZgV()) && (cwbn6pumkk.R7N8DF4OVS() != OooO0oo.DxDJysLV5r().eyd3OXAZgV() || !OooO0oo.eyd3OXAZgV())) {
                        dxDJysLV5r = cWbN6pumKk;
                    }
                }
                i++;
            }
            dxDJysLV5r = cWbN6pumKk;
        }
        if (dxDJysLV5r != null && (oooOooo = this.clipboardManager) != null) {
            ((OooO0O0) oooOooo).eyd3OXAZgV(dxDJysLV5r);
        }
    }

    public final eyd3OXAZgV DxDJysLV5r(C1174OooO0Oo oooO0Oo, long j) {
        C1174OooO0Oo oooO0Oo2 = this.containerLayoutCoordinates;
        if (oooO0Oo2 == null || !((R7N8DF4OVS) oooO0Oo2).o00000Oo()) {
            return null;
        }
        return new eyd3OXAZgV(OooOO0o().o00000oo(oooO0Oo, j));
    }

    public final eyd3OXAZgV OooO() {
        return (eyd3OXAZgV) this.startHandlePosition$delegate.getValue();
    }

    public final long OooO00o() {
        return ((eyd3OXAZgV) this.dragTotalDistance$delegate.getValue()).OooO0OO();
    }

    public final Handle OooO0O0() {
        return (Handle) this.draggingHandle$delegate.getValue();
    }

    public final eyd3OXAZgV OooO0OO() {
        return (eyd3OXAZgV) this.endHandlePosition$delegate.getValue();
    }

    public final OooO0o OooO0Oo() {
        return this.focusRequester;
    }

    public final oOOO0O0O.o000000o.OooO0O0 OooO0o() {
        oOOO0O0O.o000000o.OooO0O0 oooO0O0 = OyIbF7L6XB.o0000OO0;
        oOOO0O0O.o000000o.OooO0O0 Wja3o2vx62 = androidx.compose.ui.input.key.HISPj7KHQ7.Wja3o2vx62(androidx.compose.foundation.BsUTWEAMAI.Wja3o2vx62((C0933OooO0OO) null, androidx.compose.ui.focus.HISPj7KHQ7.HISPj7KHQ7(cWbN6pumKk.HISPj7KHQ7(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo(OooO0o0() ? androidx.compose.ui.input.pointer.BsUTWEAMAI.eyd3OXAZgV(oooO0O0, Unit.INSTANCE, new SelectionManager$onClearSelectionRequested$1(this, new SelectionManager$modifier$1(this), (C9872eyd3OXAZgV<? super SelectionManager$onClearSelectionRequested$1>) null)) : oooO0O0, new SelectionManager$modifier$2(this)), this.focusRequester), new SelectionManager$modifier$3(this)), true), new SelectionManager$modifier$4(this));
        if (OooO0O0() != null && oOOO0O0O.Ooooo0o.OooOO0.TextDefault.R7N8DF4OVS()) {
            oooO0O0 = Wja3o2vx62.HISPj7KHQ7(oooO0O0, C0348OooO0Oo.HISPj7KHQ7(), new SelectionManager_androidKt$selectionMagnifier$1(this));
        }
        return Wja3o2vx62.OoooO0O(oooO0O0);
    }

    public final boolean OooO0o0() {
        return ((Boolean) this.hasFocus$delegate.getValue()).booleanValue();
    }

    public final Function1 OooO0oO() {
        return this.onSelectionChange;
    }

    public final OooO00o OooO0oo() {
        return (OooO00o) this._selection.getValue();
    }

    public final void OooOO0() {
        C1261OooooOO oooooOO;
        if (OooO0o0()) {
            C1261OooooOO oooooOO2 = this.textToolbar;
            if ((oooooOO2 != null ? ((androidx.compose.ui.platform.R7N8DF4OVS) oooooOO2).Wja3o2vx62() : null) == TextToolbarStatus.Shown && (oooooOO = this.textToolbar) != null) {
                ((androidx.compose.ui.platform.R7N8DF4OVS) oooooOO).eyd3OXAZgV();
            }
        }
    }

    public final void OooOO0O() {
        this.selectionRegistrar.OooO0oo(kotlin.collections.HISPj7KHQ7.BsUTWEAMAI());
        OooOO0();
        if (OooO0oo() != null) {
            this.onSelectionChange.invoke(null);
            HISPj7KHQ7 hISPj7KHQ7 = this.hapticFeedBack;
            if (hISPj7KHQ7 != null) {
                ((oOOO0O0O.o0000O00.Wja3o2vx62) hISPj7KHQ7).HISPj7KHQ7(oOOO0O0O.o0000O00.eyd3OXAZgV.Wja3o2vx62());
            }
        }
    }

    public final R7N8DF4OVS OooOO0o() {
        C1174OooO0Oo oooO0Oo = this.containerLayoutCoordinates;
        if (oooO0Oo != null) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) oooO0Oo;
            if (r7n8df4ovs.o00000Oo()) {
                return r7n8df4ovs;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final void OooOOO(C1238OooOooo oooOooo) {
        this.clipboardManager = oooOooo;
    }

    public final Pair OooOOO0(long j, OooO00o oooO00o) {
        HISPj7KHQ7 hISPj7KHQ7;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List OooO = this.selectionRegistrar.OooO(OooOO0o());
        int size = OooO.size();
        OooO00o oooO00o2 = null;
        for (int i = 0; i < size; i++) {
            C2364cWbN6pumKk cwbn6pumkk = (C2364cWbN6pumKk) ((C2362SJowARcXwM) OooO.get(i));
            OooO00o BsUTWEAMAI = cwbn6pumkk.R7N8DF4OVS() == j ? cwbn6pumkk.BsUTWEAMAI() : null;
            if (BsUTWEAMAI != null) {
                linkedHashMap.put(Long.valueOf(cwbn6pumkk.R7N8DF4OVS()), BsUTWEAMAI);
            }
            oooO00o2 = oooO00o2 != null ? oooO00o2.BsUTWEAMAI(BsUTWEAMAI) : BsUTWEAMAI;
        }
        if (!C8255OooO0o0.OooO0o(oooO00o2, oooO00o) && (hISPj7KHQ7 = this.hapticFeedBack) != null) {
            ((oOOO0O0O.o0000O00.Wja3o2vx62) hISPj7KHQ7).HISPj7KHQ7(oOOO0O0O.o0000O00.eyd3OXAZgV.Wja3o2vx62());
        }
        return new Pair(oooO00o2, linkedHashMap);
    }

    public final void OooOOOO(C1174OooO0Oo oooO0Oo) {
        this.containerLayoutCoordinates = oooO0Oo;
        if (OooO0o0() && OooO0oo() != null) {
            eyd3OXAZgV eyd3oxazgv = oooO0Oo != null ? new eyd3OXAZgV(oOOO0O0O.oOOO0OO0.Wja3o2vx62.Oooo0o0(oooO0Oo)) : null;
            if (!C8255OooO0o0.OooO0o(this.previousPosition, eyd3oxazgv)) {
                this.previousPosition = eyd3oxazgv;
                OooOoOO();
                OooOooO();
            }
        }
    }

    public final void OooOOOo(eyd3OXAZgV eyd3oxazgv) {
        this.currentDragPosition$delegate.setValue(eyd3oxazgv);
    }

    public final void OooOOo(eyd3OXAZgV eyd3oxazgv) {
        this.endHandlePosition$delegate.setValue(eyd3oxazgv);
    }

    public final void OooOOo0(Handle handle) {
        this.draggingHandle$delegate.setValue(handle);
    }

    public final void OooOOoo(HISPj7KHQ7 hISPj7KHQ7) {
        this.hapticFeedBack = hISPj7KHQ7;
    }

    public final void OooOo(C1261OooooOO oooooOO) {
        this.textToolbar = oooooOO;
    }

    public final void OooOo0(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "<set-?>");
        this.onSelectionChange = function1;
    }

    public final void OooOo00(boolean z) {
        this.hasFocus$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooOo0O(OooO00o oooO00o) {
        this._selection.setValue(oooO00o);
        if (oooO00o != null) {
            OooOoOO();
        }
    }

    public final void OooOo0o(eyd3OXAZgV eyd3oxazgv) {
        this.startHandlePosition$delegate.setValue(eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0032, code lost:
        r3 = (oOOO0O0O.o00Oo0.C2364cWbN6pumKk) r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003f, code lost:
        r4 = (oOOO0O0O.o00Oo0.C2364cWbN6pumKk) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoO() {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = r16.OooO0o0()
            if (r1 == 0) goto L_0x010e
            oOOO0O0O.o00Oo0.OooO00o r1 = r16.OooO0oo()
            if (r1 == 0) goto L_0x010e
            oOOO0O0O.o0000Oo0.OooooOO r1 = r0.textToolbar
            if (r1 == 0) goto L_0x010e
            oOOO0O0O.o00Oo0.OooO00o r2 = r16.OooO0oo()
            if (r2 != 0) goto L_0x0020
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = oOOO0O0O.o00000OO.DxDJysLV5r.Zero
            r15 = r1
        L_0x001d:
            r4 = r2
            goto L_0x00fe
        L_0x0020:
            oOOO0O0O.o00Oo0.OyIbF7L6XB r3 = r2.DxDJysLV5r()
            oOOO0O0O.o00Oo0.SJowARcXwM r3 = r0.R7N8DF4OVS(r3)
            oOOO0O0O.o00Oo0.OyIbF7L6XB r4 = r2.Wja3o2vx62()
            oOOO0O0O.o00Oo0.SJowARcXwM r4 = r0.R7N8DF4OVS(r4)
            if (r3 == 0) goto L_0x003a
            oOOO0O0O.o00Oo0.cWbN6pumKk r3 = (oOOO0O0O.o00Oo0.C2364cWbN6pumKk) r3
            oOOO0O0O.o0000OO.OooO0Oo r5 = r3.eyd3OXAZgV()
            if (r5 != 0) goto L_0x003d
        L_0x003a:
            r15 = r1
            goto L_0x00f8
        L_0x003d:
            if (r4 == 0) goto L_0x0047
            oOOO0O0O.o00Oo0.cWbN6pumKk r4 = (oOOO0O0O.o00Oo0.C2364cWbN6pumKk) r4
            oOOO0O0O.o0000OO.OooO0Oo r6 = r4.eyd3OXAZgV()
            if (r6 != 0) goto L_0x004a
        L_0x0047:
            r15 = r1
            goto L_0x00f2
        L_0x004a:
            oOOO0O0O.o0000OO.OooO0Oo r7 = r0.containerLayoutCoordinates
            if (r7 == 0) goto L_0x00eb
            androidx.compose.ui.node.R7N8DF4OVS r7 = (androidx.compose.ui.node.R7N8DF4OVS) r7
            boolean r8 = r7.o00000Oo()
            if (r8 == 0) goto L_0x00eb
            r8 = 1
            long r8 = r3.Wja3o2vx62(r2, r8)
            long r8 = r7.o00000oo(r5, r8)
            r10 = 0
            long r10 = r4.Wja3o2vx62(r2, r10)
            long r10 = r7.o00000oo(r6, r10)
            long r8 = r7.o0000(r8)
            long r10 = r7.o0000(r10)
            float r12 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r8)
            float r13 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r10)
            float r12 = java.lang.Math.min(r12, r13)
            float r13 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r8)
            float r14 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r10)
            float r13 = java.lang.Math.max(r13, r14)
            oOOO0O0O.o00Oo0.OyIbF7L6XB r14 = r2.DxDJysLV5r()
            int r14 = r14.Wja3o2vx62()
            oOOO0O0O.o00000OO.DxDJysLV5r r3 = r3.HISPj7KHQ7(r14)
            float r3 = r3.OooO0O0()
            r14 = 0
            r15 = r1
            long r0 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r14, r3)
            long r0 = r7.o00000oo(r5, r0)
            oOOO0O0O.o00Oo0.OyIbF7L6XB r2 = r2.Wja3o2vx62()
            int r2 = r2.Wja3o2vx62()
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = r4.HISPj7KHQ7(r2)
            float r2 = r2.OooO0O0()
            long r2 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r14, r2)
            long r2 = r7.o00000oo(r6, r2)
            long r0 = r7.o0000(r0)
            long r2 = r7.o0000(r2)
            float r0 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r0)
            float r1 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r2)
            float r0 = java.lang.Math.min(r0, r1)
            float r1 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r8)
            float r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r10)
            float r1 = java.lang.Math.max(r1, r2)
            float r2 = oOOO0O0O.o00Oo0.OooO0o.Wja3o2vx62()
            double r2 = (double) r2
            r4 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r2 = r2 * r4
            float r2 = (float) r2
            float r1 = r1 + r2
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = new oOOO0O0O.o00000OO.DxDJysLV5r
            r2.<init>(r12, r0, r13, r1)
            goto L_0x001d
        L_0x00eb:
            r15 = r1
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = oOOO0O0O.o00000OO.DxDJysLV5r.Zero
            goto L_0x001d
        L_0x00f2:
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = oOOO0O0O.o00000OO.DxDJysLV5r.Zero
            goto L_0x001d
        L_0x00f8:
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = oOOO0O0O.o00000OO.DxDJysLV5r.Zero
            goto L_0x001d
        L_0x00fe:
            androidx.compose.foundation.text.selection.SelectionManager$showSelectionToolbar$1$1 r5 = new androidx.compose.foundation.text.selection.SelectionManager$showSelectionToolbar$1$1
            r0 = r16
            r5.<init>(r0)
            r3 = r15
            androidx.compose.ui.platform.R7N8DF4OVS r3 = (androidx.compose.ui.platform.R7N8DF4OVS) r3
            r6 = 0
            r7 = 0
            r8 = 0
            r3.DxDJysLV5r(r4, r5, r6, r7, r8)
        L_0x010e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.BsUTWEAMAI.OooOoO():void");
    }

    public final void OooOoO0(boolean z) {
        this.touchMode = z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r3 = r0.DxDJysLV5r();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoOO() {
        /*
            r10 = this;
            oOOO0O0O.o00Oo0.OooO00o r0 = r10.OooO0oo()
            oOOO0O0O.o0000OO.OooO0Oo r1 = r10.containerLayoutCoordinates
            r2 = 0
            if (r0 == 0) goto L_0x0014
            oOOO0O0O.o00Oo0.OyIbF7L6XB r3 = r0.DxDJysLV5r()
            if (r3 == 0) goto L_0x0014
            oOOO0O0O.o00Oo0.SJowARcXwM r3 = r10.R7N8DF4OVS(r3)
            goto L_0x0015
        L_0x0014:
            r3 = r2
        L_0x0015:
            if (r0 == 0) goto L_0x0022
            oOOO0O0O.o00Oo0.OyIbF7L6XB r4 = r0.Wja3o2vx62()
            if (r4 == 0) goto L_0x0022
            oOOO0O0O.o00Oo0.SJowARcXwM r4 = r10.R7N8DF4OVS(r4)
            goto L_0x0023
        L_0x0022:
            r4 = r2
        L_0x0023:
            if (r3 == 0) goto L_0x002d
            r5 = r3
            oOOO0O0O.o00Oo0.cWbN6pumKk r5 = (oOOO0O0O.o00Oo0.C2364cWbN6pumKk) r5
            oOOO0O0O.o0000OO.OooO0Oo r5 = r5.eyd3OXAZgV()
            goto L_0x002e
        L_0x002d:
            r5 = r2
        L_0x002e:
            if (r4 == 0) goto L_0x0038
            r6 = r4
            oOOO0O0O.o00Oo0.cWbN6pumKk r6 = (oOOO0O0O.o00Oo0.C2364cWbN6pumKk) r6
            oOOO0O0O.o0000OO.OooO0Oo r6 = r6.eyd3OXAZgV()
            goto L_0x0039
        L_0x0038:
            r6 = r2
        L_0x0039:
            if (r0 == 0) goto L_0x0084
            if (r1 == 0) goto L_0x0084
            r7 = r1
            androidx.compose.ui.node.R7N8DF4OVS r7 = (androidx.compose.ui.node.R7N8DF4OVS) r7
            boolean r8 = r7.o00000Oo()
            if (r8 == 0) goto L_0x0084
            if (r5 == 0) goto L_0x0084
            if (r6 != 0) goto L_0x004b
            goto L_0x0084
        L_0x004b:
            r8 = 1
            oOOO0O0O.o00Oo0.cWbN6pumKk r3 = (oOOO0O0O.o00Oo0.C2364cWbN6pumKk) r3
            long r8 = r3.Wja3o2vx62(r0, r8)
            long r8 = r7.o00000oo(r5, r8)
            r3 = 0
            oOOO0O0O.o00Oo0.cWbN6pumKk r4 = (oOOO0O0O.o00Oo0.C2364cWbN6pumKk) r4
            long r3 = r4.Wja3o2vx62(r0, r3)
            long r3 = r7.o00000oo(r6, r3)
            oOOO0O0O.o00000OO.DxDJysLV5r r0 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0o(r1)
            boolean r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooOO0(r8, r0)
            if (r1 == 0) goto L_0x0071
            oOOO0O0O.o00000OO.eyd3OXAZgV r1 = new oOOO0O0O.o00000OO.eyd3OXAZgV
            r1.<init>(r8)
            goto L_0x0072
        L_0x0071:
            r1 = r2
        L_0x0072:
            r10.OooOo0o(r1)
            boolean r0 = oOOO0O0O.o00O0O.SJowARcXwM.OooOO0(r3, r0)
            if (r0 == 0) goto L_0x0080
            oOOO0O0O.o00000OO.eyd3OXAZgV r2 = new oOOO0O0O.o00000OO.eyd3OXAZgV
            r2.<init>(r3)
        L_0x0080:
            r10.OooOOo(r2)
            return
        L_0x0084:
            r10.OooOo0o(r2)
            r10.OooOOo(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.BsUTWEAMAI.OooOoOO():void");
    }

    public final boolean OooOoo(eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2, boolean z, C2356OooO0Oo oooO0Oo) {
        OooO00o OooO0oo;
        eyd3OXAZgV eyd3oxazgv3;
        C8255OooO0o0.OooOOO0(oooO0Oo, "adjustment");
        if (eyd3oxazgv == null || (OooO0oo = OooO0oo()) == null) {
            return false;
        }
        C2362SJowARcXwM sJowARcXwM = (C2362SJowARcXwM) this.selectionRegistrar.HISPj7KHQ7().get(Long.valueOf(z ? OooO0oo.Wja3o2vx62().eyd3OXAZgV() : OooO0oo.DxDJysLV5r().eyd3OXAZgV()));
        if (sJowARcXwM == null) {
            eyd3oxazgv3 = null;
        } else {
            C2364cWbN6pumKk cwbn6pumkk = (C2364cWbN6pumKk) sJowARcXwM;
            C1174OooO0Oo eyd3OXAZgV = cwbn6pumkk.eyd3OXAZgV();
            C8255OooO0o0.OooOO0(eyd3OXAZgV);
            eyd3oxazgv3 = DxDJysLV5r(eyd3OXAZgV, oOOO0O0O.o00Oo0.OooO0o.HISPj7KHQ7(cwbn6pumkk.Wja3o2vx62(OooO0oo, !z)));
        }
        if (eyd3oxazgv3 == null) {
            return false;
        }
        long OooO0OO = eyd3oxazgv3.OooO0OO();
        long OooO0OO2 = z ? eyd3oxazgv.OooO0OO() : OooO0OO;
        if (!z) {
            OooO0OO = eyd3oxazgv.OooO0OO();
        }
        return OooOoo0(OooO0OO2, OooO0OO, eyd3oxazgv2, z, oooO0Oo);
    }

    public final boolean OooOoo0(long j, long j2, eyd3OXAZgV eyd3oxazgv, boolean z, C2356OooO0Oo oooO0Oo) {
        eyd3OXAZgV eyd3oxazgv2;
        C8255OooO0o0.OooOOO0(oooO0Oo, "adjustment");
        OooOOo0(z ? Handle.SelectionStart : Handle.SelectionEnd);
        if (z) {
            eyd3oxazgv2 = new eyd3OXAZgV(j);
            long j3 = j2;
        } else {
            long j4 = j;
            eyd3oxazgv2 = new eyd3OXAZgV(j2);
        }
        OooOOOo(eyd3oxazgv2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List OooO = this.selectionRegistrar.OooO(OooOO0o());
        int size = OooO.size();
        OooO00o oooO00o = null;
        int i = 0;
        boolean z2 = false;
        while (i < size) {
            C2364cWbN6pumKk cwbn6pumkk = (C2364cWbN6pumKk) ((C2362SJowARcXwM) OooO.get(i));
            int i2 = i;
            OooO00o oooO00o2 = oooO00o;
            int i3 = size;
            List list = OooO;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            Pair SJowARcXwM = cwbn6pumkk.SJowARcXwM(j, j2, eyd3oxazgv, z, OooOO0o(), oooO0Oo, (OooO00o) this.selectionRegistrar.Wja3o2vx62().get(Long.valueOf(cwbn6pumkk.R7N8DF4OVS())));
            OooO00o oooO00o3 = (OooO00o) SJowARcXwM.component1();
            z2 = z2 || ((Boolean) SJowARcXwM.component2()).booleanValue();
            if (oooO00o3 != null) {
                linkedHashMap2.put(Long.valueOf(cwbn6pumkk.R7N8DF4OVS()), oooO00o3);
            }
            oooO00o = oooO00o2 != null ? oooO00o2.BsUTWEAMAI(oooO00o3) : oooO00o3;
            i = i2 + 1;
            C2356OooO0Oo oooO0Oo2 = oooO0Oo;
            linkedHashMap = linkedHashMap2;
            OooO = list;
            size = i3;
            long j5 = j;
        }
        OooO00o oooO00o4 = oooO00o;
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        if (!C8255OooO0o0.OooO0o(oooO00o4, OooO0oo())) {
            HISPj7KHQ7 hISPj7KHQ7 = this.hapticFeedBack;
            if (hISPj7KHQ7 != null) {
                ((oOOO0O0O.o0000O00.Wja3o2vx62) hISPj7KHQ7).HISPj7KHQ7(oOOO0O0O.o0000O00.eyd3OXAZgV.Wja3o2vx62());
            }
            this.selectionRegistrar.OooO0oo(linkedHashMap3);
            this.onSelectionChange.invoke(oooO00o4);
        }
        return z2;
    }

    public final void OooOooO() {
        if (OooO0o0()) {
            C1261OooooOO oooooOO = this.textToolbar;
            if ((oooooOO != null ? ((androidx.compose.ui.platform.R7N8DF4OVS) oooooOO).Wja3o2vx62() : null) == TextToolbarStatus.Shown) {
                OooOoO();
            }
        }
    }

    public final long OyIbF7L6XB() {
        return ((eyd3OXAZgV) this.dragBeginPosition$delegate.getValue()).OooO0OO();
    }

    public final C2362SJowARcXwM R7N8DF4OVS(oOOO0O0O.o00Oo0.OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "anchor");
        return (C2362SJowARcXwM) this.selectionRegistrar.HISPj7KHQ7().get(Long.valueOf(oyIbF7L6XB.eyd3OXAZgV()));
    }

    public final eyd3OXAZgV SJowARcXwM() {
        return (eyd3OXAZgV) this.currentDragPosition$delegate.getValue();
    }

    public final C1174OooO0Oo cWbN6pumKk() {
        return this.containerLayoutCoordinates;
    }
}
