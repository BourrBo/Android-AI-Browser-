package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r55 {
    public t45 a;
    public nx4 b;
    public String d;
    public sd2 e;
    public fw5 h;
    public t55 i;
    public t55 j;
    public t55 k;
    public long l;
    public long m;
    public ld1 n;
    public int c = -1;
    public v55 g = v55.k;
    public qf6 o = qf6.j;
    public fe2 f = new fe2();

    public static void b(String str, t55 t55Var) {
        if (t55Var != null) {
            if (t55Var.s != null) {
                lw.e(str.concat(".networkResponse != null"));
            } else if (t55Var.t != null) {
                lw.e(str.concat(".cacheResponse != null"));
            } else {
                if (t55Var.u == null) {
                    return;
                }
                lw.e(str.concat(".priorResponse != null"));
            }
        }
    }

    public final t55 a() {
        int i = this.c;
        if (i < 0) {
            b35.a(this.c, "code < 0: ");
            return null;
        }
        t45 t45Var = this.a;
        if (t45Var == null) {
            lw.r("request == null");
            return null;
        }
        nx4 nx4Var = this.b;
        if (nx4Var == null) {
            lw.r("protocol == null");
            return null;
        }
        String str = this.d;
        if (str == null) {
            lw.r("message == null");
            return null;
        }
        sd2 sd2Var = this.e;
        fe2 fe2Var = this.f;
        fe2Var.getClass();
        return new t55(t45Var, nx4Var, str, i, sd2Var, ki6.b(fe2Var), this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
    }
}
