package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ih4 {
    public final bh a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public ih4(bh bhVar, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = bhVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final c15 a(c15 c15Var) {
        return c15Var.k((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(this.f)) & 4294967295L));
    }

    public final long b(long j, boolean z) {
        if (z) {
            long j2 = zb6.b;
            if (zb6.c(j, j2)) {
                return j2;
            }
        }
        int i = zb6.c;
        int i2 = this.b;
        return fo2.d(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    public final c15 c(c15 c15Var) {
        float f = -this.f;
        return c15Var.k((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
    }

    public final int d(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return et2.o(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ih4) {
            ih4 ih4Var = (ih4) obj;
            if (this.a == ih4Var.a && this.b == ih4Var.b && this.c == ih4Var.c && this.d == ih4Var.d && this.e == ih4Var.e && Float.compare(this.f, ih4Var.f) == 0 && Float.compare(this.g, ih4Var.g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + l8.b(this.f, ps4.b(this.e, ps4.b(this.d, ps4.b(this.c, ps4.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ParagraphInfo(paragraph=" + this.a + ", startIndex=" + this.b + ", endIndex=" + this.c + ", startLineIndex=" + this.d + ", endLineIndex=" + this.e + ", top=" + this.f + ", bottom=" + this.g + ")";
    }
}
