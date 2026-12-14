package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x93 {
    public final rb5 a;
    public final f21 b;
    public final du3 c;

    public x93(rb5 rb5Var, f21 f21Var) {
        this.a = rb5Var;
        this.b = f21Var;
        long[] jArr = gd5.a;
        this.c = new du3();
    }

    public final o82 a(int i, Object obj, Object obj2) {
        du3 du3Var = this.c;
        w93 w93Var = (w93) du3Var.g(obj);
        byte b = 5;
        if (w93Var != null && w93Var.c == i && qp2.o(w93Var.b, obj2)) {
            mv0 mv0Var = w93Var.d;
            if (mv0Var != null) {
                return mv0Var;
            }
            mv0 mv0Var2 = new mv0(818252804, true, new k70(w93Var.e, w93Var, b));
            w93Var.d = mv0Var2;
            return mv0Var2;
        }
        w93 w93Var2 = new w93(this, i, obj, obj2);
        du3Var.n(obj, w93Var2);
        mv0 mv0Var3 = w93Var2.d;
        if (mv0Var3 != null) {
            return mv0Var3;
        }
        mv0 mv0Var4 = new mv0(818252804, true, new k70(this, w93Var2, b));
        w93Var2.d = mv0Var4;
        return mv0Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        w93 w93Var = (w93) this.c.g(obj);
        if (w93Var != null) {
            return w93Var.b;
        }
        y93 y93Var = (y93) this.b.a();
        int iD = y93Var.d(obj);
        if (iD != -1) {
            return y93Var.c(iD);
        }
        return null;
    }
}
