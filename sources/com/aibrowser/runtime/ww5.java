package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ww5 implements wm {
    public final db6 a;
    public final long b;
    public final k52 c;
    public final i52 d;
    public final j52 e;
    public final h42 f;
    public final String g;
    public final long h;
    public final w10 i;
    public final eb6 j;
    public final qh3 k;
    public final long l;
    public final d76 m;
    public final yp5 n;
    public final io4 o;
    public final an1 p;

    public ww5(long j, long j2, k52 k52Var, i52 i52Var, j52 j52Var, h42 h42Var, String str, long j3, w10 w10Var, eb6 eb6Var, qh3 qh3Var, long j4, d76 d76Var, yp5 yp5Var, int i) {
        this((i & 1) != 0 ? ps0.g : j, (i & 2) != 0 ? qc6.c : j2, (i & 4) != 0 ? null : k52Var, (i & 8) != 0 ? null : i52Var, (i & 16) != 0 ? null : j52Var, (i & 32) != 0 ? null : h42Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? qc6.c : j3, (i & 256) != 0 ? null : w10Var, (i & 512) != 0 ? null : eb6Var, (i & 1024) != 0 ? null : qh3Var, (i & 2048) != 0 ? ps0.g : j4, (i & 4096) != 0 ? null : d76Var, (i & 8192) != 0 ? null : yp5Var, (io4) null);
    }

    public final boolean a(ww5 ww5Var) {
        if (this == ww5Var) {
            return true;
        }
        if (!qc6.a(this.b, ww5Var.b) || !qp2.o(this.c, ww5Var.c) || !qp2.o(this.d, ww5Var.d) || !qp2.o(this.e, ww5Var.e) || !qp2.o(this.f, ww5Var.f) || !qp2.o(this.g, ww5Var.g) || !qc6.a(this.h, ww5Var.h) || !qp2.o(this.i, ww5Var.i) || !qp2.o(this.j, ww5Var.j) || !qp2.o(this.k, ww5Var.k)) {
            return false;
        }
        long j = ww5Var.l;
        int i = ps0.h;
        return pl6.a(this.l, j) && qp2.o(this.o, ww5Var.o);
    }

    public final boolean b(ww5 ww5Var) {
        return qp2.o(this.a, ww5Var.a) && qp2.o(this.m, ww5Var.m) && qp2.o(this.n, ww5Var.n) && qp2.o(this.p, ww5Var.p);
    }

    public final ww5 c(ww5 ww5Var) {
        if (ww5Var == null) {
            return this;
        }
        db6 db6Var = ww5Var.a;
        return xw5.a(this, db6Var.a(), db6Var.b(), db6Var.c(), ww5Var.b, ww5Var.c, ww5Var.d, ww5Var.e, ww5Var.f, ww5Var.g, ww5Var.h, ww5Var.i, ww5Var.j, ww5Var.k, ww5Var.l, ww5Var.m, ww5Var.n, ww5Var.o, ww5Var.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww5)) {
            return false;
        }
        ww5 ww5Var = (ww5) obj;
        return a(ww5Var) && b(ww5Var);
    }

    public final int hashCode() {
        db6 db6Var = this.a;
        long jA = db6Var.a();
        int i = ps0.h;
        int iHashCode = Long.hashCode(jA) * 31;
        ed0 ed0VarB = db6Var.b();
        int iHashCode2 = (Float.hashCode(db6Var.c()) + ((iHashCode + (ed0VarB != null ? ed0VarB.hashCode() : 0)) * 31)) * 31;
        rc6[] rc6VarArr = qc6.b;
        int iG = gt2.g(this.b, iHashCode2, 31);
        k52 k52Var = this.c;
        int i2 = (iG + (k52Var != null ? k52Var.k : 0)) * 31;
        i52 i52Var = this.d;
        int iHashCode3 = (i2 + (i52Var != null ? Integer.hashCode(i52Var.a) : 0)) * 31;
        j52 j52Var = this.e;
        int iHashCode4 = (iHashCode3 + (j52Var != null ? Integer.hashCode(j52Var.a) : 0)) * 31;
        h42 h42Var = this.f;
        int iHashCode5 = (iHashCode4 + (h42Var != null ? h42Var.hashCode() : 0)) * 31;
        String str = this.g;
        int iG2 = gt2.g(this.h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        w10 w10Var = this.i;
        int iHashCode6 = (iG2 + (w10Var != null ? Float.hashCode(w10Var.a) : 0)) * 31;
        eb6 eb6Var = this.j;
        int iHashCode7 = (iHashCode6 + (eb6Var != null ? eb6Var.hashCode() : 0)) * 31;
        qh3 qh3Var = this.k;
        int iG3 = gt2.g(this.l, (iHashCode7 + (qh3Var != null ? qh3Var.k.hashCode() : 0)) * 31, 31);
        d76 d76Var = this.m;
        int i3 = (iG3 + (d76Var != null ? d76Var.a : 0)) * 31;
        yp5 yp5Var = this.n;
        int iHashCode8 = (i3 + (yp5Var != null ? yp5Var.hashCode() : 0)) * 31;
        io4 io4Var = this.o;
        int iHashCode9 = (iHashCode8 + (io4Var != null ? io4Var.hashCode() : 0)) * 31;
        an1 an1Var = this.p;
        return iHashCode9 + (an1Var != null ? an1Var.hashCode() : 0);
    }

    public final String toString() {
        db6 db6Var = this.a;
        String strH = ps0.h(db6Var.a());
        ed0 ed0VarB = db6Var.b();
        float fC = db6Var.c();
        String strD = qc6.d(this.b);
        String strD2 = qc6.d(this.h);
        String strH2 = ps0.h(this.l);
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        sb.append(strH);
        sb.append(", brush=");
        sb.append(ed0VarB);
        sb.append(", alpha=");
        sb.append(fC);
        sb.append(", fontSize=");
        sb.append(strD);
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        l8.o(sb, this.g, ", letterSpacing=", strD2, ", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        sb.append(strH2);
        sb.append(", textDecoration=");
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    public ww5(db6 db6Var, long j, k52 k52Var, i52 i52Var, j52 j52Var, h42 h42Var, String str, long j2, w10 w10Var, eb6 eb6Var, qh3 qh3Var, long j3, d76 d76Var, yp5 yp5Var, io4 io4Var, an1 an1Var) {
        this.a = db6Var;
        this.b = j;
        this.c = k52Var;
        this.d = i52Var;
        this.e = j52Var;
        this.f = h42Var;
        this.g = str;
        this.h = j2;
        this.i = w10Var;
        this.j = eb6Var;
        this.k = qh3Var;
        this.l = j3;
        this.m = d76Var;
        this.n = yp5Var;
        this.o = io4Var;
        this.p = an1Var;
    }

    public ww5(long j, long j2, k52 k52Var, i52 i52Var, j52 j52Var, h42 h42Var, String str, long j3, w10 w10Var, eb6 eb6Var, qh3 qh3Var, long j4, d76 d76Var, yp5 yp5Var, io4 io4Var) {
        db6 ct0Var;
        if (j != 16) {
            ct0Var = new ct0(j);
        } else {
            ct0Var = cb6.a;
        }
        this(ct0Var, j2, k52Var, i52Var, j52Var, h42Var, str, j3, w10Var, eb6Var, qh3Var, j4, d76Var, yp5Var, io4Var, null);
    }
}
