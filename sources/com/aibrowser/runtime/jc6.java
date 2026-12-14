package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jc6 {
    public static final jc6 d = new jc6(0, 0, null, 0, 0, 0, 0, 16777215);
    public final ww5 a;
    public final mh4 b;
    public final po4 c;

    public jc6(long j, long j2, k52 k52Var, long j3, int i, int i2, long j4, int i3) {
        this(new ww5((i3 & 1) != 0 ? ps0.g : j, (i3 & 2) != 0 ? qc6.c : j2, (i3 & 4) != 0 ? null : k52Var, (i52) null, (j52) null, (i3 & 32) != 0 ? null : h42.b, (String) null, (i3 & 128) != 0 ? qc6.c : j3, (w10) null, (eb6) null, (qh3) null, ps0.g, (d76) null, (yp5) null, (io4) null), new mh4((32768 & i3) != 0 ? 0 : i, (65536 & i3) == 0 ? i2 : 0, (i3 & 131072) != 0 ? qc6.c : j4, null, null, null, 0, 0, null), null);
    }

    public static jc6 a(jc6 jc6Var, long j, long j2, k52 k52Var, h42 h42Var, long j3, long j4, le3 le3Var, int i) {
        db6 ct0Var;
        po4 po4Var = y75.x;
        long jA = (i & 1) != 0 ? jc6Var.a.a.a() : j;
        long j5 = (i & 2) != 0 ? jc6Var.a.b : j2;
        k52 k52Var2 = (i & 4) != 0 ? jc6Var.a.c : k52Var;
        ww5 ww5Var = jc6Var.a;
        i52 i52Var = ww5Var.d;
        j52 j52Var = ww5Var.e;
        h42 h42Var2 = (i & 32) != 0 ? ww5Var.f : h42Var;
        String str = ww5Var.g;
        long j6 = (i & 128) != 0 ? ww5Var.h : j3;
        w10 w10Var = ww5Var.i;
        eb6 eb6Var = ww5Var.j;
        qh3 qh3Var = ww5Var.k;
        long j7 = ww5Var.l;
        d76 d76Var = ww5Var.m;
        yp5 yp5Var = ww5Var.n;
        an1 an1Var = ww5Var.p;
        mh4 mh4Var = jc6Var.b;
        int i2 = mh4Var.a;
        int i3 = (i & 65536) != 0 ? mh4Var.b : 1;
        long j8 = (i & 131072) != 0 ? mh4Var.c : j4;
        gb6 gb6Var = mh4Var.d;
        po4 po4Var2 = (i & 524288) != 0 ? jc6Var.c : po4Var;
        le3 le3Var2 = (i & 1048576) != 0 ? mh4Var.f : le3Var;
        int i4 = mh4Var.g;
        int i5 = i3;
        int i6 = mh4Var.h;
        vb6 vb6Var = mh4Var.i;
        long jA2 = ww5Var.a.a();
        int i7 = ps0.h;
        if (pl6.a(jA, jA2)) {
            ct0Var = ww5Var.a;
        } else {
            ct0Var = jA != 16 ? new ct0(jA) : cb6.a;
        }
        return new jc6(new ww5(ct0Var, j5, k52Var2, i52Var, j52Var, h42Var2, str, j6, w10Var, eb6Var, qh3Var, j7, d76Var, yp5Var, po4Var2 != null ? po4Var2.a : null, an1Var), new mh4(i2, i5, j8, gb6Var, po4Var2 != null ? po4Var2.b : null, le3Var2, i4, i6, vb6Var), po4Var2);
    }

    public static jc6 e(jc6 jc6Var, long j, long j2, k52 k52Var, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? qc6.c : j2;
        k52 k52Var2 = (i2 & 4) != 0 ? null : k52Var;
        long j6 = (i2 & 128) != 0 ? qc6.c : j3;
        long j7 = ps0.g;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & 131072) != 0 ? qc6.c : j4;
        ww5 ww5VarA = xw5.a(jc6Var.a, j, null, Float.NaN, j5, k52Var2, null, null, null, null, j6, null, null, null, j7, null, null, null, null);
        mh4 mh4VarA = nh4.a(jc6Var.b, i3, 0, j8, null, null, null, 0, 0, null);
        return (jc6Var.a == ww5VarA && jc6Var.b == mh4VarA) ? jc6Var : new jc6(ww5VarA, mh4VarA);
    }

    public final long b() {
        return this.a.a.a();
    }

    public final boolean c(jc6 jc6Var) {
        if (this != jc6Var) {
            return qp2.o(this.b, jc6Var.b) && this.a.a(jc6Var.a);
        }
        return true;
    }

    public final jc6 d(jc6 jc6Var) {
        return (jc6Var == null || jc6Var.equals(d)) ? this : new jc6(this.a.c(jc6Var.a), this.b.a(jc6Var.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc6)) {
            return false;
        }
        jc6 jc6Var = (jc6) obj;
        return qp2.o(this.a, jc6Var.a) && qp2.o(this.b, jc6Var.b) && qp2.o(this.c, jc6Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        po4 po4Var = this.c;
        return iHashCode + (po4Var != null ? po4Var.hashCode() : 0);
    }

    public final String toString() {
        String strH = ps0.h(b());
        ww5 ww5Var = this.a;
        ed0 ed0VarB = ww5Var.a.b();
        float fC = ww5Var.a.c();
        String strD = qc6.d(ww5Var.b);
        k52 k52Var = ww5Var.c;
        i52 i52Var = ww5Var.d;
        j52 j52Var = ww5Var.e;
        h42 h42Var = ww5Var.f;
        String str = ww5Var.g;
        String strD2 = qc6.d(ww5Var.h);
        w10 w10Var = ww5Var.i;
        eb6 eb6Var = ww5Var.j;
        qh3 qh3Var = ww5Var.k;
        String strH2 = ps0.h(ww5Var.l);
        d76 d76Var = ww5Var.m;
        yp5 yp5Var = ww5Var.n;
        an1 an1Var = ww5Var.p;
        mh4 mh4Var = this.b;
        String strA = b66.a(mh4Var.a);
        String strA2 = h76.a(mh4Var.b);
        String strD3 = qc6.d(mh4Var.c);
        gb6 gb6Var = mh4Var.d;
        le3 le3Var = mh4Var.f;
        String strA3 = ge3.a(mh4Var.g);
        String strA4 = bi2.a(mh4Var.h);
        vb6 vb6Var = mh4Var.i;
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append(strH);
        sb.append(", brush=");
        sb.append(ed0VarB);
        sb.append(", alpha=");
        sb.append(fC);
        sb.append(", fontSize=");
        sb.append(strD);
        sb.append(", fontWeight=");
        sb.append(k52Var);
        sb.append(", fontStyle=");
        sb.append(i52Var);
        sb.append(", fontSynthesis=");
        sb.append(j52Var);
        sb.append(", fontFamily=");
        sb.append(h42Var);
        sb.append(", fontFeatureSettings=");
        l8.o(sb, str, ", letterSpacing=", strD2, ", baselineShift=");
        sb.append(w10Var);
        sb.append(", textGeometricTransform=");
        sb.append(eb6Var);
        sb.append(", localeList=");
        sb.append(qh3Var);
        sb.append(", background=");
        sb.append(strH2);
        sb.append(", textDecoration=");
        sb.append(d76Var);
        sb.append(", shadow=");
        sb.append(yp5Var);
        sb.append(", drawStyle=");
        sb.append(an1Var);
        sb.append(", textAlign=");
        sb.append(strA);
        sb.append(", textDirection=");
        l8.o(sb, strA2, ", lineHeight=", strD3, ", textIndent=");
        sb.append(gb6Var);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(le3Var);
        sb.append(", lineBreak=");
        sb.append(strA3);
        sb.append(", hyphens=");
        sb.append(strA4);
        sb.append(", textMotion=");
        sb.append(vb6Var);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public jc6(ww5 ww5Var, mh4 mh4Var) {
        io4 io4Var = ww5Var.o;
        xn4 xn4Var = mh4Var.e;
        this(ww5Var, mh4Var, (io4Var == null && xn4Var == null) ? null : new po4(io4Var, xn4Var));
    }

    public jc6(ww5 ww5Var, mh4 mh4Var, po4 po4Var) {
        this.a = ww5Var;
        this.b = mh4Var;
        this.c = po4Var;
    }
}
