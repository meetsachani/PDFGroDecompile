package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.SJowARcXwM;
import androidx.compose.ui.text.input.Wja3o2vx62;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000oo0.C1367BsUTWEAMAI;
import oOOO0O0O.o0000oo0.C1369HISPj7KHQ7;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o00O0O.HISPj7KHQ7;
import oOOO0O0O.o00O0O.OooOOO0;
import oOOO0O0O.o00O0O.eyd3OXAZgV;
import oOOO0O0O.o00Oo0.OooOO0O;
import oOOO0O0O.o00Oo0.OooOOO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: androidx.compose.foundation.text.OooO0Oo  reason: case insensitive filesystem */
public final class C0299OooO0Oo {
    private final boolean editable;
    private final HISPj7KHQ7 keyMapping;
    private final C1377OooO0oO offsetMapping;
    /* access modifiers changed from: private */
    public final Function1<Wja3o2vx62, Unit> onValueChange;
    private final OooOOO preparedSelectionState;
    private final SJowARcXwM selectionManager;
    private final boolean singleLine;
    private final OooO0o state;
    private final OooOOO0 undoManager;
    private final Wja3o2vx62 value;

    public C0299OooO0Oo(OooO0o oooO0o, SJowARcXwM sJowARcXwM, Wja3o2vx62 wja3o2vx62, boolean z, boolean z2, OooOOO oooOOO, C1377OooO0oO oooO0oO, OooOOO0 oooOOO0, Function1 function1) {
        HISPj7KHQ7 HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(oooO0o, "state");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "selectionManager");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        C8255OooO0o0.OooOOO0(oooOOO, "preparedSelectionState");
        C8255OooO0o0.OooOOO0(oooO0oO, "offsetMapping");
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "keyMapping");
        C8255OooO0o0.OooOOO0(function1, "onValueChange");
        this.state = oooO0o;
        this.selectionManager = sJowARcXwM;
        this.value = wja3o2vx62;
        this.editable = z;
        this.singleLine = z2;
        this.preparedSelectionState = oooOOO;
        this.offsetMapping = oooO0oO;
        this.undoManager = oooOOO0;
        this.keyMapping = HISPj7KHQ7;
        this.onValueChange = function1;
    }

    public final OooOOO0 BsUTWEAMAI() {
        return this.undoManager;
    }

    public final boolean DxDJysLV5r() {
        return this.singleLine;
    }

    public final boolean R7N8DF4OVS(KeyEvent keyEvent) {
        C1369HISPj7KHQ7 hISPj7KHQ7;
        KeyCommand OooO;
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        if (keyEvent.getAction() != 0 || keyEvent.getUnicodeChar() == 0) {
            hISPj7KHQ7 = null;
        } else {
            StringBuilder appendCodePoint = new StringBuilder().appendCodePoint(keyEvent.getUnicodeChar());
            C8255OooO0o0.OooOO0o(appendCodePoint, "appendCodePointX");
            String sb = appendCodePoint.toString();
            C8255OooO0o0.OooOO0o(sb, "StringBuilder().appendCo…              .toString()");
            hISPj7KHQ7 = new C1369HISPj7KHQ7(sb, 1);
        }
        if (hISPj7KHQ7 != null) {
            if (!this.editable) {
                return false;
            }
            Wja3o2vx62(C8368OooOo0o.Oooo0o0(hISPj7KHQ7));
            this.preparedSelectionState.Wja3o2vx62();
            return true;
        } else if (DxDJysLV5r.OooOO0o(keyEvent) != oOOO0O0O.o0000O0.eyd3OXAZgV.KeyDown || (OooO = this.keyMapping.OooO(keyEvent)) == null || (OooO.getEditsText() && !this.editable)) {
            return false;
        } else {
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = true;
            TextFieldKeyInput$process$2 textFieldKeyInput$process$2 = new TextFieldKeyInput$process$2(OooO, this, ref$BooleanRef);
            OooOO0O oooOO0O = new OooOO0O(this.value, this.offsetMapping, this.state.cWbN6pumKk(), this.preparedSelectionState);
            textFieldKeyInput$process$2.invoke(oooOO0O);
            if (!oOOO0O0O.o0000o0O.OooOOO0.Wja3o2vx62(oooOO0O.OooO0o0(), this.value.BsUTWEAMAI()) || !C8255OooO0o0.OooO0o(oooOO0O.DxDJysLV5r(), this.value.eyd3OXAZgV())) {
                this.onValueChange.invoke(oooOO0O.OooOoo0());
            }
            OooOOO0 oooOOO0 = this.undoManager;
            if (oooOOO0 != null) {
                oooOOO0.HISPj7KHQ7();
            }
            return ref$BooleanRef.element;
        }
    }

    public final void Wja3o2vx62(List list) {
        C1367BsUTWEAMAI OooO00o = this.state.OooO00o();
        ArrayList o0000ooO = OooOO0.o0000ooO(list);
        o0000ooO.add(0, new Object());
        this.onValueChange.invoke(OooO00o.HISPj7KHQ7(o0000ooO));
    }

    public final SJowARcXwM eyd3OXAZgV() {
        return this.selectionManager;
    }
}
