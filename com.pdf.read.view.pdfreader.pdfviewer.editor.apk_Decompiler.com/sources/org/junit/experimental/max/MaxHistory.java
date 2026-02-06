package org.junit.experimental.max;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0OoO0oO.C5028eyd3OXAZgV;
import oOOO0O0O.oOOO0o0.C9230HISPj7KHQ7;
import oOOO0O0O.oOOOOO.C9256Wja3o2vx62;
import org.junit.runner.Description;

public class MaxHistory implements Serializable {
    private static final long serialVersionUID = 1;
    private final Map<String, Long> fDurations = new HashMap();
    private final Map<String, Long> fFailureTimestamps = new HashMap();
    private final File fHistoryStore;

    private MaxHistory(File file) {
        this.fHistoryStore = file;
    }

    public static MaxHistory forFolder(File file) {
        if (file.exists()) {
            try {
                return readHistory(file);
            } catch (CouldNotReadCoreException e) {
                e.printStackTrace();
                file.delete();
            }
        }
        return new MaxHistory(file);
    }

    private static MaxHistory readHistory(File file) throws CouldNotReadCoreException {
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            objectInputStream = new ObjectInputStream(fileInputStream);
            MaxHistory maxHistory = (MaxHistory) objectInputStream.readObject();
            objectInputStream.close();
            fileInputStream.close();
            return maxHistory;
        } catch (Exception e) {
            throw new CouldNotReadCoreException(e);
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void save() throws java.io.IOException {
        /*
            r5 = this;
            r0 = 0
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch:{ all -> 0x0016 }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x0016 }
            java.io.File r3 = r5.fHistoryStore     // Catch:{ all -> 0x0016 }
            r2.<init>(r3)     // Catch:{ all -> 0x0016 }
            r1.<init>(r2)     // Catch:{ all -> 0x0016 }
            r1.writeObject(r5)     // Catch:{ all -> 0x0014 }
            r1.close()
            return
        L_0x0014:
            r0 = move-exception
            goto L_0x001a
        L_0x0016:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L_0x001a:
            if (r1 == 0) goto L_0x001f
            r1.close()
        L_0x001f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.junit.experimental.max.MaxHistory.save():void");
    }

    public Long getFailureTimestamp(Description description) {
        return this.fFailureTimestamps.get(description.toString());
    }

    public Long getTestDuration(Description description) {
        return this.fDurations.get(description.toString());
    }

    public boolean isNewTest(Description description) {
        return !this.fDurations.containsKey(description.toString());
    }

    public C9256Wja3o2vx62 listener() {
        return new C9230HISPj7KHQ7();
    }

    public void putTestDuration(Description description, long j) {
        this.fDurations.put(description.toString(), Long.valueOf(j));
    }

    public void putTestFailureTimestamp(Description description, long j) {
        this.fFailureTimestamps.put(description.toString(), Long.valueOf(j));
    }

    public Comparator<Description> testComparator() {
        return new C5028eyd3OXAZgV(this, 3);
    }
}
