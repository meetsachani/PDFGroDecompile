package oOOO0O0O.oO0ooOO0;

import android.graphics.Rect;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooOO.C8753BsUTWEAMAI;
import oOOO0O0O.oO0ooOO.C8757eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooOO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8761Wja3o2vx62 {
    @NotNull
    private C8753BsUTWEAMAI acceleration;
    private int alpha = 255;
    private int alphaColor;
    private final int color;
    private float damping;
    private boolean drawParticle = true;
    private final boolean fadeOut;
    private float frameRate = 60.0f;
    @NotNull
    private C8753BsUTWEAMAI gravity = new C8753BsUTWEAMAI(0.0f, 0.02f);
    private long lifespan;
    @NotNull
    private C8753BsUTWEAMAI location;
    private final float mass;
    private final float pixelDensity;
    private float rotation;
    private final float rotationSpeed2D;
    private final float rotationSpeed3D;
    private float rotationWidth;
    private float scaleX;
    @NotNull
    private final C8757eyd3OXAZgV shape;
    @NotNull
    private C8753BsUTWEAMAI velocity;
    private final float width;

    public C8761Wja3o2vx62(C8753BsUTWEAMAI bsUTWEAMAI, int i, float f, float f2, C8757eyd3OXAZgV eyd3oxazgv, long j, boolean z, C8753BsUTWEAMAI bsUTWEAMAI2, float f3, float f4, float f5, float f6) {
        float f7 = f;
        C8753BsUTWEAMAI bsUTWEAMAI3 = new C8753BsUTWEAMAI(0.0f, 0.0f);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "shape");
        this.location = bsUTWEAMAI;
        this.color = i;
        this.width = f7;
        this.mass = f2;
        this.shape = eyd3oxazgv;
        this.lifespan = j;
        this.fadeOut = z;
        this.acceleration = bsUTWEAMAI3;
        this.velocity = bsUTWEAMAI2;
        this.damping = f3;
        this.rotationSpeed3D = f4;
        this.rotationSpeed2D = f5;
        this.pixelDensity = f6;
        this.rotationWidth = f7;
    }

    public final float BsUTWEAMAI() {
        return this.rotation;
    }

    public final C8753BsUTWEAMAI DxDJysLV5r() {
        return this.location;
    }

    public final int HISPj7KHQ7() {
        return this.alpha;
    }

    public final void OooO00o(float f, Rect rect) {
        C8255OooO0o0.OooOOO0(rect, "drawArea");
        C8753BsUTWEAMAI bsUTWEAMAI = this.gravity;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "force");
        this.acceleration.Wja3o2vx62(bsUTWEAMAI, 1.0f / this.mass);
        this.frameRate = f > 0.0f ? 1.0f / f : 60.0f;
        int i = 0;
        if (this.location.DxDJysLV5r() > ((float) rect.height())) {
            this.alpha = 0;
            return;
        }
        this.velocity.HISPj7KHQ7(this.acceleration);
        this.velocity.BsUTWEAMAI(this.damping);
        this.location.Wja3o2vx62(this.velocity, this.frameRate * f * this.pixelDensity);
        long j = this.lifespan - ((long) (((float) 1000) * f));
        this.lifespan = j;
        if (j <= 0) {
            if (this.fadeOut) {
                int i2 = this.alpha - ((int) ((((float) 5) * f) * this.frameRate));
                if (i2 >= 0) {
                    i = i2;
                }
            }
            this.alpha = i;
        }
        float f2 = (this.rotationSpeed2D * f * this.frameRate) + this.rotation;
        this.rotation = f2;
        if (f2 >= 360.0f) {
            this.rotation = 0.0f;
        }
        float abs = this.rotationWidth - ((Math.abs(this.rotationSpeed3D) * f) * this.frameRate);
        this.rotationWidth = abs;
        if (abs < 0.0f) {
            this.rotationWidth = this.width;
        }
        this.scaleX = Math.abs((this.rotationWidth / this.width) - 0.5f) * ((float) 2);
        this.alphaColor = (this.alpha << 24) | (this.color & 16777215);
        this.drawParticle = rect.contains((int) this.location.eyd3OXAZgV(), (int) this.location.DxDJysLV5r());
    }

    public final boolean OyIbF7L6XB() {
        return this.alpha <= 0;
    }

    public final float R7N8DF4OVS() {
        return this.scaleX;
    }

    public final float SJowARcXwM() {
        return this.width;
    }

    public final int Wja3o2vx62() {
        return this.alphaColor;
    }

    public final C8757eyd3OXAZgV cWbN6pumKk() {
        return this.shape;
    }

    public final boolean eyd3OXAZgV() {
        return this.drawParticle;
    }
}
