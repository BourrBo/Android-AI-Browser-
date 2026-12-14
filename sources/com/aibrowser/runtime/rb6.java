package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rb6 {
    public final b96 a;
    public final b96 b;
    public final hi4 c;
    public final hi4 d;
    public final hi4 e;
    public final hi4 f;
    public final t70 g;

    public rb6() {
        b96 b96Var = new b96();
        this.a = b96Var;
        this.b = b96Var;
        lr0 lr0Var = lr0.H;
        this.c = new hi4(null, lr0Var);
        this.d = new hi4(null, lr0Var);
        this.e = new hi4(null, lr0Var);
        this.f = ip2.A(new vk1(0.0f));
        this.g = new t70();
    }

    public final long a(long j) {
        c15 c15VarG;
        o53 o53VarE = e();
        c15 c15Var = c15.e;
        if (o53VarE != null) {
            if (o53VarE.s()) {
                o53 o53VarB = b();
                c15VarG = o53VarB != null ? o53VarB.g(o53VarE, true) : null;
            } else {
                c15VarG = c15Var;
            }
            if (c15VarG != null) {
                c15Var = c15VarG;
            }
        }
        return h78.a(j, c15Var);
    }

    public final o53 b() {
        return (o53) this.e.getValue();
    }

    public final pb6 c() {
        return (pb6) this.b.getValue();
    }

    public final int d(long j, boolean z) {
        pb6 pb6VarC = c();
        if (pb6VarC == null) {
            return -1;
        }
        if (z) {
            j = a(j);
        }
        return pb6VarC.b.g(h78.b(this, j));
    }

    public final o53 e() {
        return (o53) this.c.getValue();
    }

    public final boolean f(long j) {
        pb6 pb6VarC = c();
        if (pb6VarC == null) {
            return false;
        }
        long jB = h78.b(this, a(j));
        int iE = pb6VarC.b.e(Float.intBitsToFloat((int) (4294967295L & jB)));
        int i = (int) (jB >> 32);
        return Float.intBitsToFloat(i) >= pb6VarC.f(iE) && Float.intBitsToFloat(i) <= pb6VarC.g(iE);
    }
}
