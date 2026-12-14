package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class y95 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        ao2.f(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public y95(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y95)) {
            return false;
        }
        y95 y95Var = (y95) obj;
        return Float.compare(this.a, y95Var.a) == 0 && Float.compare(this.b, y95Var.b) == 0 && Float.compare(this.c, y95Var.c) == 0 && Float.compare(this.d, y95Var.d) == 0 && he.X(this.e, y95Var.e) && he.X(this.f, y95Var.f) && he.X(this.g, y95Var.g) && he.X(this.h, y95Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + gt2.g(this.g, gt2.g(this.f, gt2.g(this.e, l8.b(this.d, l8.b(this.c, l8.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strA = ak8.a(this.a);
        String strA2 = ak8.a(this.b);
        String strA3 = ak8.a(this.c);
        String strA4 = ak8.a(this.d);
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        sb.append(", ");
        sb.append(strA2);
        sb.append(", ");
        sb.append(strA3);
        String strN = ps4.n(sb, ", ", strA4);
        long j = this.e;
        long j2 = this.f;
        boolean zX = he.X(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (zX && he.X(j2, j3) && he.X(j3, j4)) {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
                return ps4.m("RoundRect(rect=", strN, ", radius=", ak8.a(Float.intBitsToFloat(i)), ")");
            }
            String strA5 = ak8.a(Float.intBitsToFloat(i));
            return ps4.n(ps4.r("RoundRect(rect=", strN, ", x=", strA5, ", y="), ak8.a(Float.intBitsToFloat(i2)), ")");
        }
        String strP0 = he.p0(j);
        String strP1 = he.p0(j2);
        String strP2 = he.p0(j3);
        String strP3 = he.p0(j4);
        StringBuilder sbR = ps4.r("RoundRect(rect=", strN, ", topLeft=", strP0, ", topRight=");
        l8.o(sbR, strP1, ", bottomRight=", strP2, ", bottomLeft=");
        return ps4.n(sbR, strP3, ")");
    }
}
