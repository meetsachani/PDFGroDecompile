package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.GraphRequest;
import com.facebook.internal.Logger;
import com.facebook.internal.Utility;
import com.ironsource.d9;
import com.ironsource.dc;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class OooO0o implements C3555OooO0o0 {
    private boolean firstWrite = true;
    @Nullable
    private final Logger logger;
    @NotNull
    private final OutputStream outputStream;
    private final boolean useUrlEncode;

    public OooO0o(OutputStream outputStream2, Logger logger2, boolean z) {
        this.outputStream = outputStream2;
        this.logger = logger2;
        this.useUrlEncode = z;
    }

    public final void BsUTWEAMAI(String str, Object... objArr) {
        HISPj7KHQ7(str, Arrays.copyOf(objArr, objArr.length));
        if (!this.useUrlEncode) {
            HISPj7KHQ7("\r\n", new Object[0]);
        }
    }

    public final void DxDJysLV5r(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) {
        int i;
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(parcelFileDescriptor, "descriptor");
        if (str2 == null) {
            str2 = "content/unknown";
        }
        Wja3o2vx62(str, str, str2);
        OutputStream outputStream2 = this.outputStream;
        if (outputStream2 instanceof ProgressNoopOutputStream) {
            ((ProgressNoopOutputStream) outputStream2).addProgress(parcelFileDescriptor.getStatSize());
            i = 0;
        } else {
            i = Utility.copyAndCloseInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.outputStream);
        }
        BsUTWEAMAI("", new Object[0]);
        cWbN6pumKk();
        Logger logger2 = this.logger;
        if (logger2 != null) {
            logger2.appendKeyValue("    ".concat(str), String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
        }
    }

    public final void HISPj7KHQ7(String str, Object... objArr) {
        C8255OooO0o0.OooOOO0(objArr, "args");
        if (!this.useUrlEncode) {
            if (this.firstWrite) {
                OutputStream outputStream2 = this.outputStream;
                Charset charset = eyd3OXAZgV.HISPj7KHQ7;
                byte[] bytes = "--".getBytes(charset);
                C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes);
                OutputStream outputStream3 = this.outputStream;
                byte[] bytes2 = GraphRequest.MIME_BOUNDARY.getBytes(charset);
                C8255OooO0o0.OooOO0o(bytes2, "this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes2);
                OutputStream outputStream4 = this.outputStream;
                byte[] bytes3 = "\r\n".getBytes(charset);
                C8255OooO0o0.OooOO0o(bytes3, "this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes3);
                this.firstWrite = false;
            }
            OutputStream outputStream5 = this.outputStream;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            byte[] bytes4 = String.format(str, Arrays.copyOf(copyOf, copyOf.length)).getBytes(eyd3OXAZgV.HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(bytes4, "this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes4);
            return;
        }
        OutputStream outputStream6 = this.outputStream;
        Locale locale = Locale.US;
        Object[] copyOf2 = Arrays.copyOf(objArr, objArr.length);
        String encode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(copyOf2, copyOf2.length)), C.UTF8_NAME);
        C8255OooO0o0.OooOO0o(encode, "encode(String.format(Loc… format, *args), \"UTF-8\")");
        byte[] bytes5 = encode.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes5, "this as java.lang.String).getBytes(charset)");
        outputStream6.write(bytes5);
    }

    public final void R7N8DF4OVS(String str, Object obj, GraphRequest graphRequest) {
        C8255OooO0o0.OooOOO0(str, "key");
        OutputStream outputStream2 = this.outputStream;
        if (outputStream2 instanceof RequestOutputStream) {
            C8255OooO0o0.OooOO0O(outputStream2, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
            ((RequestOutputStream) outputStream2).setCurrentRequest(graphRequest);
        }
        GraphRequest.Companion companion = GraphRequest.Companion;
        if (GraphRequest.Companion.access$isSupportedParameterType(companion, obj)) {
            writeString(str, GraphRequest.Companion.access$parameterToString(companion, obj));
        } else if (obj instanceof Bitmap) {
            Bitmap bitmap = (Bitmap) obj;
            C8255OooO0o0.OooOOO0(bitmap, "bitmap");
            Wja3o2vx62(str, str, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.outputStream);
            BsUTWEAMAI("", new Object[0]);
            cWbN6pumKk();
            Logger logger2 = this.logger;
            if (logger2 != null) {
                logger2.appendKeyValue("    ".concat(str), "<Image>");
            }
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            C8255OooO0o0.OooOOO0(bArr, "bytes");
            Wja3o2vx62(str, str, "content/unknown");
            this.outputStream.write(bArr);
            BsUTWEAMAI("", new Object[0]);
            cWbN6pumKk();
            Logger logger3 = this.logger;
            if (logger3 != null) {
                logger3.appendKeyValue("    ".concat(str), String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1)));
            }
        } else if (obj instanceof Uri) {
            eyd3OXAZgV((Uri) obj, str, (String) null);
        } else if (obj instanceof ParcelFileDescriptor) {
            DxDJysLV5r(str, (ParcelFileDescriptor) obj, (String) null);
        } else if (obj instanceof GraphRequest.ParcelableResourceWithMimeType) {
            GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = (GraphRequest.ParcelableResourceWithMimeType) obj;
            Parcelable resource = parcelableResourceWithMimeType.getResource();
            String mimeType = parcelableResourceWithMimeType.getMimeType();
            if (resource instanceof ParcelFileDescriptor) {
                DxDJysLV5r(str, (ParcelFileDescriptor) resource, mimeType);
            } else if (resource instanceof Uri) {
                eyd3OXAZgV((Uri) resource, str, mimeType);
            } else {
                throw new IllegalArgumentException("value is not a supported type.");
            }
        } else {
            throw new IllegalArgumentException("value is not a supported type.");
        }
    }

    public final void SJowARcXwM(JSONArray jSONArray, Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "requests");
        OutputStream outputStream2 = this.outputStream;
        if (!(outputStream2 instanceof RequestOutputStream)) {
            String jSONArray2 = jSONArray.toString();
            C8255OooO0o0.OooOO0o(jSONArray2, "requestJsonArray.toString()");
            writeString("batch", jSONArray2);
            return;
        }
        C8255OooO0o0.OooOO0O(outputStream2, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
        RequestOutputStream requestOutputStream = (RequestOutputStream) outputStream2;
        Wja3o2vx62("batch", (String) null, (String) null);
        HISPj7KHQ7(d9.i.d, new Object[0]);
        Iterator it2 = collection.iterator();
        int i = 0;
        while (it2.hasNext()) {
            int i2 = i + 1;
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            requestOutputStream.setCurrentRequest((GraphRequest) it2.next());
            if (i > 0) {
                HISPj7KHQ7(",%s", jSONObject.toString());
            } else {
                HISPj7KHQ7("%s", jSONObject.toString());
            }
            i = i2;
        }
        HISPj7KHQ7(d9.i.e, new Object[0]);
        Logger logger2 = this.logger;
        if (logger2 != null) {
            String concat = "    ".concat("batch");
            String jSONArray3 = jSONArray.toString();
            C8255OooO0o0.OooOO0o(jSONArray3, "requestJsonArray.toString()");
            logger2.appendKeyValue(concat, jSONArray3);
        }
    }

    public final void Wja3o2vx62(String str, String str2, String str3) {
        if (!this.useUrlEncode) {
            HISPj7KHQ7("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                HISPj7KHQ7("; filename=\"%s\"", str2);
            }
            BsUTWEAMAI("", new Object[0]);
            if (str3 != null) {
                BsUTWEAMAI("%s: %s", dc.K, str3);
            }
            BsUTWEAMAI("", new Object[0]);
            return;
        }
        OutputStream outputStream2 = this.outputStream;
        byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        outputStream2.write(bytes);
    }

    public final void cWbN6pumKk() {
        if (!this.useUrlEncode) {
            BsUTWEAMAI("--%s", GraphRequest.MIME_BOUNDARY);
            return;
        }
        OutputStream outputStream2 = this.outputStream;
        byte[] bytes = d9.i.c.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        outputStream2.write(bytes);
    }

    public final void eyd3OXAZgV(Uri uri, String str, String str2) {
        int i;
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(uri, "contentUri");
        if (str2 == null) {
            str2 = "content/unknown";
        }
        Wja3o2vx62(str, str, str2);
        if (this.outputStream instanceof ProgressNoopOutputStream) {
            ((ProgressNoopOutputStream) this.outputStream).addProgress(Utility.getContentSize(uri));
            i = 0;
        } else {
            i = Utility.copyAndCloseInputStream(FacebookSdk.getApplicationContext().getContentResolver().openInputStream(uri), this.outputStream);
        }
        BsUTWEAMAI("", new Object[0]);
        cWbN6pumKk();
        Logger logger2 = this.logger;
        if (logger2 != null) {
            logger2.appendKeyValue("    ".concat(str), String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
        }
    }

    public final void writeString(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        Wja3o2vx62(str, (String) null, (String) null);
        BsUTWEAMAI("%s", str2);
        cWbN6pumKk();
        Logger logger2 = this.logger;
        if (logger2 != null) {
            logger2.appendKeyValue("    ".concat(str), str2);
        }
    }
}
