package com.google.firebase.inappmessaging.internal;

import android.app.Application;
import com.facebook.internal.OooOO0;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import oOOO0O0O.o0o00oo0.C6111DxDJysLV5r;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0Oo0O.C7907eyd3OXAZgV;
import oOOO0O0O.oO0Oo0o.C7921SJowARcXwM;

public class ProtoStorageClient {
    private final Application application;
    private final String fileName;

    public ProtoStorageClient(Application application2, String str) {
        this.application = application2;
        this.fileName = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ C6163eyd3OXAZgV lambda$read$1(o00000O o00000o) throws Exception {
        FileInputStream openFileInput;
        C6163eyd3OXAZgV eyd3oxazgv;
        synchronized (this) {
            try {
                openFileInput = this.application.openFileInput(this.fileName);
                eyd3oxazgv = (C6163eyd3OXAZgV) ((C6111DxDJysLV5r) o00000o).parseFrom((InputStream) openFileInput);
                if (openFileInput != null) {
                    openFileInput.close();
                }
            } catch (InvalidProtocolBufferException | FileNotFoundException e) {
                Logging.logi("Recoverable exception while reading cache: " + e.getMessage());
                return null;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return eyd3oxazgv;
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object lambda$write$0(C6163eyd3OXAZgV eyd3oxazgv) throws Exception {
        synchronized (this) {
            FileOutputStream openFileOutput = this.application.openFileOutput(this.fileName, 0);
            try {
                openFileOutput.write(eyd3oxazgv.toByteArray());
                openFileOutput.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return eyd3oxazgv;
        throw th;
    }

    public <T extends C6163eyd3OXAZgV> C7798OyIbF7L6XB read(o00000O o00000o) {
        return new C7921SJowARcXwM(new OooOO0(4, this, o00000o));
    }

    public C7780HISPj7KHQ7 write(C6163eyd3OXAZgV eyd3oxazgv) {
        return new C7907eyd3OXAZgV(new OooOO0(3, this, eyd3oxazgv), 1);
    }
}
