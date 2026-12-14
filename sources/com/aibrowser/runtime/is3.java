package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class is3 {
    public an a;
    public g42 b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public List g;
    public yo3 h;
    public wc1 j;
    public jc6 k;
    public s00 l;
    public p53 m;
    public pb6 n;
    public long q;
    public long i = xl2.a;
    public int o = -1;
    public int p = -1;

    public is3(an anVar, jc6 jc6Var, g42 g42Var, int i, boolean z, int i2, int i3, List list) {
        this.a = anVar;
        this.b = g42Var;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.k = jc6Var;
    }

    public final int a(int i, p53 p53Var) {
        int i2 = this.o;
        int i3 = this.p;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA = uz0.a(0, i, 0, Integer.MAX_VALUE);
        if (this.f > 1) {
            yo3 yo3Var = this.h;
            jc6 jc6Var = this.k;
            wc1 wc1Var = this.j;
            wc1Var.getClass();
            yo3 yo3VarA = br8.a(yo3Var, p53Var, jc6Var, wc1Var, this.b);
            this.h = yo3VarA;
            jA = yo3VarA.a(jA, this.f);
        }
        int i4 = fo2.i(b(jA, p53Var).e);
        int i5 = tz0.i(jA);
        if (i4 < i5) {
            i4 = i5;
        }
        this.o = i;
        this.p = i4;
        return i4;
    }

    public final hs3 b(long j, p53 p53Var) {
        s00 s00VarE = e(p53Var);
        long jT = et2.t(j, this.d, this.c, s00VarE.c());
        boolean z = this.d;
        int i = this.c;
        int i2 = this.e;
        return new hs3(s00VarE, jT, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    public final boolean c(long j, p53 p53Var) {
        this.q = (this.q << 2) | 3;
        if (this.f > 1) {
            yo3 yo3Var = this.h;
            jc6 jc6Var = this.k;
            wc1 wc1Var = this.j;
            wc1Var.getClass();
            yo3 yo3VarA = br8.a(yo3Var, p53Var, jc6Var, wc1Var, this.b);
            this.h = yo3VarA;
            j = yo3VarA.a(j, this.f);
        }
        pb6 pb6Var = this.n;
        if (pb6Var != null) {
            hs3 hs3Var = pb6Var.b;
            ob6 ob6Var = pb6Var.a;
            if (!hs3Var.a.a()) {
                p53 p53Var2 = ob6Var.h;
                long j2 = ob6Var.j;
                if (p53Var == p53Var2 && (tz0.b(j, j2) || (tz0.h(j) == tz0.h(j2) && tz0.j(j) == tz0.j(j2) && tz0.g(j) >= hs3Var.e && !hs3Var.c))) {
                    pb6 pb6Var2 = this.n;
                    pb6Var2.getClass();
                    if (tz0.b(j, pb6Var2.a.j)) {
                        return false;
                    }
                    pb6 pb6Var3 = this.n;
                    pb6Var3.getClass();
                    this.n = f(p53Var, j, pb6Var3.b);
                    return true;
                }
            }
        }
        this.n = f(p53Var, j, b(j, p53Var));
        return true;
    }

    public final void d(wc1 wc1Var) {
        long jA;
        wc1 wc1Var2 = this.j;
        if (wc1Var != null) {
            int i = xl2.b;
            jA = xl2.a(wc1Var.a(), wc1Var.e0());
        } else {
            jA = xl2.a;
        }
        if (wc1Var2 == null) {
            this.j = wc1Var;
            this.i = jA;
        } else if (wc1Var == null || this.i != jA) {
            this.j = wc1Var;
            this.i = jA;
            this.q = (this.q << 2) | 1;
            this.l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
    }

    public final s00 e(p53 p53Var) {
        s00 s00Var = this.l;
        if (s00Var == null || p53Var != this.m || s00Var.a()) {
            this.m = p53Var;
            an anVar = this.a;
            jc6 jc6VarH = ip2.H(this.k, p53Var);
            wc1 wc1Var = this.j;
            wc1Var.getClass();
            g42 g42Var = this.b;
            List list = this.g;
            if (list == null) {
                list = lq1.k;
            }
            s00Var = new s00(anVar, wc1Var, g42Var, jc6VarH, list, this.d);
        }
        this.l = s00Var;
        return s00Var;
    }

    public final pb6 f(p53 p53Var, long j, hs3 hs3Var) {
        float fMin = Math.min(hs3Var.a.c(), hs3Var.d);
        an anVar = this.a;
        jc6 jc6Var = this.k;
        List list = this.g;
        if (list == null) {
            list = lq1.k;
        }
        int i = this.e;
        boolean z = this.d;
        int i2 = this.c;
        wc1 wc1Var = this.j;
        wc1Var.getClass();
        return new pb6(new ob6(anVar, jc6Var, list, i, z, i2, wc1Var, p53Var, this.b, j), hs3Var, uz0.d(j, (((long) fo2.i(fMin)) << 32) | (((long) fo2.i(hs3Var.e)) & 4294967295L)));
    }

    public final void g(an anVar, jc6 jc6Var, g42 g42Var, int i, boolean z, int i2, int i3, List list) {
        this.a = anVar;
        boolean zC = jc6Var.c(this.k);
        this.k = jc6Var;
        if (!zC) {
            this.q <<= 2;
            this.l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
        this.b = g42Var;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.q = (this.q << 2) | 2;
        this.l = null;
        this.n = null;
        this.p = -1;
        this.o = -1;
    }

    public final String toString() {
        String str = this.n != null ? "<TextLayoutResult>" : "null";
        String strB = xl2.b(this.i);
        long j = this.q;
        pb6 pb6Var = this.n;
        Object tz0Var = pb6Var != null ? new tz0(pb6Var.a.j) : "null";
        StringBuilder sbR = ps4.r("MultiParagraphLayoutCache(textLayoutResult=", str, ", lastDensity=", strB, ", history=");
        sbR.append(j);
        sbR.append(", constraints=");
        sbR.append(tz0Var);
        sbR.append(")");
        return sbR.toString();
    }
}
