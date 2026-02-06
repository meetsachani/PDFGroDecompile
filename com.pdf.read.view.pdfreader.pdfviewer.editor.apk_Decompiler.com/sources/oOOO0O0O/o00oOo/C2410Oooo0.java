package oOOO0O0O.o00OoO;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.C0369OooO0o0;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o000Oooo.OooOO0;
import oOOO0O0O.o0oOoo0O.C6424Wja3o2vx62;

/* renamed from: oOOO0O0O.o00OoO.Oooo0  reason: case insensitive filesystem */
public final class C2410Oooo0 extends C2432OooooO0 implements C2437OoooooO {
    private static final int ACTION_MODE_IDLE_MASK = 255;
    private static final int ACTIVE_POINTER_ID_NONE = -1;
    private static final boolean DEBUG = false;
    private static final int PIXELS_PER_SECOND = 1000;
    private static final String TAG = "ItemTouchHelper";
    public float BsUTWEAMAI;
    public float DxDJysLV5r;
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    public final ArrayList OooO00o = new ArrayList();
    public RecyclerView OooO0O0;
    public final C0404OooO0Oo OooO0OO = new C0404OooO0Oo((Object) this, 19);
    public VelocityTracker OooO0Oo;
    public OooOO0 OooO0o;
    public View OooO0o0 = null;
    public int OyIbF7L6XB;
    public float R7N8DF4OVS;
    public final C2408OooOooo SJowARcXwM;
    public C0372OooOO0o Wja3o2vx62 = null;
    public int cWbN6pumKk = -1;
    public float eyd3OXAZgV;
    private int mActionState = 0;
    private C2428OoooOoO mChildDrawingOrderCallback;
    private List<Integer> mDistances;
    private long mDragScrollStartTimeInMs;
    private C2411Oooo000 mItemTouchHelperGestureListener;
    private float mMaxSwipeVelocity;
    private final o0OoOo0 mOnItemTouchListener = new C2405OooOoo(this, 0);
    private float mSelectedStartX;
    private float mSelectedStartY;
    private int mSlop;
    private List<C0372OooOO0o> mSwapTargets;
    private float mSwipeEscapeVelocity;
    private final float[] mTmpPosition = new float[2];
    private Rect mTmpRect;

    public C2410Oooo0(C6424Wja3o2vx62 wja3o2vx62) {
        this.SJowARcXwM = wja3o2vx62;
    }

    public static boolean OooO0Oo(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    public final void DxDJysLV5r(View view) {
    }

    public final void OooO(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.eyd3OXAZgV;
        this.BsUTWEAMAI = f;
        this.R7N8DF4OVS = y - this.DxDJysLV5r;
        if ((i & 4) == 0) {
            this.BsUTWEAMAI = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.BsUTWEAMAI = Math.min(0.0f, this.BsUTWEAMAI);
        }
        if ((i & 1) == 0) {
            this.R7N8DF4OVS = Math.max(0.0f, this.R7N8DF4OVS);
        }
        if ((i & 2) == 0) {
            this.R7N8DF4OVS = Math.min(0.0f, this.R7N8DF4OVS);
        }
    }

    public final void OooO00o(C0372OooOO0o oooOO0o, boolean z) {
        ArrayList arrayList = this.OooO00o;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2412Oooo00O oooo00O = (C2412Oooo00O) arrayList.get(size);
            if (oooo00O.o0000Oo0 == oooOO0o) {
                oooo00O.o0000o |= z;
                if (!oooo00O.o0000oO0) {
                    oooo00O.o0000OoO.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View OooO0O0(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        C0372OooOO0o oooOO0o = this.Wja3o2vx62;
        if (oooOO0o != null) {
            View view = oooOO0o.itemView;
            if (OooO0Oo(view, x, y, this.mSelectedStartX + this.BsUTWEAMAI, this.mSelectedStartY + this.R7N8DF4OVS)) {
                return view;
            }
        }
        ArrayList arrayList = this.OooO00o;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2412Oooo00O oooo00O = (C2412Oooo00O) arrayList.get(size);
            View view2 = oooo00O.o0000Oo0.itemView;
            if (OooO0Oo(view2, x, y, oooo00O.o0000o0O, oooo00O.o0000o0o)) {
                return view2;
            }
        }
        return this.OooO0O0.findChildViewUnder(x, y);
    }

    public final void OooO0OO(float[] fArr) {
        if ((this.OyIbF7L6XB & 12) != 0) {
            fArr[0] = (this.mSelectedStartX + this.BsUTWEAMAI) - ((float) this.Wja3o2vx62.itemView.getLeft());
        } else {
            fArr[0] = this.Wja3o2vx62.itemView.getTranslationX();
        }
        if ((this.OyIbF7L6XB & 3) != 0) {
            fArr[1] = (this.mSelectedStartY + this.R7N8DF4OVS) - ((float) this.Wja3o2vx62.itemView.getTop());
        } else {
            fArr[1] = this.Wja3o2vx62.itemView.getTranslationY();
        }
    }

    public final void OooO0o(View view) {
        if (view == this.OooO0o0) {
            this.OooO0o0 = null;
            if (this.mChildDrawingOrderCallback != null) {
                this.OooO0O0.setChildDrawingOrderCallback((C2428OoooOoO) null);
            }
        }
    }

    public final void OooO0o0(C0372OooOO0o oooOO0o) {
        int i;
        List<C0372OooOO0o> list;
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        int i2;
        int i3;
        int i4;
        char c;
        C0372OooOO0o oooOO0o2 = oooOO0o;
        if (!this.OooO0O0.isLayoutRequested() && this.mActionState == 2) {
            C2408OooOooo oooOooo = this.SJowARcXwM;
            oooOooo.getClass();
            int i5 = (int) (this.mSelectedStartX + this.BsUTWEAMAI);
            int i6 = (int) (this.mSelectedStartY + this.R7N8DF4OVS);
            if (((float) Math.abs(i6 - oooOO0o2.itemView.getTop())) >= ((float) oooOO0o2.itemView.getHeight()) * 0.5f || ((float) Math.abs(i5 - oooOO0o2.itemView.getLeft())) >= ((float) oooOO0o2.itemView.getWidth()) * 0.5f) {
                List<C0372OooOO0o> list2 = this.mSwapTargets;
                if (list2 == null) {
                    this.mSwapTargets = new ArrayList();
                    this.mDistances = new ArrayList();
                } else {
                    list2.clear();
                    this.mDistances.clear();
                }
                int round = Math.round(this.mSelectedStartX + this.BsUTWEAMAI);
                int round2 = Math.round(this.mSelectedStartY + this.R7N8DF4OVS);
                int width = oooOO0o2.itemView.getWidth() + round;
                int height = oooOO0o2.itemView.getHeight() + round2;
                int i7 = (round + width) / 2;
                int i8 = (round2 + height) / 2;
                C0369OooO0o0 layoutManager = this.OooO0O0.getLayoutManager();
                int childCount = layoutManager.getChildCount();
                int i9 = 0;
                while (i9 < childCount) {
                    View childAt = layoutManager.getChildAt(i9);
                    if (childAt != oooOO0o2.itemView && childAt.getBottom() >= round2 && childAt.getTop() <= height && childAt.getRight() >= round && childAt.getLeft() <= width) {
                        C0372OooOO0o childViewHolder = this.OooO0O0.getChildViewHolder(childAt);
                        c = 2;
                        int abs5 = Math.abs(i7 - ((childAt.getRight() + childAt.getLeft()) / 2));
                        int abs6 = Math.abs(i8 - ((childAt.getBottom() + childAt.getTop()) / 2));
                        int i10 = (abs6 * abs6) + (abs5 * abs5);
                        i4 = round;
                        int size = this.mSwapTargets.size();
                        i3 = round2;
                        i2 = width;
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < size) {
                            int i13 = size;
                            if (i10 <= this.mDistances.get(i11).intValue()) {
                                break;
                            }
                            i12++;
                            i11++;
                            size = i13;
                        }
                        this.mSwapTargets.add(i12, childViewHolder);
                        this.mDistances.add(i12, Integer.valueOf(i10));
                    } else {
                        i4 = round;
                        i3 = round2;
                        i2 = width;
                        c = 2;
                    }
                    i9++;
                    char c2 = c;
                    round = i4;
                    round2 = i3;
                    width = i2;
                }
                List<C0372OooOO0o> list3 = this.mSwapTargets;
                if (list3.size() != 0) {
                    int width2 = oooOO0o2.itemView.getWidth() + i5;
                    int height2 = oooOO0o2.itemView.getHeight() + i6;
                    int left2 = i5 - oooOO0o2.itemView.getLeft();
                    int top2 = i6 - oooOO0o2.itemView.getTop();
                    int size2 = list3.size();
                    C0372OooOO0o oooOO0o3 = null;
                    int i14 = -1;
                    int i15 = 0;
                    while (i15 < size2) {
                        C0372OooOO0o oooOO0o4 = list3.get(i15);
                        if (left2 <= 0 || (right = oooOO0o4.itemView.getRight() - width2) >= 0) {
                            list = list3;
                            i = width2;
                        } else {
                            list = list3;
                            i = width2;
                            if (oooOO0o4.itemView.getRight() > oooOO0o2.itemView.getRight() && (abs4 = Math.abs(right)) > i14) {
                                i14 = abs4;
                                oooOO0o3 = oooOO0o4;
                            }
                        }
                        if (left2 < 0 && (left = oooOO0o4.itemView.getLeft() - i5) > 0 && oooOO0o4.itemView.getLeft() < oooOO0o2.itemView.getLeft() && (abs3 = Math.abs(left)) > i14) {
                            i14 = abs3;
                            oooOO0o3 = oooOO0o4;
                        }
                        if (top2 < 0 && (top = oooOO0o4.itemView.getTop() - i6) > 0 && oooOO0o4.itemView.getTop() < oooOO0o2.itemView.getTop() && (abs2 = Math.abs(top)) > i14) {
                            i14 = abs2;
                            oooOO0o3 = oooOO0o4;
                        }
                        if (top2 > 0 && (bottom = oooOO0o4.itemView.getBottom() - height2) < 0 && oooOO0o4.itemView.getBottom() > oooOO0o2.itemView.getBottom() && (abs = Math.abs(bottom)) > i14) {
                            i14 = abs;
                            oooOO0o3 = oooOO0o4;
                        }
                        i15++;
                        list3 = list;
                        width2 = i;
                    }
                    if (oooOO0o3 == null) {
                        this.mSwapTargets.clear();
                        this.mDistances.clear();
                        return;
                    }
                    int absoluteAdapterPosition = oooOO0o3.getAbsoluteAdapterPosition();
                    oooOO0o.getAbsoluteAdapterPosition();
                    if (oooOooo.cWbN6pumKk(this.OooO0O0, oooOO0o2, oooOO0o3)) {
                        RecyclerView recyclerView = this.OooO0O0;
                        C0369OooO0o0 layoutManager2 = recyclerView.getLayoutManager();
                        if (layoutManager2 instanceof C2413Oooo00o) {
                            ((C2413Oooo00o) layoutManager2).prepareForDrop(oooOO0o2.itemView, oooOO0o3.itemView, i5, i6);
                            return;
                        }
                        if (layoutManager2.canScrollHorizontally()) {
                            if (layoutManager2.getDecoratedLeft(oooOO0o3.itemView) <= recyclerView.getPaddingLeft()) {
                                recyclerView.scrollToPosition(absoluteAdapterPosition);
                            }
                            if (layoutManager2.getDecoratedRight(oooOO0o3.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                                recyclerView.scrollToPosition(absoluteAdapterPosition);
                            }
                        }
                        if (layoutManager2.canScrollVertically()) {
                            if (layoutManager2.getDecoratedTop(oooOO0o3.itemView) <= recyclerView.getPaddingTop()) {
                                recyclerView.scrollToPosition(absoluteAdapterPosition);
                            }
                            if (layoutManager2.getDecoratedBottom(oooOO0o3.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                                recyclerView.scrollToPosition(absoluteAdapterPosition);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0102  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0oO() {
        /*
            r15 = this;
            androidx.recyclerview.widget.OooOO0o r0 = r15.Wja3o2vx62
            r1 = 0
            r2 = -9223372036854775808
            if (r0 != 0) goto L_0x000a
            r15.mDragScrollStartTimeInMs = r2
            return r1
        L_0x000a:
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r15.mDragScrollStartTimeInMs
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0017
            r6 = 0
            goto L_0x0019
        L_0x0017:
            long r6 = r4 - r6
        L_0x0019:
            androidx.recyclerview.widget.RecyclerView r0 = r15.OooO0O0
            androidx.recyclerview.widget.OooO0o0 r0 = r0.getLayoutManager()
            android.graphics.Rect r8 = r15.mTmpRect
            if (r8 != 0) goto L_0x002a
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r15.mTmpRect = r8
        L_0x002a:
            androidx.recyclerview.widget.OooOO0o r8 = r15.Wja3o2vx62
            android.view.View r8 = r8.itemView
            android.graphics.Rect r9 = r15.mTmpRect
            r0.calculateItemDecorationsForChild(r8, r9)
            boolean r8 = r0.canScrollHorizontally()
            r9 = 0
            if (r8 == 0) goto L_0x007a
            float r8 = r15.mSelectedStartX
            float r10 = r15.BsUTWEAMAI
            float r8 = r8 + r10
            int r8 = (int) r8
            android.graphics.Rect r10 = r15.mTmpRect
            int r10 = r10.left
            int r10 = r8 - r10
            androidx.recyclerview.widget.RecyclerView r11 = r15.OooO0O0
            int r11 = r11.getPaddingLeft()
            int r10 = r10 - r11
            float r11 = r15.BsUTWEAMAI
            int r12 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r12 >= 0) goto L_0x0057
            if (r10 >= 0) goto L_0x0057
        L_0x0055:
            r11 = r10
            goto L_0x007b
        L_0x0057:
            int r10 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r10 <= 0) goto L_0x007a
            androidx.recyclerview.widget.OooOO0o r10 = r15.Wja3o2vx62
            android.view.View r10 = r10.itemView
            int r10 = r10.getWidth()
            int r10 = r10 + r8
            android.graphics.Rect r8 = r15.mTmpRect
            int r8 = r8.right
            int r10 = r10 + r8
            androidx.recyclerview.widget.RecyclerView r8 = r15.OooO0O0
            int r8 = r8.getWidth()
            androidx.recyclerview.widget.RecyclerView r11 = r15.OooO0O0
            int r11 = r11.getPaddingRight()
            int r8 = r8 - r11
            int r10 = r10 - r8
            if (r10 <= 0) goto L_0x007a
            goto L_0x0055
        L_0x007a:
            r11 = r1
        L_0x007b:
            boolean r0 = r0.canScrollVertically()
            if (r0 == 0) goto L_0x00c1
            float r0 = r15.mSelectedStartY
            float r8 = r15.R7N8DF4OVS
            float r0 = r0 + r8
            int r0 = (int) r0
            android.graphics.Rect r8 = r15.mTmpRect
            int r8 = r8.top
            int r8 = r0 - r8
            androidx.recyclerview.widget.RecyclerView r10 = r15.OooO0O0
            int r10 = r10.getPaddingTop()
            int r8 = r8 - r10
            float r10 = r15.R7N8DF4OVS
            int r12 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r12 >= 0) goto L_0x009e
            if (r8 >= 0) goto L_0x009e
        L_0x009c:
            r0 = r8
            goto L_0x00c2
        L_0x009e:
            int r8 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r8 <= 0) goto L_0x00c1
            androidx.recyclerview.widget.OooOO0o r8 = r15.Wja3o2vx62
            android.view.View r8 = r8.itemView
            int r8 = r8.getHeight()
            int r8 = r8 + r0
            android.graphics.Rect r0 = r15.mTmpRect
            int r0 = r0.bottom
            int r8 = r8 + r0
            androidx.recyclerview.widget.RecyclerView r0 = r15.OooO0O0
            int r0 = r0.getHeight()
            androidx.recyclerview.widget.RecyclerView r9 = r15.OooO0O0
            int r9 = r9.getPaddingBottom()
            int r0 = r0 - r9
            int r8 = r8 - r0
            if (r8 <= 0) goto L_0x00c1
            goto L_0x009c
        L_0x00c1:
            r0 = r1
        L_0x00c2:
            if (r11 == 0) goto L_0x00da
            androidx.recyclerview.widget.RecyclerView r9 = r15.OooO0O0
            androidx.recyclerview.widget.OooOO0o r8 = r15.Wja3o2vx62
            android.view.View r8 = r8.itemView
            int r10 = r8.getWidth()
            androidx.recyclerview.widget.RecyclerView r8 = r15.OooO0O0
            r8.getWidth()
            oOOO0O0O.o00OoO.OooOooo r8 = r15.SJowARcXwM
            r12 = r6
            int r11 = r8.BsUTWEAMAI(r9, r10, r11, r12)
        L_0x00da:
            r14 = r11
            if (r0 == 0) goto L_0x00f4
            androidx.recyclerview.widget.RecyclerView r9 = r15.OooO0O0
            androidx.recyclerview.widget.OooOO0o r8 = r15.Wja3o2vx62
            android.view.View r8 = r8.itemView
            int r10 = r8.getHeight()
            androidx.recyclerview.widget.RecyclerView r8 = r15.OooO0O0
            r8.getHeight()
            oOOO0O0O.o00OoO.OooOooo r8 = r15.SJowARcXwM
            r11 = r0
            r12 = r6
            int r0 = r8.BsUTWEAMAI(r9, r10, r11, r12)
        L_0x00f4:
            if (r14 != 0) goto L_0x00fc
            if (r0 == 0) goto L_0x00f9
            goto L_0x00fc
        L_0x00f9:
            r15.mDragScrollStartTimeInMs = r2
            return r1
        L_0x00fc:
            long r6 = r15.mDragScrollStartTimeInMs
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x0104
            r15.mDragScrollStartTimeInMs = r4
        L_0x0104:
            androidx.recyclerview.widget.RecyclerView r1 = r15.OooO0O0
            r1.scrollBy(r14, r0)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO.C2410Oooo0.OooO0oO():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0095, code lost:
        if (r2 > 0) goto L_0x00b2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oo(androidx.recyclerview.widget.C0372OooOO0o r24, int r25) {
        /*
            r23 = this;
            r11 = r23
            r12 = r24
            r13 = r25
            r14 = 8
            androidx.recyclerview.widget.OooOO0o r0 = r11.Wja3o2vx62
            if (r12 != r0) goto L_0x0011
            int r0 = r11.mActionState
            if (r13 != r0) goto L_0x0011
            return
        L_0x0011:
            r0 = -9223372036854775808
            r11.mDragScrollStartTimeInMs = r0
            int r4 = r11.mActionState
            r15 = 1
            r11.OooO00o(r12, r15)
            r11.mActionState = r13
            r10 = 2
            if (r13 != r10) goto L_0x002f
            if (r12 == 0) goto L_0x0027
            android.view.View r0 = r12.itemView
            r11.OooO0o0 = r0
            goto L_0x002f
        L_0x0027:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Must pass a ViewHolder when dragging"
            r0.<init>(r1)
            throw r0
        L_0x002f:
            int r0 = r13 * 8
            int r0 = r0 + r14
            int r0 = r15 << r0
            int r16 = r0 + -1
            androidx.recyclerview.widget.OooOO0o r9 = r11.Wja3o2vx62
            oOOO0O0O.o00OoO.OooOooo r8 = r11.SJowARcXwM
            r7 = 0
            if (r9 == 0) goto L_0x017a
            android.view.View r0 = r9.itemView
            android.view.ViewParent r0 = r0.getParent()
            r6 = 0
            if (r0 == 0) goto L_0x0166
            if (r4 != r10) goto L_0x004b
            r5 = r7
            goto L_0x00b3
        L_0x004b:
            int r0 = r11.mActionState
            if (r0 != r10) goto L_0x0051
        L_0x004f:
            r2 = r7
            goto L_0x00b2
        L_0x0051:
            androidx.recyclerview.widget.RecyclerView r0 = r11.OooO0O0
            int r0 = r8.DxDJysLV5r(r0, r9)
            androidx.recyclerview.widget.RecyclerView r1 = r11.OooO0O0
            int r2 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r1 = r1.getLayoutDirection()
            int r1 = oOOO0O0O.o00OoO.C2408OooOooo.Wja3o2vx62(r0, r1)
            r2 = 65280(0xff00, float:9.1477E-41)
            r1 = r1 & r2
            int r1 = r1 >> r14
            if (r1 != 0) goto L_0x006b
            goto L_0x004f
        L_0x006b:
            r0 = r0 & r2
            int r0 = r0 >> r14
            float r2 = r11.BsUTWEAMAI
            float r2 = java.lang.Math.abs(r2)
            float r3 = r11.R7N8DF4OVS
            float r3 = java.lang.Math.abs(r3)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L_0x0098
            int r2 = r11.cWbN6pumKk(r1)
            if (r2 <= 0) goto L_0x0091
            r0 = r0 & r2
            if (r0 != 0) goto L_0x00b2
            androidx.recyclerview.widget.RecyclerView r0 = r11.OooO0O0
            int r0 = r0.getLayoutDirection()
            int r2 = oOOO0O0O.o00OoO.C2408OooOooo.eyd3OXAZgV(r2, r0)
            goto L_0x00b2
        L_0x0091:
            int r2 = r11.OyIbF7L6XB(r1)
            if (r2 <= 0) goto L_0x004f
            goto L_0x00b2
        L_0x0098:
            int r2 = r11.OyIbF7L6XB(r1)
            if (r2 <= 0) goto L_0x009f
            goto L_0x00b2
        L_0x009f:
            int r2 = r11.cWbN6pumKk(r1)
            if (r2 <= 0) goto L_0x004f
            r0 = r0 & r2
            if (r0 != 0) goto L_0x00b2
            androidx.recyclerview.widget.RecyclerView r0 = r11.OooO0O0
            int r0 = r0.getLayoutDirection()
            int r2 = oOOO0O0O.o00OoO.C2408OooOooo.eyd3OXAZgV(r2, r0)
        L_0x00b2:
            r5 = r2
        L_0x00b3:
            android.view.VelocityTracker r0 = r11.OooO0Oo
            if (r0 == 0) goto L_0x00bc
            r0.recycle()
            r11.OooO0Oo = r6
        L_0x00bc:
            r0 = 4
            r1 = 0
            if (r5 == r15) goto L_0x00e6
            if (r5 == r10) goto L_0x00e6
            if (r5 == r0) goto L_0x00d3
            if (r5 == r14) goto L_0x00d3
            r2 = 16
            if (r5 == r2) goto L_0x00d3
            r2 = 32
            if (r5 == r2) goto L_0x00d3
            r17 = r1
            r18 = r17
            goto L_0x00f8
        L_0x00d3:
            float r2 = r11.BsUTWEAMAI
            float r2 = java.lang.Math.signum(r2)
            androidx.recyclerview.widget.RecyclerView r3 = r11.OooO0O0
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r2 = r2 * r3
            r18 = r1
            r17 = r2
            goto L_0x00f8
        L_0x00e6:
            float r2 = r11.R7N8DF4OVS
            float r2 = java.lang.Math.signum(r2)
            androidx.recyclerview.widget.RecyclerView r3 = r11.OooO0O0
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r2 = r2 * r3
            r17 = r1
            r18 = r2
        L_0x00f8:
            if (r4 != r10) goto L_0x00fc
            r2 = r14
            goto L_0x0101
        L_0x00fc:
            if (r5 <= 0) goto L_0x0100
            r2 = r10
            goto L_0x0101
        L_0x0100:
            r2 = r0
        L_0x0101:
            float[] r0 = r11.mTmpPosition
            r11.OooO0OO(r0)
            float[] r0 = r11.mTmpPosition
            r19 = r0[r7]
            r20 = r0[r15]
            oOOO0O0O.o00OoO.OooOooO r3 = new oOOO0O0O.o00OoO.OooOooO
            r0 = r3
            r1 = r23
            r21 = r2
            r2 = r9
            r15 = r3
            r3 = r21
            r22 = r5
            r5 = r19
            r6 = r20
            r7 = r17
            r17 = r8
            r8 = r18
            r18 = r9
            r9 = r22
            r10 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.recyclerview.widget.RecyclerView r0 = r11.OooO0O0
            r17.getClass()
            androidx.recyclerview.widget.OooO0Oo r0 = r0.getItemAnimator()
            if (r0 != 0) goto L_0x0141
            r10 = r21
            if (r10 != r14) goto L_0x013e
            r0 = 200(0xc8, double:9.9E-322)
            goto L_0x014e
        L_0x013e:
            r0 = 250(0xfa, double:1.235E-321)
            goto L_0x014e
        L_0x0141:
            r10 = r21
            if (r10 != r14) goto L_0x014a
            long r0 = r0.OooO0O0()
            goto L_0x014e
        L_0x014a:
            long r0 = r0.OooO0OO()
        L_0x014e:
            android.animation.ValueAnimator r2 = r15.o0000OoO
            r2.setDuration(r0)
            java.util.ArrayList r0 = r11.OooO00o
            r0.add(r15)
            r0 = r18
            r1 = 0
            r0.setIsRecyclable(r1)
            r2.start()
            r3 = r17
            r0 = 0
            r7 = 1
            goto L_0x0177
        L_0x0166:
            r1 = r7
            r17 = r8
            r0 = r9
            android.view.View r2 = r0.itemView
            r11.OooO0o(r2)
            androidx.recyclerview.widget.RecyclerView r2 = r11.OooO0O0
            r3 = r17
            r3.HISPj7KHQ7(r2, r0)
            r0 = 0
        L_0x0177:
            r11.Wja3o2vx62 = r0
            goto L_0x017c
        L_0x017a:
            r1 = r7
            r3 = r8
        L_0x017c:
            if (r12 == 0) goto L_0x01b2
            androidx.recyclerview.widget.RecyclerView r0 = r11.OooO0O0
            int r2 = r3.DxDJysLV5r(r0, r12)
            int r4 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r0 = r0.getLayoutDirection()
            int r0 = oOOO0O0O.o00OoO.C2408OooOooo.Wja3o2vx62(r2, r0)
            r0 = r0 & r16
            int r2 = r11.mActionState
            int r2 = r2 * r14
            int r0 = r0 >> r2
            r11.OyIbF7L6XB = r0
            android.view.View r0 = r12.itemView
            int r0 = r0.getLeft()
            float r0 = (float) r0
            r11.mSelectedStartX = r0
            android.view.View r0 = r12.itemView
            int r0 = r0.getTop()
            float r0 = (float) r0
            r11.mSelectedStartY = r0
            r11.Wja3o2vx62 = r12
            r0 = 2
            if (r13 != r0) goto L_0x01b2
            android.view.View r0 = r12.itemView
            r0.performHapticFeedback(r1)
        L_0x01b2:
            androidx.recyclerview.widget.RecyclerView r0 = r11.OooO0O0
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L_0x01c4
            androidx.recyclerview.widget.OooOO0o r2 = r11.Wja3o2vx62
            if (r2 == 0) goto L_0x01c0
            r15 = 1
            goto L_0x01c1
        L_0x01c0:
            r15 = r1
        L_0x01c1:
            r0.requestDisallowInterceptTouchEvent(r15)
        L_0x01c4:
            if (r7 != 0) goto L_0x01cf
            androidx.recyclerview.widget.RecyclerView r0 = r11.OooO0O0
            androidx.recyclerview.widget.OooO0o0 r0 = r0.getLayoutManager()
            r0.requestSimpleAnimationsInNextLayout()
        L_0x01cf:
            r3.getClass()
            androidx.recyclerview.widget.RecyclerView r0 = r11.OooO0O0
            r0.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO.C2410Oooo0.OooO0oo(androidx.recyclerview.widget.OooOO0o, int):void");
    }

    public final int OyIbF7L6XB(int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = 1;
        int i3 = this.R7N8DF4OVS > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.OooO0Oo;
        C2408OooOooo oooOooo = this.SJowARcXwM;
        if (velocityTracker != null && this.cWbN6pumKk > -1) {
            float f = this.mMaxSwipeVelocity;
            oooOooo.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.OooO0Oo.getXVelocity(this.cWbN6pumKk);
            float yVelocity = this.OooO0Oo.getYVelocity(this.cWbN6pumKk);
            if (yVelocity > 0.0f) {
                i2 = 2;
            }
            float abs = Math.abs(yVelocity);
            if ((i2 & i) != 0 && i2 == i3 && abs >= this.mSwipeEscapeVelocity && abs > Math.abs(xVelocity)) {
                return i2;
            }
        }
        oooOooo.getClass();
        float height = ((float) this.OooO0O0.getHeight()) * 0.5f;
        if ((i & i3) == 0 || Math.abs(this.R7N8DF4OVS) <= height) {
            return 0;
        }
        return i3;
    }

    public final void R7N8DF4OVS(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.OooO0O0;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.OooO0O0.removeOnItemTouchListener(this.mOnItemTouchListener);
                this.OooO0O0.removeOnChildAttachStateChangeListener(this);
                ArrayList arrayList = this.OooO00o;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C2412Oooo00O oooo00O = (C2412Oooo00O) arrayList.get(0);
                    oooo00O.o0000OoO.cancel();
                    this.SJowARcXwM.HISPj7KHQ7(this.OooO0O0, oooo00O.o0000Oo0);
                }
                arrayList.clear();
                this.OooO0o0 = null;
                VelocityTracker velocityTracker = this.OooO0Oo;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.OooO0Oo = null;
                }
                C2411Oooo000 oooo000 = this.mItemTouchHelperGestureListener;
                if (oooo000 != null) {
                    oooo000.HISPj7KHQ7();
                    this.mItemTouchHelperGestureListener = null;
                }
                if (this.OooO0o != null) {
                    this.OooO0o = null;
                }
            }
            this.OooO0O0 = recyclerView;
            Resources resources = recyclerView.getResources();
            this.mSwipeEscapeVelocity = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
            this.mMaxSwipeVelocity = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
            this.mSlop = ViewConfiguration.get(this.OooO0O0.getContext()).getScaledTouchSlop();
            this.OooO0O0.addItemDecoration(this);
            this.OooO0O0.addOnItemTouchListener(this.mOnItemTouchListener);
            this.OooO0O0.addOnChildAttachStateChangeListener(this);
            this.mItemTouchHelperGestureListener = new C2411Oooo000(this);
            this.OooO0o = new OooOO0(this.OooO0O0.getContext(), this.mItemTouchHelperGestureListener);
        }
    }

    public final void SJowARcXwM(int i) {
        if (this.Wja3o2vx62 == null && i == 2 && this.mActionState != 2) {
            this.SJowARcXwM.getClass();
        }
    }

    public final void Wja3o2vx62(View view) {
        OooO0o(view);
        C0372OooOO0o childViewHolder = this.OooO0O0.getChildViewHolder(view);
        if (childViewHolder != null) {
            C0372OooOO0o oooOO0o = this.Wja3o2vx62;
            if (oooOO0o == null || childViewHolder != oooOO0o) {
                OooO00o(childViewHolder, false);
                if (this.HISPj7KHQ7.remove(childViewHolder.itemView)) {
                    this.SJowARcXwM.HISPj7KHQ7(this.OooO0O0, childViewHolder);
                    return;
                }
                return;
            }
            OooO0oo((C0372OooOO0o) null, 0);
        }
    }

    public final int cWbN6pumKk(int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = 4;
        int i3 = this.BsUTWEAMAI > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.OooO0Oo;
        C2408OooOooo oooOooo = this.SJowARcXwM;
        if (velocityTracker != null && this.cWbN6pumKk > -1) {
            float f = this.mMaxSwipeVelocity;
            oooOooo.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.OooO0Oo.getXVelocity(this.cWbN6pumKk);
            float yVelocity = this.OooO0Oo.getYVelocity(this.cWbN6pumKk);
            if (xVelocity > 0.0f) {
                i2 = 8;
            }
            float abs = Math.abs(xVelocity);
            if ((i2 & i) != 0 && i3 == i2 && abs >= this.mSwipeEscapeVelocity && abs > Math.abs(yVelocity)) {
                return i2;
            }
        }
        oooOooo.getClass();
        float width = ((float) this.OooO0O0.getWidth()) * 0.5f;
        if ((i & i3) == 0 || Math.abs(this.BsUTWEAMAI) <= width) {
            return 0;
        }
        return i3;
    }

    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        rect.setEmpty();
    }

    public final void onDraw(Canvas canvas, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        float f;
        float f2;
        Canvas canvas2 = canvas;
        if (this.Wja3o2vx62 != null) {
            OooO0OO(this.mTmpPosition);
            float[] fArr = this.mTmpPosition;
            float f3 = fArr[0];
            f = fArr[1];
            f2 = f3;
        } else {
            f2 = 0.0f;
            f = 0.0f;
        }
        C0372OooOO0o oooOO0o = this.Wja3o2vx62;
        ArrayList arrayList = this.OooO00o;
        int i = this.mActionState;
        C2408OooOooo oooOooo = this.SJowARcXwM;
        oooOooo.getClass();
        int i2 = 0;
        for (int size = arrayList.size(); i2 < size; size = size) {
            C2412Oooo00O oooo00O = (C2412Oooo00O) arrayList.get(i2);
            oooo00O.Wja3o2vx62();
            int save = canvas.save();
            float f4 = oooo00O.o0000o0O;
            float f5 = oooo00O.o0000o0o;
            oooOooo.R7N8DF4OVS(canvas, recyclerView, oooo00O.o0000Oo0, f4, f5, oooo00O.o0000Oo, false);
            canvas2.restoreToCount(save);
            i2++;
        }
        if (oooOO0o != null) {
            int save2 = canvas.save();
            oooOooo.R7N8DF4OVS(canvas, recyclerView, oooOO0o, f2, f, i, true);
            canvas2.restoreToCount(save2);
        }
    }

    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        boolean z = false;
        if (this.Wja3o2vx62 != null) {
            OooO0OO(this.mTmpPosition);
            float[] fArr = this.mTmpPosition;
            float f = fArr[0];
            float f2 = fArr[1];
        }
        C0372OooOO0o oooOO0o = this.Wja3o2vx62;
        ArrayList arrayList = this.OooO00o;
        this.SJowARcXwM.getClass();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            int save = canvas.save();
            View view = ((C2412Oooo00O) arrayList.get(i)).o0000Oo0.itemView;
            canvas.restoreToCount(save);
        }
        if (oooOO0o != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            C2412Oooo00O oooo00O = (C2412Oooo00O) arrayList.get(i2);
            boolean z2 = oooo00O.o0000oO0;
            if (z2 && !oooo00O.o0000o0) {
                arrayList.remove(i2);
            } else if (!z2) {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }
}
