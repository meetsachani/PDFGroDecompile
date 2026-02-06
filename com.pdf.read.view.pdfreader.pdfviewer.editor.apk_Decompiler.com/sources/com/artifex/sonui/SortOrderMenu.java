package com.artifex.sonui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.artifex.sonui.editor.ToolbarButton;
import com.google.logging.type.LogSeverity;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public class SortOrderMenu extends LinearLayout {
    boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    int f3764b = LogSeverity.NOTICE_VALUE;
    /* access modifiers changed from: private */
    public ToolbarButton c;
    /* access modifiers changed from: private */
    public ToolbarButton d;
    /* access modifiers changed from: private */
    public ToolbarButton e;
    /* access modifiers changed from: private */
    public ToolbarButton f;
    private int g = 1;
    private View h;
    private SortOrderListener i = null;

    public interface SortOrderListener {
        void a(int i);
    }

    public class a implements View.OnTouchListener {
        private final GestureDetector a;

        /* renamed from: com.artifex.sonui.SortOrderMenu$a$a  reason: collision with other inner class name */
        public final class C0027a extends GestureDetector.SimpleOnGestureListener {
            private C0027a() {
            }

            public boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                float x = motionEvent2.getX() - motionEvent.getX();
                if (Math.abs(x) <= Math.abs(motionEvent2.getY() - motionEvent.getY()) || Math.abs(x) <= 20.0f || Math.abs(f) <= 100.0f) {
                    return false;
                }
                if (x > 0.0f) {
                    a.this.b();
                    return true;
                }
                a.this.a();
                return true;
            }

            public boolean onSingleTapUp(MotionEvent motionEvent) {
                a.this.c();
                return true;
            }
        }

        public a(Context context) {
            this.a = new GestureDetector(context, new C0027a());
        }

        public void a() {
        }

        public void b() {
        }

        public void c() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            return this.a.onTouchEvent(motionEvent);
        }
    }

    public SortOrderMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    private void setNewState(ToolbarButton toolbarButton) {
        ToolbarButton toolbarButton2;
        String str;
        String str2;
        String str3;
        String str4;
        ToolbarButton toolbarButton3 = this.c;
        int OoooooO = C6676OooO0o.OoooooO("sodk_sort_button_icon_color");
        if (toolbarButton == toolbarButton3) {
            if (this.g == 1) {
                this.g = 2;
                str4 = "sodk_icon_sort_by_name_desc";
            } else {
                this.g = 1;
                str4 = "sodk_icon_sort_by_name_asc";
            }
            toolbarButton3.setImageResource(C6676OooO0o.o0OoOo0(str4));
            toolbarButton2 = this.c;
        } else {
            ToolbarButton toolbarButton4 = this.d;
            if (toolbarButton == toolbarButton4) {
                if (this.g == 3) {
                    this.g = 4;
                    str3 = "sodk_icon_sort_by_date_desc";
                } else {
                    this.g = 3;
                    str3 = "sodk_icon_sort_by_date_asc";
                }
                toolbarButton4.setImageResource(C6676OooO0o.o0OoOo0(str3));
                toolbarButton2 = this.d;
            } else {
                ToolbarButton toolbarButton5 = this.e;
                if (toolbarButton == toolbarButton5) {
                    if (this.g == 5) {
                        this.g = 6;
                        str2 = "sodk_icon_sort_by_type_desc";
                    } else {
                        this.g = 5;
                        str2 = "sodk_icon_sort_by_type_asc";
                    }
                    toolbarButton5.setImageResource(C6676OooO0o.o0OoOo0(str2));
                    toolbarButton2 = this.e;
                } else {
                    ToolbarButton toolbarButton6 = this.f;
                    if (toolbarButton == toolbarButton6) {
                        if (this.g == 7) {
                            this.g = 8;
                            str = "sodk_icon_sort_by_size_desc";
                        } else {
                            this.g = 7;
                            str = "sodk_icon_sort_by_size_asc";
                        }
                        toolbarButton6.setImageResource(C6676OooO0o.o0OoOo0(str));
                        toolbarButton2 = this.f;
                    } else {
                        return;
                    }
                }
            }
        }
        toolbarButton2.setDrawableColor(getResources().getColor(OoooooO));
    }

    public void setSortOrderListener(SortOrderListener sortOrderListener) {
        this.i = sortOrderListener;
    }

    /* access modifiers changed from: private */
    public void a() {
        if (this.a) {
            a(this.f3764b);
        } else {
            b(this.f3764b);
        }
    }

    private void b(int i2) {
        animate().translationX(0.0f).setDuration((long) i2);
        this.a = true;
    }

    public void a(int i2) {
        animate().translationX((float) (getWidth() - this.h.getWidth())).setDuration((long) i2);
        this.a = false;
    }

    private void a(Context context) {
        LayoutInflater.from(context).inflate(C6676OooO0o.o00Oo0("sodk_sort_order_menu"), this);
        ToolbarButton toolbarButton = (ToolbarButton) findViewById(C6676OooO0o.ooOO("sort_name_button"));
        this.c = toolbarButton;
        toolbarButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SortOrderMenu sortOrderMenu = SortOrderMenu.this;
                sortOrderMenu.a(sortOrderMenu.c);
            }
        });
        ToolbarButton toolbarButton2 = this.c;
        Resources resources = getResources();
        int OoooooO = C6676OooO0o.OoooooO("sodk_sort_button_icon_color");
        toolbarButton2.setDrawableColor(resources.getColor(OoooooO));
        ToolbarButton toolbarButton3 = (ToolbarButton) findViewById(C6676OooO0o.ooOO("sort_date_button"));
        this.d = toolbarButton3;
        toolbarButton3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SortOrderMenu sortOrderMenu = SortOrderMenu.this;
                sortOrderMenu.a(sortOrderMenu.d);
            }
        });
        this.d.setDrawableColor(getResources().getColor(OoooooO));
        ToolbarButton toolbarButton4 = (ToolbarButton) findViewById(C6676OooO0o.ooOO("sort_type_button"));
        this.e = toolbarButton4;
        toolbarButton4.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SortOrderMenu sortOrderMenu = SortOrderMenu.this;
                sortOrderMenu.a(sortOrderMenu.e);
            }
        });
        this.e.setDrawableColor(getResources().getColor(OoooooO));
        ToolbarButton toolbarButton5 = (ToolbarButton) findViewById(C6676OooO0o.ooOO("sort_size_button"));
        this.f = toolbarButton5;
        toolbarButton5.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SortOrderMenu sortOrderMenu = SortOrderMenu.this;
                sortOrderMenu.a(sortOrderMenu.f);
            }
        });
        this.f.setDrawableColor(getResources().getColor(OoooooO));
        View findViewById = findViewById(C6676OooO0o.ooOO("sort_tab"));
        this.h = findViewById;
        findViewById.setOnTouchListener(new a(context) {
            public void a() {
                SortOrderMenu sortOrderMenu = SortOrderMenu.this;
                if (!sortOrderMenu.a) {
                    sortOrderMenu.a();
                }
            }

            public void b() {
                SortOrderMenu sortOrderMenu = SortOrderMenu.this;
                if (sortOrderMenu.a) {
                    sortOrderMenu.a();
                }
            }

            public void c() {
                SortOrderMenu sortOrderMenu = SortOrderMenu.this;
                if (!sortOrderMenu.a) {
                    sortOrderMenu.a();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void a(ToolbarButton toolbarButton) {
        ToolbarButton toolbarButton2 = this.c;
        boolean z = true;
        toolbarButton2.setSelected(toolbarButton == toolbarButton2);
        ToolbarButton toolbarButton3 = this.d;
        toolbarButton3.setSelected(toolbarButton == toolbarButton3);
        ToolbarButton toolbarButton4 = this.e;
        toolbarButton4.setSelected(toolbarButton == toolbarButton4);
        ToolbarButton toolbarButton5 = this.f;
        if (toolbarButton != toolbarButton5) {
            z = false;
        }
        toolbarButton5.setSelected(z);
        setNewState(toolbarButton);
        SortOrderListener sortOrderListener = this.i;
        if (sortOrderListener != null) {
            sortOrderListener.a(this.g);
        }
    }
}
