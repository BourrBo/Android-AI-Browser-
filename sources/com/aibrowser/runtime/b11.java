package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b11 {
    public final cw5 a = new cw5();

    public static void b(b11 b11Var, o82 o82Var, mv0 mv0Var, z72 z72Var, int i) {
        if ((i & 8) != 0) {
            mv0Var = null;
        }
        b11Var.a.add(new mv0(-1789283891, true, new h24(o82Var, b11Var, mv0Var, z72Var)));
    }

    public final void a(a11 a11Var, z92 z92Var, int i) {
        z92Var.X(-798501095);
        int i2 = (z92Var.f(a11Var) ? 4 : 2) | i | (z92Var.f(this) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            cw5 cw5Var = this.a;
            int size = cw5Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((p82) cw5Var.get(i3)).f(a11Var, z92Var, Integer.valueOf(i2 & 14));
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 17, i, this, a11Var);
        }
    }
}
