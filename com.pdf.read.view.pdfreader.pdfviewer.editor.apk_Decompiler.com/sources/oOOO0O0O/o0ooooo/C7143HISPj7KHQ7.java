package oOOO0O0O.o0ooooo;

import android.database.Cursor;
import androidx.room.BsUTWEAMAI;
import com.facebook.share.internal.ShareConstants;
import com.moloco.sdk.acm.db.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.LastModifiedItemsData;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00OoOO0.C2484OooOooO;
import oOOO0O0O.o00OoOO0.C2486Oooo00O;
import oOOO0O0O.o00OoOO0.C2491R7N8DF4OVS;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o00o0oO.C2900OooO0oO;
import oOOO0O0O.o00o0oO.C2907Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0ooooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7143HISPj7KHQ7 implements DocumentsDao {
    /* access modifiers changed from: private */
    public final BsUTWEAMAI __db;
    private final C2494cWbN6pumKk __insertionAdapterOfMasterDocsEntity;
    private final C2486Oooo00O __preparedStmtOfDeleteDocumentById;
    private final C2486Oooo00O __preparedStmtOfUpdateHighLight;
    private final C2486Oooo00O __preparedStmtOfUpdateLastModified;
    private final C2486Oooo00O __preparedStmtOfUpdateLastOpenDocs;
    private final C2486Oooo00O __preparedStmtOfUpdateName;
    private final C2486Oooo00O __preparedStmtOfUpdateStarred;
    private final C2491R7N8DF4OVS __updateAdapterOfMasterDocsEntity;

    public C7143HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI) {
        this.__db = bsUTWEAMAI;
        this.__insertionAdapterOfMasterDocsEntity = new C2907Wja3o2vx62(bsUTWEAMAI, 7);
        this.__updateAdapterOfMasterDocsEntity = new C2900OooO0oO(bsUTWEAMAI, 1);
        this.__preparedStmtOfUpdateLastOpenDocs = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 18);
        this.__preparedStmtOfUpdateLastModified = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 19);
        this.__preparedStmtOfUpdateStarred = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 20);
        this.__preparedStmtOfUpdateHighLight = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 21);
        this.__preparedStmtOfDeleteDocumentById = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 22);
        this.__preparedStmtOfUpdateName = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 23);
    }

    public final void deleteDocumentById(long j) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfDeleteDocumentById.HISPj7KHQ7();
        HISPj7KHQ7.ooOO(1, j);
        try {
            this.__db.R7N8DF4OVS();
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            this.__db.OooO00o();
            this.__preparedStmtOfDeleteDocumentById.DxDJysLV5r(HISPj7KHQ7);
        } catch (Throwable th) {
            this.__preparedStmtOfDeleteDocumentById.DxDJysLV5r(HISPj7KHQ7);
            throw th;
        }
    }

    public final void deleteFiles(List list) {
        this.__db.BsUTWEAMAI();
        StringBuilder sb = new StringBuilder();
        sb.append("Delete from all_documents WHERE file_path IN(");
        C8253OooO0Oo.OooO0o(list.size(), sb);
        sb.append(")");
        C2624OooO00o cWbN6pumKk = this.__db.cWbN6pumKk(sb.toString());
        Iterator it2 = list.iterator();
        int i = 1;
        while (it2.hasNext()) {
            cWbN6pumKk.OoooOo0(i, (String) it2.next());
            i++;
        }
        this.__db.R7N8DF4OVS();
        try {
            cWbN6pumKk.OooO();
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }

    public final Object deleteIds(List list, C9872eyd3OXAZgV eyd3oxazgv) {
        return C2495eyd3OXAZgV.HISPj7KHQ7.HISPj7KHQ7(this.__db, true, new cWbN6pumKk(this, list, 1), eyd3oxazgv);
    }

    public final List getAllDocuments(String str, boolean z) {
        C2484OooOooO oooOooO;
        String str2 = str;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(4, "SELECT * FROM all_documents WHERE (? IS NULL OR ? = '' OR LOWER(`file_format`) LIKE LOWER('%' || ? || '%')) AND isDemo = ? ORDER BY last_modified DESC");
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str2);
        }
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(2);
        } else {
            Wja3o2vx62.OoooOo0(2, str2);
        }
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(3);
        } else {
            Wja3o2vx62.OoooOo0(3, str2);
        }
        Wja3o2vx62.ooOO(4, z ? 1 : 0);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "name");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_path");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_directory");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_modified");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "length");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, ShareConstants.MEDIA_EXTENSION);
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_format");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_protected");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_favorite");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_opened");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isChecked");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isDemo");
            oooOooO = Wja3o2vx62;
            try {
                int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isHighlighted");
                ArrayList arrayList = new ArrayList(o00000o0.getCount());
                while (o00000o0.moveToNext()) {
                    MasterDocsEntity masterDocsEntity = new MasterDocsEntity();
                    int i = OooOoOO11;
                    int i2 = OooOoOO12;
                    masterDocsEntity.setId(o00000o0.getLong(OooOoOO));
                    masterDocsEntity.setName(o00000o0.getString(OooOoOO2));
                    masterDocsEntity.setFilePath(o00000o0.getString(OooOoOO3));
                    boolean z2 = false;
                    masterDocsEntity.setDirectory(o00000o0.getInt(OooOoOO4) != 0);
                    int i3 = OooOoOO2;
                    int i4 = OooOoOO3;
                    masterDocsEntity.setLastModified(o00000o0.getLong(OooOoOO5));
                    masterDocsEntity.setLength(o00000o0.getLong(OooOoOO6));
                    masterDocsEntity.setExtension(o00000o0.getString(OooOoOO7));
                    masterDocsEntity.setFormat(o00000o0.getString(OooOoOO8));
                    masterDocsEntity.setProtected(o00000o0.getInt(OooOoOO9) != 0);
                    masterDocsEntity.setFavorite(o00000o0.getInt(OooOoOO10) != 0);
                    int i5 = i;
                    int i6 = OooOoOO4;
                    masterDocsEntity.setLastOpened(o00000o0.getLong(i5));
                    int i7 = i2;
                    masterDocsEntity.setChecked(o00000o0.getInt(i7) != 0);
                    masterDocsEntity.setDemo(o00000o0.getInt(OooOoOO13) != 0);
                    int i8 = OooOoOO14;
                    if (o00000o0.getInt(i8) != 0) {
                        z2 = true;
                    }
                    masterDocsEntity.setHighlighted(z2);
                    arrayList.add(masterDocsEntity);
                    OooOoOO12 = i7;
                    OooOoOO14 = i8;
                    OooOoOO3 = i4;
                    OooOoOO4 = i6;
                    int i9 = i3;
                    OooOoOO11 = i5;
                    OooOoOO2 = i9;
                }
                o00000o0.close();
                oooOooO.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                o00000o0.close();
                oooOooO.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final List getAllIds() {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(0, "SELECT id FROM all_documents");
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            ArrayList arrayList = new ArrayList(o00000o0.getCount());
            while (o00000o0.moveToNext()) {
                arrayList.add(Long.valueOf(o00000o0.getLong(0)));
            }
            return arrayList;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final List getAllPaths() {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(0, "SELECT file_path FROM all_documents");
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            ArrayList arrayList = new ArrayList(o00000o0.getCount());
            while (o00000o0.moveToNext()) {
                arrayList.add(o00000o0.getString(0));
            }
            return arrayList;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final MasterDocsEntity getDocumentById(long j) {
        C2484OooOooO oooOooO;
        MasterDocsEntity masterDocsEntity;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT * FROM all_documents WHERE id = ? LIMIT 1");
        Wja3o2vx62.ooOO(1, j);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "name");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_path");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_directory");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_modified");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "length");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, ShareConstants.MEDIA_EXTENSION);
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_format");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_protected");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_favorite");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_opened");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isChecked");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isDemo");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isHighlighted");
            if (o00000o0.moveToFirst()) {
                oooOooO = Wja3o2vx62;
                try {
                    masterDocsEntity = new MasterDocsEntity();
                    int i = OooOoOO14;
                    masterDocsEntity.setId(o00000o0.getLong(OooOoOO));
                    masterDocsEntity.setName(o00000o0.getString(OooOoOO2));
                    masterDocsEntity.setFilePath(o00000o0.getString(OooOoOO3));
                    masterDocsEntity.setDirectory(o00000o0.getInt(OooOoOO4) != 0);
                    masterDocsEntity.setLastModified(o00000o0.getLong(OooOoOO5));
                    masterDocsEntity.setLength(o00000o0.getLong(OooOoOO6));
                    masterDocsEntity.setExtension(o00000o0.getString(OooOoOO7));
                    masterDocsEntity.setFormat(o00000o0.getString(OooOoOO8));
                    masterDocsEntity.setProtected(o00000o0.getInt(OooOoOO9) != 0);
                    masterDocsEntity.setFavorite(o00000o0.getInt(OooOoOO10) != 0);
                    masterDocsEntity.setLastOpened(o00000o0.getLong(OooOoOO11));
                    masterDocsEntity.setChecked(o00000o0.getInt(OooOoOO12) != 0);
                    masterDocsEntity.setDemo(o00000o0.getInt(OooOoOO13) != 0);
                    masterDocsEntity.setHighlighted(o00000o0.getInt(i) != 0);
                } catch (Throwable th) {
                    th = th;
                    o00000o0.close();
                    oooOooO.release();
                    throw th;
                }
            } else {
                oooOooO = Wja3o2vx62;
                masterDocsEntity = null;
            }
            o00000o0.close();
            oooOooO.release();
            return masterDocsEntity;
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final MasterDocsEntity getDocumentByPath(String str) {
        C2484OooOooO oooOooO;
        MasterDocsEntity masterDocsEntity;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT * FROM all_documents WHERE file_path = ? LIMIT 1");
        Wja3o2vx62.OoooOo0(1, str);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "name");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_path");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_directory");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_modified");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "length");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, ShareConstants.MEDIA_EXTENSION);
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_format");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_protected");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_favorite");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_opened");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isChecked");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isDemo");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isHighlighted");
            if (o00000o0.moveToFirst()) {
                oooOooO = Wja3o2vx62;
                try {
                    masterDocsEntity = new MasterDocsEntity();
                    int i = OooOoOO14;
                    masterDocsEntity.setId(o00000o0.getLong(OooOoOO));
                    masterDocsEntity.setName(o00000o0.getString(OooOoOO2));
                    masterDocsEntity.setFilePath(o00000o0.getString(OooOoOO3));
                    masterDocsEntity.setDirectory(o00000o0.getInt(OooOoOO4) != 0);
                    masterDocsEntity.setLastModified(o00000o0.getLong(OooOoOO5));
                    masterDocsEntity.setLength(o00000o0.getLong(OooOoOO6));
                    masterDocsEntity.setExtension(o00000o0.getString(OooOoOO7));
                    masterDocsEntity.setFormat(o00000o0.getString(OooOoOO8));
                    masterDocsEntity.setProtected(o00000o0.getInt(OooOoOO9) != 0);
                    masterDocsEntity.setFavorite(o00000o0.getInt(OooOoOO10) != 0);
                    masterDocsEntity.setLastOpened(o00000o0.getLong(OooOoOO11));
                    masterDocsEntity.setChecked(o00000o0.getInt(OooOoOO12) != 0);
                    masterDocsEntity.setDemo(o00000o0.getInt(OooOoOO13) != 0);
                    masterDocsEntity.setHighlighted(o00000o0.getInt(i) != 0);
                } catch (Throwable th) {
                    th = th;
                    o00000o0.close();
                    oooOooO.release();
                    throw th;
                }
            } else {
                oooOooO = Wja3o2vx62;
                masterDocsEntity = null;
            }
            o00000o0.close();
            oooOooO.release();
            return masterDocsEntity;
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final MasterDocsEntity getDocumentsById(long j) {
        C2484OooOooO oooOooO;
        MasterDocsEntity masterDocsEntity;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT * FROM all_documents WHERE id = ?");
        Wja3o2vx62.ooOO(1, j);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "name");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_path");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_directory");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_modified");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "length");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, ShareConstants.MEDIA_EXTENSION);
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_format");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_protected");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_favorite");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_opened");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isChecked");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isDemo");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isHighlighted");
            if (o00000o0.moveToFirst()) {
                oooOooO = Wja3o2vx62;
                try {
                    masterDocsEntity = new MasterDocsEntity();
                    int i = OooOoOO14;
                    masterDocsEntity.setId(o00000o0.getLong(OooOoOO));
                    masterDocsEntity.setName(o00000o0.getString(OooOoOO2));
                    masterDocsEntity.setFilePath(o00000o0.getString(OooOoOO3));
                    masterDocsEntity.setDirectory(o00000o0.getInt(OooOoOO4) != 0);
                    masterDocsEntity.setLastModified(o00000o0.getLong(OooOoOO5));
                    masterDocsEntity.setLength(o00000o0.getLong(OooOoOO6));
                    masterDocsEntity.setExtension(o00000o0.getString(OooOoOO7));
                    masterDocsEntity.setFormat(o00000o0.getString(OooOoOO8));
                    masterDocsEntity.setProtected(o00000o0.getInt(OooOoOO9) != 0);
                    masterDocsEntity.setFavorite(o00000o0.getInt(OooOoOO10) != 0);
                    masterDocsEntity.setLastOpened(o00000o0.getLong(OooOoOO11));
                    masterDocsEntity.setChecked(o00000o0.getInt(OooOoOO12) != 0);
                    masterDocsEntity.setDemo(o00000o0.getInt(OooOoOO13) != 0);
                    masterDocsEntity.setHighlighted(o00000o0.getInt(i) != 0);
                } catch (Throwable th) {
                    th = th;
                    o00000o0.close();
                    oooOooO.release();
                    throw th;
                }
            } else {
                oooOooO = Wja3o2vx62;
                masterDocsEntity = null;
            }
            o00000o0.close();
            oooOooO.release();
            return masterDocsEntity;
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final MasterDocsEntity getFavById(long j) {
        C2484OooOooO oooOooO;
        MasterDocsEntity masterDocsEntity;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT * FROM all_documents WHERE id = ? LIMIT 1");
        Wja3o2vx62.ooOO(1, j);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "name");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_path");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_directory");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_modified");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "length");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, ShareConstants.MEDIA_EXTENSION);
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_format");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_protected");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_favorite");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_opened");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isChecked");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isDemo");
            int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isHighlighted");
            if (o00000o0.moveToFirst()) {
                oooOooO = Wja3o2vx62;
                try {
                    masterDocsEntity = new MasterDocsEntity();
                    int i = OooOoOO14;
                    masterDocsEntity.setId(o00000o0.getLong(OooOoOO));
                    masterDocsEntity.setName(o00000o0.getString(OooOoOO2));
                    masterDocsEntity.setFilePath(o00000o0.getString(OooOoOO3));
                    masterDocsEntity.setDirectory(o00000o0.getInt(OooOoOO4) != 0);
                    masterDocsEntity.setLastModified(o00000o0.getLong(OooOoOO5));
                    masterDocsEntity.setLength(o00000o0.getLong(OooOoOO6));
                    masterDocsEntity.setExtension(o00000o0.getString(OooOoOO7));
                    masterDocsEntity.setFormat(o00000o0.getString(OooOoOO8));
                    masterDocsEntity.setProtected(o00000o0.getInt(OooOoOO9) != 0);
                    masterDocsEntity.setFavorite(o00000o0.getInt(OooOoOO10) != 0);
                    masterDocsEntity.setLastOpened(o00000o0.getLong(OooOoOO11));
                    masterDocsEntity.setChecked(o00000o0.getInt(OooOoOO12) != 0);
                    masterDocsEntity.setDemo(o00000o0.getInt(OooOoOO13) != 0);
                    masterDocsEntity.setHighlighted(o00000o0.getInt(i) != 0);
                } catch (Throwable th) {
                    th = th;
                    o00000o0.close();
                    oooOooO.release();
                    throw th;
                }
            } else {
                oooOooO = Wja3o2vx62;
                masterDocsEntity = null;
            }
            o00000o0.close();
            oooOooO.release();
            return masterDocsEntity;
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final List getFavoritesDocuments(String str) {
        C2484OooOooO oooOooO;
        String str2 = str;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(3, "SELECT * FROM all_documents WHERE (? IS NULL OR ? = '' OR LOWER(`file_format`) LIKE LOWER('%' || ? || '%')) AND is_favorite = 1 ORDER BY last_modified DESC");
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str2);
        }
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(2);
        } else {
            Wja3o2vx62.OoooOo0(2, str2);
        }
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(3);
        } else {
            Wja3o2vx62.OoooOo0(3, str2);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "name");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_path");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_directory");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_modified");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "length");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, ShareConstants.MEDIA_EXTENSION);
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_format");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_protected");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_favorite");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_opened");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isChecked");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isDemo");
            oooOooO = Wja3o2vx62;
            try {
                int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isHighlighted");
                ArrayList arrayList = new ArrayList(o00000o0.getCount());
                while (o00000o0.moveToNext()) {
                    MasterDocsEntity masterDocsEntity = new MasterDocsEntity();
                    int i = OooOoOO11;
                    int i2 = OooOoOO12;
                    masterDocsEntity.setId(o00000o0.getLong(OooOoOO));
                    masterDocsEntity.setName(o00000o0.getString(OooOoOO2));
                    masterDocsEntity.setFilePath(o00000o0.getString(OooOoOO3));
                    boolean z = false;
                    masterDocsEntity.setDirectory(o00000o0.getInt(OooOoOO4) != 0);
                    int i3 = OooOoOO2;
                    int i4 = OooOoOO3;
                    masterDocsEntity.setLastModified(o00000o0.getLong(OooOoOO5));
                    masterDocsEntity.setLength(o00000o0.getLong(OooOoOO6));
                    masterDocsEntity.setExtension(o00000o0.getString(OooOoOO7));
                    masterDocsEntity.setFormat(o00000o0.getString(OooOoOO8));
                    masterDocsEntity.setProtected(o00000o0.getInt(OooOoOO9) != 0);
                    masterDocsEntity.setFavorite(o00000o0.getInt(OooOoOO10) != 0);
                    int i5 = i;
                    int i6 = OooOoOO4;
                    masterDocsEntity.setLastOpened(o00000o0.getLong(i5));
                    int i7 = i2;
                    masterDocsEntity.setChecked(o00000o0.getInt(i7) != 0);
                    masterDocsEntity.setDemo(o00000o0.getInt(OooOoOO13) != 0);
                    int i8 = OooOoOO14;
                    if (o00000o0.getInt(i8) != 0) {
                        z = true;
                    }
                    masterDocsEntity.setHighlighted(z);
                    arrayList.add(masterDocsEntity);
                    OooOoOO12 = i7;
                    OooOoOO14 = i8;
                    OooOoOO4 = i6;
                    OooOoOO3 = i4;
                    int i9 = i3;
                    OooOoOO11 = i5;
                    OooOoOO2 = i9;
                }
                o00000o0.close();
                oooOooO.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                o00000o0.close();
                oooOooO.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final List getLastModifiedItems() {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(0, "SELECT id, name, last_modified, is_favorite FROM all_documents");
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            ArrayList arrayList = new ArrayList(o00000o0.getCount());
            while (o00000o0.moveToNext()) {
                arrayList.add(new LastModifiedItemsData(o00000o0.getLong(0), o00000o0.getString(1), o00000o0.getLong(2), o00000o0.getInt(3) != 0));
            }
            return arrayList;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final List getRecentDocuments(String str) {
        C2484OooOooO oooOooO;
        String str2 = str;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(3, "SELECT * FROM all_documents WHERE (? IS NULL OR ? = '' OR LOWER(`file_format`) LIKE LOWER('%' || ? || '%')) AND last_opened != 0 ORDER BY last_opened DESC");
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str2);
        }
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(2);
        } else {
            Wja3o2vx62.OoooOo0(2, str2);
        }
        if (str2 == null) {
            Wja3o2vx62.o0OO00O(3);
        } else {
            Wja3o2vx62.OoooOo0(3, str2);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            int OooOoOO = C4651Wja3o2vx62.OooOoOO(o00000o0, "id");
            int OooOoOO2 = C4651Wja3o2vx62.OooOoOO(o00000o0, "name");
            int OooOoOO3 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_path");
            int OooOoOO4 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_directory");
            int OooOoOO5 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_modified");
            int OooOoOO6 = C4651Wja3o2vx62.OooOoOO(o00000o0, "length");
            int OooOoOO7 = C4651Wja3o2vx62.OooOoOO(o00000o0, ShareConstants.MEDIA_EXTENSION);
            int OooOoOO8 = C4651Wja3o2vx62.OooOoOO(o00000o0, "file_format");
            int OooOoOO9 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_protected");
            int OooOoOO10 = C4651Wja3o2vx62.OooOoOO(o00000o0, "is_favorite");
            int OooOoOO11 = C4651Wja3o2vx62.OooOoOO(o00000o0, "last_opened");
            int OooOoOO12 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isChecked");
            int OooOoOO13 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isDemo");
            oooOooO = Wja3o2vx62;
            try {
                int OooOoOO14 = C4651Wja3o2vx62.OooOoOO(o00000o0, "isHighlighted");
                ArrayList arrayList = new ArrayList(o00000o0.getCount());
                while (o00000o0.moveToNext()) {
                    MasterDocsEntity masterDocsEntity = new MasterDocsEntity();
                    int i = OooOoOO11;
                    int i2 = OooOoOO12;
                    masterDocsEntity.setId(o00000o0.getLong(OooOoOO));
                    masterDocsEntity.setName(o00000o0.getString(OooOoOO2));
                    masterDocsEntity.setFilePath(o00000o0.getString(OooOoOO3));
                    boolean z = false;
                    masterDocsEntity.setDirectory(o00000o0.getInt(OooOoOO4) != 0);
                    int i3 = OooOoOO2;
                    int i4 = OooOoOO3;
                    masterDocsEntity.setLastModified(o00000o0.getLong(OooOoOO5));
                    masterDocsEntity.setLength(o00000o0.getLong(OooOoOO6));
                    masterDocsEntity.setExtension(o00000o0.getString(OooOoOO7));
                    masterDocsEntity.setFormat(o00000o0.getString(OooOoOO8));
                    masterDocsEntity.setProtected(o00000o0.getInt(OooOoOO9) != 0);
                    masterDocsEntity.setFavorite(o00000o0.getInt(OooOoOO10) != 0);
                    int i5 = i;
                    int i6 = OooOoOO4;
                    masterDocsEntity.setLastOpened(o00000o0.getLong(i5));
                    int i7 = i2;
                    masterDocsEntity.setChecked(o00000o0.getInt(i7) != 0);
                    masterDocsEntity.setDemo(o00000o0.getInt(OooOoOO13) != 0);
                    int i8 = OooOoOO14;
                    if (o00000o0.getInt(i8) != 0) {
                        z = true;
                    }
                    masterDocsEntity.setHighlighted(z);
                    arrayList.add(masterDocsEntity);
                    OooOoOO12 = i7;
                    OooOoOO14 = i8;
                    OooOoOO4 = i6;
                    OooOoOO3 = i4;
                    int i9 = i3;
                    OooOoOO11 = i5;
                    OooOoOO2 = i9;
                }
                o00000o0.close();
                oooOooO.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                o00000o0.close();
                oooOooO.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oooOooO = Wja3o2vx62;
            o00000o0.close();
            oooOooO.release();
            throw th;
        }
    }

    public final void insert(MasterDocsEntity masterDocsEntity) {
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            this.__insertionAdapterOfMasterDocsEntity.R7N8DF4OVS(masterDocsEntity);
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }

    public final void insertAll(List list) {
        C2494cWbN6pumKk cwbn6pumkk;
        C2624OooO00o HISPj7KHQ7;
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            cwbn6pumkk = this.__insertionAdapterOfMasterDocsEntity;
            cwbn6pumkk.getClass();
            C8255OooO0o0.OooOOO0(list, "entities");
            HISPj7KHQ7 = cwbn6pumkk.HISPj7KHQ7();
            for (Object BsUTWEAMAI : list) {
                cwbn6pumkk.BsUTWEAMAI(HISPj7KHQ7, BsUTWEAMAI);
                HISPj7KHQ7.OoooOO0();
            }
            cwbn6pumkk.DxDJysLV5r(HISPj7KHQ7);
            this.__db.OooOo0();
            this.__db.OooO00o();
        } catch (Throwable th) {
            this.__db.OooO00o();
            throw th;
        }
    }

    public final boolean isDocumentFavorite(long j) {
        boolean z = true;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT is_favorite FROM all_documents WHERE id = ? LIMIT 1");
        Wja3o2vx62.ooOO(1, j);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            boolean z2 = false;
            if (o00000o0.moveToFirst()) {
                if (o00000o0.getInt(0) == 0) {
                    z = false;
                }
                z2 = z;
            }
            return z2;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final void update(MasterDocsEntity masterDocsEntity) {
        C2491R7N8DF4OVS r7n8df4ovs;
        C2624OooO00o HISPj7KHQ7;
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            r7n8df4ovs = this.__updateAdapterOfMasterDocsEntity;
            HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
            r7n8df4ovs.BsUTWEAMAI(HISPj7KHQ7, masterDocsEntity);
            HISPj7KHQ7.OooO();
            r7n8df4ovs.DxDJysLV5r(HISPj7KHQ7);
            this.__db.OooOo0();
            this.__db.OooO00o();
        } catch (Throwable th) {
            this.__db.OooO00o();
            throw th;
        }
    }

    public final void updateAll(List list) {
        C2491R7N8DF4OVS r7n8df4ovs;
        C2624OooO00o HISPj7KHQ7;
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            r7n8df4ovs = this.__updateAdapterOfMasterDocsEntity;
            r7n8df4ovs.getClass();
            C8255OooO0o0.OooOOO0(list, "entities");
            HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
            for (Object BsUTWEAMAI : list) {
                r7n8df4ovs.BsUTWEAMAI(HISPj7KHQ7, BsUTWEAMAI);
                HISPj7KHQ7.OooO();
            }
            r7n8df4ovs.DxDJysLV5r(HISPj7KHQ7);
            this.__db.OooOo0();
            this.__db.OooO00o();
        } catch (Throwable th) {
            this.__db.OooO00o();
            throw th;
        }
    }

    public final void updateHighLight(long j, boolean z) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfUpdateHighLight.HISPj7KHQ7();
        HISPj7KHQ7.ooOO(1, z ? 1 : 0);
        HISPj7KHQ7.ooOO(2, j);
        try {
            this.__db.R7N8DF4OVS();
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            this.__db.OooO00o();
            this.__preparedStmtOfUpdateHighLight.DxDJysLV5r(HISPj7KHQ7);
        } catch (Throwable th) {
            this.__preparedStmtOfUpdateHighLight.DxDJysLV5r(HISPj7KHQ7);
            throw th;
        }
    }

    public final void updateLastModified(Long l, long j) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfUpdateLastModified.HISPj7KHQ7();
        HISPj7KHQ7.ooOO(1, j);
        if (l == null) {
            HISPj7KHQ7.o0OO00O(2);
        } else {
            HISPj7KHQ7.ooOO(2, l.longValue());
        }
        try {
            this.__db.R7N8DF4OVS();
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            this.__db.OooO00o();
            this.__preparedStmtOfUpdateLastModified.DxDJysLV5r(HISPj7KHQ7);
        } catch (Throwable th) {
            this.__preparedStmtOfUpdateLastModified.DxDJysLV5r(HISPj7KHQ7);
            throw th;
        }
    }

    public final void updateLastOpenDocs(long j, long j2) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfUpdateLastOpenDocs.HISPj7KHQ7();
        HISPj7KHQ7.ooOO(1, j2);
        HISPj7KHQ7.ooOO(2, j);
        try {
            this.__db.R7N8DF4OVS();
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            this.__db.OooO00o();
            this.__preparedStmtOfUpdateLastOpenDocs.DxDJysLV5r(HISPj7KHQ7);
        } catch (Throwable th) {
            this.__preparedStmtOfUpdateLastOpenDocs.DxDJysLV5r(HISPj7KHQ7);
            throw th;
        }
    }

    public final void updateName(Long l, String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfUpdateName.HISPj7KHQ7();
        HISPj7KHQ7.OoooOo0(1, str);
        if (l == null) {
            HISPj7KHQ7.o0OO00O(2);
        } else {
            HISPj7KHQ7.ooOO(2, l.longValue());
        }
        try {
            this.__db.R7N8DF4OVS();
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            this.__db.OooO00o();
            this.__preparedStmtOfUpdateName.DxDJysLV5r(HISPj7KHQ7);
        } catch (Throwable th) {
            this.__preparedStmtOfUpdateName.DxDJysLV5r(HISPj7KHQ7);
            throw th;
        }
    }

    public final void updateStarred(long j, boolean z) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfUpdateStarred.HISPj7KHQ7();
        HISPj7KHQ7.ooOO(1, z ? 1 : 0);
        HISPj7KHQ7.ooOO(2, j);
        try {
            this.__db.R7N8DF4OVS();
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
            this.__db.OooO00o();
            this.__preparedStmtOfUpdateStarred.DxDJysLV5r(HISPj7KHQ7);
        } catch (Throwable th) {
            this.__preparedStmtOfUpdateStarred.DxDJysLV5r(HISPj7KHQ7);
            throw th;
        }
    }
}
