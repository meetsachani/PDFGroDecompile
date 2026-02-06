package oOOO0O0O.o0oOoo0;

import android.app.Activity;
import android.os.Environment;
import android.util.Log;
import com.itextpdf.text.pdf.BsUTWEAMAI;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6414cWbN6pumKk;
import oOOO0O0O.o0oo00oO.C6474R7N8DF4OVS;
import oOOO0O0O.o0oo0ooo.C6635BsUTWEAMAI;
import oOOO0O0O.o0ooO0OO.o000000O;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6416BsUTWEAMAI {
    @NotNull
    private final Activity activity;
    @NotNull
    private final C6414cWbN6pumKk callback;
    @NotNull
    private final List<MasterDocsEntity> documents;
    @NotNull
    private final ExecutorService executor;
    @NotNull
    private final String mergedFileName;
    @Nullable
    private String mergedFilePath;
    private int totalPages;

    public C6416BsUTWEAMAI(Activity activity2, String str, ArrayList arrayList, C6474R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        C8255OooO0o0.OooOOO0(str, "mergedFileName");
        this.activity = activity2;
        this.mergedFileName = str;
        this.documents = arrayList;
        this.callback = r7n8df4ovs;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C8255OooO0o0.OooOO0o(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = newSingleThreadExecutor;
    }

    public static void HISPj7KHQ7(C6416BsUTWEAMAI bsUTWEAMAI) {
        try {
            bsUTWEAMAI.R7N8DF4OVS();
            bsUTWEAMAI.BsUTWEAMAI();
        } catch (Exception e) {
            e.printStackTrace();
            bsUTWEAMAI.callback.onFailure(e);
        }
    }

    public static Unit Wja3o2vx62(File file, C6416BsUTWEAMAI bsUTWEAMAI, Long l) {
        C6416BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        if (l != null) {
            long longValue = l.longValue();
            String name = file.getName();
            C8255OooO0o0.OooOO0o(name, "getName(...)");
            String absolutePath = file.getAbsolutePath();
            C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
            MasterDocsEntity masterDocsEntity = r1;
            MasterDocsEntity masterDocsEntity2 = new MasterDocsEntity(longValue, name, absolutePath, file.isDirectory(), file.lastModified(), file.length(), OyIbF7L6XB.Oooo0(file), C8259OooOO0O.OooOoo(file), false, false, System.currentTimeMillis(), false, false, false, (MasterDocsEntity.AdContent) null, 24576, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOooo(bsUTWEAMAI2.activity).insert(masterDocsEntity);
            bsUTWEAMAI2.callback.HISPj7KHQ7(file, l.longValue());
        } else {
            bsUTWEAMAI2.callback.onFailure(new Exception("File not scanned by Media Scanner"));
        }
        return Unit.INSTANCE;
    }

    public static o000000O eyd3OXAZgV(MasterDocsEntity masterDocsEntity) {
        if (!masterDocsEntity.isProtected()) {
            return new o000000O(masterDocsEntity.getFilePath(), (byte[]) null);
        }
        String filePath = masterDocsEntity.getFilePath();
        byte[] bytes = masterDocsEntity.getPassword().getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
        o000000O o000000o = new o000000O(filePath, bytes);
        o000000O.OooOO0O = true;
        return o000000o;
    }

    public final void BsUTWEAMAI() {
        String str = this.mergedFilePath;
        File file = str != null ? new File(str) : null;
        C6635BsUTWEAMAI bsUTWEAMAI = new C6635BsUTWEAMAI();
        BsUTWEAMAI bsUTWEAMAI2 = new BsUTWEAMAI(bsUTWEAMAI, new FileOutputStream(file));
        bsUTWEAMAI.open();
        for (MasterDocsEntity eyd3OXAZgV : this.documents) {
            o000000O eyd3OXAZgV2 = eyd3OXAZgV(eyd3OXAZgV);
            int R7N8DF4OVS = eyd3OXAZgV2.OyIbF7L6XB.R7N8DF4OVS();
            int i = 1;
            if (1 <= R7N8DF4OVS) {
                while (true) {
                    bsUTWEAMAI2.Oooo0OO(bsUTWEAMAI2.OoooOO0(eyd3OXAZgV2, i));
                    this.callback.getClass();
                    if (i == R7N8DF4OVS) {
                        break;
                    }
                    i++;
                }
            }
            eyd3OXAZgV2.R7N8DF4OVS();
        }
        bsUTWEAMAI.close();
        if (file == null || !file.exists() || file.isDirectory()) {
            this.callback.onFailure(new Exception("Output file was corrupted"));
        } else {
            C8259OooOO0O.o00Oo0(this.activity, C8368OooOo0o.Oooo0o0(file), C6378HISPj7KHQ7.OooO0O0(), new C2516DxDJysLV5r(11, file, this));
        }
    }

    public final void DxDJysLV5r() {
        this.executor.execute(new C4299cWbN6pumKk(this, 21));
    }

    public final void R7N8DF4OVS() {
        this.totalPages = 0;
        for (MasterDocsEntity eyd3OXAZgV : this.documents) {
            try {
                o000000O eyd3OXAZgV2 = eyd3OXAZgV(eyd3OXAZgV);
                this.totalPages += eyd3OXAZgV2.OyIbF7L6XB.R7N8DF4OVS();
                eyd3OXAZgV2.R7N8DF4OVS();
            } catch (IOException e) {
                Log.e(C6416BsUTWEAMAI.class.getSimpleName(), "Failed to read PDF: 16842794 : ERROR : " + e.getMessage());
            }
        }
        File file = new File(Environment.getExternalStorageDirectory(), "/Documents/AllPdf/Merged/");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.mergedFilePath = new File(file, C2371HISPj7KHQ7.OyIbF7L6XB(this.mergedFileName, ".pdf")).getAbsolutePath();
        this.callback.getClass();
    }

    public final void cWbN6pumKk() {
        this.executor.shutdownNow();
    }
}
