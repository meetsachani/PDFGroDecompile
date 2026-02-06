package com.mbridge.msdk.video.dynview;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

public class c {
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private String f6061b;
    private int c;
    private float d;
    private float e;
    private int f;
    private int g;
    private View h;
    private List<CampaignEx> i;
    private int j;
    private boolean k;
    private List<String> l;
    private int m;
    private String n;
    private int o;
    private int p;
    private String q;

    public static class b implements C0242c {
        /* access modifiers changed from: private */
        public Context a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f6062b;
        /* access modifiers changed from: private */
        public int c;
        /* access modifiers changed from: private */
        public float d;
        /* access modifiers changed from: private */
        public float e;
        /* access modifiers changed from: private */
        public int f;
        /* access modifiers changed from: private */
        public int g;
        /* access modifiers changed from: private */
        public View h;
        /* access modifiers changed from: private */
        public List<CampaignEx> i;
        /* access modifiers changed from: private */
        public int j;
        /* access modifiers changed from: private */
        public boolean k;
        /* access modifiers changed from: private */
        public List<String> l;
        /* access modifiers changed from: private */
        public int m;
        /* access modifiers changed from: private */
        public String n;
        /* access modifiers changed from: private */
        public int o;
        /* access modifiers changed from: private */
        public int p = 1;
        /* access modifiers changed from: private */
        public String q;

        public c build() {
            return new c(this);
        }

        public C0242c fileDirs(List<String> list) {
            this.l = list;
            return this;
        }

        public C0242c orientation(int i2) {
            this.f = i2;
            return this;
        }

        public C0242c a(Context context) {
            this.a = context.getApplicationContext();
            return this;
        }

        public C0242c b(int i2) {
            this.c = i2;
            return this;
        }

        public C0242c c(String str) {
            this.f6062b = str;
            return this;
        }

        public C0242c d(int i2) {
            this.m = i2;
            return this;
        }

        public C0242c e(int i2) {
            this.p = i2;
            return this;
        }

        public C0242c f(int i2) {
            this.o = i2;
            return this;
        }

        public C0242c a(float f2) {
            this.e = f2;
            return this;
        }

        public C0242c b(float f2) {
            this.d = f2;
            return this;
        }

        public C0242c c(int i2) {
            this.g = i2;
            return this;
        }

        public C0242c a(View view) {
            this.h = view;
            return this;
        }

        public C0242c b(String str) {
            this.q = str;
            return this;
        }

        public C0242c a(List<CampaignEx> list) {
            this.i = list;
            return this;
        }

        public C0242c a(int i2) {
            this.j = i2;
            return this;
        }

        public C0242c a(boolean z) {
            this.k = z;
            return this;
        }

        public C0242c a(String str) {
            this.n = str;
            return this;
        }
    }

    /* renamed from: com.mbridge.msdk.video.dynview.c$c  reason: collision with other inner class name */
    public interface C0242c {
        C0242c a(float f);

        C0242c a(int i);

        C0242c a(Context context);

        C0242c a(View view);

        C0242c a(String str);

        C0242c a(List<CampaignEx> list);

        C0242c a(boolean z);

        C0242c b(float f);

        C0242c b(int i);

        C0242c b(String str);

        c build();

        C0242c c(int i);

        C0242c c(String str);

        C0242c d(int i);

        C0242c e(int i);

        C0242c f(int i);

        C0242c fileDirs(List<String> list);

        C0242c orientation(int i);
    }

    public static b a() {
        return new b();
    }

    public List<CampaignEx> b() {
        return this.i;
    }

    public Context c() {
        return this.a;
    }

    public List<String> d() {
        return this.l;
    }

    public int e() {
        return this.o;
    }

    public String f() {
        return this.f6061b;
    }

    public int g() {
        return this.c;
    }

    public int h() {
        return this.f;
    }

    public View i() {
        return this.h;
    }

    public int j() {
        return this.g;
    }

    public float k() {
        return this.d;
    }

    public int l() {
        return this.j;
    }

    public float m() {
        return this.e;
    }

    public String n() {
        return this.q;
    }

    public int o() {
        return this.p;
    }

    public boolean p() {
        return this.k;
    }

    private c(b bVar) {
        this.e = bVar.e;
        this.d = bVar.d;
        this.f = bVar.f;
        this.g = bVar.g;
        this.a = bVar.a;
        this.f6061b = bVar.f6062b;
        this.c = bVar.c;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
        this.m = bVar.m;
        this.n = bVar.n;
        this.o = bVar.o;
        this.p = bVar.p;
        this.q = bVar.q;
    }
}
