package com.artifex.sonui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.artifex.sonui.editor.SOTextView;
import com.artifex.sonui.editor.Utilities;
import java.util.LinkedList;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public class e extends BaseAdapter {
    private final LinkedList<f> a;

    /* renamed from: b  reason: collision with root package name */
    private final LayoutInflater f3772b;
    private boolean c = true;

    public e(LayoutInflater layoutInflater, boolean z) {
        this.f3772b = layoutInflater;
        this.a = new LinkedList<>();
        this.c = z;
    }

    private int a(AppFile appFile) {
        return appFile.d ? appFile.getFolderResourceId() : appFile.j();
    }

    public int getCount() {
        return this.a.size();
    }

    public Object getItem(int i) {
        try {
            return this.a.get(i);
        } catch (Exception unused) {
            return null;
        }
    }

    public long getItemId(int i) {
        return 0;
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f3772b.inflate(C6676OooO0o.o00Oo0("sodk_picker_entry"), (ViewGroup) null);
        }
        ChooseDocListItemView chooseDocListItemView = (ChooseDocListItemView) view;
        chooseDocListItemView.a();
        chooseDocListItemView.setUseControls(this.c);
        f fVar = this.a.get(i);
        fVar.f3951b = i;
        ((ImageView) view.findViewById(C6676OooO0o.ooOO("icon"))).setImageResource(a(fVar.a));
        Utilities.setFilenameText((SOTextView) view.findViewById(C6676OooO0o.ooOO("name")), fVar.a.f3684b);
        view.setTag(fVar);
        view.findViewById(C6676OooO0o.ooOO("control_delete")).setTag(fVar);
        view.findViewById(C6676OooO0o.ooOO("control_rename")).setTag(fVar);
        view.findViewById(C6676OooO0o.ooOO("control_copy")).setTag(fVar);
        view.findViewById(C6676OooO0o.ooOO("control_share")).setTag(fVar);
        view.findViewById(C6676OooO0o.ooOO("control_logout")).setTag(fVar);
        return view;
    }

    public void a() {
        this.a.clear();
        notifyDataSetChanged();
    }

    public void a(f fVar) {
        this.a.add(fVar);
        notifyDataSetChanged();
    }
}
