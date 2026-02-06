package com.bytedance.sdk.openadsdk.core.nO.vDE.Eq;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.adsdk.ugeno.yoga.vDE.Eq;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Is extends FrameLayout {
    private EM EM;
    private final C0086Is Eq;
    private final RecyclerView Is;
    /* access modifiers changed from: private */
    public final List<Eq> vDE = new CopyOnWriteArrayList();

    public static class vDE extends C0372OooOO0o {
        private final ViewGroup Is;

        public vDE(@NonNull View view) {
            super(view);
            this.Is = (ViewGroup) view;
        }

        public void Is(Eq eq) {
            View PLq = eq.PLq();
            ViewParent parent = PLq.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(PLq);
            }
            this.Is.removeAllViews();
            this.Is.addView(PLq, new Eq.Is(eq.jT(), eq.Zgl()));
        }
    }

    public Is(@NonNull Context context) {
        super(context);
        C0086Is is = new C0086Is();
        this.Eq = is;
        RecyclerView recyclerView = new RecyclerView(context);
        this.Is = recyclerView;
        addView(recyclerView);
        recyclerView.setAdapter(is);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EM em = this.EM;
        if (em != null) {
            em.bTR();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EM em = this.EM;
        if (em != null) {
            em.Da();
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EM em = this.EM;
        if (em != null) {
            em.rJU();
        }
        super.onLayout(z, i, i2, i3, i4);
        EM em2 = this.EM;
        if (em2 != null) {
            em2.Is(i, i2, i3, i4);
        }
    }

    public void onMeasure(int i, int i2) {
        EM em = this.EM;
        if (em != null) {
            int[] Is2 = em.Is(i, i2);
            super.onMeasure(Is2[0], Is2[1]);
        } else {
            super.onMeasure(i, i2);
        }
        EM em2 = this.EM;
        if (em2 != null) {
            em2.eV();
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        EM em = this.EM;
        if (em != null) {
            em.vDE(i, i2, i3, i4);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setOrientation(int i) {
        if (i == 1) {
            RecyclerView recyclerView = this.Is;
            getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
            return;
        }
        RecyclerView recyclerView2 = this.Is;
        getContext();
        recyclerView2.setLayoutManager(new LinearLayoutManager(0, false));
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq<View> eq) {
        if (eq != null) {
            this.vDE.add(eq);
            C0086Is is = this.Eq;
            if (is != null) {
                is.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.nO.vDE.Eq.Is$Is  reason: collision with other inner class name */
    public class C0086Is extends OooO0OO {
        private C0086Is() {
        }

        @NonNull
        /* renamed from: Is */
        public vDE onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            com.bytedance.adsdk.ugeno.yoga.vDE.Eq eq = new com.bytedance.adsdk.ugeno.yoga.vDE.Eq(viewGroup.getContext());
            com.bytedance.adsdk.ugeno.vDE.Eq eq2 = (com.bytedance.adsdk.ugeno.vDE.Eq) Is.this.vDE.get(i);
            eq.setLayoutParams(new ViewGroup.LayoutParams(eq2.jT(), eq2.Zgl()));
            return new vDE(eq);
        }

        public int getItemCount() {
            return Is.this.vDE.size();
        }

        public int getItemViewType(int i) {
            return i;
        }

        /* renamed from: Is */
        public void onBindViewHolder(@NonNull vDE vde, int i) {
            vde.Is((com.bytedance.adsdk.ugeno.vDE.Eq) Is.this.vDE.get(i));
        }
    }

    public void Is(EM em) {
        this.EM = em;
    }

    public void Is(vDE vde) {
        ViewGroup.LayoutParams layoutParams = this.Is.getLayoutParams();
        layoutParams.width = vde.jT();
        layoutParams.height = vde.Zgl();
        this.Is.setLayoutParams(layoutParams);
    }
}
