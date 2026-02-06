package com.facebook.applinks;

import android.net.Uri;
import com.facebook.bolts.AppLink;
import com.facebook.bolts.Continuation;
import com.facebook.bolts.Task;
import java.util.Map;

public final class Wja3o2vx62 implements Continuation {
    public final /* synthetic */ Uri HISPj7KHQ7;

    public Wja3o2vx62(Uri uri) {
        this.HISPj7KHQ7 = uri;
    }

    public final Object then(Task task) {
        return (AppLink) ((Map) task.getResult()).get(this.HISPj7KHQ7);
    }
}
