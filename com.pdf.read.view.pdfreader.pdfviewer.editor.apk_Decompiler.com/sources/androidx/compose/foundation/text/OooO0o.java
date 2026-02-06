package androidx.compose.foundation.text;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000Oo.C1086BsUTWEAMAI;
import oOOO0O0O.o00000Oo.OooOo;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1358OyIbF7L6XB;
import oOOO0O0O.o0000oo0.C1367BsUTWEAMAI;
import oOOO0O0O.o0000oo0.C1384OooOOOO;
import oOOO0O0O.o0000oo0.C1388OyIbF7L6XB;
import oOOO0O0O.o000O0o.C1406OooO0Oo;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00O0O.DxDJysLV5r;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.o00O0O.OooO0O0;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3047OoooOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o {
    private final C3036Oooo0oO handleState$delegate;
    private final C3036Oooo0oO hasFocus$delegate;
    private C1384OooOOOO inputSession;
    /* access modifiers changed from: private */
    public final DxDJysLV5r keyboardActionRunner;
    private C1174OooO0Oo layoutCoordinates;
    private final C3036Oooo0oO layoutResult$delegate;
    private final Function1<C1388OyIbF7L6XB, Unit> onImeActionPerformed;
    private final Function1<Wja3o2vx62, Unit> onValueChange;
    /* access modifiers changed from: private */
    public Function1<? super Wja3o2vx62, Unit> onValueChangeOriginal;
    private final C1367BsUTWEAMAI processor = new C1367BsUTWEAMAI();
    private final C3047OoooOoo recomposeScope;
    private final OooOo selectionPaint;
    private final C3036Oooo0oO showCursorHandle$delegate;
    private boolean showFloatingToolbar;
    private final C3036Oooo0oO showSelectionHandleEnd$delegate;
    private final C3036Oooo0oO showSelectionHandleStart$delegate;
    private OooO0O0 textDelegate;

    /* JADX WARNING: type inference failed for: r2v4, types: [oOOO0O0O.o00O0O.DxDJysLV5r, java.lang.Object] */
    public OooO0o(OooO0O0 oooO0O0, C0346OooO0Oo oooO0Oo) {
        this.textDelegate = oooO0O0;
        this.recomposeScope = oooO0Oo;
        Boolean bool = Boolean.FALSE;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.hasFocus$delegate = BsUTWEAMAI.cWbN6pumKk(bool, oooo00o);
        this.layoutResult$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.handleState$delegate = BsUTWEAMAI.cWbN6pumKk(HandleState.None, oooo00o);
        this.showSelectionHandleStart$delegate = BsUTWEAMAI.cWbN6pumKk(bool, oooo00o);
        this.showSelectionHandleEnd$delegate = BsUTWEAMAI.cWbN6pumKk(bool, oooo00o);
        this.showCursorHandle$delegate = BsUTWEAMAI.cWbN6pumKk(bool, oooo00o);
        this.keyboardActionRunner = new Object();
        this.onValueChangeOriginal = TextFieldState$onValueChangeOriginal$1.INSTANCE;
        this.onValueChange = new TextFieldState$onValueChange$1(this);
        this.onImeActionPerformed = new TextFieldState$onImeActionPerformed$1(this);
        this.selectionPaint = new C1086BsUTWEAMAI();
    }

    public final C1384OooOOOO BsUTWEAMAI() {
        return this.inputSession;
    }

    public final boolean DxDJysLV5r() {
        return ((Boolean) this.hasFocus$delegate.getValue()).booleanValue();
    }

    public final void OooO(HandleState handleState) {
        C8255OooO0o0.OooOOO0(handleState, "<set-?>");
        this.handleState$delegate.setValue(handleState);
    }

    public final C1367BsUTWEAMAI OooO00o() {
        return this.processor;
    }

    public final C3047OoooOoo OooO0O0() {
        return this.recomposeScope;
    }

    public final OooOo OooO0OO() {
        return this.selectionPaint;
    }

    public final boolean OooO0Oo() {
        return ((Boolean) this.showCursorHandle$delegate.getValue()).booleanValue();
    }

    public final boolean OooO0o() {
        return ((Boolean) this.showSelectionHandleEnd$delegate.getValue()).booleanValue();
    }

    public final boolean OooO0o0() {
        return this.showFloatingToolbar;
    }

    public final boolean OooO0oO() {
        return ((Boolean) this.showSelectionHandleStart$delegate.getValue()).booleanValue();
    }

    public final OooO0O0 OooO0oo() {
        return this.textDelegate;
    }

    public final void OooOO0(boolean z) {
        this.hasFocus$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooOO0O(C1384OooOOOO oooOOOO) {
        this.inputSession = oooOOOO;
    }

    public final void OooOO0o(C1174OooO0Oo oooO0Oo) {
        this.layoutCoordinates = oooO0Oo;
    }

    public final void OooOOO(boolean z) {
        this.showCursorHandle$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooOOO0(OooO oooO) {
        this.layoutResult$delegate.setValue(oooO);
    }

    public final void OooOOOO(boolean z) {
        this.showFloatingToolbar = z;
    }

    public final void OooOOOo(boolean z) {
        this.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooOOo(oOOO0O0O.o0000o0O.DxDJysLV5r dxDJysLV5r, OooOOO oooOOO, boolean z, C1491Wja3o2vx62 wja3o2vx62, C1358OyIbF7L6XB oyIbF7L6XB, Function1 function1, oOOO0O0O.o00O0O.BsUTWEAMAI bsUTWEAMAI, oOOO0O0O.o00000O.BsUTWEAMAI bsUTWEAMAI2, long j) {
        Function1 function12 = function1;
        oOOO0O0O.o00O0O.BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI;
        oOOO0O0O.o00000O.BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI2;
        oOOO0O0O.o0000o0O.DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "visualText");
        C8255OooO0o0.OooOOO0(oooOOO, "textStyle");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fontFamilyResolver");
        C8255OooO0o0.OooOOO0(function12, "onValueChange");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI3, "keyboardActions");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI4, "focusManager");
        this.onValueChangeOriginal = function12;
        ((C1086BsUTWEAMAI) this.selectionPaint).OooO0o0(j);
        DxDJysLV5r dxDJysLV5r3 = this.keyboardActionRunner;
        dxDJysLV5r3.getClass();
        dxDJysLV5r3.HISPj7KHQ7 = bsUTWEAMAI3;
        dxDJysLV5r3.Wja3o2vx62 = bsUTWEAMAI4;
        OooO0O0 oooO0O0 = this.textDelegate;
        EmptyList emptyList = EmptyList.INSTANCE;
        int i = SJowARcXwM.HISPj7KHQ7;
        this.textDelegate = SJowARcXwM.eyd3OXAZgV(oooO0O0, dxDJysLV5r, oooOOO, wja3o2vx62, oyIbF7L6XB, z, C1406OooO0Oo.Clip, Integer.MAX_VALUE, emptyList);
    }

    public final void OooOOo0(boolean z) {
        this.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(z));
    }

    public final Function1 OyIbF7L6XB() {
        return this.onValueChange;
    }

    public final C1174OooO0Oo R7N8DF4OVS() {
        return this.layoutCoordinates;
    }

    public final Function1 SJowARcXwM() {
        return this.onImeActionPerformed;
    }

    public final OooO cWbN6pumKk() {
        return (OooO) this.layoutResult$delegate.getValue();
    }

    public final HandleState eyd3OXAZgV() {
        return (HandleState) this.handleState$delegate.getValue();
    }
}
