package com.artifex.solib;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import com.artifex.mupdf.fitz.Document;
import com.artifex.mupdf.fitz.Outline;
import com.artifex.mupdf.fitz.PDFAnnotation;
import com.artifex.mupdf.fitz.PDFDocument;
import com.artifex.mupdf.fitz.PDFObject;
import com.artifex.mupdf.fitz.PDFPage;
import com.artifex.mupdf.fitz.Page;
import com.artifex.mupdf.fitz.SeekableInputOutputStream;
import com.artifex.mupdf.fitz.SeekableInputStream;
import com.artifex.solib.r;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class c extends SODoc {
    private static String G = "yyyy-MM-dd HH:mm";
    /* access modifiers changed from: private */
    public int A = 0;
    /* access modifiers changed from: private */
    public boolean B = true;
    /* access modifiers changed from: private */
    public boolean C;
    /* access modifiers changed from: private */
    public boolean D;
    private List<Integer> E = new ArrayList();
    private String F = null;
    public PDFDocument.JsEventListener a = new PDFDocument.JsEventListener() {
        public void onAlert(String str) {
            if (c.this.l != null) {
                c.this.l.a(str);
            }
        }
    };

    /* renamed from: b  reason: collision with root package name */
    int f3660b = 0;
    /* access modifiers changed from: private */
    public Document d = null;
    /* access modifiers changed from: private */
    public ArrayList<e> e = new ArrayList<>();
    private r f = null;
    /* access modifiers changed from: private */
    public int g = 0;
    /* access modifiers changed from: private */
    public int h = 0;
    private boolean i = false;
    /* access modifiers changed from: private */
    public l j = null;
    /* access modifiers changed from: private */
    public Context k;
    /* access modifiers changed from: private */
    public a l = null;
    private long m;
    private String n = null;
    /* access modifiers changed from: private */
    public boolean o;
    /* access modifiers changed from: private */
    public long p = 0;
    private boolean q;
    private boolean r = false;
    private int s = -1;
    private int t = -1;
    /* access modifiers changed from: private */
    public boolean u;
    /* access modifiers changed from: private */
    public String v;
    private boolean w;
    /* access modifiers changed from: private */
    public boolean x;
    /* access modifiers changed from: private */
    public p y;
    /* access modifiers changed from: private */
    public int z = 0;

    public interface a {
        void a(String str);
    }

    public interface b {
        void a(int i, int i2, int i3, String str, String str2, float f, float f2);
    }

    /* renamed from: com.artifex.solib.c$c  reason: collision with other inner class name */
    public interface C0026c {
        void a();
    }

    public c(Looper looper, l lVar, Context context) {
        super(0);
        this.j = lVar;
        this.k = context;
        this.g = 0;
        this.h = 0;
        long currentTimeMillis = System.currentTimeMillis();
        this.m = currentTimeMillis;
        this.p = currentTimeMillis;
        this.f = new r(looper);
    }

    /* access modifiers changed from: private */
    public void Q() {
        this.e.get(this.z).a(-1);
        int i2 = this.x ? this.z - 1 : this.z + 1;
        this.z = i2;
        if (i2 < 0) {
            this.z = r() - 1;
        }
        if (this.z >= r()) {
            this.z = 0;
        }
        this.B = true;
        ((Activity) this.k).runOnUiThread(new Runnable() {
            public void run() {
                if (c.this.y != null) {
                    c.this.y.a(c.this.z);
                }
            }
        });
    }

    public static int a(PDFDocument pDFDocument, String str, String str2, final SOSecureFS sOSecureFS) {
        try {
            final Object fileHandleForWriting = sOSecureFS.getFileHandleForWriting(str);
            pDFDocument.save((SeekableInputOutputStream) new SeekableInputOutputStream() {
                public long position() throws IOException {
                    return sOSecureFS.getFileOffset(fileHandleForWriting);
                }

                public int read(byte[] bArr) throws IOException {
                    return sOSecureFS.readFromFile(fileHandleForWriting, bArr);
                }

                public long seek(long j, int i) throws IOException {
                    long fileOffset = sOSecureFS.getFileOffset(fileHandleForWriting);
                    long fileLength = sOSecureFS.getFileLength(fileHandleForWriting);
                    if (i != 0) {
                        j = i != 1 ? i != 2 ? 0 : j + fileLength : j + fileOffset;
                    }
                    sOSecureFS.seekToFileOffset(fileHandleForWriting, j);
                    return j;
                }

                public void write(byte[] bArr, int i, int i2) throws IOException {
                    if (i == 0 && i2 == bArr.length) {
                        sOSecureFS.writeToFile(fileHandleForWriting, bArr);
                    } else {
                        sOSecureFS.writeToFile(fileHandleForWriting, Arrays.copyOfRange(bArr, i, i2));
                    }
                }
            }, str2);
            sOSecureFS.closeFile(fileHandleForWriting);
        } catch (Exception unused) {
        }
        return 0;
    }

    public static Document c(String str) {
        try {
            SOSecureFS a2 = k.a();
            return (a2 == null || !a2.isSecurePath(str)) ? Document.openDocument(str) : a(str, a2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ int k(c cVar) {
        int i2 = cVar.A;
        cVar.A = i2 - 1;
        return i2;
    }

    public static /* synthetic */ int t(c cVar) {
        int i2 = cVar.h;
        cVar.h = i2 + 1;
        return i2;
    }

    public void abortLoad() {
        k();
    }

    public void addHighlightAnnotation() {
        int k2 = e.k();
        if (k2 != -1) {
            this.e.get(k2).i();
            a(k2);
        }
    }

    public void cancelSearch() {
        this.u = false;
    }

    public void clearSelection() {
        int i2 = this.t;
        this.t = -1;
        this.s = -1;
        if (i2 != -1) {
            this.e.get(i2).j();
        }
        int k2 = e.k();
        if (k2 != -1) {
            this.e.get(k2).l();
        }
    }

    public void createInkAnnotation(int i2, SOPoint[] sOPointArr, float f2, int i3) {
        this.e.get(i2).a(sOPointArr, f2, i3);
        a(i2);
    }

    public void createTextAnnotationAt(PointF pointF, int i2) {
        this.e.get(i2).a(pointF, getAuthor());
        a(i2);
    }

    public void deleteHighlightAnnotation() {
    }

    public Document e() {
        return this.d;
    }

    public void finalize() throws Throwable {
    }

    public long g() {
        return this.p;
    }

    public String getAuthor() {
        return this.F;
    }

    public boolean getHasBeenModified() {
        return this.r;
    }

    public SOPage getPage(int i2, SOPageListener sOPageListener) {
        e eVar = this.e.get(i2);
        eVar.a(sOPageListener);
        return eVar;
    }

    public String getSelectionAnnotationAuthor() {
        PDFAnnotation m2 = m();
        if (m2 != null) {
            return m2.getAuthor();
        }
        return null;
    }

    public String getSelectionAnnotationComment() {
        PDFAnnotation m2 = m();
        if (m2 != null) {
            return m2.getContents();
        }
        return null;
    }

    public String getSelectionAnnotationDate() {
        PDFAnnotation m2 = m();
        if (m2 == null) {
            return null;
        }
        try {
            return new SimpleDateFormat(G).format(m2.getModificationDate());
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean getSelectionCanBeAbsolutelyPositioned() {
        return false;
    }

    public boolean getSelectionCanBeDeleted() {
        return (this.t == -1 || this.s == -1) ? false : true;
    }

    public boolean getSelectionCanBeResized() {
        return false;
    }

    public boolean getSelectionCanBeRotated() {
        return false;
    }

    public boolean getSelectionHasAssociatedPopup() {
        PDFAnnotation m2 = m();
        if (m2 == null || m2.getType() != 0) {
            return m2 != null && m2.getType() == 8;
        }
        return true;
    }

    public boolean getSelectionIsAlterableTextSelection() {
        return e.k() != -1;
    }

    public boolean i() {
        return b(this.d) != null;
    }

    public boolean j() {
        return i();
    }

    public int l() {
        return this.t;
    }

    public boolean n() {
        int i2 = this.t;
        return i2 != -1 && this.e.get(i2).c(this.s).getType() == 12;
    }

    public void o() {
        this.u = false;
    }

    public void processKeyCommand(int i2) {
    }

    public boolean providePassword(String str) {
        if (!this.d.authenticatePassword(str)) {
            l lVar = this.j;
            if (lVar != null) {
                lVar.a(4096, 0);
            }
            return false;
        }
        v();
        w();
        return true;
    }

    public int q() {
        this.u = true;
        this.C = false;
        this.D = false;
        d().a((r.a) new r.a() {
            public void a() {
                int i = 0;
                while (c.this.u) {
                    int a2 = ((e) c.this.e.get(c.this.z)).a(c.this.v);
                    if (a2 == 0) {
                        i++;
                        if (i != c.this.r()) {
                            c.this.Q();
                        }
                    } else {
                        if (c.this.B) {
                            if (c.this.x) {
                                int unused = c.this.A = a2 - 1;
                            } else {
                                int unused2 = c.this.A = 0;
                            }
                            boolean unused3 = c.this.B = false;
                        } else {
                            if (c.this.x) {
                                c.k(c.this);
                            } else {
                                c.l(c.this);
                            }
                            if (c.this.A < 0 || c.this.A >= a2) {
                                if (c.this.x) {
                                    if (c.this.z != 0) {
                                        c.this.Q();
                                    }
                                } else if (c.this.z != c.this.r() - 1) {
                                    c.this.Q();
                                }
                                c.this.Q();
                            }
                        }
                        boolean unused4 = c.this.D = true;
                        return;
                    }
                    boolean unused5 = c.this.u = false;
                    return;
                }
                boolean unused6 = c.this.C = true;
            }

            public void run() {
                if (c.this.C) {
                    if (c.this.y != null) {
                        c.this.y.e();
                    }
                } else if (c.this.D) {
                    ((e) c.this.e.get(c.this.z)).a(c.this.A);
                    Rect a2 = ((e) c.this.e.get(c.this.z)).a();
                    if (c.this.y != null) {
                        c.this.y.a(c.this.z, ((e) c.this.e.get(c.this.z)).a(a2));
                    }
                    boolean unused = c.this.u = false;
                } else if (c.this.y != null) {
                    c.this.y.a();
                }
            }
        });
        return 0;
    }

    public int r() {
        return this.c;
    }

    public void selectionDelete() {
        int i2 = this.t;
        if (i2 != -1 && this.s != -1) {
            e eVar = this.e.get(i2);
            eVar.a(eVar.c(this.s));
            a(this.t);
            if (this.e.get(this.t).e(12) == 0) {
                g(this.t);
            }
            clearSelection();
        }
    }

    public boolean setAuthor(String str) {
        this.F = str;
        return true;
    }

    public void setSelectionAnnotationComment(String str) {
        PDFAnnotation m2 = m();
        if (m2 != null && str != null) {
            String contents = m2.getContents();
            if (!(contents == null || contents.compareTo(str) == 0)) {
                m2.setContents(str);
                m2.setModificationDate(new Date());
            }
            a(this.s);
        }
    }

    public void u() {
        int size = this.e.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.e.get(i2).e(12) > 0) {
                this.e.get(i2).h();
                a(i2);
            }
        }
        this.E.clear();
    }

    public void v() {
        PDFDocument b2;
        this.g = this.d.countPages();
        if (ConfigOptions.a().x() && (b2 = b(this.d)) != null) {
            b2.enableJs();
            b2.setJsEventListener(this.a);
        }
    }

    public void w() {
        if (this.i) {
            l lVar = this.j;
            if (lVar != null) {
                lVar.a();
                return;
            }
            return;
        }
        d().a((r.a) new r.a() {

            /* renamed from: b  reason: collision with root package name */
            private boolean f3664b = false;

            public void a() {
                if (c.this.h < c.this.g) {
                    c.this.a(c.this.d.loadPage(c.this.h));
                    if (((e) c.this.e.get(c.this.h)).e(12) > 0) {
                        c cVar = c.this;
                        cVar.f(cVar.h);
                        return;
                    }
                    return;
                }
                this.f3664b = true;
            }

            public void run() {
                if (!this.f3664b) {
                    c.t(c.this);
                    if (c.this.j != null) {
                        c.this.j.a(c.this.h);
                    }
                    c.this.w();
                } else if (c.this.j != null) {
                    c.this.j.a();
                }
            }
        });
    }

    public boolean x() {
        if (!(e() instanceof PDFDocument)) {
            return false;
        }
        PDFObject trailer = ((PDFDocument) e()).getTrailer();
        if (!a(trailer)) {
            trailer = trailer.get("Root");
        }
        if (!a(trailer)) {
            trailer = trailer.get("AcroForm");
        }
        if (!a(trailer)) {
            trailer = trailer.get("XFA");
        }
        return !a(trailer);
    }

    public boolean y() {
        if (!(e() instanceof PDFDocument)) {
            return false;
        }
        PDFObject trailer = ((PDFDocument) e()).getTrailer();
        if (!a(trailer)) {
            trailer = trailer.get("Root");
        }
        if (!a(trailer)) {
            trailer = trailer.get("AcroForm");
        }
        if (!a(trailer)) {
            trailer = trailer.get("Fields");
        }
        return !a(trailer) && trailer.size() > 0;
    }

    public String z() {
        return "yyyy-MM-dd HH:mm";
    }

    public static PDFDocument b(Document document) {
        try {
            return (PDFDocument) document;
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void f(int i2) {
        Integer num = new Integer(i2);
        if (!this.E.contains(num)) {
            this.E.add(num);
        }
    }

    public static /* synthetic */ int l(c cVar) {
        int i2 = cVar.A;
        cVar.A = i2 + 1;
        return i2;
    }

    public int a(b bVar) {
        if (bVar != null) {
            try {
                this.f3660b = 0;
                a(this.d.loadOutline(), this.f3660b, bVar);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public r d() {
        return this.f;
    }

    public boolean h() {
        return this.q;
    }

    public void k() {
        this.i = true;
        r rVar = this.f;
        if (rVar != null) {
            rVar.c();
            this.f = null;
        }
        ArrayList<e> arrayList = this.e;
        if (arrayList != null) {
            Iterator<e> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().m();
            }
            this.e.clear();
            this.e = null;
        }
        Document document = this.d;
        if (document != null) {
            PDFDocument b2 = b(document);
            if (b2 != null) {
                b2.disableJs();
            }
            this.d.destroy();
        }
        this.g = 0;
        this.h = 0;
        this.d = null;
    }

    public PDFAnnotation m() {
        int i2 = this.t;
        if (i2 == -1 || this.s == -1 || i2 >= this.e.size()) {
            return null;
        }
        return this.e.get(this.t).c(this.s);
    }

    public boolean p() {
        return this.u;
    }

    public void s() {
        int k2 = e.k();
        if (k2 != -1) {
            this.e.get(k2).g();
            a(k2);
            f(k2);
        }
    }

    public boolean t() {
        return !this.E.isEmpty();
    }

    private void g(int i2) {
        Integer num = new Integer(i2);
        if (this.E.contains(num)) {
            this.E.remove(num);
        }
    }

    public String b() {
        return this.n;
    }

    public void c() {
        this.f.a();
    }

    public void d(boolean z2) {
        if (!this.u) {
            this.x = z2;
            return;
        }
        throw new IllegalArgumentException("Search already in progess");
    }

    public boolean f() {
        return this.o;
    }

    public long a() {
        return this.m;
    }

    public void b(final int i2) {
        new Handler().post(new Runnable() {
            public void run() {
                c.this.d(i2);
                c.this.e(i2);
                if (c.this.j != null) {
                    l p = c.this.j;
                    int i = i2;
                    p.b(i, i);
                }
            }
        });
    }

    public void c(boolean z2) {
        if (!this.u) {
            this.w = z2;
            return;
        }
        throw new IllegalArgumentException("Search already in progess");
    }

    public void b(String str) {
        if (!this.u) {
            if (!str.equalsIgnoreCase(this.v)) {
                this.A = 0;
                this.z = 0;
                this.B = true;
            }
            this.v = str;
            return;
        }
        throw new IllegalArgumentException("Search already in progess");
    }

    private static Document a(String str, final SOSecureFS sOSecureFS) {
        try {
            final Object fileHandleForReading = sOSecureFS.getFileHandleForReading(str);
            return Document.openDocument((SeekableInputStream) new SeekableInputStream() {
                public long position() throws IOException {
                    return sOSecureFS.getFileOffset(fileHandleForReading);
                }

                public int read(byte[] bArr) throws IOException {
                    return sOSecureFS.readFromFile(fileHandleForReading, bArr);
                }

                public long seek(long j, int i) throws IOException {
                    long fileOffset = sOSecureFS.getFileOffset(fileHandleForReading);
                    long fileLength = sOSecureFS.getFileLength(fileHandleForReading);
                    if (i != 0) {
                        j = i != 1 ? i != 2 ? 0 : j + fileLength : j + fileOffset;
                    }
                    sOSecureFS.seekToFileOffset(fileHandleForReading, j);
                    return j;
                }
            }, a.g(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void b(String str, boolean z2, SODocSaveListener sODocSaveListener) {
        a(str, false, sODocSaveListener);
    }

    public void b(boolean z2) {
        this.r = z2;
    }

    public void a(final int i2) {
        d().a((r.a) new r.a() {
            public void a() {
                e eVar = (e) c.this.e.get(i2);
                if (eVar != null) {
                    eVar.b();
                }
            }

            public void run() {
                if (c.this.j != null) {
                    c.this.j.a();
                    l p = c.this.j;
                    int i = i2;
                    p.b(i, i);
                }
            }
        });
    }

    public void a(int i2, float f2, float f3) {
        if (this.u) {
            throw new IllegalArgumentException("Search already in progess");
        }
    }

    public void a(int i2, int i3) {
        this.t = i2;
        this.s = i3;
    }

    public void a(Document document) {
        this.d = document;
    }

    public void a(Page page) {
        this.e.add(new e(this, page, this.c));
        this.c = this.e.size();
    }

    public void a(a aVar) {
        this.l = aVar;
    }

    public void a(final C0026c cVar) {
        d().a((r.a) new r.a() {
            public void a() {
                String b2 = c.this.b();
                c.this.d.destroy();
                for (int i = 0; i < c.this.e.size(); i++) {
                    e eVar = (e) c.this.e.get(i);
                    if (eVar != null) {
                        eVar.m();
                    }
                }
                c.this.e.clear();
                Document unused = c.this.d = c.c(b2);
                int countPages = c.this.d.countPages();
                for (int i2 = 0; i2 < countPages; i2++) {
                    c.this.e.add(new e(this, (PDFPage) c.this.d.loadPage(i2), c.this.c));
                }
            }

            public void run() {
                cVar.a();
            }
        });
    }

    public void a(p pVar) {
        if (pVar == null) {
            cancelSearch();
            this.y = pVar;
        } else if (!this.u) {
            this.y = pVar;
        } else {
            throw new IllegalArgumentException("Search already in progess");
        }
    }

    public void a(String str) {
        this.n = str;
    }

    public void a(String str, final SODocSaveListener sODocSaveListener) {
        if (!i()) {
            SOLib.a(str.compareToIgnoreCase(b()) == 0 ? new Runnable() {
                public void run() {
                    sODocSaveListener.onComplete(0, 0);
                    long unused = c.this.p = System.currentTimeMillis();
                }
            } : a.a(b(), str, true) ? new Runnable() {
                public void run() {
                    sODocSaveListener.onComplete(0, 0);
                    long unused = c.this.p = System.currentTimeMillis();
                }
            } : new Runnable() {
                public void run() {
                    sODocSaveListener.onComplete(1, 795);
                }
            });
        } else {
            a(str, true, sODocSaveListener);
        }
    }

    public void a(String str, boolean z2, SODocSaveListener sODocSaveListener) {
        final PDFDocument b2 = b(this.d);
        if (b2 == null) {
            sODocSaveListener.onComplete(1, 0);
            return;
        }
        final boolean z3 = z2;
        final String str2 = str;
        final SODocSaveListener sODocSaveListener2 = sODocSaveListener;
        d().a((r.a) new r.a() {
            private int f;

            public void a() {
                String str;
                boolean unused = c.this.o = false;
                if (!z3 || !b2.canBeSavedIncrementally()) {
                    str = "";
                } else {
                    boolean unused2 = c.this.o = true;
                    str = "incremental";
                }
                String str2 = a.c(c.this.k) + File.separator + UUID.randomUUID() + ".pdf";
                if (str.equals("incremental")) {
                    a.a(c.this.b(), str2, true);
                }
                SOSecureFS a2 = k.a();
                if (a2 == null || !a2.isSecurePath(str2)) {
                    try {
                        b2.save(str2, str);
                        this.f = 0;
                    } catch (Exception unused3) {
                        this.f = 1;
                    }
                } else {
                    this.f = c.a(b2, str2, str, a2);
                }
                if (this.f == 0) {
                    c.this.b(false);
                    if (a.a(str2, str2, true)) {
                        a.e(str2);
                    }
                }
            }

            public void run() {
                SODocSaveListener sODocSaveListener = sODocSaveListener2;
                if (sODocSaveListener != null) {
                    int i = this.f;
                    if (i == 0) {
                        sODocSaveListener.onComplete(0, i);
                        long unused = c.this.p = System.currentTimeMillis();
                        return;
                    }
                    sODocSaveListener.onComplete(1, i);
                }
            }
        });
    }

    public void a(boolean z2) {
        this.q = z2;
    }

    private void a(Outline[] outlineArr, int i2, b bVar) {
        if (outlineArr != null && outlineArr.length > 0) {
            for (Outline outline : outlineArr) {
                float f2 = outline.x;
                float f3 = outline.y;
                int i3 = outline.page;
                if (i3 >= 0) {
                    Point sizeAtZoom = this.e.get(i3).sizeAtZoom(1.0d);
                    f2 = Math.min(Math.max(f2, 0.0f), (float) sizeAtZoom.x);
                    f3 = Math.min(Math.max(f3, 0.0f), (float) sizeAtZoom.y);
                }
                int i4 = this.f3660b + 1;
                this.f3660b = i4;
                bVar.a(i4, i2, outline.page, outline.title, outline.uri, f2, f3);
                a(outline.down, this.f3660b, bVar);
            }
        }
    }

    private boolean a(PDFObject pDFObject) {
        return pDFObject == null || pDFObject.equals(PDFObject.Null);
    }
}
