package com.mbridge.msdk.video.dynview.util.draw;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.video.dynview.c;
import com.mbridge.msdk.video.dynview.shape.a;
import java.util.List;
import java.util.Map;

public class a {
    private static volatile a d;
    /* access modifiers changed from: private */
    public View a;

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f6085b;
    private Bitmap c;

    /* renamed from: com.mbridge.msdk.video.dynview.util.draw.a$a  reason: collision with other inner class name */
    public class C0249a implements Runnable {
        final /* synthetic */ Bitmap a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f6086b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;

        /* renamed from: com.mbridge.msdk.video.dynview.util.draw.a$a$a  reason: collision with other inner class name */
        public class C0250a implements Runnable {
            final /* synthetic */ a.b a;

            public C0250a(a.b bVar) {
                this.a = bVar;
            }

            public void run() {
                if (a.this.a != null && this.a.a() != null) {
                    a.this.a.setBackground(this.a.a());
                }
            }
        }

        public C0249a(Bitmap bitmap, int i, float f, float f2) {
            this.a = bitmap;
            this.f6086b = i;
            this.c = f;
            this.d = f2;
        }

        public void run() {
            try {
                Bitmap a2 = y.a(this.a, 10);
                Bitmap a3 = y.a(this.a, 10);
                a.b a4 = com.mbridge.msdk.video.dynview.shape.a.a();
                a4.a(this.f6086b).b(a2).a(a3);
                if (this.f6086b == 2) {
                    float f = this.c;
                    float f2 = this.d;
                    if (f > f2) {
                        a4.b(f).a(this.d);
                    } else {
                        a4.b(f2).a(this.c);
                    }
                } else {
                    a4.b(this.c).a(this.d);
                }
                if (a.this.a != null) {
                    a.this.a.post(new C0250a(a4));
                }
            } catch (Exception e2) {
                o0.b("ChoiceOneDrawBitBg", e2.getMessage());
            }
        }
    }

    private a() {
    }

    public void b() {
        if (this.a != null) {
            this.a = null;
        }
        Bitmap bitmap = this.f6085b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f6085b.recycle();
            this.f6085b = null;
        }
        Bitmap bitmap2 = this.c;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.c.recycle();
            this.c = null;
        }
    }

    public static a a() {
        a aVar;
        if (d != null) {
            return d;
        }
        synchronized (a.class) {
            try {
                if (d == null) {
                    d = new a();
                }
                aVar = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public void a(Map<String, Bitmap> map, c cVar, View view) {
        if (view != null && cVar != null && map != null && map.size() != 0 && map.size() >= 2 && cVar.b() != null && cVar.b().size() >= 2) {
            this.a = view;
            int h = cVar.h();
            float m = cVar.m();
            float k = cVar.k();
            try {
                List<CampaignEx> b2 = cVar.b();
                String str = "";
                String md5 = b2.get(0) != null ? SameMD5.getMD5(b2.get(0).getImageUrl()) : str;
                if (b2.get(1) != null) {
                    str = SameMD5.getMD5(b2.get(1).getImageUrl());
                }
                Bitmap bitmap = (TextUtils.isEmpty(md5) || !map.containsKey(md5)) ? null : map.get(md5);
                Bitmap bitmap2 = (TextUtils.isEmpty(str) || !map.containsKey(str)) ? null : map.get(str);
                if (bitmap != null && !bitmap.isRecycled() && bitmap2 != null && !bitmap2.isRecycled()) {
                    a(h, m, k, bitmap, bitmap2);
                }
            } catch (Exception e) {
                o0.b("ChoiceOneDrawBitBg", e.getMessage());
            }
        }
    }

    private synchronized void a(int i, float f, float f2, Bitmap bitmap, Bitmap bitmap2) {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new C0249a(bitmap, i, f, f2));
        } catch (Exception e) {
            o0.a("ChoiceOneDrawBitBg", e.getMessage());
        }
        return;
    }
}
