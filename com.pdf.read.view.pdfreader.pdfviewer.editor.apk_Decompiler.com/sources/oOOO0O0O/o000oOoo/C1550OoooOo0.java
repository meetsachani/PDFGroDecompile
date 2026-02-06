package oOOO0O0O.o000Oooo;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.ironsource.d9;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o000.OooO0o;
import oOOO0O0O.o000o00O.C1587OooO0O0;
import oOOO0O0O.o00OoO.C2446o00000Oo;

/* renamed from: oOOO0O0O.o000Oooo.OoooOo0  reason: case insensitive filesystem */
public abstract class C1550OoooOo0 {
    private static final int[] ACCESSIBILITY_ACTIONS_RESOURCE_IDS = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final OooOo NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR = new Object();
    private static final String TAG = "ViewCompat";
    private static boolean sAccessibilityDelegateCheckFailed = false;
    private static Field sAccessibilityDelegateField;
    private static final C1539Oooo0o sAccessibilityPaneVisibilityManager = new C1539Oooo0o();
    private static Method sChildrenDrawingOrderMethod;
    private static Method sDispatchFinishTemporaryDetach;
    private static Method sDispatchStartTemporaryDetach;
    private static boolean sTempDetachBound;
    private static ThreadLocal<Rect> sThreadLocalRect;
    private static WeakHashMap<View, String> sTransitionNameMap;
    private static WeakHashMap<View, C1552OoooOoo> sViewPropertyAnimatorMap;

    public static CharSequence BsUTWEAMAI(View view) {
        return (CharSequence) new C1540Oooo0o0(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).eyd3OXAZgV(view);
    }

    public static View.AccessibilityDelegate DxDJysLV5r(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return o000oOoO.HISPj7KHQ7(view);
        }
        if (sAccessibilityDelegateCheckFailed) {
            return null;
        }
        if (sAccessibilityDelegateField == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                sAccessibilityDelegateField = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                sAccessibilityDelegateCheckFailed = true;
                return null;
            }
        }
        try {
            Object obj = sAccessibilityDelegateField.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            sAccessibilityDelegateCheckFailed = true;
            return null;
        }
    }

    public static int HISPj7KHQ7(View view, String str, C2446o00000Oo o00000oo) {
        int i;
        ArrayList R7N8DF4OVS = R7N8DF4OVS(view);
        int i2 = 0;
        while (true) {
            if (i2 >= R7N8DF4OVS.size()) {
                int i3 = 0;
                int i4 = -1;
                while (true) {
                    int[] iArr = ACCESSIBILITY_ACTIONS_RESOURCE_IDS;
                    if (i3 >= iArr.length || i4 != -1) {
                        i = i4;
                    } else {
                        int i5 = iArr[i3];
                        boolean z = true;
                        for (int i6 = 0; i6 < R7N8DF4OVS.size(); i6++) {
                            z &= ((BsUTWEAMAI) R7N8DF4OVS.get(i6)).Wja3o2vx62() != i5;
                        }
                        if (z) {
                            i4 = i5;
                        }
                        i3++;
                    }
                }
                i = i4;
            } else if (TextUtils.equals(str, ((AccessibilityNodeInfo.AccessibilityAction) ((BsUTWEAMAI) R7N8DF4OVS.get(i2)).HISPj7KHQ7).getLabel())) {
                i = ((BsUTWEAMAI) R7N8DF4OVS.get(i2)).Wja3o2vx62();
                break;
            } else {
                i2++;
            }
        }
        if (i != -1) {
            BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI((Object) null, i, str, o00000oo, (Class) null);
            View.AccessibilityDelegate DxDJysLV5r = DxDJysLV5r(view);
            C1565Wja3o2vx62 wja3o2vx62 = DxDJysLV5r == null ? null : DxDJysLV5r instanceof C1509HISPj7KHQ7 ? ((C1509HISPj7KHQ7) DxDJysLV5r).HISPj7KHQ7 : new C1565Wja3o2vx62(DxDJysLV5r);
            if (wja3o2vx62 == null) {
                wja3o2vx62 = new C1565Wja3o2vx62();
            }
            OooO0o0(view, wja3o2vx62);
            OooO0O0(bsUTWEAMAI.Wja3o2vx62(), view);
            R7N8DF4OVS(view).add(bsUTWEAMAI);
            SJowARcXwM(0, view);
        }
        return i;
    }

    public static C1514OooO0Oo OooO00o(View view, C1514OooO0Oo oooO0Oo) {
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "performReceiveContent: " + oooO0Oo + ", view=" + view.getClass().getSimpleName() + d9.i.d + view.getId() + d9.i.e);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return C1549OoooOOo.Wja3o2vx62(view, oooO0Oo);
        }
        if (((C1587OooO0O0) view.getTag(R.id.tag_on_receive_content_listener)) != null) {
            C1514OooO0Oo HISPj7KHQ72 = C1587OooO0O0.HISPj7KHQ7(view, oooO0Oo);
            if (HISPj7KHQ72 == null) {
                return null;
            }
            return (view instanceof OooOo ? (OooOo) view : NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR).HISPj7KHQ7(HISPj7KHQ72);
        }
        return (view instanceof OooOo ? (OooOo) view : NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR).HISPj7KHQ7(oooO0Oo);
    }

    public static void OooO0O0(int i, View view) {
        ArrayList R7N8DF4OVS = R7N8DF4OVS(view);
        for (int i2 = 0; i2 < R7N8DF4OVS.size(); i2++) {
            if (((BsUTWEAMAI) R7N8DF4OVS.get(i2)).Wja3o2vx62() == i) {
                R7N8DF4OVS.remove(i2);
                return;
            }
        }
    }

    public static void OooO0OO(View view, BsUTWEAMAI bsUTWEAMAI, OooO0o oooO0o) {
        if (oooO0o == null) {
            OooO0O0(bsUTWEAMAI.Wja3o2vx62(), view);
            SJowARcXwM(0, view);
            return;
        }
        BsUTWEAMAI HISPj7KHQ72 = bsUTWEAMAI.HISPj7KHQ7(oooO0o);
        View.AccessibilityDelegate DxDJysLV5r = DxDJysLV5r(view);
        C1565Wja3o2vx62 wja3o2vx62 = DxDJysLV5r == null ? null : DxDJysLV5r instanceof C1509HISPj7KHQ7 ? ((C1509HISPj7KHQ7) DxDJysLV5r).HISPj7KHQ7 : new C1565Wja3o2vx62(DxDJysLV5r);
        if (wja3o2vx62 == null) {
            wja3o2vx62 = new C1565Wja3o2vx62();
        }
        OooO0o0(view, wja3o2vx62);
        OooO0O0(HISPj7KHQ72.Wja3o2vx62(), view);
        R7N8DF4OVS(view).add(HISPj7KHQ72);
        SJowARcXwM(0, view);
    }

    public static void OooO0Oo(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            o000oOoO.Wja3o2vx62(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    public static void OooO0o(View view, CharSequence charSequence) {
        new C1540Oooo0o0(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).DxDJysLV5r(view, charSequence);
        if (charSequence != null) {
            sAccessibilityPaneVisibilityManager.HISPj7KHQ7(view);
        } else {
            sAccessibilityPaneVisibilityManager.Wja3o2vx62(view);
        }
    }

    public static void OooO0o0(View view, C1565Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62 == null && (DxDJysLV5r(view) instanceof C1509HISPj7KHQ7)) {
            wja3o2vx62 = new C1565Wja3o2vx62();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(wja3o2vx62 == null ? null : wja3o2vx62.getBridge());
    }

    public static void OooO0oO(View view, C1556OooooOO oooooOO) {
        C1560OoooooO ooooooO = null;
        if (Build.VERSION.SDK_INT >= 30) {
            if (oooooOO != null) {
                ooooooO = new C1560OoooooO(oooooOO);
            }
            view.setWindowInsetsAnimationCallback(ooooooO);
            return;
        }
        int i = C1558Oooooo.HISPj7KHQ7;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (oooooOO == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, (Object) null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) null);
                return;
            }
            return;
        }
        C1559Oooooo0 oooooo0 = new C1559Oooooo0(view, oooooOO);
        view.setTag(R.id.tag_window_insets_animation_callback, oooooo0);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(oooooo0);
        }
    }

    public static oo0o0Oo OyIbF7L6XB(View view, oo0o0Oo oo0o0oo) {
        WindowInsets OooOOO0 = oo0o0oo.OooOOO0();
        if (OooOOO0 != null) {
            WindowInsets Wja3o2vx62 = C1542Oooo0oo.Wja3o2vx62(view, OooOOO0);
            if (!Wja3o2vx62.equals(OooOOO0)) {
                return oo0o0Oo.OooOOO(view, Wja3o2vx62);
            }
        }
        return oo0o0oo;
    }

    public static ArrayList R7N8DF4OVS(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static void SJowARcXwM(int i, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = BsUTWEAMAI(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            int i2 = 32;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z) {
                    i2 = 2048;
                }
                obtain.setEventType(i2);
                obtain.setContentChangeTypes(i);
                if (z) {
                    obtain.getText().add(BsUTWEAMAI(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(BsUTWEAMAI(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                } catch (AbstractMethodError e) {
                    Log.e(TAG, view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                }
            }
        }
    }

    public static C1552OoooOoo Wja3o2vx62(View view) {
        if (sViewPropertyAnimatorMap == null) {
            sViewPropertyAnimatorMap = new WeakHashMap<>();
        }
        C1552OoooOoo ooooOoo = sViewPropertyAnimatorMap.get(view);
        if (ooooOoo != null) {
            return ooooOoo;
        }
        C1552OoooOoo ooooOoo2 = new C1552OoooOoo(view);
        sViewPropertyAnimatorMap.put(view, ooooOoo2);
        return ooooOoo2;
    }

    public static String[] cWbN6pumKk(View view) {
        return Build.VERSION.SDK_INT >= 31 ? C1549OoooOOo.HISPj7KHQ7(view) : (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static oo0o0Oo eyd3OXAZgV(View view, oo0o0Oo oo0o0oo) {
        WindowInsets OooOOO0 = oo0o0oo.OooOOO0();
        if (OooOOO0 != null) {
            WindowInsets HISPj7KHQ72 = C1542Oooo0oo.HISPj7KHQ7(view, OooOOO0);
            if (!HISPj7KHQ72.equals(OooOOO0)) {
                return oo0o0Oo.OooOOO(view, HISPj7KHQ72);
            }
        }
        return oo0o0oo;
    }
}
