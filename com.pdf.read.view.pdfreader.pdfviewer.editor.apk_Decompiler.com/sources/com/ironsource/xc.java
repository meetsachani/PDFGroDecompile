package com.ironsource;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.vc;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

public class xc {
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final gb f5342b;
    private final wc c;
    /* access modifiers changed from: private */
    public final rn d;
    private final vf e = on.U().f();

    public class a implements rp {
        final /* synthetic */ rp a;

        /* renamed from: com.ironsource.xc$a$a  reason: collision with other inner class name */
        public class C0152a extends JSONObject {
            public C0152a() throws JSONException {
                put("lastReferencedTime", System.currentTimeMillis());
            }
        }

        public a(rp rpVar) {
            this.a = rpVar;
        }

        public void a(vh vhVar) {
            this.a.a(vhVar);
            try {
                xc.this.d.a(vhVar.getName(), new C0152a());
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }

        public void a(vh vhVar, nh nhVar) {
            this.a.a(vhVar, nhVar);
        }
    }

    public xc(Context context, gb gbVar, wc wcVar, rn rnVar) {
        this.a = context;
        this.f5342b = gbVar;
        this.c = wcVar;
        this.d = rnVar;
    }

    public void b(vh vhVar) throws Exception {
        if (vhVar.exists()) {
            ArrayList<vh> filesInFolderRecursive = IronSourceStorageUtils.getFilesInFolderRecursive(vhVar);
            if (!IronSourceStorageUtils.deleteFolderContentRecursive(vhVar) || !vhVar.delete()) {
                throw new Exception("Failed to delete folder");
            }
            this.d.a(filesInFolderRecursive);
        }
    }

    public JSONObject c(vh vhVar) throws Exception {
        if (vhVar.exists()) {
            return IronSourceStorageUtils.buildFilesMapOfDirectory(vhVar, this.d.b());
        }
        throw new Exception("Folder does not exist");
    }

    public long d(vh vhVar) throws Exception {
        if (vhVar.exists()) {
            return IronSourceStorageUtils.getTotalSizeOfDir(vhVar);
        }
        throw new Exception("Folder does not exist");
    }

    public void a(vh vhVar) throws Exception {
        if (vhVar.exists()) {
            if (vhVar.delete()) {
                this.d.a(vhVar.getName());
                return;
            }
            throw new Exception("Failed to delete file");
        }
    }

    public void a(vh vhVar, String str, int i, int i2, rp rpVar) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception(vc.a.a);
        } else if (this.e.a(this.f5342b.a()) <= 0) {
            throw new Exception(f9.A);
        } else if (z8.h(this.a)) {
            this.c.a(vhVar.getPath(), new a(rpVar));
            if (vhVar.exists()) {
                Message message = new Message();
                message.obj = vhVar;
                message.what = 1015;
                this.c.sendMessage(message);
                return;
            }
            this.f5342b.a(vhVar, str, i, i2, this.c);
        } else {
            throw new Exception(f9.C);
        }
    }

    public void a(vh vhVar, JSONObject jSONObject) throws Exception {
        if (jSONObject == null) {
            throw new Exception("Missing attributes to update");
        } else if (!vhVar.exists()) {
            throw new Exception("File does not exist");
        } else if (!this.d.b(vhVar.getName(), jSONObject)) {
            throw new Exception("Failed to update attribute");
        }
    }
}
