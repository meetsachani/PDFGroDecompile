package oOOO0O0O.oO0Ooooo;

import android.net.Uri;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper.UriTypeAdapter;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0Ooooo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C8061DxDJysLV5r {
    @NotNull
    private static final Gson gsonWithUri;

    static {
        Gson create = new GsonBuilder().registerTypeAdapter(Uri.class, new UriTypeAdapter()).create();
        C8255OooO0o0.OooOO0o(create, "create(...)");
        gsonWithUri = create;
    }

    public static final Gson HISPj7KHQ7() {
        return gsonWithUri;
    }

    public static final String Wja3o2vx62(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "<this>");
        String json = gsonWithUri.toJson(obj);
        C8255OooO0o0.OooOO0o(json, "toJson(...)");
        return json;
    }
}
