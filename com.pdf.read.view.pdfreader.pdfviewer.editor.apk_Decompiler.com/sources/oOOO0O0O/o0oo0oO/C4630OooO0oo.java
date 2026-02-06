package oOOO0O0O.o0Oo0Oo;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooO0oo  reason: case insensitive filesystem */
public final class C4630OooO0oo {
    private static final int GL_SAMPLER_EXTERNAL_2D_Y2Y_EXT = 35815;
    private final Map<String, OooO0o> attributeByName;
    private final OooO0o[] attributes;
    private final int programId;
    private final Map<String, C4629OooO0oO> uniformByName;
    private final C4629OooO0oO[] uniforms;

    public C4630OooO0oo(String str, String str2) {
        byte[] bArr;
        byte[] bArr2;
        int glCreateProgram = GLES20.glCreateProgram();
        this.programId = glCreateProgram;
        OooO.HISPj7KHQ7();
        HISPj7KHQ7(glCreateProgram, 35633, str);
        HISPj7KHQ7(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int i = 0;
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        int i2 = 1;
        OooO.Wja3o2vx62("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.attributeByName = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.attributes = new OooO0o[iArr2[0]];
        int i3 = 0;
        while (i3 < iArr2[0]) {
            int i4 = this.programId;
            int[] iArr3 = new int[i2];
            GLES20.glGetProgramiv(i4, 35722, iArr3, 0);
            int i5 = iArr3[0];
            int[] iArr4 = new int[i2];
            int[] iArr5 = new int[i2];
            int[] iArr6 = new int[i2];
            byte[] bArr3 = new byte[i5];
            int i6 = i5;
            int i7 = i4;
            GLES20.glGetActiveAttrib(i4, i3, i5, iArr4, 0, iArr5, 0, iArr6, 0, bArr3, 0);
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    bArr2 = bArr3;
                    i8 = i6;
                    break;
                }
                bArr2 = bArr3;
                if (bArr2[i8] == 0) {
                    break;
                }
                i8++;
                bArr3 = bArr2;
            }
            String str3 = new String(bArr2, 0, i8);
            OooO0o oooO0o = new OooO0o(str3, i3, GLES20.glGetAttribLocation(i7, str3));
            this.attributes[i3] = oooO0o;
            this.attributeByName.put(str3, oooO0o);
            i3++;
            i2 = 1;
        }
        this.uniformByName = new HashMap();
        int[] iArr7 = new int[1];
        GLES20.glGetProgramiv(this.programId, 35718, iArr7, 0);
        this.uniforms = new C4629OooO0oO[iArr7[0]];
        for (int i9 = 0; i9 < iArr7[i]; i9++) {
            int i10 = this.programId;
            int[] iArr8 = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr8, i);
            int[] iArr9 = new int[1];
            int i11 = iArr8[i];
            byte[] bArr4 = new byte[i11];
            int i12 = i11;
            int[] iArr10 = iArr9;
            GLES20.glGetActiveUniform(i10, i9, i11, new int[1], 0, new int[1], 0, iArr9, 0, bArr4, 0);
            int i13 = 0;
            while (true) {
                if (i13 >= i12) {
                    bArr = bArr4;
                    i13 = i12;
                    break;
                }
                bArr = bArr4;
                if (bArr[i13] == 0) {
                    break;
                }
                i13++;
                bArr4 = bArr;
            }
            i = 0;
            String str4 = new String(bArr, 0, i13);
            C4629OooO0oO oooO0oO = new C4629OooO0oO(str4, GLES20.glGetUniformLocation(i10, str4), iArr10[0]);
            this.uniforms[i9] = oooO0oO;
            this.uniformByName.put(str4, oooO0oO);
        }
        OooO.HISPj7KHQ7();
    }

    public static void HISPj7KHQ7(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        boolean z = false;
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] == 1) {
            z = true;
        }
        OooO.Wja3o2vx62(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: " + str, z);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        OooO.HISPj7KHQ7();
    }

    public final int Wja3o2vx62(String str) {
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.programId, str);
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        OooO.HISPj7KHQ7();
        return glGetAttribLocation;
    }

    public final int eyd3OXAZgV(String str) {
        return GLES20.glGetUniformLocation(this.programId, str);
    }
}
