package oOOO0O0O.OooooOo;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.foundation.layout.C0298OooOO0o;
import androidx.compose.runtime.snapshots.HISPj7KHQ7;
import com.ironsource.mediationsdk.d;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.WeakHashMap;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1510OooO;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1556OooooOO;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OoooO00  reason: case insensitive filesystem */
public final class C0990OoooO00 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static boolean testInsets;
    /* access modifiers changed from: private */
    public static final WeakHashMap<View, C0990OoooO00> viewMap = new WeakHashMap<>();
    private int accessCount;
    private final C0994Wja3o2vx62 captionBar = C0298OooOO0o.HISPj7KHQ7(4, "captionBar");
    private final C0985Oooo0o captionBarIgnoringVisibility;
    private final boolean consumes;
    private final C0994Wja3o2vx62 displayCutout;
    private final C0994Wja3o2vx62 ime;
    private final C0965OooOOoo insetsListener;
    private final C0994Wja3o2vx62 mandatorySystemGestures;
    private final C0994Wja3o2vx62 navigationBars;
    private final C0985Oooo0o navigationBarsIgnoringVisibility;
    private final C0988Oooo0oo safeContent;
    private final C0988Oooo0oo safeDrawing;
    private final C0988Oooo0oo safeGestures;
    private final C0994Wja3o2vx62 statusBars;
    private final C0985Oooo0o statusBarsIgnoringVisibility;
    private final C0994Wja3o2vx62 systemBars;
    private final C0985Oooo0o systemBarsIgnoringVisibility;
    private final C0994Wja3o2vx62 systemGestures;
    private final C0994Wja3o2vx62 tappableElement;
    private final C0985Oooo0o tappableElementIgnoringVisibility;
    private final C0985Oooo0o waterfall;

    public C0990OoooO00(View view) {
        C0994Wja3o2vx62 HISPj7KHQ72 = C0298OooOO0o.HISPj7KHQ7(128, "displayCutout");
        this.displayCutout = HISPj7KHQ72;
        C0994Wja3o2vx62 HISPj7KHQ73 = C0298OooOO0o.HISPj7KHQ7(8, "ime");
        this.ime = HISPj7KHQ73;
        C0994Wja3o2vx62 HISPj7KHQ74 = C0298OooOO0o.HISPj7KHQ7(32, "mandatorySystemGestures");
        this.mandatorySystemGestures = HISPj7KHQ74;
        this.navigationBars = C0298OooOO0o.HISPj7KHQ7(2, "navigationBars");
        boolean z = true;
        this.statusBars = C0298OooOO0o.HISPj7KHQ7(1, "statusBars");
        C0994Wja3o2vx62 HISPj7KHQ75 = C0298OooOO0o.HISPj7KHQ7(7, "systemBars");
        this.systemBars = HISPj7KHQ75;
        C0994Wja3o2vx62 HISPj7KHQ76 = C0298OooOO0o.HISPj7KHQ7(16, "systemGestures");
        this.systemGestures = HISPj7KHQ76;
        C0994Wja3o2vx62 HISPj7KHQ77 = C0298OooOO0o.HISPj7KHQ7(64, "tappableElement");
        this.tappableElement = HISPj7KHQ77;
        C0985Oooo0o oooo0o = new C0985Oooo0o(new C0968OooOo00(0, 0, 0, 0), d.h);
        this.waterfall = oooo0o;
        C0986Oooo0o0 OoooOo0 = C6887OooO0oo.OoooOo0(C6887OooO0oo.OoooOo0(HISPj7KHQ75, HISPj7KHQ73), HISPj7KHQ72);
        this.safeDrawing = OoooOo0;
        C0986Oooo0o0 OoooOo02 = C6887OooO0oo.OoooOo0(C6887OooO0oo.OoooOo0(C6887OooO0oo.OoooOo0(HISPj7KHQ77, HISPj7KHQ74), HISPj7KHQ76), oooo0o);
        this.safeGestures = OoooOo02;
        this.safeContent = C6887OooO0oo.OoooOo0(OoooOo0, OoooOo02);
        this.captionBarIgnoringVisibility = C0298OooOO0o.Wja3o2vx62(4, "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = C0298OooOO0o.Wja3o2vx62(2, "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = C0298OooOO0o.Wja3o2vx62(1, "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = C0298OooOO0o.Wja3o2vx62(7, "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = C0298OooOO0o.Wja3o2vx62(64, "tappableElementIgnoringVisibility");
        ViewParent parent = view.getParent();
        Boolean bool = null;
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        bool = tag instanceof Boolean ? (Boolean) tag : bool;
        this.consumes = bool != null ? bool.booleanValue() : z;
        this.insetsListener = new C0965OooOOoo(this);
    }

    public final C0994Wja3o2vx62 BsUTWEAMAI() {
        return this.displayCutout;
    }

    public final boolean DxDJysLV5r() {
        return this.consumes;
    }

    public final C0988Oooo0oo OooO00o() {
        return this.safeDrawing;
    }

    public final C0988Oooo0oo OooO0O0() {
        return this.safeGestures;
    }

    public final C0994Wja3o2vx62 OooO0OO() {
        return this.statusBars;
    }

    public final C0994Wja3o2vx62 OooO0Oo() {
        return this.systemBars;
    }

    public final C0985Oooo0o OooO0o() {
        return this.waterfall;
    }

    public final C0994Wja3o2vx62 OooO0o0() {
        return this.systemGestures;
    }

    public final void OooO0oO(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        if (this.accessCount == 0) {
            C0965OooOOoo oooOOoo = this.insetsListener;
            int i = C1550OoooOo0.HISPj7KHQ7;
            C1545OoooO00.OooO0Oo(view, oooOOoo);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.insetsListener);
            if (Build.VERSION.SDK_INT >= 30) {
                C1550OoooOo0.OooO0oO(view, this.insetsListener);
            }
        }
        this.accessCount++;
    }

    public final void OooO0oo(oo0o0Oo oo0o0oo, int i) {
        C8255OooO0o0.OooOOO0(oo0o0oo, "windowInsets");
        if (testInsets) {
            WindowInsets OooOOO0 = oo0o0oo.OooOOO0();
            C8255OooO0o0.OooOO0(OooOOO0);
            oo0o0oo = oo0o0Oo.OooOOO((View) null, OooOOO0);
        }
        this.captionBar.SJowARcXwM(oo0o0oo, i);
        this.ime.SJowARcXwM(oo0o0oo, i);
        this.displayCutout.SJowARcXwM(oo0o0oo, i);
        this.navigationBars.SJowARcXwM(oo0o0oo, i);
        this.statusBars.SJowARcXwM(oo0o0oo, i);
        this.systemBars.SJowARcXwM(oo0o0oo, i);
        this.systemGestures.SJowARcXwM(oo0o0oo, i);
        this.tappableElement.SJowARcXwM(oo0o0oo, i);
        this.mandatorySystemGestures.SJowARcXwM(oo0o0oo, i);
        boolean z = true;
        if (i == 0) {
            C0985Oooo0o oooo0o = this.captionBarIgnoringVisibility;
            eyd3OXAZgV cWbN6pumKk = oo0o0oo.cWbN6pumKk(4);
            C8255OooO0o0.OooOO0o(cWbN6pumKk, "insets.getInsetsIgnoring…aptionBar()\n            )");
            oooo0o.R7N8DF4OVS(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0(cWbN6pumKk));
            C0985Oooo0o oooo0o2 = this.navigationBarsIgnoringVisibility;
            eyd3OXAZgV cWbN6pumKk2 = oo0o0oo.cWbN6pumKk(2);
            C8255OooO0o0.OooOO0o(cWbN6pumKk2, "insets.getInsetsIgnoring…ationBars()\n            )");
            oooo0o2.R7N8DF4OVS(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0(cWbN6pumKk2));
            C0985Oooo0o oooo0o3 = this.statusBarsIgnoringVisibility;
            eyd3OXAZgV cWbN6pumKk3 = oo0o0oo.cWbN6pumKk(1);
            C8255OooO0o0.OooOO0o(cWbN6pumKk3, "insets.getInsetsIgnoring…tatusBars()\n            )");
            oooo0o3.R7N8DF4OVS(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0(cWbN6pumKk3));
            C0985Oooo0o oooo0o4 = this.systemBarsIgnoringVisibility;
            eyd3OXAZgV cWbN6pumKk4 = oo0o0oo.cWbN6pumKk(7);
            C8255OooO0o0.OooOO0o(cWbN6pumKk4, "insets.getInsetsIgnoring…ystemBars()\n            )");
            oooo0o4.R7N8DF4OVS(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0(cWbN6pumKk4));
            C0985Oooo0o oooo0o5 = this.tappableElementIgnoringVisibility;
            eyd3OXAZgV cWbN6pumKk5 = oo0o0oo.cWbN6pumKk(64);
            C8255OooO0o0.OooOO0o(cWbN6pumKk5, "insets.getInsetsIgnoring…leElement()\n            )");
            oooo0o5.R7N8DF4OVS(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0(cWbN6pumKk5));
            C1510OooO BsUTWEAMAI = oo0o0oo.BsUTWEAMAI();
            if (BsUTWEAMAI != null) {
                this.waterfall.R7N8DF4OVS(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0(BsUTWEAMAI.BsUTWEAMAI()));
            }
        }
        synchronized (androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()) {
            C0781OooOO0O OooOo0 = ((HISPj7KHQ7) androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot.get()).OooOo0();
            if (OooOo0 == null || !OooOo0.eyd3OXAZgV()) {
                z = false;
            }
        }
        if (z) {
            androidx.compose.runtime.snapshots.eyd3OXAZgV.HISPj7KHQ7();
        }
    }

    public final C0988Oooo0oo OyIbF7L6XB() {
        return this.safeContent;
    }

    public final C0994Wja3o2vx62 R7N8DF4OVS() {
        return this.ime;
    }

    public final C0994Wja3o2vx62 SJowARcXwM() {
        return this.navigationBars;
    }

    public final void Wja3o2vx62(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        int i = this.accessCount - 1;
        this.accessCount = i;
        if (i == 0) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            C1545OoooO00.OooO0Oo(view, (C1526OooOo0o) null);
            C1550OoooOo0.OooO0oO(view, (C1556OooooOO) null);
            view.removeOnAttachStateChangeListener(this.insetsListener);
        }
    }

    public final C0994Wja3o2vx62 cWbN6pumKk() {
        return this.mandatorySystemGestures;
    }

    public final C0994Wja3o2vx62 eyd3OXAZgV() {
        return this.captionBar;
    }
}
