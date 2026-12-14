package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x2 extends v2 {
    public static x2 e;
    public static final i55 f = i55.l;
    public static final i55 g = i55.k;
    public pb6 c;
    public nm5 d;

    @Override // com.aibrowser.runtime.v2
    public final int[] f(int i) {
        int iE;
        if (j().length() > 0 && i < j().length()) {
            try {
                nm5 nm5Var = this.d;
                if (nm5Var == null) {
                    qp2.m0("node");
                    throw null;
                }
                c15 c15VarG = nm5Var.g();
                int iRound = Math.round(c15VarG.d - c15VarG.b);
                if (i <= 0) {
                    i = 0;
                }
                pb6 pb6Var = this.c;
                if (pb6Var == null) {
                    qp2.m0("layoutResult");
                    throw null;
                }
                int iD = pb6Var.b.d(i);
                pb6 pb6Var2 = this.c;
                if (pb6Var2 == null) {
                    qp2.m0("layoutResult");
                    throw null;
                }
                float f2 = pb6Var2.b.f(iD) + iRound;
                pb6 pb6Var3 = this.c;
                if (pb6Var3 == null) {
                    qp2.m0("layoutResult");
                    throw null;
                }
                hs3 hs3Var = pb6Var3.b;
                float f3 = hs3Var.f(hs3Var.f - 1);
                pb6 pb6Var4 = this.c;
                if (f2 < f3) {
                    if (pb6Var4 == null) {
                        qp2.m0("layoutResult");
                        throw null;
                    }
                    iE = pb6Var4.b.e(f2);
                } else {
                    if (pb6Var4 == null) {
                        qp2.m0("layoutResult");
                        throw null;
                    }
                    iE = pb6Var4.b.f;
                }
                return i(i, o(iE - 1, g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.v2
    public final int[] m(int i) {
        int iE;
        if (j().length() > 0 && i > 0) {
            try {
                nm5 nm5Var = this.d;
                if (nm5Var == null) {
                    qp2.m0("node");
                    throw null;
                }
                c15 c15VarG = nm5Var.g();
                int iRound = Math.round(c15VarG.d - c15VarG.b);
                int length = j().length();
                if (length <= i) {
                    i = length;
                }
                pb6 pb6Var = this.c;
                if (pb6Var == null) {
                    qp2.m0("layoutResult");
                    throw null;
                }
                int iD = pb6Var.b.d(i);
                pb6 pb6Var2 = this.c;
                if (pb6Var2 == null) {
                    qp2.m0("layoutResult");
                    throw null;
                }
                float f2 = pb6Var2.b.f(iD) - iRound;
                if (f2 > 0.0f) {
                    pb6 pb6Var3 = this.c;
                    if (pb6Var3 == null) {
                        qp2.m0("layoutResult");
                        throw null;
                    }
                    iE = pb6Var3.b.e(f2);
                } else {
                    iE = 0;
                }
                if (i == j().length() && iE < iD) {
                    iE++;
                }
                return i(o(iE, f), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int o(int i, i55 i55Var) {
        pb6 pb6Var = this.c;
        if (pb6Var == null) {
            qp2.m0("layoutResult");
            throw null;
        }
        int iH = pb6Var.h(i);
        pb6 pb6Var2 = this.c;
        if (pb6Var2 == null) {
            qp2.m0("layoutResult");
            throw null;
        }
        i55 i55VarI = pb6Var2.i(iH);
        pb6 pb6Var3 = this.c;
        if (i55Var != i55VarI) {
            if (pb6Var3 != null) {
                return pb6Var3.h(i);
            }
            qp2.m0("layoutResult");
            throw null;
        }
        if (pb6Var3 != null) {
            return pb6Var3.b.c(i, false) - 1;
        }
        qp2.m0("layoutResult");
        throw null;
    }

    public final void p(String str, pb6 pb6Var, nm5 nm5Var) {
        this.a = str;
        this.c = pb6Var;
        this.d = nm5Var;
    }
}
