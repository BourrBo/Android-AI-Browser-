package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class u03 {
    public final iw5 a;
    public v03 b;
    public h32 c;

    public u03(iw5 iw5Var) {
        this.a = iw5Var;
    }

    public final v03 a() {
        v03 v03Var = this.b;
        if (v03Var != null) {
            return v03Var;
        }
        qp2.m0("keyboardActions");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065  */
    public final boolean b(int i) {
        k82 k82Var;
        iw5 iw5Var;
        h32 h32Var;
        h32 h32Var2;
        if (i != 7) {
            if (i == 2) {
                k82Var = a().a;
            } else if (i == 6 || i == 5) {
                a();
            } else if (i == 3) {
                k82Var = a().b;
            } else if (i == 4) {
                k82Var = a().c;
            } else if (i != 1 && i != 0) {
                lw.r("invalid ImeAction");
                return false;
            }
            if (k82Var != null) {
                k82Var.A(this);
                return true;
            }
            if (i == 6) {
                h32Var2 = this.c;
                if (h32Var2 != null) {
                    ((k32) h32Var2).g(1, true);
                    return true;
                }
                qp2.m0("focusManager");
                throw null;
            }
            if (i == 5) {
                if (i == 7 || (iw5Var = this.a) == null) {
                    return false;
                }
                ((mc1) iw5Var).a();
                return true;
            }
            h32Var = this.c;
            if (h32Var != null) {
                ((k32) h32Var).g(2, true);
                return true;
            }
            qp2.m0("focusManager");
            throw null;
        }
        a();
        k82Var = null;
        if (k82Var != null) {
            k82Var.A(this);
            return true;
        }
        if (i == 6) {
            h32Var2 = this.c;
            if (h32Var2 != null) {
                ((k32) h32Var2).g(1, true);
                return true;
            }
            qp2.m0("focusManager");
            throw null;
        }
        if (i == 5) {
            if (i == 7) {
            }
            return false;
        }
        h32Var = this.c;
        if (h32Var != null) {
            ((k32) h32Var).g(2, true);
            return true;
        }
        qp2.m0("focusManager");
        throw null;
    }
}
