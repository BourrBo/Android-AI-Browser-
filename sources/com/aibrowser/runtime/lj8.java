package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lj8 {
    public static kj8 a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(n32 n32Var) {
        if (!((kq3) n32Var).k.x) {
            rl2.b("visitChildren called on an unattached node");
        }
        nu3 nu3Var = new nu3(0, new kq3[16]);
        kq3 kq3Var = ((kq3) n32Var).k;
        kq3 kq3Var2 = kq3Var.p;
        if (kq3Var2 == null) {
            t60.i(nu3Var, kq3Var);
        } else {
            nu3Var.b(kq3Var2);
        }
        while (true) {
            int i = nu3Var.m;
            if (i == 0) {
                return;
            }
            kq3 kq3VarM = (kq3) nu3Var.k(i - 1);
            if ((kq3VarM.n & 1024) == 0) {
                t60.i(nu3Var, kq3VarM);
            } else {
                while (kq3VarM != null) {
                    if ((kq3VarM.m & 1024) != 0) {
                        nu3 nu3Var2 = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof w32) {
                                w32 w32Var = (w32) kq3VarM;
                                f32 f32Var = ((k32) ((sd) t60.R(w32Var)).getFocusOwner()).d;
                                if (f32Var.c.a(w32Var)) {
                                    f32Var.a();
                                }
                            } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                int i2 = 0;
                                for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                    if ((kq3Var3.m & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            kq3VarM = kq3Var3;
                                        } else {
                                            if (nu3Var2 == null) {
                                                nu3Var2 = new nu3(0, new kq3[16]);
                                            }
                                            if (kq3VarM != null) {
                                                nu3Var2.b(kq3VarM);
                                                kq3VarM = null;
                                            }
                                            nu3Var2.b(kq3Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            kq3VarM = t60.M(nu3Var2);
                        }
                        break;
                    }
                    kq3VarM = kq3VarM.p;
                }
            }
        }
    }
}
