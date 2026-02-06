package com.artifex.sonui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.artifex.solib.ConfigOptions;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public class ChooseDocListItemView extends FrameLayout {
    private float a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f3729b = false;
    /* access modifiers changed from: private */
    public boolean c = false;
    private boolean d = false;
    /* access modifiers changed from: private */
    public boolean e = true;
    private boolean f = true;

    public ChooseDocListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private void b() {
        this.a = 0.0f;
        this.f3729b = false;
        this.c = false;
        this.e = true;
        setHighlight(false);
    }

    private void c() {
        final f fVar = (f) getTag();
        final ListView listView = (ListView) getParent();
        if (this.d) {
            setHighlight(false);
            listView.performItemClick(this, fVar.f3951b, 0);
            return;
        }
        setHighlight(true);
        new Handler().postDelayed(new Runnable() {
            public void run() {
                this.setHighlight(false);
                listView.performItemClick(this, fVar.f3951b, 0);
            }
        }, 100);
    }

    /* access modifiers changed from: private */
    public void setHighlight(boolean z) {
        Context context;
        String str;
        this.d = false;
        if (z) {
            context = getContext();
            str = "sodk_so_ui_doc_list_highlight";
        } else {
            context = getContext();
            str = "sodk_so_ui_doc_list_unhighlight";
        }
        setBackgroundColor(context.getColor(C6676OooO0o.OoooooO(str)));
    }

    public void a() {
        b();
        findViewById(C6676OooO0o.ooOO("controls")).setVisibility(8);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        ListView listView = (ListView) getParent();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a = motionEvent.getX();
            this.f3729b = false;
            this.c = true;
            this.e = true;
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    if (ChooseDocListItemView.this.c && !ChooseDocListItemView.this.f3729b) {
                        ChooseDocListItemView.this.setHighlight(true);
                        boolean unused = ChooseDocListItemView.this.e = false;
                    }
                }
            }, 100);
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX() - this.a;
                if (this.e && !this.f3729b && Math.abs(x) > 50.0f) {
                    this.f3729b = true;
                }
                boolean z = this.f3729b;
                if (z && x < 0.0f && this.f) {
                    this.e = false;
                    a((View) this, (ViewGroup) (ListView) getParent());
                } else if (z && x > 0.0f) {
                    a((ViewGroup) listView);
                }
            } else if (action != 3) {
                Log.i("ChooseDocListItemView", "DEFAULT: " + motionEvent.getAction());
            } else {
                this.f3729b = false;
                this.c = false;
                this.e = true;
            }
            setHighlight(false);
        } else {
            if (!this.f3729b) {
                if (this.c) {
                    if (b((ViewGroup) listView)) {
                        a((ViewGroup) listView);
                    } else {
                        c();
                    }
                }
                this.c = false;
                this.e = true;
            }
            setHighlight(false);
            this.c = false;
            this.e = true;
        }
        return true;
    }

    public void setUseControls(boolean z) {
        this.f = z;
    }

    private void a(View view, ViewGroup viewGroup) {
        a(viewGroup);
        final View findViewById = view.findViewById(C6676OooO0o.ooOO("controls"));
        f fVar = (f) getTag();
        if (!fVar.a.d() || fVar.a.h()) {
            boolean h = fVar.a.h();
            int ooOO = C6676OooO0o.ooOO("control_logout");
            int ooOO2 = C6676OooO0o.ooOO("control_share");
            int ooOO3 = C6676OooO0o.ooOO("control_rename");
            int ooOO4 = C6676OooO0o.ooOO("control_delete");
            int ooOO5 = C6676OooO0o.ooOO("control_copy");
            int i = 0;
            if (h) {
                findViewById(ooOO5).setVisibility(8);
                findViewById(ooOO4).setVisibility(8);
                findViewById(ooOO3).setVisibility(8);
                findViewById(ooOO2).setVisibility(8);
                findViewById(ooOO).setVisibility(0);
            } else {
                ConfigOptions a2 = ConfigOptions.a();
                findViewById(ooOO5).setVisibility(0);
                findViewById(ooOO4).setVisibility(0);
                findViewById(ooOO3).setVisibility(0);
                View findViewById2 = findViewById(ooOO2);
                if (!a2.h()) {
                    i = 8;
                }
                findViewById2.setVisibility(i);
                findViewById(ooOO).setVisibility(8);
            }
            findViewById.setTranslationX((float) viewGroup.getWidth());
            findViewById.animate().translationXBy((float) (-viewGroup.getWidth())).setDuration((long) getContext().getResources().getInteger(C6676OooO0o.o00O0O("sodk_editor_explorer_swipe_controls_duration"))).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new AnimatorListenerAdapter() {
                public void onAnimationStart(Animator animator) {
                    findViewById.setVisibility(0);
                }
            });
        }
    }

    private boolean b(ViewGroup viewGroup) {
        ListView listView = (ListView) viewGroup;
        int childCount = listView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (listView.getChildAt(i).findViewById(C6676OooO0o.ooOO("controls")).getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public static void a(ViewGroup viewGroup) {
        ListView listView = (ListView) viewGroup;
        int childCount = listView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            listView.getChildAt(i).findViewById(C6676OooO0o.ooOO("controls")).setVisibility(8);
        }
    }
}
