package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.ui.platform.R7N8DF4OVS;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000O.OooO0o;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000O00.HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.C1238OooOooo;
import oOOO0O0O.o0000Oo0.C1261OooooOO;
import oOOO0O0O.o0000Oo0.OooO0O0;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000oo0.C1375OooO0o;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o0000oo0.C1386OooOOo;
import oOOO0O0O.o0000oo0.C1387OooOOo0;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00O0O.C2061OooO0Oo;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.o00O0O.OooO0OO;
import oOOO0O0O.o00O0O.OooOOO0;
import oOOO0O0O.o00Oo0.C2360OooOO0o;
import oOOO0O0O.o00Oo0.C2361R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class SJowARcXwM {
    private C1238OooOooo clipboardManager;
    private final C3036Oooo0oO currentDragPosition$delegate;
    /* access modifiers changed from: private */
    public Integer dragBeginOffsetInText;
    /* access modifiers changed from: private */
    public long dragBeginPosition;
    /* access modifiers changed from: private */
    public long dragTotalDistance;
    private final C3036Oooo0oO draggingHandle$delegate;
    private final C3036Oooo0oO editable$delegate;
    private OooO0o focusRequester;
    private HISPj7KHQ7 hapticFeedBack;
    private final C2361R7N8DF4OVS mouseSelectionObserver;
    private C1377OooO0oO offsetMapping = C1375OooO0o.HISPj7KHQ7();
    private Wja3o2vx62 oldValue;
    private Function1<? super Wja3o2vx62, Unit> onValueChange = TextFieldSelectionManager$onValueChange$1.INSTANCE;
    private androidx.compose.foundation.text.OooO0o state;
    private C1261OooooOO textToolbar;
    private final OooO0OO touchSelectionObserver;
    private final OooOOO0 undoManager;
    private final C3036Oooo0oO value$delegate;
    private C1386OooOOo visualTransformation;

    public SJowARcXwM(OooOOO0 oooOOO0) {
        this.undoManager = oooOOO0;
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62((String) null, 0, 7);
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.value$delegate = BsUTWEAMAI.cWbN6pumKk(wja3o2vx62, oooo00o);
        this.visualTransformation = C1387OooOOo0.HISPj7KHQ7();
        this.editable$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
        this.dragBeginPosition = eyd3OXAZgV.Zero;
        this.dragTotalDistance = eyd3OXAZgV.Zero;
        this.draggingHandle$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.currentDragPosition$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.oldValue = new Wja3o2vx62((String) null, 0, 7);
        this.touchSelectionObserver = new C2360OooOO0o(this, 1);
        this.mouseSelectionObserver = new com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV(this, 21);
    }

    public static final void DxDJysLV5r(SJowARcXwM sJowARcXwM, eyd3OXAZgV eyd3oxazgv) {
        sJowARcXwM.currentDragPosition$delegate.setValue(eyd3oxazgv);
    }

    public static Wja3o2vx62 OooO0O0(DxDJysLV5r dxDJysLV5r, long j) {
        return new Wja3o2vx62(dxDJysLV5r, j, (oOOO0O0O.o0000o0O.OooOOO0) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x002f, code lost:
        r4 = r4.cWbN6pumKk();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OyIbF7L6XB(androidx.compose.foundation.text.selection.SJowARcXwM r13, androidx.compose.ui.text.input.Wja3o2vx62 r14, int r15, int r16, boolean r17, oOOO0O0O.o00Oo0.C2356OooO0Oo r18) {
        /*
            r0 = r13
            r1 = r18
            oOOO0O0O.o0000oo0.OooO0oO r2 = r0.offsetMapping
            long r3 = r14.BsUTWEAMAI()
            int r5 = oOOO0O0O.o0000o0O.OooOOO0.HISPj7KHQ7
            r8 = 32
            long r3 = r3 >> r8
            int r3 = (int) r3
            oOOO0O0O.o0000o0O.OooOO0o r2 = (oOOO0O0O.o0000o0O.C1303OooOO0o) r2
            r2.getClass()
            oOOO0O0O.o0000oo0.OooO0oO r2 = r0.offsetMapping
            long r4 = r14.BsUTWEAMAI()
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r9
            int r4 = (int) r4
            oOOO0O0O.o0000o0O.OooOO0o r2 = (oOOO0O0O.o0000o0O.C1303OooOO0o) r2
            r2.getClass()
            long r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO0o0(r3, r4)
            androidx.compose.foundation.text.OooO0o r4 = r0.state
            r5 = 0
            if (r4 == 0) goto L_0x003a
            oOOO0O0O.o00O0O.OooO r4 = r4.cWbN6pumKk()
            if (r4 == 0) goto L_0x003a
            oOOO0O0O.o0000o0O.OooOO0O r4 = r4.cWbN6pumKk()
            goto L_0x003b
        L_0x003a:
            r4 = r5
        L_0x003b:
            boolean r6 = oOOO0O0O.o0000o0O.OooOOO0.eyd3OXAZgV(r2)
            if (r6 == 0) goto L_0x0043
        L_0x0041:
            r7 = r5
            goto L_0x0049
        L_0x0043:
            oOOO0O0O.o0000o0O.OooOOO0 r5 = new oOOO0O0O.o0000o0O.OooOOO0
            r5.<init>(r2)
            goto L_0x0041
        L_0x0049:
            java.lang.String r2 = "adjustment"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            r11 = 0
            if (r4 == 0) goto L_0x006f
            long r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO0o0(r15, r16)
            if (r7 != 0) goto L_0x0062
            oOOO0O0O.o00Oo0.OooO0Oo r2 = oOOO0O0O.o00Oo0.OooO0OO.Wja3o2vx62()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0062
            goto L_0x0073
        L_0x0062:
            r12 = -1
            r1 = r18
            r2 = r4
            r3 = r5
            r5 = r12
            r6 = r17
            long r5 = r1.HISPj7KHQ7(r2, r3, r5, r6, r7)
            goto L_0x0073
        L_0x006f:
            long r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO0o0(r11, r11)
        L_0x0073:
            oOOO0O0O.o0000oo0.OooO0oO r1 = r0.offsetMapping
            long r2 = r5 >> r8
            int r2 = (int) r2
            oOOO0O0O.o0000o0O.OooOO0o r1 = (oOOO0O0O.o0000o0O.C1303OooOO0o) r1
            r1.getClass()
            oOOO0O0O.o0000oo0.OooO0oO r1 = r0.offsetMapping
            long r3 = r5 & r9
            int r3 = (int) r3
            oOOO0O0O.o0000o0O.OooOO0o r1 = (oOOO0O0O.o0000o0O.C1303OooOO0o) r1
            r1.getClass()
            long r1 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO0o0(r2, r3)
            long r3 = r14.BsUTWEAMAI()
            boolean r3 = oOOO0O0O.o0000o0O.OooOOO0.Wja3o2vx62(r1, r3)
            if (r3 == 0) goto L_0x0096
            goto L_0x00c9
        L_0x0096:
            oOOO0O0O.o0000O00.HISPj7KHQ7 r3 = r0.hapticFeedBack
            if (r3 == 0) goto L_0x00a3
            int r4 = oOOO0O0O.o0000O00.eyd3OXAZgV.Wja3o2vx62()
            oOOO0O0O.o0000O00.Wja3o2vx62 r3 = (oOOO0O0O.o0000O00.Wja3o2vx62) r3
            r3.HISPj7KHQ7(r4)
        L_0x00a3:
            oOOO0O0O.o0000o0O.DxDJysLV5r r3 = r14.eyd3OXAZgV()
            androidx.compose.ui.text.input.Wja3o2vx62 r1 = OooO0O0(r3, r1)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.Wja3o2vx62, kotlin.Unit> r2 = r0.onValueChange
            r2.invoke(r1)
            androidx.compose.foundation.text.OooO0o r1 = r0.state
            if (r1 != 0) goto L_0x00b5
            goto L_0x00bd
        L_0x00b5:
            r2 = 1
            boolean r2 = androidx.compose.foundation.text.selection.HISPj7KHQ7.OyIbF7L6XB(r13, r2)
            r1.OooOOo0(r2)
        L_0x00bd:
            androidx.compose.foundation.text.OooO0o r1 = r0.state
            if (r1 != 0) goto L_0x00c2
            goto L_0x00c9
        L_0x00c2:
            boolean r0 = androidx.compose.foundation.text.selection.HISPj7KHQ7.OyIbF7L6XB(r13, r11)
            r1.OooOOOo(r0)
        L_0x00c9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SJowARcXwM.OyIbF7L6XB(androidx.compose.foundation.text.selection.SJowARcXwM, androidx.compose.ui.text.input.Wja3o2vx62, int, int, boolean, oOOO0O0O.o00Oo0.OooO0Oo):void");
    }

    public static final void SJowARcXwM(SJowARcXwM sJowARcXwM, Handle handle) {
        sJowARcXwM.draggingHandle$delegate.setValue(handle);
    }

    public final Handle OooO() {
        return (Handle) this.draggingHandle$delegate.getValue();
    }

    public final void OooO00o(boolean z) {
        if (!oOOO0O0O.o0000o0O.OooOOO0.eyd3OXAZgV(OooOOoo().BsUTWEAMAI())) {
            C1238OooOooo oooOooo = this.clipboardManager;
            if (oooOooo != null) {
                ((OooO0O0) oooOooo).eyd3OXAZgV(oOOO0O0O.o00O0O.SJowARcXwM.OooOOo0(OooOOoo()));
            }
            if (z) {
                int DxDJysLV5r = oOOO0O0O.o0000o0O.OooOOO0.DxDJysLV5r(OooOOoo().BsUTWEAMAI());
                this.onValueChange.invoke(OooO0O0(OooOOoo().eyd3OXAZgV(), C8368OooOo0o.OooO0o0(DxDJysLV5r, DxDJysLV5r)));
                OooOoOO(HandleState.None);
            }
        }
    }

    public final void OooO0OO() {
        if (!oOOO0O0O.o0000o0O.OooOOO0.eyd3OXAZgV(OooOOoo().BsUTWEAMAI())) {
            C1238OooOooo oooOooo = this.clipboardManager;
            if (oooOooo != null) {
                ((OooO0O0) oooOooo).eyd3OXAZgV(oOOO0O0O.o00O0O.SJowARcXwM.OooOOo0(OooOOoo()));
            }
            DxDJysLV5r cWbN6pumKk = oOOO0O0O.o00O0O.SJowARcXwM.OooOOoo(OooOOoo(), OooOOoo().R7N8DF4OVS().length()).cWbN6pumKk(oOOO0O0O.o00O0O.SJowARcXwM.OooOOo(OooOOoo(), OooOOoo().R7N8DF4OVS().length()));
            int BsUTWEAMAI = oOOO0O0O.o0000o0O.OooOOO0.BsUTWEAMAI(OooOOoo().BsUTWEAMAI());
            this.onValueChange.invoke(OooO0O0(cWbN6pumKk, C8368OooOo0o.OooO0o0(BsUTWEAMAI, BsUTWEAMAI)));
            OooOoOO(HandleState.None);
            OooOOO0 oooOOO0 = this.undoManager;
            if (oooOOO0 != null) {
                oooOOO0.HISPj7KHQ7();
            }
        }
    }

    public final void OooO0Oo(eyd3OXAZgV eyd3oxazgv) {
        int i;
        if (!oOOO0O0O.o0000o0O.OooOOO0.eyd3OXAZgV(OooOOoo().BsUTWEAMAI())) {
            androidx.compose.foundation.text.OooO0o oooO0o = this.state;
            OooO cWbN6pumKk = oooO0o != null ? oooO0o.cWbN6pumKk() : null;
            if (eyd3oxazgv == null || cWbN6pumKk == null) {
                i = oOOO0O0O.o0000o0O.OooOOO0.DxDJysLV5r(OooOOoo().BsUTWEAMAI());
            } else {
                C1377OooO0oO oooO0oO = this.offsetMapping;
                i = cWbN6pumKk.R7N8DF4OVS(eyd3oxazgv.OooO0OO(), true);
                ((C1303OooOO0o) oooO0oO).getClass();
            }
            this.onValueChange.invoke(Wja3o2vx62.Wja3o2vx62(OooOOoo(), (DxDJysLV5r) null, C8368OooOo0o.OooO0o0(i, i), 5));
        }
        OooOoOO((eyd3oxazgv == null || OooOOoo().R7N8DF4OVS().length() <= 0) ? HandleState.None : HandleState.Cursor);
        OooOo00();
    }

    public final void OooO0o() {
        androidx.compose.foundation.text.OooO0o oooO0o = this.state;
        if (oooO0o != null) {
            oooO0o.OooOOOO(false);
        }
        OooOoOO(HandleState.None);
    }

    public final void OooO0o0() {
        OooO0o oooO0o;
        androidx.compose.foundation.text.OooO0o oooO0o2 = this.state;
        if (!(oooO0o2 == null || oooO0o2.DxDJysLV5r() || (oooO0o = this.focusRequester) == null)) {
            oooO0o.eyd3OXAZgV();
        }
        this.oldValue = OooOOoo();
        androidx.compose.foundation.text.OooO0o oooO0o3 = this.state;
        if (oooO0o3 != null) {
            oooO0o3.OooOOOO(true);
        }
        OooOoOO(HandleState.Selection);
    }

    public final eyd3OXAZgV OooO0oO() {
        return (eyd3OXAZgV) this.currentDragPosition$delegate.getValue();
    }

    public final long OooO0oo(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C1377OooO0oO oooO0oO = this.offsetMapping;
        long BsUTWEAMAI = OooOOoo().BsUTWEAMAI();
        int i = oOOO0O0O.o0000o0O.OooOOO0.HISPj7KHQ7;
        int i2 = (int) (BsUTWEAMAI >> 32);
        ((C1303OooOO0o) oooO0oO).getClass();
        androidx.compose.foundation.text.OooO0o oooO0o = this.state;
        OooO cWbN6pumKk = oooO0o != null ? oooO0o.cWbN6pumKk() : null;
        C8255OooO0o0.OooOO0(cWbN6pumKk);
        OooOO0O cWbN6pumKk2 = cWbN6pumKk.cWbN6pumKk();
        oOOO0O0O.o00000OO.DxDJysLV5r DxDJysLV5r = cWbN6pumKk2.DxDJysLV5r(C6676OooO0o.OoooO00(i2, 0, cWbN6pumKk2.OyIbF7L6XB().OooO00o().length()));
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI((wja3o2vx62.Oooo(C2061OooO0Oo.HISPj7KHQ7()) / ((float) 2)) + DxDJysLV5r.OyIbF7L6XB(), DxDJysLV5r.DxDJysLV5r());
    }

    public final OooO0o OooOO0() {
        return this.focusRequester;
    }

    public final long OooOO0O(boolean z) {
        long BsUTWEAMAI = OooOOoo().BsUTWEAMAI();
        int i = oOOO0O0O.o0000o0O.OooOOO0.HISPj7KHQ7;
        int i2 = (int) (z ? BsUTWEAMAI >> 32 : BsUTWEAMAI & 4294967295L);
        androidx.compose.foundation.text.OooO0o oooO0o = this.state;
        OooO cWbN6pumKk = oooO0o != null ? oooO0o.cWbN6pumKk() : null;
        C8255OooO0o0.OooOO0(cWbN6pumKk);
        OooOO0O cWbN6pumKk2 = cWbN6pumKk.cWbN6pumKk();
        ((C1303OooOO0o) this.offsetMapping).getClass();
        boolean R7N8DF4OVS = oOOO0O0O.o0000o0O.OooOOO0.R7N8DF4OVS(OooOOoo().BsUTWEAMAI());
        C8255OooO0o0.OooOOO0(cWbN6pumKk2, "textLayoutResult");
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.o00oo000.OooO0O0.OooOO0(cWbN6pumKk2, i2, z, R7N8DF4OVS), cWbN6pumKk2.OooO00o(cWbN6pumKk2.OooO0o0(i2)));
    }

    public final HISPj7KHQ7 OooOO0o() {
        return this.hapticFeedBack;
    }

    public final C1377OooO0oO OooOOO() {
        return this.offsetMapping;
    }

    public final C2361R7N8DF4OVS OooOOO0() {
        return this.mouseSelectionObserver;
    }

    public final Function1 OooOOOO() {
        return this.onValueChange;
    }

    public final androidx.compose.foundation.text.OooO0o OooOOOo() {
        return this.state;
    }

    public final OooO0OO OooOOo() {
        return this.touchSelectionObserver;
    }

    public final C1261OooooOO OooOOo0() {
        return this.textToolbar;
    }

    public final Wja3o2vx62 OooOOoo() {
        return (Wja3o2vx62) this.value$delegate.getValue();
    }

    public final void OooOo(C1238OooOooo oooOooo) {
        this.clipboardManager = oooOooo;
    }

    public final boolean OooOo0() {
        return !C8255OooO0o0.OooO0o(this.oldValue.R7N8DF4OVS(), OooOOoo().R7N8DF4OVS());
    }

    public final void OooOo00() {
        C1261OooooOO oooooOO;
        C1261OooooOO oooooOO2 = this.textToolbar;
        if ((oooooOO2 != null ? ((R7N8DF4OVS) oooooOO2).Wja3o2vx62() : null) == TextToolbarStatus.Shown && (oooooOO = this.textToolbar) != null) {
            ((R7N8DF4OVS) oooooOO).eyd3OXAZgV();
        }
    }

    public final void OooOo0O() {
        DxDJysLV5r HISPj7KHQ7;
        C1238OooOooo oooOooo = this.clipboardManager;
        if (oooOooo != null && (HISPj7KHQ7 = ((OooO0O0) oooOooo).HISPj7KHQ7()) != null) {
            DxDJysLV5r cWbN6pumKk = oOOO0O0O.o00O0O.SJowARcXwM.OooOOoo(OooOOoo(), OooOOoo().R7N8DF4OVS().length()).cWbN6pumKk(HISPj7KHQ7).cWbN6pumKk(oOOO0O0O.o00O0O.SJowARcXwM.OooOOo(OooOOoo(), OooOOoo().R7N8DF4OVS().length()));
            int length = HISPj7KHQ7.length() + oOOO0O0O.o0000o0O.OooOOO0.BsUTWEAMAI(OooOOoo().BsUTWEAMAI());
            this.onValueChange.invoke(OooO0O0(cWbN6pumKk, C8368OooOo0o.OooO0o0(length, length)));
            OooOoOO(HandleState.None);
            OooOOO0 oooOOO0 = this.undoManager;
            if (oooOOO0 != null) {
                oooOOO0.HISPj7KHQ7();
            }
        }
    }

    public final void OooOo0o() {
        Wja3o2vx62 OooO0O0 = OooO0O0(OooOOoo().eyd3OXAZgV(), C8368OooOo0o.OooO0o0(0, OooOOoo().R7N8DF4OVS().length()));
        this.onValueChange.invoke(OooO0O0);
        this.oldValue = Wja3o2vx62.Wja3o2vx62(this.oldValue, (DxDJysLV5r) null, OooO0O0.BsUTWEAMAI(), 5);
        androidx.compose.foundation.text.OooO0o oooO0o = this.state;
        if (oooO0o != null) {
            oooO0o.OooOOOO(true);
        }
    }

    public final void OooOoO(OooO0o oooO0o) {
        this.focusRequester = oooO0o;
    }

    public final void OooOoO0(boolean z) {
        this.editable$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooOoOO(HandleState handleState) {
        androidx.compose.foundation.text.OooO0o oooO0o = this.state;
        if (oooO0o != null) {
            oooO0o.OooO(handleState);
        }
    }

    public final void OooOoo(C1377OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, "<set-?>");
        this.offsetMapping = oooO0oO;
    }

    public final void OooOoo0(HISPj7KHQ7 hISPj7KHQ7) {
        this.hapticFeedBack = hISPj7KHQ7;
    }

    public final void OooOooO(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "<set-?>");
        this.onValueChange = function1;
    }

    public final void OooOooo(androidx.compose.foundation.text.OooO0o oooO0o) {
        this.state = oooO0o;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0() {
        /*
            r21 = this;
            r0 = r21
            androidx.compose.ui.text.input.Wja3o2vx62 r1 = r21.OooOOoo()
            long r1 = r1.BsUTWEAMAI()
            boolean r1 = oOOO0O0O.o0000o0O.OooOOO0.eyd3OXAZgV(r1)
            r2 = 0
            if (r1 != 0) goto L_0x0018
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1 r1 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1
            r1.<init>(r0)
            r5 = r1
            goto L_0x0019
        L_0x0018:
            r5 = r2
        L_0x0019:
            androidx.compose.ui.text.input.Wja3o2vx62 r1 = r21.OooOOoo()
            long r3 = r1.BsUTWEAMAI()
            boolean r1 = oOOO0O0O.o0000o0O.OooOOO0.eyd3OXAZgV(r3)
            if (r1 != 0) goto L_0x003c
            oOOO0O0O.o00oO0o.Oooo0oO r1 = r0.editable$delegate
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x003c
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1 r1 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1
            r1.<init>(r0)
            r7 = r1
            goto L_0x003d
        L_0x003c:
            r7 = r2
        L_0x003d:
            oOOO0O0O.o00oO0o.Oooo0oO r1 = r0.editable$delegate
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0060
            oOOO0O0O.o0000Oo0.OooOooo r1 = r0.clipboardManager
            if (r1 == 0) goto L_0x0056
            oOOO0O0O.o0000Oo0.OooO0O0 r1 = (oOOO0O0O.o0000Oo0.OooO0O0) r1
            oOOO0O0O.o0000o0O.DxDJysLV5r r1 = r1.HISPj7KHQ7()
            goto L_0x0057
        L_0x0056:
            r1 = r2
        L_0x0057:
            if (r1 == 0) goto L_0x0060
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1 r1 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1
            r1.<init>(r0)
            r6 = r1
            goto L_0x0061
        L_0x0060:
            r6 = r2
        L_0x0061:
            androidx.compose.ui.text.input.Wja3o2vx62 r1 = r21.OooOOoo()
            long r3 = r1.BsUTWEAMAI()
            int r1 = oOOO0O0O.o0000o0O.OooOOO0.DxDJysLV5r(r3)
            int r3 = oOOO0O0O.o0000o0O.OooOOO0.BsUTWEAMAI(r3)
            int r1 = r1 - r3
            androidx.compose.ui.text.input.Wja3o2vx62 r3 = r21.OooOOoo()
            java.lang.String r3 = r3.R7N8DF4OVS()
            int r3 = r3.length()
            if (r1 == r3) goto L_0x0085
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1 r2 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1
            r2.<init>(r0)
        L_0x0085:
            r8 = r2
            oOOO0O0O.o0000Oo0.OooooOO r1 = r0.textToolbar
            if (r1 == 0) goto L_0x01c0
            androidx.compose.foundation.text.OooO0o r2 = r0.state
            if (r2 == 0) goto L_0x01b5
            oOOO0O0O.o0000OO.OooO0Oo r3 = r2.R7N8DF4OVS()
            r4 = 1
            if (r3 == 0) goto L_0x00a0
            long r9 = r0.OooOO0O(r4)
            androidx.compose.ui.node.R7N8DF4OVS r3 = (androidx.compose.ui.node.R7N8DF4OVS) r3
            long r9 = r3.o0000(r9)
            goto L_0x00a4
        L_0x00a0:
            long r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
        L_0x00a4:
            androidx.compose.foundation.text.OooO0o r3 = r0.state
            r11 = 0
            if (r3 == 0) goto L_0x00ba
            oOOO0O0O.o0000OO.OooO0Oo r3 = r3.R7N8DF4OVS()
            if (r3 == 0) goto L_0x00ba
            long r12 = r0.OooOO0O(r11)
            androidx.compose.ui.node.R7N8DF4OVS r3 = (androidx.compose.ui.node.R7N8DF4OVS) r3
            long r12 = r3.o0000(r12)
            goto L_0x00be
        L_0x00ba:
            long r12 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
        L_0x00be:
            androidx.compose.foundation.text.OooO0o r3 = r0.state
            if (r3 == 0) goto L_0x0119
            oOOO0O0O.o0000OO.OooO0Oo r3 = r3.R7N8DF4OVS()
            if (r3 == 0) goto L_0x0119
            oOOO0O0O.o00O0O.OooO r15 = r2.cWbN6pumKk()
            if (r15 == 0) goto L_0x0106
            oOOO0O0O.o0000o0O.OooOO0O r15 = r15.cWbN6pumKk()
            if (r15 == 0) goto L_0x0106
            androidx.compose.ui.text.input.Wja3o2vx62 r16 = r21.OooOOoo()
            long r16 = r16.BsUTWEAMAI()
            r18 = 32
            r19 = r15
            long r14 = r16 >> r18
            int r14 = (int) r14
            androidx.compose.ui.text.input.Wja3o2vx62 r15 = r21.OooOOoo()
            java.lang.String r15 = r15.R7N8DF4OVS()
            int r15 = r15.length()
            int r15 = r15 - r4
            int r15 = java.lang.Math.max(r11, r15)
            int r14 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO00(r14, r11, r15)
            r15 = r19
            oOOO0O0O.o00000OO.DxDJysLV5r r14 = r15.DxDJysLV5r(r14)
            float r14 = r14.OooO0O0()
            r17 = r12
        L_0x0104:
            r15 = 0
            goto L_0x010a
        L_0x0106:
            r17 = r12
            r14 = 0
            goto L_0x0104
        L_0x010a:
            long r11 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r15, r14)
            androidx.compose.ui.node.R7N8DF4OVS r3 = (androidx.compose.ui.node.R7N8DF4OVS) r3
            long r11 = r3.o0000(r11)
            float r15 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r11)
            goto L_0x011c
        L_0x0119:
            r17 = r12
            r15 = 0
        L_0x011c:
            androidx.compose.foundation.text.OooO0o r3 = r0.state
            if (r3 == 0) goto L_0x0173
            oOOO0O0O.o0000OO.OooO0Oo r3 = r3.R7N8DF4OVS()
            if (r3 == 0) goto L_0x0173
            oOOO0O0O.o00O0O.OooO r11 = r2.cWbN6pumKk()
            if (r11 == 0) goto L_0x0162
            oOOO0O0O.o0000o0O.OooOO0O r11 = r11.cWbN6pumKk()
            if (r11 == 0) goto L_0x0162
            androidx.compose.ui.text.input.Wja3o2vx62 r12 = r21.OooOOoo()
            long r12 = r12.BsUTWEAMAI()
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r19
            int r12 = (int) r12
            androidx.compose.ui.text.input.Wja3o2vx62 r13 = r21.OooOOoo()
            java.lang.String r13 = r13.R7N8DF4OVS()
            int r13 = r13.length()
            int r13 = r13 - r4
            r4 = 0
            int r13 = java.lang.Math.max(r4, r13)
            int r4 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO00(r12, r4, r13)
            oOOO0O0O.o00000OO.DxDJysLV5r r4 = r11.DxDJysLV5r(r4)
            float r4 = r4.OooO0O0()
        L_0x0160:
            r11 = 0
            goto L_0x0164
        L_0x0162:
            r4 = 0
            goto L_0x0160
        L_0x0164:
            long r11 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r11, r4)
            androidx.compose.ui.node.R7N8DF4OVS r3 = (androidx.compose.ui.node.R7N8DF4OVS) r3
            long r3 = r3.o0000(r11)
            float r14 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r3)
            goto L_0x0175
        L_0x0173:
            r11 = 0
            r14 = r11
        L_0x0175:
            float r3 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r9)
            float r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r17)
            float r3 = java.lang.Math.min(r3, r4)
            float r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r9)
            float r11 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r17)
            float r4 = java.lang.Math.max(r4, r11)
            float r11 = java.lang.Math.min(r15, r14)
            float r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r9)
            float r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r17)
            float r9 = java.lang.Math.max(r9, r10)
            r10 = 25
            float r10 = (float) r10
            oOOO0O0O.o00O0O.OooO0O0 r2 = r2.OooO0oo()
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = r2.HISPj7KHQ7()
            float r2 = r2.R7N8DF4OVS()
            float r2 = r2 * r10
            float r2 = r2 + r9
            oOOO0O0O.o00000OO.DxDJysLV5r r9 = new oOOO0O0O.o00000OO.DxDJysLV5r
            r9.<init>(r3, r11, r4, r2)
            r4 = r9
            goto L_0x01ba
        L_0x01b5:
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = oOOO0O0O.o00000OO.DxDJysLV5r.Zero
            r4 = r2
        L_0x01ba:
            r3 = r1
            androidx.compose.ui.platform.R7N8DF4OVS r3 = (androidx.compose.ui.platform.R7N8DF4OVS) r3
            r3.DxDJysLV5r(r4, r5, r6, r7, r8)
        L_0x01c0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SJowARcXwM.Oooo0():void");
    }

    public final void Oooo000(C1261OooooOO oooooOO) {
        this.textToolbar = oooooOO;
    }

    public final void Oooo00O(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<set-?>");
        this.value$delegate.setValue(wja3o2vx62);
    }

    public final void Oooo00o(C1386OooOOo oooOOo) {
        C8255OooO0o0.OooOOO0(oooOOo, "<set-?>");
        this.visualTransformation = oooOOo;
    }
}
