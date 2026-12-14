package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qs3 {
    public final long a;
    public final al5 b;
    public final al5 c;
    public final al5 d;
    public final t70 e;
    public pb6 g;
    public final qs3 f = this;
    public int h = -1;

    public qs3(long j, al5 al5Var, al5 al5Var2, al5 al5Var3, t70 t70Var) {
        this.a = j;
        this.b = al5Var;
        this.c = al5Var2;
        this.d = al5Var3;
        this.e = t70Var;
    }

    public final long a(qk5 qk5Var, boolean z) {
        pb6 pb6Var;
        pk5 pk5Var = qk5Var.b;
        pk5 pk5Var2 = qk5Var.a;
        long j = this.a;
        if (z && pk5Var2.c != j) {
            return 9205357640488583168L;
        }
        if ((!z && pk5Var.c != j) || c() == null || (pb6Var = (pb6) this.c.a()) == null) {
            return 9205357640488583168L;
        }
        return k78.c(pb6Var, et2.o(z ? pk5Var2.b : pk5Var.b, 0, b(pb6Var)), z, qk5Var.c);
    }

    public final int b(pb6 pb6Var) {
        int i;
        synchronized (this.f) {
            try {
                if (this.g != pb6Var) {
                    hs3 hs3Var = pb6Var.b;
                    boolean z = hs3Var.c;
                    int i2 = 0;
                    if (!(z || ((float) ((int) (pb6Var.c & 4294967295L))) < hs3Var.e) || z) {
                        i2 = hs3Var.f - 1;
                    } else {
                        int iE = hs3Var.e((int) (pb6Var.c & 4294967295L));
                        int i3 = pb6Var.b.f - 1;
                        if (iE > i3) {
                            iE = i3;
                        }
                        while (iE >= 0 && pb6Var.b.f(iE) >= ((int) (pb6Var.c & 4294967295L))) {
                            iE--;
                        }
                        if (iE >= 0) {
                            i2 = iE;
                        }
                    }
                    this.h = pb6Var.b.c(i2, true);
                    this.g = pb6Var;
                }
                i = this.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final o53 c() {
        o53 o53Var = (o53) this.b.a();
        if (o53Var == null || !o53Var.s()) {
            return null;
        }
        return o53Var;
    }

    public final qk5 d() {
        pb6 pb6Var = (pb6) this.c.a();
        if (pb6Var == null) {
            return null;
        }
        int length = pb6Var.a.a.l.length();
        i55 i55VarA = pb6Var.a(0);
        long j = this.a;
        return new qk5(new pk5(i55VarA, 0, j), new pk5(pb6Var.a(Math.max(length - 1, 0)), length, j), false);
    }

    public final an e() {
        pb6 pb6Var = (pb6) this.c.a();
        return pb6Var == null ? new an("") : pb6Var.a.a;
    }
}
