package androidx.compose.ui.platform;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000Oo0.C1264Oooooo0;
import oOOO0O0O.o00oO0o.C2998OooO;
import oOOO0O0O.o00oO0o.C3045OoooOo0;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OooO0O0 {
    private static final C3045OoooOo0 LocalAccessibilityManager = new C2998OooO(CompositionLocalsKt$LocalAccessibilityManager$1.INSTANCE);
    private static final C3045OoooOo0 LocalAutofill = new C2998OooO(CompositionLocalsKt$LocalAutofill$1.INSTANCE);
    private static final C3045OoooOo0 LocalAutofillTree = new C2998OooO(CompositionLocalsKt$LocalAutofillTree$1.INSTANCE);
    private static final C3045OoooOo0 LocalClipboardManager = new C2998OooO(CompositionLocalsKt$LocalClipboardManager$1.INSTANCE);
    private static final C3045OoooOo0 LocalDensity = new C2998OooO(CompositionLocalsKt$LocalDensity$1.INSTANCE);
    private static final C3045OoooOo0 LocalFocusManager = new C2998OooO(CompositionLocalsKt$LocalFocusManager$1.INSTANCE);
    private static final C3045OoooOo0 LocalFontFamilyResolver = new C2998OooO(CompositionLocalsKt$LocalFontFamilyResolver$1.INSTANCE);
    private static final C3045OoooOo0 LocalFontLoader = new C2998OooO(CompositionLocalsKt$LocalFontLoader$1.INSTANCE);
    private static final C3045OoooOo0 LocalHapticFeedback = new C2998OooO(CompositionLocalsKt$LocalHapticFeedback$1.INSTANCE);
    private static final C3045OoooOo0 LocalInputModeManager = new C2998OooO(CompositionLocalsKt$LocalInputModeManager$1.INSTANCE);
    private static final C3045OoooOo0 LocalLayoutDirection = new C2998OooO(CompositionLocalsKt$LocalLayoutDirection$1.INSTANCE);
    private static final C3045OoooOo0 LocalPointerIconService = new C2998OooO(CompositionLocalsKt$LocalPointerIconService$1.INSTANCE);
    private static final C3045OoooOo0 LocalTextInputService = new C2998OooO(CompositionLocalsKt$LocalTextInputService$1.INSTANCE);
    private static final C3045OoooOo0 LocalTextToolbar = new C2998OooO(CompositionLocalsKt$LocalTextToolbar$1.INSTANCE);
    private static final C3045OoooOo0 LocalUriHandler = new C2998OooO(CompositionLocalsKt$LocalUriHandler$1.INSTANCE);
    private static final C3045OoooOo0 LocalViewConfiguration = new C2998OooO(CompositionLocalsKt$LocalViewConfiguration$1.INSTANCE);
    private static final C3045OoooOo0 LocalWindowInfo = new C2998OooO(CompositionLocalsKt$LocalWindowInfo$1.INSTANCE);

    public static final C3045OoooOo0 BsUTWEAMAI() {
        return LocalDensity;
    }

    public static final C3045OoooOo0 DxDJysLV5r() {
        return LocalClipboardManager;
    }

    public static final void HISPj7KHQ7(C1208OooOo0O oooOo0O, C1264Oooooo0 oooooo0, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C1208OooOo0O oooOo0O2 = oooOo0O;
        C1264Oooooo0 oooooo02 = oooooo0;
        Function2 function22 = function2;
        int i3 = i;
        C8255OooO0o0.OooOOO0(oooOo0O2, "owner");
        C8255OooO0o0.OooOOO0(oooooo02, "uriHandler");
        C8255OooO0o0.OooOOO0(function22, "content");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(874662829);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooOo0O2) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(oooooo02) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function22) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) oooOo0O2;
            C3046OoooOoO eyd3OXAZgV = LocalAccessibilityManager.eyd3OXAZgV(eyd3oxazgv.getAccessibilityManager());
            C3046OoooOoO eyd3OXAZgV2 = LocalAutofill.eyd3OXAZgV(eyd3oxazgv.getAutofill());
            C3046OoooOoO eyd3OXAZgV3 = LocalAutofillTree.eyd3OXAZgV(eyd3oxazgv.getAutofillTree());
            C3046OoooOoO eyd3OXAZgV4 = LocalClipboardManager.eyd3OXAZgV(eyd3oxazgv.getClipboardManager());
            C3046OoooOoO eyd3OXAZgV5 = LocalDensity.eyd3OXAZgV(eyd3oxazgv.getDensity());
            C3046OoooOoO eyd3OXAZgV6 = LocalFocusManager.eyd3OXAZgV(eyd3oxazgv.getFocusManager());
            C3046OoooOoO eyd3OXAZgV7 = LocalFontLoader.eyd3OXAZgV(eyd3oxazgv.getFontLoader());
            eyd3OXAZgV7.SJowARcXwM();
            C3046OoooOoO eyd3OXAZgV8 = LocalFontFamilyResolver.eyd3OXAZgV(eyd3oxazgv.getFontFamilyResolver());
            eyd3OXAZgV8.SJowARcXwM();
            BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{eyd3OXAZgV, eyd3OXAZgV2, eyd3OXAZgV3, eyd3OXAZgV4, eyd3OXAZgV5, eyd3OXAZgV6, eyd3OXAZgV7, eyd3OXAZgV8, LocalHapticFeedback.eyd3OXAZgV(eyd3oxazgv.getHapticFeedBack()), LocalInputModeManager.eyd3OXAZgV(eyd3oxazgv.getInputModeManager()), LocalLayoutDirection.eyd3OXAZgV(eyd3oxazgv.getLayoutDirection()), LocalTextInputService.eyd3OXAZgV(eyd3oxazgv.getTextInputService()), LocalTextToolbar.eyd3OXAZgV(eyd3oxazgv.getTextToolbar()), LocalUriHandler.eyd3OXAZgV(oooooo02), LocalViewConfiguration.eyd3OXAZgV(eyd3oxazgv.getViewConfiguration()), LocalWindowInfo.eyd3OXAZgV(eyd3oxazgv.getWindowInfo()), LocalPointerIconService.eyd3OXAZgV(eyd3oxazgv.getPointerIconService())}, function22, dxDJysLV5r, ((i2 >> 3) & 112) | 8);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new CompositionLocalsKt$ProvideCommonCompositionLocals$1(oooOo0O2, oooooo02, function22, i3));
        }
    }

    public static final C3045OoooOo0 OooO00o() {
        return LocalLayoutDirection;
    }

    public static final C3045OoooOo0 OooO0O0() {
        return LocalPointerIconService;
    }

    public static final C3045OoooOo0 OooO0OO() {
        return LocalTextInputService;
    }

    public static final C3045OoooOo0 OooO0Oo() {
        return LocalTextToolbar;
    }

    public static final C3045OoooOo0 OooO0o() {
        return LocalWindowInfo;
    }

    public static final C3045OoooOo0 OooO0o0() {
        return LocalViewConfiguration;
    }

    public static final C3045OoooOo0 OyIbF7L6XB() {
        return LocalInputModeManager;
    }

    public static final C3045OoooOo0 R7N8DF4OVS() {
        return LocalFocusManager;
    }

    public static final C3045OoooOo0 SJowARcXwM() {
        return LocalHapticFeedback;
    }

    public static final void Wja3o2vx62(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final C3045OoooOo0 cWbN6pumKk() {
        return LocalFontFamilyResolver;
    }

    public static final C3045OoooOo0 eyd3OXAZgV() {
        return LocalAccessibilityManager;
    }
}
