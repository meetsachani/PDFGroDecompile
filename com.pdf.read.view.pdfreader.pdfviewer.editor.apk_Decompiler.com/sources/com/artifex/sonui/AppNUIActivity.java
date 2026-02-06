package com.artifex.sonui;

import android.content.Intent;
import android.os.Bundle;
import com.artifex.sonui.editor.NUIActivity;
import com.artifex.sonui.editor.NUIView;
import com.artifex.sonui.editor.Utilities;

public class AppNUIActivity extends NUIActivity {
    private static g a;

    /* renamed from: b  reason: collision with root package name */
    private static h f3728b;
    private d c;
    private a d;

    public static void a() {
        if (f3728b == null) {
            h hVar = new h();
            f3728b = hVar;
            Utilities.setPersistentStorage(hVar);
        }
        if (a == null) {
            g gVar = new g();
            a = gVar;
            Utilities.setDataLeakHandlers(gVar);
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        a aVar = this.d;
        if (aVar == null || i != aVar.a()) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        boolean a2 = this.d.a(i, i2, intent, this);
        NUIView nUIView = this.mNUIView;
        if (nUIView != null) {
            nUIView.setVisibility(a2 ? 0 : 4);
        }
    }

    public void onCreate(Bundle bundle) {
        a();
        super.onCreate(bundle);
    }

    public void onDestroy() {
        d dVar = this.c;
        if (dVar != null) {
            dVar.a();
        }
        super.onDestroy();
    }

    public void onResume() {
        d dVar = this.c;
        if (dVar != null) {
            dVar.b();
        }
        setConfigurableButtons();
        super.onResume();
    }
}
