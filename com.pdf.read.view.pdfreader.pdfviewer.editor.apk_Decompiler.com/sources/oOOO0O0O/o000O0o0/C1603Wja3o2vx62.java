package oOOO0O0O.o000o0O0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o000o000.cWbN6pumKk;
import oOOO0O0O.o0OoOO0o.C5034DxDJysLV5r;

/* renamed from: oOOO0O0O.o000o0O0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C1603Wja3o2vx62 extends C1565Wja3o2vx62 {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final C1605eyd3OXAZgV NODE_ADAPTER = new C1303OooOO0o(14);
    private static final C1599DxDJysLV5r SPARSE_VALUES_ADAPTER = new C1303OooOO0o(15);
    public int HISPj7KHQ7 = Integer.MIN_VALUE;
    public int Wja3o2vx62 = Integer.MIN_VALUE;
    private final View mHost;
    private int mHoveredVirtualViewId = Integer.MIN_VALUE;
    private final AccessibilityManager mManager;
    private C1600HISPj7KHQ7 mNodeProvider;
    private final int[] mTempGlobalRect = new int[2];
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();

    public C1603Wja3o2vx62(View view) {
        if (view != null) {
            this.mHost = view;
            this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            int i = C1550OoooOo0.HISPj7KHQ7;
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: oOOO0O0O.o000o000.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: oOOO0O0O.o000o000.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v24, resolved type: oOOO0O0O.o000o000.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v25, resolved type: oOOO0O0O.o000o000.R7N8DF4OVS} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean BsUTWEAMAI(int r20, android.graphics.Rect r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0.DxDJysLV5r(r4)
            oOOO0O0O.OoooOo0.OooOOoo r5 = new oOOO0O0O.OoooOo0.OooOOoo
            r6 = 0
            r5.<init>(r6)
            r7 = r6
        L_0x0016:
            int r8 = r4.size()
            if (r7 >= r8) goto L_0x0039
            java.lang.Object r8 = r4.get(r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            oOOO0O0O.o000o000.R7N8DF4OVS r8 = r0.Wja3o2vx62(r8)
            java.lang.Object r9 = r4.get(r7)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r5.BsUTWEAMAI(r9, r8)
            int r7 = r7 + r3
            goto L_0x0016
        L_0x0039:
            int r4 = r0.Wja3o2vx62
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r8) goto L_0x0041
            r4 = 0
            goto L_0x0047
        L_0x0041:
            java.lang.Object r4 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r5, r4)
            oOOO0O0O.o000o000.R7N8DF4OVS r4 = (oOOO0O0O.o000o000.R7N8DF4OVS) r4
        L_0x0047:
            r9 = 2
            r10 = -1
            if (r1 == r3) goto L_0x014f
            if (r1 == r9) goto L_0x014f
            r9 = 130(0x82, float:1.82E-43)
            r11 = 66
            r12 = 33
            r13 = 17
            if (r1 == r13) goto L_0x0066
            if (r1 == r12) goto L_0x0066
            if (r1 == r11) goto L_0x0066
            if (r1 != r9) goto L_0x005e
            goto L_0x0066
        L_0x005e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1.<init>(r2)
            throw r1
        L_0x0066:
            android.graphics.Rect r14 = new android.graphics.Rect
            r14.<init>()
            int r15 = r0.Wja3o2vx62
            java.lang.String r7 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            if (r15 == r8) goto L_0x0079
            oOOO0O0O.o000o000.R7N8DF4OVS r2 = r0.R7N8DF4OVS(r15)
            r2.OyIbF7L6XB(r14)
            goto L_0x00a6
        L_0x0079:
            if (r2 == 0) goto L_0x007f
            r14.set(r2)
            goto L_0x00a6
        L_0x007f:
            android.view.View r2 = r0.mHost
            int r15 = r2.getWidth()
            int r2 = r2.getHeight()
            if (r1 == r13) goto L_0x00a3
            if (r1 == r12) goto L_0x009f
            if (r1 == r11) goto L_0x009b
            if (r1 != r9) goto L_0x0095
            r14.set(r6, r10, r15, r10)
            goto L_0x00a6
        L_0x0095:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r7)
            throw r1
        L_0x009b:
            r14.set(r10, r6, r10, r2)
            goto L_0x00a6
        L_0x009f:
            r14.set(r6, r2, r15, r2)
            goto L_0x00a6
        L_0x00a3:
            r14.set(r15, r6, r15, r2)
        L_0x00a6:
            oOOO0O0O.o000o0O0.DxDJysLV5r r2 = SPARSE_VALUES_ADAPTER
            oOOO0O0O.o000o0O0.eyd3OXAZgV r15 = NODE_ADAPTER
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>(r14)
            if (r1 == r13) goto L_0x00da
            if (r1 == r12) goto L_0x00d1
            if (r1 == r11) goto L_0x00c7
            if (r1 != r9) goto L_0x00c1
            int r7 = r14.height()
            int r7 = r7 + r3
            int r7 = -r7
            r8.offset(r6, r7)
            goto L_0x00e2
        L_0x00c1:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r7)
            throw r1
        L_0x00c7:
            int r7 = r14.width()
            int r7 = r7 + r3
            int r7 = -r7
            r8.offset(r7, r6)
            goto L_0x00e2
        L_0x00d1:
            int r7 = r14.height()
            int r7 = r7 + r3
            r8.offset(r6, r7)
            goto L_0x00e2
        L_0x00da:
            int r7 = r14.width()
            int r7 = r7 + r3
            r8.offset(r7, r6)
        L_0x00e2:
            oOOO0O0O.o0000o0O.OooOO0o r2 = (oOOO0O0O.o0000o0O.C1303OooOO0o) r2
            r2.getClass()
            int r2 = r5.cWbN6pumKk()
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r9 = r6
            r16 = 0
        L_0x00f3:
            if (r9 >= r2) goto L_0x014b
            java.lang.Object r11 = r5.SJowARcXwM(r9)
            oOOO0O0O.o000o000.R7N8DF4OVS r11 = (oOOO0O0O.o000o000.R7N8DF4OVS) r11
            if (r11 != r4) goto L_0x00fe
            goto L_0x0149
        L_0x00fe:
            r12 = r15
            oOOO0O0O.o0000o0O.OooOO0o r12 = (oOOO0O0O.o0000o0O.C1303OooOO0o) r12
            r12.getClass()
            r11.OyIbF7L6XB(r7)
            boolean r12 = oOOO0O0O.o00oo000.OooO0O0.OooOOOo(r14, r7, r1)
            if (r12 != 0) goto L_0x010e
            goto L_0x0149
        L_0x010e:
            boolean r12 = oOOO0O0O.o00oo000.OooO0O0.OooOOOo(r14, r8, r1)
            if (r12 != 0) goto L_0x0115
            goto L_0x0144
        L_0x0115:
            boolean r12 = oOOO0O0O.o00oo000.OooO0O0.OooO0O0(r1, r14, r7, r8)
            if (r12 == 0) goto L_0x011c
            goto L_0x0144
        L_0x011c:
            boolean r12 = oOOO0O0O.o00oo000.OooO0O0.OooO0O0(r1, r14, r8, r7)
            if (r12 == 0) goto L_0x0123
            goto L_0x0149
        L_0x0123:
            int r12 = oOOO0O0O.o00oo000.OooO0O0.OooOOo(r14, r7, r1)
            int r13 = oOOO0O0O.o00oo000.OooO0O0.OooOo00(r14, r7, r1)
            int r17 = r12 * 13
            int r17 = r17 * r12
            int r13 = r13 * r13
            int r13 = r13 + r17
            int r12 = oOOO0O0O.o00oo000.OooO0O0.OooOOo(r14, r8, r1)
            int r17 = oOOO0O0O.o00oo000.OooO0O0.OooOo00(r14, r8, r1)
            int r18 = r12 * 13
            int r18 = r18 * r12
            int r17 = r17 * r17
            int r12 = r17 + r18
            if (r13 >= r12) goto L_0x0149
        L_0x0144:
            r8.set(r7)
            r16 = r11
        L_0x0149:
            int r9 = r9 + r3
            goto L_0x00f3
        L_0x014b:
            r1 = r16
            goto L_0x01bd
        L_0x014f:
            android.view.View r2 = r0.mHost
            int r7 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r2 = r2.getLayoutDirection()
            if (r2 != r3) goto L_0x015b
            r2 = r3
            goto L_0x015c
        L_0x015b:
            r2 = r6
        L_0x015c:
            oOOO0O0O.o000o0O0.DxDJysLV5r r7 = SPARSE_VALUES_ADAPTER
            oOOO0O0O.o000o0O0.eyd3OXAZgV r8 = NODE_ADAPTER
            oOOO0O0O.o0000o0O.OooOO0o r7 = (oOOO0O0O.o0000o0O.C1303OooOO0o) r7
            r7.getClass()
            int r7 = r5.cWbN6pumKk()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>(r7)
            r12 = r6
        L_0x016f:
            if (r12 >= r7) goto L_0x017c
            java.lang.Object r13 = r5.SJowARcXwM(r12)
            oOOO0O0O.o000o000.R7N8DF4OVS r13 = (oOOO0O0O.o000o000.R7N8DF4OVS) r13
            r11.add(r13)
            int r12 = r12 + r3
            goto L_0x016f
        L_0x017c:
            oOOO0O0O.o000o0O0.BsUTWEAMAI r7 = new oOOO0O0O.o000o0O0.BsUTWEAMAI
            r7.<init>(r2, r8)
            java.util.Collections.sort(r11, r7)
            if (r1 == r3) goto L_0x01a6
            if (r1 != r9) goto L_0x019e
            int r1 = r11.size()
            if (r4 != 0) goto L_0x0190
            r2 = r10
            goto L_0x0194
        L_0x0190:
            int r2 = r11.lastIndexOf(r4)
        L_0x0194:
            int r2 = r2 + r3
            if (r2 >= r1) goto L_0x019c
            java.lang.Object r7 = r11.get(r2)
            goto L_0x01b8
        L_0x019c:
            r7 = 0
            goto L_0x01b8
        L_0x019e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}."
            r1.<init>(r2)
            throw r1
        L_0x01a6:
            int r1 = r11.size()
            if (r4 != 0) goto L_0x01ad
            goto L_0x01b1
        L_0x01ad:
            int r1 = r11.indexOf(r4)
        L_0x01b1:
            int r1 = r1 - r3
            if (r1 < 0) goto L_0x019c
            java.lang.Object r7 = r11.get(r1)
        L_0x01b8:
            r16 = r7
            oOOO0O0O.o000o000.R7N8DF4OVS r16 = (oOOO0O0O.o000o000.R7N8DF4OVS) r16
            goto L_0x014b
        L_0x01bd:
            if (r1 != 0) goto L_0x01c2
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x01db
        L_0x01c2:
            boolean r2 = r5.o0000OO0
            if (r2 == 0) goto L_0x01c9
            oOOO0O0O.OoooOo0.C0791OooOo00.HISPj7KHQ7(r5)
        L_0x01c9:
            int r2 = r5.o0000OOo
        L_0x01cb:
            if (r6 >= r2) goto L_0x01d7
            java.lang.Object[] r4 = r5.o0000OOO
            r4 = r4[r6]
            if (r4 != r1) goto L_0x01d5
            r10 = r6
            goto L_0x01d7
        L_0x01d5:
            int r6 = r6 + r3
            goto L_0x01cb
        L_0x01d7:
            int r8 = r5.DxDJysLV5r(r10)
        L_0x01db:
            boolean r1 = r0.OyIbF7L6XB(r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000o0O0.C1603Wja3o2vx62.BsUTWEAMAI(int, android.graphics.Rect):boolean");
    }

    public abstract void DxDJysLV5r(ArrayList arrayList);

    public final boolean HISPj7KHQ7(int i) {
        if (this.Wja3o2vx62 != i) {
            return false;
        }
        this.Wja3o2vx62 = Integer.MIN_VALUE;
        C5034DxDJysLV5r dxDJysLV5r = (C5034DxDJysLV5r) this;
        if (i == 1) {
            Chip chip = dxDJysLV5r.eyd3OXAZgV;
            chip.closeIconFocused = false;
            chip.refreshDrawableState();
        }
        OooO00o(i, 8);
        return true;
    }

    public final void OooO00o(int i, int i2) {
        ViewParent parent;
        AccessibilityEvent accessibilityEvent;
        if (i != Integer.MIN_VALUE && this.mManager.isEnabled() && (parent = this.mHost.getParent()) != null) {
            if (i != -1) {
                accessibilityEvent = AccessibilityEvent.obtain(i2);
                R7N8DF4OVS R7N8DF4OVS = R7N8DF4OVS(i);
                accessibilityEvent.getText().add(R7N8DF4OVS.OooO0oo());
                accessibilityEvent.setContentDescription(R7N8DF4OVS.OooO0Oo());
                accessibilityEvent.setScrollable(R7N8DF4OVS.OooOOOO());
                accessibilityEvent.setPassword(R7N8DF4OVS.OooOOO());
                accessibilityEvent.setEnabled(R7N8DF4OVS.OooOO0O());
                accessibilityEvent.setChecked(R7N8DF4OVS.OooOO0());
                if (!accessibilityEvent.getText().isEmpty() || accessibilityEvent.getContentDescription() != null) {
                    accessibilityEvent.setClassName(R7N8DF4OVS.OooO0OO());
                    accessibilityEvent.setSource(this.mHost, i);
                    accessibilityEvent.setPackageName(this.mHost.getContext().getPackageName());
                } else {
                    throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
                }
            } else {
                accessibilityEvent = AccessibilityEvent.obtain(i2);
                this.mHost.onInitializeAccessibilityEvent(accessibilityEvent);
            }
            parent.requestSendAccessibilityEvent(this.mHost, accessibilityEvent);
        }
    }

    public final boolean OyIbF7L6XB(int i) {
        int i2;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i2 = this.Wja3o2vx62) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            HISPj7KHQ7(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.Wja3o2vx62 = i;
        C5034DxDJysLV5r dxDJysLV5r = (C5034DxDJysLV5r) this;
        if (i == 1) {
            Chip chip = dxDJysLV5r.eyd3OXAZgV;
            chip.closeIconFocused = true;
            chip.refreshDrawableState();
        }
        OooO00o(i, 8);
        return true;
    }

    public final R7N8DF4OVS R7N8DF4OVS(int i) {
        if (i != -1) {
            return Wja3o2vx62(i);
        }
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(AccessibilityNodeInfo.obtain(this.mHost));
        View view = this.mHost;
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        view.onInitializeAccessibilityNodeInfo(r7n8df4ovs.o00O0O());
        ArrayList arrayList = new ArrayList();
        DxDJysLV5r(arrayList);
        if (r7n8df4ovs.OooO0O0() <= 0 || arrayList.size() <= 0) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                r7n8df4ovs.eyd3OXAZgV(((Integer) arrayList.get(i3)).intValue(), this.mHost);
            }
            return r7n8df4ovs;
        }
        throw new RuntimeException("Views cannot have both real and virtual children");
    }

    public final boolean SJowARcXwM(int i, int i2, Bundle bundle) {
        int i3;
        if (i != -1) {
            boolean z = true;
            if (i2 == 1) {
                return OyIbF7L6XB(i);
            }
            if (i2 == 2) {
                return HISPj7KHQ7(i);
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    C5034DxDJysLV5r dxDJysLV5r = (C5034DxDJysLV5r) this;
                    if (i2 != 16) {
                        return false;
                    }
                    Chip chip = dxDJysLV5r.eyd3OXAZgV;
                    if (i == 0) {
                        return chip.performClick();
                    }
                    if (i == 1) {
                        return chip.OooO0Oo();
                    }
                    return false;
                } else if (this.HISPj7KHQ7 == i) {
                    this.HISPj7KHQ7 = Integer.MIN_VALUE;
                    this.mHost.invalidate();
                    OooO00o(i, 65536);
                    return z;
                }
            } else if (this.mManager.isEnabled() && this.mManager.isTouchExplorationEnabled() && (i3 = this.HISPj7KHQ7) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    this.HISPj7KHQ7 = Integer.MIN_VALUE;
                    this.mHost.invalidate();
                    OooO00o(i3, 65536);
                }
                this.HISPj7KHQ7 = i;
                this.mHost.invalidate();
                OooO00o(i, 32768);
                return z;
            }
            z = false;
            return z;
        }
        View view = this.mHost;
        int i4 = C1550OoooOo0.HISPj7KHQ7;
        return view.performAccessibilityAction(i2, bundle);
    }

    public final R7N8DF4OVS Wja3o2vx62(int i) {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(AccessibilityNodeInfo.obtain());
        r7n8df4ovs.Oooo0(true);
        r7n8df4ovs.Oooo0OO(true);
        r7n8df4ovs.OooOoOO(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        r7n8df4ovs.OooOo0o(rect);
        r7n8df4ovs.OooOo(rect);
        r7n8df4ovs.OoooOOO(this.mHost);
        cWbN6pumKk(i, r7n8df4ovs);
        if (r7n8df4ovs.OooO0oo() == null && r7n8df4ovs.OooO0Oo() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        r7n8df4ovs.OyIbF7L6XB(this.mTempParentRect);
        if (!this.mTempParentRect.equals(rect)) {
            int cWbN6pumKk = r7n8df4ovs.cWbN6pumKk();
            if ((cWbN6pumKk & 64) != 0) {
                throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            } else if ((cWbN6pumKk & 128) == 0) {
                r7n8df4ovs.OoooO(this.mHost.getContext().getPackageName());
                r7n8df4ovs.OooooOO(i, this.mHost);
                if (this.HISPj7KHQ7 == i) {
                    r7n8df4ovs.OooOo0O(true);
                    r7n8df4ovs.HISPj7KHQ7(128);
                } else {
                    r7n8df4ovs.OooOo0O(false);
                    r7n8df4ovs.HISPj7KHQ7(64);
                }
                boolean z = this.Wja3o2vx62 == i;
                if (z) {
                    r7n8df4ovs.HISPj7KHQ7(2);
                } else if (r7n8df4ovs.OooOO0o()) {
                    r7n8df4ovs.HISPj7KHQ7(1);
                }
                r7n8df4ovs.Oooo0o0(z);
                this.mHost.getLocationOnScreen(this.mTempGlobalRect);
                r7n8df4ovs.OooO00o(this.mTempScreenRect);
                if (this.mTempScreenRect.equals(rect)) {
                    r7n8df4ovs.OyIbF7L6XB(this.mTempScreenRect);
                    if (r7n8df4ovs.HISPj7KHQ7 != -1) {
                        R7N8DF4OVS r7n8df4ovs2 = new R7N8DF4OVS(AccessibilityNodeInfo.obtain());
                        for (int i2 = r7n8df4ovs.HISPj7KHQ7; i2 != -1; i2 = r7n8df4ovs2.HISPj7KHQ7) {
                            r7n8df4ovs2.o000oOoO(-1, this.mHost);
                            r7n8df4ovs2.OooOo0o(INVALID_PARENT_BOUNDS);
                            cWbN6pumKk(i2, r7n8df4ovs2);
                            r7n8df4ovs2.OyIbF7L6XB(this.mTempParentRect);
                            Rect rect2 = this.mTempScreenRect;
                            Rect rect3 = this.mTempParentRect;
                            rect2.offset(rect3.left, rect3.top);
                        }
                    }
                    this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
                }
                if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
                    this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
                    if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                        r7n8df4ovs.OooOo(this.mTempScreenRect);
                        Rect rect4 = this.mTempScreenRect;
                        if (rect4 != null && !rect4.isEmpty() && this.mHost.getWindowVisibility() == 0) {
                            ViewParent parent = this.mHost.getParent();
                            while (true) {
                                if (parent instanceof View) {
                                    View view = (View) parent;
                                    if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                        break;
                                    }
                                    parent = view.getParent();
                                } else if (parent != null) {
                                    r7n8df4ovs.ooOO(true);
                                }
                            }
                        }
                    }
                }
                return r7n8df4ovs;
            } else {
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
        } else {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
    }

    public abstract void cWbN6pumKk(int i, R7N8DF4OVS r7n8df4ovs);

    public final boolean eyd3OXAZgV(MotionEvent motionEvent) {
        int i;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i2 = Chip.o0000OO0;
            Chip chip = ((C5034DxDJysLV5r) this).eyd3OXAZgV;
            int i3 = (!chip.OyIbF7L6XB() || !chip.getCloseIconTouchBounds().contains(x, y)) ? 0 : 1;
            int i4 = this.mHoveredVirtualViewId;
            if (i4 != i3) {
                this.mHoveredVirtualViewId = i3;
                OooO00o(i3, 128);
                OooO00o(i4, 256);
            }
            return i3 != Integer.MIN_VALUE;
        } else if (action != 10 || (i = this.mHoveredVirtualViewId) == Integer.MIN_VALUE) {
            return false;
        } else {
            if (i != Integer.MIN_VALUE) {
                this.mHoveredVirtualViewId = Integer.MIN_VALUE;
                OooO00o(i, 256);
            }
            return true;
        }
    }

    public final cWbN6pumKk getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new C1600HISPj7KHQ7(this);
        }
        return this.mNodeProvider;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        Chip chip = ((C5034DxDJysLV5r) this).eyd3OXAZgV;
        r7n8df4ovs.OooOoO0(chip.OooO00o());
        r7n8df4ovs.OooOoo0(chip.isClickable());
        r7n8df4ovs.OooOoOO(chip.getAccessibilityClassName());
        r7n8df4ovs.Oooooo(chip.getText());
    }
}
