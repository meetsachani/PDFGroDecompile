package oOOO0O0O.o0oo0O0o;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o00O.C1593eyd3OXAZgV;
import oOOO0O0O.o00OoO.C2432OooooO0;
import oOOO0O0O.o00OoO.C2448o00o0O;

/* renamed from: oOOO0O0O.o0oo0O0o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C6514eyd3OXAZgV extends C2432OooooO0 {
    private EdgeEffect mGlow1;
    private int mGlow1Dir;
    private EdgeEffect mGlow2;
    private int mGlow2Dir;
    private RecyclerView mRecyclerView;
    private boolean mStarted;

    public C6514eyd3OXAZgV(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    public static void OooO0o0(RecyclerView recyclerView, EdgeEffect edgeEffect, int i) {
        int measuredWidth = recyclerView.getMeasuredWidth();
        int measuredHeight = recyclerView.getMeasuredHeight();
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            measuredWidth -= recyclerView.getPaddingRight() + recyclerView.getPaddingLeft();
            measuredHeight -= recyclerView.getPaddingBottom() + recyclerView.getPaddingTop();
        }
        int max = Math.max(0, measuredWidth);
        int max2 = Math.max(0, measuredHeight);
        if (i == 0 || i == 2) {
            int i2 = max;
            max = max2;
            max2 = i2;
        }
        edgeEffect.setSize(max, max2);
    }

    public static boolean R7N8DF4OVS(Canvas canvas, RecyclerView recyclerView, int i, EdgeEffect edgeEffect) {
        if (edgeEffect.isFinished()) {
            return false;
        }
        int save = canvas.save();
        boolean clipToPadding = recyclerView.getLayoutManager().getClipToPadding();
        if (i == 0) {
            canvas.rotate(-90.0f);
            if (clipToPadding) {
                canvas.translate((float) (recyclerView.getPaddingTop() + (-recyclerView.getHeight())), (float) recyclerView.getPaddingLeft());
            } else {
                canvas.translate((float) (-recyclerView.getHeight()), 0.0f);
            }
        } else if (i != 1) {
            if (i == 2) {
                canvas.rotate(90.0f);
                if (clipToPadding) {
                    canvas.translate((float) recyclerView.getPaddingTop(), (float) (recyclerView.getPaddingRight() + (-recyclerView.getWidth())));
                } else {
                    canvas.translate(0.0f, (float) (-recyclerView.getWidth()));
                }
            } else if (i == 3) {
                canvas.rotate(180.0f);
                if (clipToPadding) {
                    canvas.translate((float) (recyclerView.getPaddingRight() + (-recyclerView.getWidth())), (float) (recyclerView.getPaddingBottom() + (-recyclerView.getHeight())));
                } else {
                    canvas.translate((float) (-recyclerView.getWidth()), (float) (-recyclerView.getHeight()));
                }
            }
        } else if (clipToPadding) {
            canvas.translate((float) recyclerView.getPaddingLeft(), (float) recyclerView.getPaddingTop());
        }
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public final void OooO00o(float f) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (this.mGlow2 == null) {
            this.mGlow2 = new EdgeEffect(recyclerView.getContext());
        }
        OooO0o0(recyclerView, this.mGlow2, this.mGlow2Dir);
        C1593eyd3OXAZgV.HISPj7KHQ7(this.mGlow2, f, 0.5f);
        RecyclerView recyclerView2 = this.mRecyclerView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        recyclerView2.postInvalidateOnAnimation();
    }

    public final void OooO0O0() {
        boolean z;
        EdgeEffect edgeEffect = this.mGlow1;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.mGlow1.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.mGlow2;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.mGlow2.isFinished();
        }
        if (z) {
            RecyclerView recyclerView = this.mRecyclerView;
            int i = C1550OoooOo0.HISPj7KHQ7;
            recyclerView.postInvalidateOnAnimation();
        }
    }

    public final void OooO0OO() {
        if (this.mStarted) {
            this.mRecyclerView.removeItemDecoration(this);
            this.mRecyclerView.addItemDecoration(this);
        }
    }

    public final void OooO0Oo() {
        if (!this.mStarted) {
            this.mGlow1Dir = SJowARcXwM(0);
            this.mGlow2Dir = SJowARcXwM(1);
            this.mRecyclerView.addItemDecoration(this);
            this.mStarted = true;
        }
    }

    public final void OyIbF7L6XB(float f) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (this.mGlow1 == null) {
            this.mGlow1 = new EdgeEffect(recyclerView.getContext());
        }
        OooO0o0(recyclerView, this.mGlow1, this.mGlow1Dir);
        C1593eyd3OXAZgV.HISPj7KHQ7(this.mGlow1, f, 0.5f);
        RecyclerView recyclerView2 = this.mRecyclerView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        recyclerView2.postInvalidateOnAnimation();
    }

    public abstract int SJowARcXwM(int i);

    public final void cWbN6pumKk() {
        if (this.mStarted) {
            this.mRecyclerView.removeItemDecoration(this);
        }
        OooO0O0();
        this.mRecyclerView = null;
        this.mStarted = false;
    }

    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        EdgeEffect edgeEffect = this.mGlow1;
        boolean R7N8DF4OVS = edgeEffect != null ? R7N8DF4OVS(canvas, recyclerView, this.mGlow1Dir, edgeEffect) : false;
        EdgeEffect edgeEffect2 = this.mGlow2;
        if (edgeEffect2 != null) {
            R7N8DF4OVS |= R7N8DF4OVS(canvas, recyclerView, this.mGlow2Dir, edgeEffect2);
        }
        if (R7N8DF4OVS) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            recyclerView.postInvalidateOnAnimation();
        }
    }
}
