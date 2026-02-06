package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOLinkData;
import com.artifex.solib.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class a implements PopupWindow.OnDismissListener {
    private static a f;
    /* access modifiers changed from: private */
    public final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final View f3941b;
    private final SODoc c;
    /* access modifiers changed from: private */
    public final b d;
    private Button e;
    private NUIPopupWindow g;

    /* renamed from: com.artifex.sonui.editor.a$a  reason: collision with other inner class name */
    public class C0028a {
        int a;

        /* renamed from: b  reason: collision with root package name */
        int f3944b;
        String c;
        String d;
        int e;
        float f;
        float g;
        int h;

        private C0028a(int i2, int i3, int i4, String str, String str2, float f2, float f3) {
            this.a = i2;
            this.f3944b = i3;
            this.c = str;
            this.d = str2;
            this.f = f2;
            this.g = f3;
            this.h = i4;
        }
    }

    public interface b {
        void a(SOLinkData sOLinkData);
    }

    public class c extends BaseAdapter {

        /* renamed from: b  reason: collision with root package name */
        private ArrayList<C0028a> f3945b = new ArrayList<>();
        private Map<Integer, C0028a> c = new HashMap();
        private Context d;

        public c(Context context) {
            this.d = context;
        }

        public void a(C0028a aVar) {
            this.c.put(Integer.valueOf(aVar.a), aVar);
            int i = 0;
            C0028a aVar2 = aVar;
            while (aVar2 != null) {
                int i2 = aVar2.f3944b;
                if (i2 == 0) {
                    break;
                }
                i++;
                aVar2 = this.c.get(Integer.valueOf(i2));
            }
            aVar.e = i;
            this.f3945b.add(aVar);
        }

        public int getCount() {
            return this.f3945b.size();
        }

        public Object getItem(int i) {
            return this.f3945b.get(i);
        }

        public long getItemId(int i) {
            return 0;
        }

        public View getView(int i, View view, ViewGroup viewGroup) {
            C0028a aVar = this.f3945b.get(i);
            View inflate = ((Activity) this.d).getLayoutInflater().inflate(R.layout.sodk_editor_toc_list_item, viewGroup, false);
            SOTextView sOTextView = (SOTextView) inflate.findViewById(R.id.toc_item);
            sOTextView.setText(aVar.c);
            sOTextView.setPadding((Utilities.convertDpToPixel(40.0f) * aVar.e) + sOTextView.getPaddingLeft(), sOTextView.getPaddingTop(), sOTextView.getPaddingRight(), sOTextView.getPaddingBottom());
            return inflate;
        }
    }

    public a(Context context, SODoc sODoc, View view, b bVar) {
        this.a = context;
        this.f3941b = view;
        this.c = sODoc;
        this.d = bVar;
    }

    public static void b() {
        a aVar = f;
        if (aVar != null) {
            aVar.c();
        }
    }

    /* access modifiers changed from: private */
    public void d() {
        this.g.dismiss();
        f = null;
    }

    public void onDismiss() {
        d();
    }

    public void a() {
        if (f == null) {
            f = this;
            View inflate = LayoutInflater.from(this.a).inflate(R.layout.sodk_editor_table_of_contents, (ViewGroup) null);
            ListView listView = (ListView) inflate.findViewById(R.id.List);
            final c cVar = new c(this.a);
            listView.setAdapter(cVar);
            k.a(this.c, (k.a) new k.a() {
                public void a(int i, int i2, int i3, String str, String str2, float f, float f2) {
                    cVar.a(new C0028a(i, i2, i3, str, str2, f, f2));
                }
            });
            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    C0028a aVar = (C0028a) cVar.getItem(i);
                    if (aVar.h >= 0) {
                        float f = aVar.f;
                        float f2 = aVar.g;
                        SOLinkData sOLinkData = new SOLinkData(aVar.h, new RectF(f, f2, f + 1.0f, 1.0f + f2));
                        if (Utilities.isPhoneDevice(a.this.a)) {
                            a.this.d();
                        }
                        a.this.d.a(sOLinkData);
                    }
                }
            });
            Button button = (Button) inflate.findViewById(R.id.cancel_button);
            this.e = button;
            button.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    a.this.d();
                }
            });
            NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate);
            this.g = nUIPopupWindow;
            nUIPopupWindow.setFocusable(true);
            this.g.setClippingEnabled(false);
            this.g.setOnDismissListener(this);
            c();
        }
    }

    public void c() {
        int i;
        int i2;
        int i3;
        int i4;
        Point screenSize = Utilities.getScreenSize(this.a);
        if (Utilities.isPhoneDevice(this.a)) {
            i3 = screenSize.x;
            i4 = screenSize.y;
            this.e.setVisibility(0);
            this.g.setBackgroundDrawable((Drawable) null);
            i2 = 0;
            i = 0;
        } else {
            int dimension = (int) this.a.getResources().getDimension(R.dimen.sodk_editor_toc_offsetx);
            i4 = screenSize.y / 2;
            this.e.setVisibility(8);
            this.g.setBackgroundDrawable(this.a.getDrawable(R.drawable.sodk_editor_table_of_contents));
            int dimension2 = (int) this.a.getResources().getDimension(R.dimen.sodk_editor_toc_offsety);
            i2 = dimension;
            i3 = (screenSize.x / 2) - dimension;
            i = dimension2;
        }
        if (this.g.isShowing()) {
            this.g.update(i2, i, i3, i4);
            return;
        }
        this.g.setWidth(i3);
        this.g.setHeight(i4);
        this.g.showAtLocation(this.f3941b, 0, i2, i);
    }
}
