package com.squareup.picasso;

import android.content.Context;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.y;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

class g extends y {
    final Context a;

    public g(Context context) {
        this.a = context;
    }

    public y.a a(w wVar, int i) throws IOException {
        return new y.a(b(wVar), Picasso.d.DISK);
    }

    public InputStream b(w wVar) throws FileNotFoundException {
        return this.a.getContentResolver().openInputStream(wVar.d);
    }

    public boolean a(w wVar) {
        return "content".equals(wVar.d.getScheme());
    }
}
