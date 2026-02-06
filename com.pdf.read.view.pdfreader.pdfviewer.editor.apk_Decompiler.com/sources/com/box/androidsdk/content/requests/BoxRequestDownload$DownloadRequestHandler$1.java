package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxDownload;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import java.io.File;

class BoxRequestDownload$DownloadRequestHandler$1 extends BoxDownload {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BoxRequestDownload$DownloadRequestHandler$1(HISPj7KHQ7 hISPj7KHQ7, String str, long j, String str2, String str3, String str4, String str5) {
        super(str, j, str2, str3, str4, str5);
        this.this$0 = hISPj7KHQ7;
    }

    public File b() {
        if (((BoxRequestDownload) this.this$0.HISPj7KHQ7).a() == null) {
            return null;
        }
        return ((BoxRequestDownload) this.this$0.HISPj7KHQ7).a().isFile() ? ((BoxRequestDownload) this.this$0.HISPj7KHQ7).a() : !HISPj7KHQ7.BsUTWEAMAI(a()) ? new File(((BoxRequestDownload) this.this$0.HISPj7KHQ7).a(), a()) : super.b();
    }
}
