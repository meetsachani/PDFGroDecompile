package com.pdf.read.view.pdfreader.pdfviewer.editor.base.database;

import android.content.Context;
import com.moloco.sdk.acm.db.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00OoOO0.C2465DxDJysLV5r;
import oOOO0O0O.o00OoOO0.C2482OooOoo;
import oOOO0O0O.o00Ooo0o.C2622DxDJysLV5r;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.o0ooooo.C7143HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class RoomAppSingleton_Impl extends RoomAppSingleton {
    private volatile DocumentsDao _documentsDao;

    public final Map OooO() {
        HashMap hashMap = new HashMap();
        hashMap.put(DocumentsDao.class, Collections.emptyList());
        return hashMap;
    }

    public final List OooO0O0(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    public final Set OooO0oo() {
        return new HashSet();
    }

    public final DocumentsDao OooOoO0() {
        DocumentsDao documentsDao;
        if (this._documentsDao != null) {
            return this._documentsDao;
        }
        synchronized (this) {
            try {
                if (this._documentsDao == null) {
                    this._documentsDao = new C7143HISPj7KHQ7(this);
                }
                documentsDao = this._documentsDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return documentsDao;
    }

    public final C2629cWbN6pumKk OyIbF7L6XB(C2465DxDJysLV5r dxDJysLV5r) {
        C2482OooOoo oooOoo = new C2482OooOoo(dxDJysLV5r, new Wja3o2vx62(this), "813f9749e205207ace31ff194ff2b1ca", "4c4b79017eeb1d482742466b68f21886");
        Context context = dxDJysLV5r.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(context, "context");
        C2622DxDJysLV5r dxDJysLV5r2 = new C2622DxDJysLV5r(context);
        dxDJysLV5r2.DxDJysLV5r(dxDJysLV5r.Wja3o2vx62);
        dxDJysLV5r2.eyd3OXAZgV(oooOoo);
        return dxDJysLV5r.eyd3OXAZgV.OooOOOO(dxDJysLV5r2.Wja3o2vx62());
    }

    public final androidx.room.Wja3o2vx62 SJowARcXwM() {
        return new androidx.room.Wja3o2vx62(this, new HashMap(0), new HashMap(0), "all_documents");
    }
}
