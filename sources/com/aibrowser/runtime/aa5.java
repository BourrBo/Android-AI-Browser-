package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class aa5 implements bq5 {
    public final r21 a;
    public final r21 b;
    public final r21 c;
    public final r21 d;

    public aa5(r21 r21Var, r21 r21Var2, r21 r21Var3, r21 r21Var4) {
        this.a = r21Var;
        this.b = r21Var2;
        this.c = r21Var3;
        this.d = r21Var4;
    }

    public static aa5 b(aa5 aa5Var, r21 r21Var, r21 r21Var2, r21 r21Var3, r21 r21Var4, int i) {
        if ((i & 1) != 0) {
            r21Var = aa5Var.a;
        }
        if ((i & 2) != 0) {
            r21Var2 = aa5Var.b;
        }
        if ((i & 4) != 0) {
            r21Var3 = aa5Var.c;
        }
        if ((i & 8) != 0) {
            r21Var4 = aa5Var.d;
        }
        aa5Var.getClass();
        return new aa5(r21Var, r21Var2, r21Var3, r21Var4);
    }

    @Override // com.aibrowser.runtime.bq5
    public final qu2 a(long j, p53 p53Var, wc1 wc1Var) {
        float fA = this.a.a(j, wc1Var);
        float fA2 = this.b.a(j, wc1Var);
        float fA3 = this.c.a(j, wc1Var);
        float fA4 = this.d.a(j, wc1Var);
        float fC = kt5.c(j);
        float f = fA + fA4;
        if (f > fC) {
            float f2 = fC / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            StringBuilder sbO = ps4.o("Corner size in Px can't be negative(topStart = ", fA, ", topEnd = ", fA2, ", bottomEnd = ");
            sbO.append(fA3);
            sbO.append(", bottomStart = ");
            sbO.append(fA4);
            sbO.append(")!");
            ul2.a(sbO.toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new g74(fo2.c(0L, j));
        }
        c15 c15VarC = fo2.c(0L, j);
        p53 p53Var2 = p53.k;
        float f5 = p53Var == p53Var2 ? fA : fA2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        if (p53Var == p53Var2) {
            fA = fA2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        float f6 = p53Var == p53Var2 ? fA3 : fA4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (p53Var != p53Var2) {
            fA4 = fA3;
        }
        return new h74(new y95(c15VarC.a, c15VarC.b, c15VarC.c, c15VarC.d, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fA4)) << 32) | (((long) Float.floatToRawIntBits(fA4)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa5)) {
            return false;
        }
        aa5 aa5Var = (aa5) obj;
        return qp2.o(this.a, aa5Var.a) && qp2.o(this.b, aa5Var.b) && qp2.o(this.c, aa5Var.c) && qp2.o(this.d, aa5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ")";
    }
}
