package com.artifex.sonui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOPage;
import com.artifex.solib.SOPageListener;
import com.artifex.solib.SORender;
import com.artifex.solib.k;
import com.artifex.sonui.editor.SODocSession;
import com.artifex.sonui.editor.SOFileDatabase;
import com.artifex.sonui.editor.SOFileState;
import com.artifex.sonui.editor.Utilities;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import oOOO0O0O.OooOooo.C0548OoooOoO;
import oOOO0O0O.OooOooo.C0570ooOO;
import oOOO0O0O.OooOooo.o00O0O;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public class i extends C0548OoooOoO {
    /* access modifiers changed from: private */
    public SODocSession a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<SOPage> f3963b = new ArrayList<>();
    /* access modifiers changed from: private */
    public ArrayList<Bitmap> c = new ArrayList<>();
    /* access modifiers changed from: private */
    public Queue<Integer> d = new LinkedList();
    /* access modifiers changed from: private */
    public SORender e;
    /* access modifiers changed from: private */
    public boolean f = false;
    /* access modifiers changed from: private */
    public b g = null;
    private c h = null;
    private final o00O0O i;
    /* access modifiers changed from: private */
    public Activity j;
    /* access modifiers changed from: private */
    public a k = null;
    private int l = 6;
    private double m = 2.0d;
    private int n = 0;
    private int o = 0;
    private int p = 0;

    public interface a {
        void a();

        void a(int i, int i2);
    }

    public interface b {
        void a(SODocSession sODocSession, int i);
    }

    public interface c {
        void a(int i, int i2, int i3);
    }

    public class d extends C0570ooOO implements View.OnClickListener {
        public final ImageView a;

        public d(View view) {
            super(view);
            this.a = (ImageView) view.findViewById(C6676OooO0o.ooOO("preview_item_image"));
            view.setOnClickListener(this);
        }

        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            if (i.this.g != null) {
                i.this.g.a(i.this.a, adapterPosition + 1);
            }
        }
    }

    public class e {
        int a;

        /* renamed from: b  reason: collision with root package name */
        int f3968b;
        int c;

        private e() {
        }
    }

    public i(o00O0O o00o0o, b bVar, c cVar, a aVar) {
        throw null;
    }

    /* access modifiers changed from: private */
    public void j() {
        Integer poll;
        if (this.f && this.e == null && (poll = this.d.poll()) != null) {
            Point sizeAtZoom = this.f3963b.get(poll.intValue()).sizeAtZoom(1.0d);
            int i2 = sizeAtZoom.y;
            int i3 = sizeAtZoom.x;
            int i4 = this.l;
            if (i2 > i3 * i4) {
                sizeAtZoom.y = i3 * i4;
            }
            int i5 = sizeAtZoom.y;
            if (i3 > i5 * i4) {
                sizeAtZoom.x = i5 * i4;
            }
            throw null;
        }
    }

    public int c() {
        return i().a;
    }

    public SODoc f() {
        SODocSession sODocSession = this.a;
        if (sODocSession == null) {
            return null;
        }
        return sODocSession.getDoc();
    }

    public int getItemCount() {
        if (!this.f) {
            return 0;
        }
        return this.f3963b.size();
    }

    private e i() {
        throw null;
    }

    public SODocSession a() {
        return this.a;
    }

    public boolean b() {
        return this.f;
    }

    public void d() {
        e i2 = i();
        int i3 = i2.a;
        if ((i3 != -1 && i3 != this.n) || i2.f3968b != this.o || this.p != i2.c) {
            this.n = i3;
            int i4 = i2.f3968b;
            this.o = i4;
            int i5 = i2.c;
            this.p = i5;
            this.h.a(i3 + 1, i4 + 1, i5);
        }
    }

    public void e() {
        this.c = new ArrayList<>();
        this.d = new LinkedList();
        notifyDataSetChanged();
    }

    public void g() {
        this.f = false;
        this.d.clear();
        SORender sORender = this.e;
        if (sORender != null) {
            sORender.abort();
            this.e.destroy();
            this.e = null;
        }
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            this.c.remove(i2);
        }
        int size = this.f3963b.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3963b.get(0).m();
            this.f3963b.remove(0);
        }
        if (f() != null) {
            f().M();
        }
        notifyItemRangeRemoved(0, size);
    }

    public void h() {
        SODocSession sODocSession = this.a;
        if (sODocSession != null) {
            sODocSession.abort();
            this.a.destroy();
            this.a = null;
        }
    }

    /* renamed from: a */
    public d onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(C6676OooO0o.o00Oo0("sodk_preview_item"), (ViewGroup) null));
    }

    public void a(final Activity activity, String str) {
        this.f3963b = new ArrayList<>();
        this.c = new ArrayList<>();
        this.d = new LinkedList();
        SODocSession sODocSession = new SODocSession(activity, k.a(activity, str));
        this.a = sODocSession;
        sODocSession.setSODocSessionLoadListener(new SODocSession.SODocSessionLoadListener() {
            public void onCancel() {
                i.this.g();
                if (i.this.k != null) {
                    i.this.k.a();
                }
            }

            public void onDocComplete() {
                if (i.this.f && i.this.f3963b.size() <= 0) {
                    String openErrorDescription = Utilities.getOpenErrorDescription(activity, 17);
                    Activity activity = activity;
                    Utilities.showMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), openErrorDescription);
                }
            }

            public void onError(int i, int i2) {
                if (i.this.k != null) {
                    i.this.k.a(i, i2);
                }
            }

            public void onLayoutCompleted() {
            }

            public void onPageLoad(int i) {
                if (i.this.f) {
                    final int size = i.this.f3963b.size();
                    while (true) {
                        int i2 = size + 1;
                        if (i2 <= i) {
                            i.this.f3963b.add(size, i.this.a.getDoc().getPage(size, new SOPageListener() {
                                public void update(RectF rectF) {
                                    i.this.d.add(Integer.valueOf(size));
                                    i.this.j();
                                }
                            }));
                            i.this.c.add(size, (Object) null);
                            i.this.d();
                            i.this.notifyItemInserted(size);
                            size = i2;
                        } else {
                            return;
                        }
                    }
                }
            }

            public void onSelectionChanged(int i, int i2) {
            }
        });
        this.a.open(str);
        this.f = this.a.isOpen();
    }

    /* renamed from: a */
    public void onBindViewHolder(d dVar, int i2) {
        SOFileState stateForPath;
        Bitmap bitmap;
        if (this.f) {
            d();
            ImageView imageView = dVar.a;
            if (i2 >= this.c.size() || (bitmap = this.c.get(i2)) == null) {
                this.d.add(Integer.valueOf(i2));
                j();
                if (i2 == 0 && this.a != null && (stateForPath = SOFileDatabase.getDatabase().stateForPath(this.a.getUserPath(), false)) != null) {
                    this.a.createThumbnail(stateForPath);
                    return;
                }
                return;
            }
            imageView.setImageBitmap(bitmap);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            double width = (double) bitmap.getWidth();
            double d2 = this.m;
            Double.isNaN(width);
            layoutParams.width = (int) C2371HISPj7KHQ7.HISPj7KHQ7(width, width, width, d2);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            double height = (double) bitmap.getHeight();
            double d3 = this.m;
            Double.isNaN(height);
            layoutParams2.height = (int) C2371HISPj7KHQ7.HISPj7KHQ7(height, height, height, d3);
        }
    }
}
