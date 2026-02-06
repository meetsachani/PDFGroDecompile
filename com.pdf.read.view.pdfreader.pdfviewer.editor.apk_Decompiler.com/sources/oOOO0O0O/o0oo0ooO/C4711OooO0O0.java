package oOOO0O0O.o0Oo0oOo;

import android.opengl.GLES20;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.GlUtil$GlException;
import oOOO0O0O.o0Oo0Oo.C4630OooO0oo;
import oOOO0O0O.o0Oo0Oo.OooO;

/* renamed from: oOOO0O0O.o0Oo0oOo.OooO0O0  reason: case insensitive filesystem */
public final class C4711OooO0O0 {
    private static final String FRAGMENT_SHADER = "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n";
    private static final String TAG = "ProjectionRenderer";
    private static final float[] TEX_MATRIX_BOTTOM = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};
    private static final float[] TEX_MATRIX_LEFT = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    private static final float[] TEX_MATRIX_RIGHT = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};
    private static final float[] TEX_MATRIX_TOP = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    private static final float[] TEX_MATRIX_WHOLE = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    private static final String VERTEX_SHADER = "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n";
    @Nullable
    private C4710OooO00o leftMeshData;
    private int mvpMatrixHandle;
    private int positionHandle;
    private C4630OooO0oo program;
    @Nullable
    private C4710OooO00o rightMeshData;
    private int stereoMode;
    private int texCoordsHandle;
    private int textureHandle;
    private int uTexMatrixHandle;

    public static boolean eyd3OXAZgV(C4720SJowARcXwM sJowARcXwM) {
        C4719R7N8DF4OVS r7n8df4ovs = sJowARcXwM.HISPj7KHQ7;
        if (r7n8df4ovs.Wja3o2vx62() == 1 && r7n8df4ovs.HISPj7KHQ7().HISPj7KHQ7 == 0) {
            C4719R7N8DF4OVS r7n8df4ovs2 = sJowARcXwM.Wja3o2vx62;
            return r7n8df4ovs2.Wja3o2vx62() == 1 && r7n8df4ovs2.HISPj7KHQ7().HISPj7KHQ7 == 0;
        }
    }

    public final void DxDJysLV5r(C4720SJowARcXwM sJowARcXwM) {
        if (eyd3OXAZgV(sJowARcXwM)) {
            this.stereoMode = sJowARcXwM.eyd3OXAZgV;
            C4710OooO00o oooO00o = new C4710OooO00o(sJowARcXwM.HISPj7KHQ7.HISPj7KHQ7());
            this.leftMeshData = oooO00o;
            if (!sJowARcXwM.DxDJysLV5r) {
                oooO00o = new C4710OooO00o(sJowARcXwM.Wja3o2vx62.HISPj7KHQ7());
            }
            this.rightMeshData = oooO00o;
        }
    }

    public final void HISPj7KHQ7(int i, float[] fArr) {
        C4710OooO00o oooO00o = this.leftMeshData;
        if (oooO00o != null) {
            int i2 = this.stereoMode;
            GLES20.glUniformMatrix3fv(this.uTexMatrixHandle, 1, false, i2 == 1 ? TEX_MATRIX_TOP : i2 == 2 ? TEX_MATRIX_LEFT : TEX_MATRIX_WHOLE, 0);
            GLES20.glUniformMatrix4fv(this.mvpMatrixHandle, 1, false, fArr, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i);
            GLES20.glUniform1i(this.textureHandle, 0);
            try {
                OooO.HISPj7KHQ7();
            } catch (GlUtil$GlException e) {
                Log.e(TAG, "Failed to bind uniforms", e);
            }
            GLES20.glVertexAttribPointer(this.positionHandle, 3, 5126, false, 12, oooO00o.vertexBuffer);
            try {
                OooO.HISPj7KHQ7();
            } catch (GlUtil$GlException e2) {
                Log.e(TAG, "Failed to load position data", e2);
            }
            GLES20.glVertexAttribPointer(this.texCoordsHandle, 2, 5126, false, 8, oooO00o.textureBuffer);
            try {
                OooO.HISPj7KHQ7();
            } catch (GlUtil$GlException e3) {
                Log.e(TAG, "Failed to load texture data", e3);
            }
            GLES20.glDrawArrays(oooO00o.drawMode, 0, oooO00o.vertexCount);
            try {
                OooO.HISPj7KHQ7();
            } catch (GlUtil$GlException e4) {
                Log.e(TAG, "Failed to render", e4);
            }
        }
    }

    public final void Wja3o2vx62() {
        try {
            C4630OooO0oo oooO0oo = new C4630OooO0oo(VERTEX_SHADER, FRAGMENT_SHADER);
            this.program = oooO0oo;
            this.mvpMatrixHandle = oooO0oo.eyd3OXAZgV("uMvpMatrix");
            this.uTexMatrixHandle = this.program.eyd3OXAZgV("uTexMatrix");
            this.positionHandle = this.program.Wja3o2vx62("aPosition");
            this.texCoordsHandle = this.program.Wja3o2vx62("aTexCoords");
            this.textureHandle = this.program.eyd3OXAZgV("uTexture");
        } catch (GlUtil$GlException e) {
            Log.e(TAG, "Failed to initialize the program", e);
        }
    }
}
