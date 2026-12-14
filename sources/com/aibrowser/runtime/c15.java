package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class c15 {
    public static final c15 e = new c15(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public c15(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static c15 b(c15 c15Var, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = c15Var.a;
        }
        float f4 = c15Var.b;
        if ((i & 4) != 0) {
            f2 = c15Var.c;
        }
        if ((i & 8) != 0) {
            f3 = c15Var.d;
        }
        return new c15(f, f4, f2, f3);
    }

    public final boolean a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.a) & (fIntBitsToFloat < this.c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.d);
    }

    public final long c() {
        float f = this.c;
        float f2 = this.a;
        return (((long) Float.floatToRawIntBits(((f - f2) / 2.0f) + f2)) << 32) | (((long) Float.floatToRawIntBits(this.d)) & 4294967295L);
    }

    public final long d() {
        float f = this.c;
        float f2 = this.a;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.d;
        float f5 = this.b;
        return (((long) Float.floatToRawIntBits(((f4 - f5) / 2.0f) + f5)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
    }

    public final long e() {
        float f = this.c - this.a;
        return (((long) Float.floatToRawIntBits(this.d - this.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c15)) {
            return false;
        }
        c15 c15Var = (c15) obj;
        return Float.compare(this.a, c15Var.a) == 0 && Float.compare(this.b, c15Var.b) == 0 && Float.compare(this.c, c15Var.c) == 0 && Float.compare(this.d, c15Var.d) == 0;
    }

    public final long f() {
        return (((long) Float.floatToRawIntBits(this.a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L);
    }

    public final c15 g(c15 c15Var) {
        return new c15(Math.max(this.a, c15Var.a), Math.max(this.b, c15Var.b), Math.min(this.c, c15Var.c), Math.min(this.d, c15Var.d));
    }

    public final boolean h() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + l8.b(this.c, l8.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean i(c15 c15Var) {
        return (this.a < c15Var.c) & (c15Var.a < this.c) & (this.b < c15Var.d) & (c15Var.b < this.d);
    }

    public final c15 j(float f, float f2) {
        return new c15(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final c15 k(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new c15(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        String strA = ak8.a(this.a);
        String strA2 = ak8.a(this.b);
        String strA3 = ak8.a(this.c);
        String strA4 = ak8.a(this.d);
        StringBuilder sbR = ps4.r("Rect.fromLTRB(", strA, ", ", strA2, ", ");
        sbR.append(strA3);
        sbR.append(", ");
        sbR.append(strA4);
        sbR.append(")");
        return sbR.toString();
    }
}
