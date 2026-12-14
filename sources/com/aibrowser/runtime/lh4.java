package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lh4 {
    public String a;
    public jc6 b;
    public g42 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public long h;
    public wc1 i;
    public bh j;
    public boolean k;
    public long l;
    public yo3 m;
    public kh4 n;
    public p53 o;
    public long p;
    public int q;
    public int r;
    public long s;

    public lh4(String str, jc6 jc6Var, g42 g42Var, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = jc6Var;
        this.c = g42Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        int i4 = xl2.b;
        this.h = xl2.a;
        this.l = 0L;
        if (!(true & true)) {
            tl2.a("width and height must be >= 0");
        }
        this.p = uz0.h(0, 0, 0, 0);
        this.q = -1;
        this.r = -1;
    }

    public static long f(lh4 lh4Var, long j, p53 p53Var) {
        jc6 jc6Var = lh4Var.b;
        yo3 yo3Var = lh4Var.m;
        wc1 wc1Var = lh4Var.i;
        wc1Var.getClass();
        yo3 yo3VarA = br8.a(yo3Var, p53Var, jc6Var, wc1Var, lh4Var.c);
        lh4Var.m = yo3VarA;
        return yo3VarA.a(j, lh4Var.g);
    }

    public final int a(int i, p53 p53Var) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA = uz0.a(0, i, 0, Integer.MAX_VALUE);
        int i4 = 1;
        if (this.g > 1) {
            jA = f(this, jA, p53Var);
        }
        kh4 kh4VarE = e(p53Var);
        long jT = et2.t(jA, this.e, this.d, kh4VarE.c());
        boolean z = this.e;
        int i5 = this.d;
        int i6 = this.f;
        if ((z || (i5 != 2 && i5 != 4 && i5 != 5)) && i6 >= 1) {
            i4 = i6;
        }
        int i7 = fo2.i(tk7.a(kh4VarE, jT, i4, i5).f);
        int i8 = tz0.i(jA);
        if (i7 < i8) {
            i7 = i8;
        }
        this.q = i;
        this.r = i7;
        return i7;
    }

    public final boolean b(long j, p53 p53Var) {
        kh4 kh4Var;
        this.s = (this.s << 2) | 3;
        boolean z = true;
        if (this.g > 1) {
            j = f(this, j, p53Var);
        }
        bh bhVar = this.j;
        boolean z2 = false;
        if (bhVar != null && (kh4Var = this.n) != null && !kh4Var.a() && p53Var == this.o && (tz0.b(j, this.p) || (tz0.h(j) == tz0.h(this.p) && tz0.j(j) == tz0.j(this.p) && tz0.g(j) >= bhVar.f && !bhVar.d.d))) {
            if (!tz0.b(j, this.p)) {
                bh bhVar2 = this.j;
                bhVar2.getClass();
                long jD = uz0.d(j, (((long) fo2.i(Math.min(bhVar2.a.c(), bhVar2.c()))) << 32) | (((long) fo2.i(bhVar2.f)) & 4294967295L));
                this.l = jD;
                if (this.d == 3 || (((int) (jD >> 32)) >= bhVar2.c() && ((int) (jD & 4294967295L)) >= bhVar2.f)) {
                    z = false;
                }
                this.k = z;
                this.p = j;
            }
            return false;
        }
        kh4 kh4VarE = e(p53Var);
        long jT = et2.t(j, this.e, this.d, kh4VarE.c());
        boolean z3 = this.e;
        int i = this.d;
        int i2 = this.f;
        if ((!z3 && (i == 2 || i == 4 || i == 5)) || i2 < 1) {
            i2 = 1;
        }
        bh bhVarA = tk7.a(kh4VarE, jT, i2, i);
        this.p = j;
        long jD2 = uz0.d(j, (((long) fo2.i(bhVarA.c())) << 32) | (((long) fo2.i(bhVarA.f)) & 4294967295L));
        this.l = jD2;
        if (this.d != 3 && (((int) (jD2 >> 32)) < bhVarA.c() || ((int) (jD2 & 4294967295L)) < bhVarA.f)) {
            z2 = true;
        }
        this.k = z2;
        this.j = bhVarA;
        return true;
    }

    public final void c() {
        this.j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.p = uz0.h(0, 0, 0, 0);
        this.l = 0L;
        this.k = false;
    }

    public final void d(wc1 wc1Var) {
        long jA;
        wc1 wc1Var2 = this.i;
        if (wc1Var != null) {
            int i = xl2.b;
            jA = xl2.a(wc1Var.a(), wc1Var.e0());
        } else {
            jA = xl2.a;
        }
        if (wc1Var2 == null) {
            this.i = wc1Var;
            this.h = jA;
        } else if (wc1Var == null || this.h != jA) {
            this.i = wc1Var;
            this.h = jA;
            this.s = (this.s << 2) | 1;
            c();
        }
    }

    public final kh4 e(p53 p53Var) {
        kh4 fhVar = this.n;
        if (fhVar == null || p53Var != this.o || fhVar.a()) {
            this.o = p53Var;
            String str = this.a;
            jc6 jc6VarH = ip2.H(this.b, p53Var);
            wc1 wc1Var = this.i;
            wc1Var.getClass();
            g42 g42Var = this.c;
            boolean z = this.e;
            lq1 lq1Var = lq1.k;
            fhVar = new fh(str, jc6VarH, lq1Var, lq1Var, g42Var, wc1Var, z);
        }
        this.n = fhVar;
        return fhVar;
    }

    public final String toString() {
        String str = this.j != null ? "<paragraph>" : "null";
        String strB = xl2.b(this.h);
        long j = this.s;
        StringBuilder sbR = ps4.r("ParagraphLayoutCache(paragraph=", str, ", lastDensity=", strB, ", history=");
        sbR.append(j);
        sbR.append(", constraints=$)");
        return sbR.toString();
    }
}
