package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper;

import android.net.Uri;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class UriTypeAdapter extends TypeAdapter<Uri> {
    public final Object read(JsonReader jsonReader) {
        C8255OooO0o0.OooOOO0(jsonReader, "input");
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        C8255OooO0o0.OooOO0o(nextString, "nextString(...)");
        return Uri.parse(nextString);
    }

    public final void write(JsonWriter jsonWriter, Object obj) {
        Uri uri = (Uri) obj;
        C8255OooO0o0.OooOOO0(jsonWriter, "out");
        jsonWriter.value(uri != null ? uri.toString() : null);
    }
}
