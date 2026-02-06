package oOOO0O0O.o000o000;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.artifex.mupdf.fitz.PDFWidget;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.Oooo000.OyIbF7L6XB;
import oOOO0O0O.o000OOo0.HISPj7KHQ7;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

public final class R7N8DF4OVS {
    private static final int BOOLEAN_PROPERTY_ACCESSIBILITY_DATA_SENSITIVE = 64;
    private static final int BOOLEAN_PROPERTY_HAS_REQUEST_INITIAL_ACCESSIBILITY_FOCUS = 32;
    private static final int BOOLEAN_PROPERTY_IS_HEADING = 2;
    private static final int BOOLEAN_PROPERTY_IS_SHOWING_HINT = 4;
    private static final int BOOLEAN_PROPERTY_IS_TEXT_ENTRY_KEY = 8;
    private static final String BOOLEAN_PROPERTY_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
    private static final int BOOLEAN_PROPERTY_SCREEN_READER_FOCUSABLE = 1;
    private static final int BOOLEAN_PROPERTY_SUPPORTS_GRANULAR_SCROLLING = 67108864;
    private static final int BOOLEAN_PROPERTY_TEXT_SELECTABLE = 8388608;
    private static final String BOUNDS_IN_WINDOW_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY";
    private static final String CONTAINER_TITLE_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY";
    private static final String HINT_TEXT_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
    private static final String MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY";
    private static final String PANE_TITLE_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
    private static final String ROLE_DESCRIPTION_KEY = "AccessibilityNodeInfo.roleDescription";
    private static final String SPANS_ACTION_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";
    private static final String SPANS_END_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
    private static final String SPANS_FLAGS_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
    private static final String SPANS_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
    private static final String SPANS_START_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
    private static final String STATE_DESCRIPTION_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";
    private static final String TOOLTIP_TEXT_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
    private static final String UNIQUE_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";
    private static int sClickableSpanId;
    public int HISPj7KHQ7 = -1;
    private final AccessibilityNodeInfo mInfo;
    private int mVirtualDescendantId = -1;

    public R7N8DF4OVS(Object obj) {
        this.mInfo = (AccessibilityNodeInfo) obj;
    }

    public static R7N8DF4OVS OooOOoo(R7N8DF4OVS r7n8df4ovs) {
        return new R7N8DF4OVS(AccessibilityNodeInfo.obtain(r7n8df4ovs.mInfo));
    }

    public static String R7N8DF4OVS(int i) {
        if (i == 1) {
            return "ACTION_FOCUS";
        }
        if (i == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case PDFWidget.PDF_CH_FIELD_IS_SORT:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case 16908354:
                return "ACTION_MOVE_WINDOW";
            case 16908382:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i) {
                    case 16908342:
                        return "ACTION_SHOW_ON_SCREEN";
                    case 16908343:
                        return "ACTION_SCROLL_TO_POSITION";
                    case 16908344:
                        return "ACTION_SCROLL_UP";
                    case 16908345:
                        return "ACTION_SCROLL_LEFT";
                    case 16908346:
                        return "ACTION_SCROLL_DOWN";
                    case 16908347:
                        return "ACTION_SCROLL_RIGHT";
                    case 16908348:
                        return "ACTION_CONTEXT_CLICK";
                    case 16908349:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i) {
                            case 16908356:
                                return "ACTION_SHOW_TOOLTIP";
                            case 16908357:
                                return "ACTION_HIDE_TOOLTIP";
                            case 16908358:
                                return "ACTION_PAGE_UP";
                            case 16908359:
                                return "ACTION_PAGE_DOWN";
                            case 16908360:
                                return "ACTION_PAGE_LEFT";
                            case 16908361:
                                return "ACTION_PAGE_RIGHT";
                            case 16908362:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i) {
                                    case 16908372:
                                        return "ACTION_IME_ENTER";
                                    case 16908373:
                                        return "ACTION_DRAG_START";
                                    case 16908374:
                                        return "ACTION_DRAG_DROP";
                                    case 16908375:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    public final ArrayList BsUTWEAMAI(String str) {
        ArrayList<Integer> integerArrayList = this.mInfo.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList arrayList = new ArrayList();
        this.mInfo.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public final void DxDJysLV5r(View view) {
        this.mInfo.addChild(view);
    }

    public final void HISPj7KHQ7(int i) {
        this.mInfo.addAction(i);
    }

    public final boolean OooO() {
        return this.mInfo.isAccessibilityFocused();
    }

    public final void OooO00o(Rect rect) {
        this.mInfo.getBoundsInScreen(rect);
    }

    public final int OooO0O0() {
        return this.mInfo.getChildCount();
    }

    public final CharSequence OooO0OO() {
        return this.mInfo.getClassName();
    }

    public final CharSequence OooO0Oo() {
        return this.mInfo.getContentDescription();
    }

    public final CharSequence OooO0o() {
        return this.mInfo.getPackageName();
    }

    public final int OooO0o0() {
        return this.mInfo.getMovementGranularities();
    }

    public final CharSequence OooO0oO() {
        return Build.VERSION.SDK_INT >= 30 ? HISPj7KHQ7.R7N8DF4OVS(this.mInfo) : this.mInfo.getExtras().getCharSequence(STATE_DESCRIPTION_KEY);
    }

    public final CharSequence OooO0oo() {
        if (!(!BsUTWEAMAI(SPANS_START_KEY).isEmpty())) {
            return this.mInfo.getText();
        }
        ArrayList BsUTWEAMAI = BsUTWEAMAI(SPANS_START_KEY);
        ArrayList BsUTWEAMAI2 = BsUTWEAMAI(SPANS_END_KEY);
        ArrayList BsUTWEAMAI3 = BsUTWEAMAI(SPANS_FLAGS_KEY);
        ArrayList BsUTWEAMAI4 = BsUTWEAMAI(SPANS_ID_KEY);
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.mInfo.getText(), 0, this.mInfo.getText().length()));
        for (int i = 0; i < BsUTWEAMAI.size(); i++) {
            spannableString.setSpan(new C1579HISPj7KHQ7(((Integer) BsUTWEAMAI4.get(i)).intValue(), this, this.mInfo.getExtras().getInt(SPANS_ACTION_ID_KEY)), ((Integer) BsUTWEAMAI.get(i)).intValue(), ((Integer) BsUTWEAMAI2.get(i)).intValue(), ((Integer) BsUTWEAMAI3.get(i)).intValue());
        }
        return spannableString;
    }

    public final boolean OooOO0() {
        return this.mInfo.isChecked();
    }

    public final boolean OooOO0O() {
        return this.mInfo.isEnabled();
    }

    public final boolean OooOO0o() {
        return this.mInfo.isFocusable();
    }

    public final boolean OooOOO() {
        return this.mInfo.isPassword();
    }

    public final boolean OooOOO0() {
        return this.mInfo.isFocused();
    }

    public final boolean OooOOOO() {
        return this.mInfo.isScrollable();
    }

    public final boolean OooOOOo() {
        return this.mInfo.isSelected();
    }

    public final boolean OooOOo() {
        return this.mInfo.isVisibleToUser();
    }

    public final boolean OooOOo0() {
        return this.mInfo.isShowingHintText();
    }

    public final void OooOo(Rect rect) {
        this.mInfo.setBoundsInScreen(rect);
    }

    public final void OooOo0(BsUTWEAMAI bsUTWEAMAI) {
        this.mInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) bsUTWEAMAI.HISPj7KHQ7);
    }

    public final void OooOo00(int i, Bundle bundle) {
        this.mInfo.performAction(i, bundle);
    }

    public final void OooOo0O(boolean z) {
        this.mInfo.setAccessibilityFocused(z);
    }

    public final void OooOo0o(Rect rect) {
        this.mInfo.setBoundsInParent(rect);
    }

    public final void OooOoO(boolean z) {
        this.mInfo.setChecked(z);
    }

    public final void OooOoO0(boolean z) {
        this.mInfo.setCheckable(z);
    }

    public final void OooOoOO(CharSequence charSequence) {
        this.mInfo.setClassName(charSequence);
    }

    public final void OooOoo(C9206OooO00o oooO00o) {
        this.mInfo.setCollectionInfo(oooO00o == null ? null : (AccessibilityNodeInfo.CollectionInfo) oooO00o.o0000OO0);
    }

    public final void OooOoo0(boolean z) {
        this.mInfo.setClickable(z);
    }

    public final void OooOooO(C9206OooO00o oooO00o) {
        this.mInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) oooO00o.o0000OO0);
    }

    public final void OooOooo(CharSequence charSequence) {
        this.mInfo.setContentDescription(charSequence);
    }

    public final void Oooo(int i) {
        this.mInfo.setLiveRegion(i);
    }

    public final void Oooo0(boolean z) {
        this.mInfo.setEnabled(z);
    }

    public final void Oooo000() {
        this.mInfo.setContentInvalid(true);
    }

    public final void Oooo00O(boolean z) {
        this.mInfo.setDismissable(z);
    }

    public final void Oooo00o(boolean z) {
        this.mInfo.setEditable(z);
    }

    public final void Oooo0O0(CharSequence charSequence) {
        this.mInfo.setError(charSequence);
    }

    public final void Oooo0OO(boolean z) {
        this.mInfo.setFocusable(z);
    }

    public final void Oooo0o(boolean z) {
        this.mInfo.setHeading(z);
    }

    public final void Oooo0o0(boolean z) {
        this.mInfo.setFocused(z);
    }

    public final void Oooo0oO(String str) {
        this.mInfo.setHintText(str);
    }

    public final void Oooo0oo(View view) {
        this.mInfo.setLabelFor(view);
    }

    public final void OoooO(CharSequence charSequence) {
        this.mInfo.setPackageName(charSequence);
    }

    public final void OoooO0(int i) {
        this.mInfo.setMaxTextLength(i);
    }

    public final void OoooO00(boolean z) {
        this.mInfo.setLongClickable(z);
    }

    public final void OoooO0O(int i) {
        this.mInfo.setMovementGranularities(i);
    }

    public final void OoooOO0(CharSequence charSequence) {
        this.mInfo.setPaneTitle(charSequence);
    }

    public final void OoooOOO(View view) {
        this.HISPj7KHQ7 = -1;
        this.mInfo.setParent(view);
    }

    public final void OoooOOo(boolean z) {
        this.mInfo.setPassword(z);
    }

    public final void OoooOo0(C9206OooO00o oooO00o) {
        this.mInfo.setRangeInfo((AccessibilityNodeInfo.RangeInfo) oooO00o.o0000OO0);
    }

    public final void OoooOoO(String str) {
        this.mInfo.getExtras().putCharSequence(ROLE_DESCRIPTION_KEY, str);
    }

    public final void OoooOoo(boolean z) {
        this.mInfo.setScreenReaderFocusable(z);
    }

    public final void Ooooo00(boolean z) {
        this.mInfo.setScrollable(z);
    }

    public final void Ooooo0o(boolean z) {
        this.mInfo.setSelected(z);
    }

    public final void OooooO0(boolean z) {
        this.mInfo.setShowingHintText(z);
    }

    public final void OooooOO(int i, View view) {
        this.mVirtualDescendantId = i;
        this.mInfo.setSource(view, i);
    }

    public final void OooooOo(View view) {
        this.mVirtualDescendantId = -1;
        this.mInfo.setSource(view);
    }

    public final void Oooooo(CharSequence charSequence) {
        this.mInfo.setText(charSequence);
    }

    public final void Oooooo0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            HISPj7KHQ7.OooO0O0(this.mInfo, charSequence);
        } else {
            this.mInfo.getExtras().putCharSequence(STATE_DESCRIPTION_KEY, charSequence);
        }
    }

    public final void OoooooO(int i, int i2) {
        this.mInfo.setTextSelection(i, i2);
    }

    public final void Ooooooo(View view) {
        this.mInfo.setTraversalAfter(view);
    }

    public final void OyIbF7L6XB(Rect rect) {
        this.mInfo.getBoundsInParent(rect);
    }

    public final boolean SJowARcXwM(int i) {
        Bundle extras = this.mInfo.getExtras();
        return extras != null && (extras.getInt(BOOLEAN_PROPERTY_KEY, 0) & i) == i;
    }

    public final void Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI) {
        this.mInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) bsUTWEAMAI.HISPj7KHQ7);
    }

    public final int cWbN6pumKk() {
        return this.mInfo.getActions();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.mInfo;
        if (accessibilityNodeInfo == null) {
            if (r7n8df4ovs.mInfo != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(r7n8df4ovs.mInfo)) {
            return false;
        }
        return this.mVirtualDescendantId == r7n8df4ovs.mVirtualDescendantId && this.HISPj7KHQ7 == r7n8df4ovs.HISPj7KHQ7;
    }

    public final void eyd3OXAZgV(int i, View view) {
        this.mInfo.addChild(view, i);
    }

    public final int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.mInfo;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public final void o000oOoO(int i, View view) {
        this.HISPj7KHQ7 = i;
        this.mInfo.setParent(view, i);
    }

    public final AccessibilityNodeInfo o00O0O() {
        return this.mInfo;
    }

    public final void o0OoOo0(String str) {
        this.mInfo.setViewIdResourceName(str);
    }

    public final void ooOO(boolean z) {
        this.mInfo.setVisibleToUser(z);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        OyIbF7L6XB(rect);
        sb.append("; boundsInParent: " + rect);
        OooO00o(rect);
        sb.append("; boundsInScreen: " + rect);
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            oOOO0O0O.Oooo000.HISPj7KHQ7.eyd3OXAZgV(this.mInfo, rect);
        } else {
            Rect rect2 = (Rect) this.mInfo.getExtras().getParcelable(BOUNDS_IN_WINDOW_KEY);
            if (rect2 != null) {
                rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        }
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(this.mInfo.getPackageName());
        sb.append("; className: ");
        sb.append(this.mInfo.getClassName());
        sb.append("; text: ");
        sb.append(OooO0oo());
        sb.append("; error: ");
        sb.append(this.mInfo.getError());
        sb.append("; maxTextLength: ");
        sb.append(this.mInfo.getMaxTextLength());
        sb.append("; stateDescription: ");
        sb.append(OooO0oO());
        sb.append("; contentDescription: ");
        sb.append(this.mInfo.getContentDescription());
        sb.append("; tooltipText: ");
        sb.append(this.mInfo.getTooltipText());
        sb.append("; viewIdResName: ");
        sb.append(this.mInfo.getViewIdResourceName());
        sb.append("; uniqueId: ");
        sb.append(i >= 33 ? OyIbF7L6XB.eyd3OXAZgV(this.mInfo) : this.mInfo.getExtras().getString(UNIQUE_ID_KEY));
        sb.append("; checkable: ");
        sb.append(this.mInfo.isCheckable());
        sb.append("; checked: ");
        sb.append(this.mInfo.isChecked());
        sb.append("; focusable: ");
        sb.append(this.mInfo.isFocusable());
        sb.append("; focused: ");
        sb.append(this.mInfo.isFocused());
        sb.append("; selected: ");
        sb.append(this.mInfo.isSelected());
        sb.append("; clickable: ");
        sb.append(this.mInfo.isClickable());
        sb.append("; longClickable: ");
        sb.append(this.mInfo.isLongClickable());
        sb.append("; contextClickable: ");
        sb.append(this.mInfo.isContextClickable());
        sb.append("; enabled: ");
        sb.append(this.mInfo.isEnabled());
        sb.append("; password: ");
        sb.append(this.mInfo.isPassword());
        sb.append("; scrollable: " + this.mInfo.isScrollable());
        sb.append("; containerTitle: ");
        sb.append(i >= 34 ? oOOO0O0O.Oooo000.HISPj7KHQ7.DxDJysLV5r(this.mInfo) : this.mInfo.getExtras().getCharSequence(CONTAINER_TITLE_KEY));
        sb.append("; granularScrollingSupported: ");
        sb.append(SJowARcXwM(BOOLEAN_PROPERTY_SUPPORTS_GRANULAR_SCROLLING));
        sb.append("; importantForAccessibility: ");
        sb.append(this.mInfo.isImportantForAccessibility());
        sb.append("; visible: ");
        sb.append(this.mInfo.isVisibleToUser());
        sb.append("; isTextSelectable: ");
        sb.append(i >= 33 ? OyIbF7L6XB.DxDJysLV5r(this.mInfo) : SJowARcXwM(8388608));
        sb.append("; accessibilityDataSensitive: ");
        sb.append(i >= 34 ? oOOO0O0O.Oooo000.HISPj7KHQ7.cWbN6pumKk(this.mInfo) : SJowARcXwM(64));
        sb.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.mInfo.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new BsUTWEAMAI(actionList.get(i2), 0, (String) null, (OooO0o) null, (Class) null));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) arrayList.get(i3);
            String R7N8DF4OVS = R7N8DF4OVS(bsUTWEAMAI.Wja3o2vx62());
            if (R7N8DF4OVS.equals("ACTION_UNKNOWN")) {
                Object obj = bsUTWEAMAI.HISPj7KHQ7;
                if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                    R7N8DF4OVS = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
                }
            }
            sb.append(R7N8DF4OVS);
            if (i3 != arrayList.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(d9.i.e);
        return sb.toString();
    }

    public R7N8DF4OVS(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.mInfo = accessibilityNodeInfo;
    }
}
