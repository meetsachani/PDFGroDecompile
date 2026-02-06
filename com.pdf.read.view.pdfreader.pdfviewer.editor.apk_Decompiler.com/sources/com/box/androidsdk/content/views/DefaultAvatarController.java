package com.box.androidsdk.content.views;

import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequestsFile$DownloadFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000O.BsUTWEAMAI;
import oOOO0O0O.o0O000O.HISPj7KHQ7;
import oOOO0O0O.o0O000O.OyIbF7L6XB;
import oOOO0O0O.o0O000o.C3585OooO0oO;
import oOOO0O0O.o0O000o.OooOOO0;
import oOOO0O0O.o0ooOoOO.C4873HISPj7KHQ7;

public class DefaultAvatarController implements Serializable {
    protected transient BsUTWEAMAI a;

    /* renamed from: b  reason: collision with root package name */
    protected transient ThreadPoolExecutor f3979b;
    protected HashSet<String> mCleanedDirectories = new HashSet<>();
    protected BoxSession mSession;
    protected HashSet<String> mUnavailableAvatars = new HashSet<>();

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.BsUTWEAMAI] */
    public DefaultAvatarController(BoxSession boxSession) {
        this.mSession = boxSession;
        this.a = new HISPj7KHQ7(boxSession);
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.BsUTWEAMAI] */
    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        if (a() == null) {
            this.a = new HISPj7KHQ7(this.mSession);
        }
    }

    public File a(String str) {
        return new File(b(str), C2371HISPj7KHQ7.OooOOO0("avatar_", str, ".jpg").toString());
    }

    public File b(String str) {
        File file = new File(this.mSession.q(), "avatar");
        if (!file.exists()) {
            file.mkdirs();
        }
        a(file, 30);
        return file;
    }

    public BsUTWEAMAI a() {
        return this.a;
    }

    public OyIbF7L6XB a(String str, C4873HISPj7KHQ7 hISPj7KHQ7) {
        WeakReference weakReference = new WeakReference(hISPj7KHQ7);
        try {
            File a2 = a(str);
            if (this.mUnavailableAvatars.contains(a2.getAbsolutePath())) {
                return null;
            }
            BsUTWEAMAI a3 = a();
            File b2 = b(str);
            a3.getClass();
            if (b2.exists()) {
                OyIbF7L6XB b3 = new BoxRequestsFile$DownloadFile(str, b2, a3.eyd3OXAZgV(str).concat("/avatar"), a3.HISPj7KHQ7).b();
                b3.Wja3o2vx62(new HISPj7KHQ7(this, weakReference, str, a2));
                a(b3);
                return b3;
            }
            throw new FileNotFoundException();
        } catch (IOException unused) {
            C3585OooO0oO.DxDJysLV5r();
            return null;
        }
    }

    public void a(File file, int i) {
        if (file != null && !this.mCleanedDirectories.contains(file.getAbsolutePath())) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = (long) i;
            long millis = TimeUnit.DAYS.toMillis(j);
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.getName().startsWith("avatar_") && file2.lastModified() < currentTimeMillis - (j * millis)) {
                        file2.delete();
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [java.lang.Object, oOOO0O0O.o0O000o.OooOO0O] */
    public void a(OyIbF7L6XB oyIbF7L6XB) {
        if (this.f3979b == null) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            int i = com.box.androidsdk.content.utils.HISPj7KHQ7.Wja3o2vx62;
            this.f3979b = new OooOOO0(2, 2, timeUnit, new LinkedBlockingQueue(), new Object());
        }
        this.f3979b.execute(oyIbF7L6XB);
    }
}
