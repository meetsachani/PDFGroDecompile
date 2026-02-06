package oOOO0O0O.o0oOoo0;

import android.app.Activity;
import android.util.Log;
import com.ironsource.vc;
import com.itextpdf.text.pdf.BsUTWEAMAI;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6414cWbN6pumKk;
import oOOO0O0O.o0oo00oO.C6474R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6635BsUTWEAMAI;
import oOOO0O0O.o0ooO0OO.o000000O;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6421cWbN6pumKk {
    @NotNull
    private final Activity activity;
    @NotNull
    private final C6414cWbN6pumKk callback;
    @NotNull
    private final ExecutorService executor;
    @NotNull
    private final String fileName;
    @Nullable
    private String generatedPDFPath;
    @Nullable
    private final ArrayList<Integer> numberPage;
    @NotNull
    private final String password;
    @NotNull
    private final String pdfPath;
    private int totalPages;

    public C6421cWbN6pumKk(Activity activity2, String str, String str2, String str3, ArrayList arrayList, C6474R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        C8255OooO0o0.OooOOO0(str2, "password");
        C8255OooO0o0.OooOOO0(str3, vc.c.f5292b);
        this.activity = activity2;
        this.pdfPath = str;
        this.password = str2;
        this.fileName = str3;
        this.numberPage = arrayList;
        this.callback = r7n8df4ovs;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C8255OooO0o0.OooOO0o(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = newSingleThreadExecutor;
    }

    public static Unit HISPj7KHQ7(File file, C6421cWbN6pumKk cwbn6pumkk, Long l) {
        C6421cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        if (l != null) {
            long longValue = l.longValue();
            String name = file.getName();
            C8255OooO0o0.OooOO0o(name, "getName(...)");
            String absolutePath = file.getAbsolutePath();
            C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
            MasterDocsEntity masterDocsEntity = r1;
            MasterDocsEntity masterDocsEntity2 = new MasterDocsEntity(longValue, name, absolutePath, file.isDirectory(), file.lastModified(), file.length(), OyIbF7L6XB.Oooo0(file), C8259OooOO0O.OooOoo(file), false, false, System.currentTimeMillis(), false, false, false, (MasterDocsEntity.AdContent) null, 24576, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOooo(cwbn6pumkk2.activity).insert(masterDocsEntity);
            cwbn6pumkk2.callback.HISPj7KHQ7(file, l.longValue());
        } else {
            cwbn6pumkk2.callback.onFailure(new Exception("File not scanned by Media Scanner"));
        }
        return Unit.INSTANCE;
    }

    public static void Wja3o2vx62(C6421cWbN6pumKk cwbn6pumkk) {
        try {
            Log.d(cwbn6pumkk.getClass().getSimpleName(), "Starting PDF split operation");
            cwbn6pumkk.DxDJysLV5r();
            cwbn6pumkk.R7N8DF4OVS();
        } catch (Exception e) {
            Log.e(cwbn6pumkk.getClass().getSimpleName(), "Split operation failed", e);
            e.printStackTrace();
            cwbn6pumkk.callback.onFailure(e);
        }
    }

    public final void BsUTWEAMAI() {
        this.executor.shutdownNow();
    }

    public final void DxDJysLV5r() {
        ArrayList<Integer> arrayList = this.numberPage;
        int size = arrayList != null ? arrayList.size() : 0;
        this.totalPages = size;
        if (size != 0) {
            File file = new File(C6378HISPj7KHQ7.OyIbF7L6XB());
            if (!file.exists()) {
                file.mkdirs();
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList<Integer> arrayList3 = this.numberPage;
            if (arrayList3 != null && (!arrayList3.isEmpty())) {
                arrayList2.add(OooOO0.o00000oO(arrayList3));
                arrayList2.add(OooOO0.o000OO(arrayList3));
            }
            this.generatedPDFPath = new File(file, C2371HISPj7KHQ7.OyIbF7L6XB(this.fileName, ".pdf")).getAbsolutePath();
            this.callback.getClass();
        }
    }

    public final void R7N8DF4OVS() {
        String str = this.generatedPDFPath;
        File file = str != null ? new File(str) : null;
        C6635BsUTWEAMAI bsUTWEAMAI = new C6635BsUTWEAMAI();
        BsUTWEAMAI bsUTWEAMAI2 = new BsUTWEAMAI(bsUTWEAMAI, new FileOutputStream(file));
        bsUTWEAMAI.open();
        try {
            String str2 = this.pdfPath;
            byte[] bytes = this.password.getBytes(eyd3OXAZgV.HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
            o000000O o000000o = new o000000O(str2, bytes);
            o000000O.OooOO0O = true;
            ArrayList<Integer> arrayList = this.numberPage;
            if (arrayList != null) {
                int i = 0;
                for (T next : arrayList) {
                    int i2 = i + 1;
                    if (i >= 0) {
                        Integer num = (Integer) next;
                        if (num != null && num.intValue() >= 0 && num.intValue() < o000000o.OyIbF7L6XB.R7N8DF4OVS()) {
                            bsUTWEAMAI2.Oooo0OO(bsUTWEAMAI2.OoooOO0(o000000o, num.intValue() + 1));
                            C6414cWbN6pumKk cwbn6pumkk = this.callback;
                            int i3 = (i2 * 100) / this.totalPages;
                            cwbn6pumkk.getClass();
                        }
                        i = i2;
                    } else {
                        OooOO0O.o00oO0O();
                        throw null;
                    }
                }
            }
            o000000o.R7N8DF4OVS();
            bsUTWEAMAI.close();
            if (C3595DxDJysLV5r.OooOOO0(this.generatedPDFPath)) {
                File file2 = new File(String.valueOf(this.generatedPDFPath));
                if (!file2.exists() || file2.isDirectory()) {
                    this.callback.onFailure(new Exception("Output file was corrupted"));
                } else {
                    C8259OooOO0O.o00Oo0(this.activity, C8368OooOo0o.Oooo0o0(file2), C6378HISPj7KHQ7.OooO0O0(), new C2516DxDJysLV5r(12, file2, this));
                }
            } else {
                this.callback.onFailure(new Exception("Output file path was null or empty"));
            }
        } catch (Exception unused) {
            bsUTWEAMAI.close();
        }
    }

    public final void eyd3OXAZgV() {
        this.executor.execute(new C4299cWbN6pumKk(this, 23));
    }
}
