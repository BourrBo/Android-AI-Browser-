package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mh4 implements wm {
    public final int a;
    public final int b;
    public final long c;
    public final gb6 d;
    public final xn4 e;
    public final le3 f;
    public final int g;
    public final int h;
    public final vb6 i;

    public mh4(int i, int i2, long j, gb6 gb6Var, xn4 xn4Var, le3 le3Var, int i3, int i4, vb6 vb6Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = gb6Var;
        this.e = xn4Var;
        this.f = le3Var;
        this.g = i3;
        this.h = i4;
        this.i = vb6Var;
        rc6[] rc6VarArr = qc6.b;
        if (qc6.a(j, qc6.c)) {
            return;
        }
        if (qc6.c(j) >= 0.0f) {
            return;
        }
        sl2.b("lineHeight can't be negative (" + qc6.c(j) + ")");
    }

    public final mh4 a(mh4 mh4Var) {
        return mh4Var == null ? this : nh4.a(this, mh4Var.a, mh4Var.b, mh4Var.c, mh4Var.d, mh4Var.e, mh4Var.f, mh4Var.g, mh4Var.h, mh4Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mh4)) {
            return false;
        }
        mh4 mh4Var = (mh4) obj;
        return this.a == mh4Var.a && this.b == mh4Var.b && qc6.a(this.c, mh4Var.c) && qp2.o(this.d, mh4Var.d) && qp2.o(this.e, mh4Var.e) && qp2.o(this.f, mh4Var.f) && this.g == mh4Var.g && this.h == mh4Var.h && qp2.o(this.i, mh4Var.i);
    }

    public final int hashCode() {
        int iB = ps4.b(this.b, Integer.hashCode(this.a) * 31, 31);
        rc6[] rc6VarArr = qc6.b;
        int iG = gt2.g(this.c, iB, 31);
        gb6 gb6Var = this.d;
        int iHashCode = (iG + (gb6Var != null ? gb6Var.hashCode() : 0)) * 31;
        xn4 xn4Var = this.e;
        int iHashCode2 = (iHashCode + (xn4Var != null ? xn4Var.hashCode() : 0)) * 31;
        le3 le3Var = this.f;
        int iB2 = ps4.b(this.h, ps4.b(this.g, (iHashCode2 + (le3Var != null ? le3Var.hashCode() : 0)) * 31, 31), 31);
        vb6 vb6Var = this.i;
        return iB2 + (vb6Var != null ? vb6Var.hashCode() : 0);
    }

    public final String toString() {
        String strA = b66.a(this.a);
        String strA2 = h76.a(this.b);
        String strD = qc6.d(this.c);
        String strA3 = ge3.a(this.g);
        String strA4 = bi2.a(this.h);
        StringBuilder sbR = ps4.r("ParagraphStyle(textAlign=", strA, ", textDirection=", strA2, ", lineHeight=");
        sbR.append(strD);
        sbR.append(", textIndent=");
        sbR.append(this.d);
        sbR.append(", platformStyle=");
        sbR.append(this.e);
        sbR.append(", lineHeightStyle=");
        sbR.append(this.f);
        sbR.append(", lineBreak=");
        l8.o(sbR, strA3, ", hyphens=", strA4, ", textMotion=");
        sbR.append(this.i);
        sbR.append(")");
        return sbR.toString();
    }
}
