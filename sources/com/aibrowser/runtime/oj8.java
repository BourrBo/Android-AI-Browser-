package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oj8 {
    public static final o32 a(w32 w32Var, int i, p53 p53Var) {
        o32 o32Var;
        m32 m32VarG1 = w32Var.g1();
        o32 o32Var2 = m32VarG1.h;
        o32 o32Var3 = m32VarG1.i;
        if (i == 1) {
            return m32VarG1.b;
        }
        if (i == 2) {
            return m32VarG1.c;
        }
        if (i == 5) {
            return m32VarG1.d;
        }
        if (i == 6) {
            return m32VarG1.e;
        }
        if (i == 3) {
            int iOrdinal = p53Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    bv1.p();
                    return null;
                }
                o32Var2 = o32Var3;
            }
            o32Var = o32Var2 != o32.b ? o32Var2 : null;
            return o32Var == null ? m32VarG1.f : o32Var;
        }
        if (i == 4) {
            int iOrdinal2 = p53Var.ordinal();
            if (iOrdinal2 == 0) {
                o32Var2 = o32Var3;
            } else if (iOrdinal2 != 1) {
                bv1.p();
                return null;
            }
            o32Var = o32Var2 != o32.b ? o32Var2 : null;
            return o32Var == null ? m32VarG1.g : o32Var;
        }
        if (i != 7 && i != 8) {
            lw.r("invalid FocusDirection");
            return null;
        }
        gl0 gl0Var = new gl0(i);
        k32 k32Var = (k32) ((sd) t60.R(w32Var)).getFocusOwner();
        w32 w32VarF = k32Var.f();
        if (i == 7) {
            m32VarG1.j.A(gl0Var);
        } else {
            m32VarG1.k.A(gl0Var);
        }
        if (gl0Var.b) {
            return o32.c;
        }
        return w32VarF != k32Var.f() ? o32.d : o32.b;
    }

    public static final w32 b(w32 w32Var) {
        w32 w32VarF = ((k32) ((sd) t60.R(w32Var)).getFocusOwner()).f();
        if (w32VarF == null || !w32VarF.x) {
            return null;
        }
        return w32VarF;
    }

    public static final c15 c(w32 w32Var) {
        qz3 qz3Var;
        if (w32Var.x && (qz3Var = w32Var.r) != null) {
            o53 o53VarN = fo2.n(qz3Var);
            if (!o53VarN.s()) {
                o53VarN = null;
            }
            if (o53VarN != null) {
                return w32Var.h1(o53VarN);
            }
        }
        return c15.e;
    }

    public static final Boolean d(w32 w32Var, int i, p53 p53Var, c15 c15Var, p6 p6Var) {
        boolean zA;
        jz3 jz3Var;
        Object obj = null;
        if (i == 1 || i == 2) {
            if (i == 1) {
                zA = gg.b(w32Var, p6Var);
            } else {
                if (i != 2) {
                    lw.r("This function should only be used for 1-D focus search");
                    return null;
                }
                zA = gg.a(w32Var, p6Var);
            }
            return Boolean.valueOf(zA);
        }
        int i2 = 3;
        if (i == 3 || i == 4 || i == 5 || i == 6) {
            return c98.p(i, p6Var, w32Var, c15Var);
        }
        if (i == 7) {
            int iOrdinal = p53Var.ordinal();
            if (iOrdinal == 0) {
                i2 = 4;
            } else if (iOrdinal != 1) {
                bv1.p();
                return null;
            }
            w32 w32VarB = b(w32Var);
            if (w32VarB != null) {
                return c98.p(i2, p6Var, w32VarB, c15Var);
            }
            return null;
        }
        if (i != 8) {
            throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(x22.c(i)).toString());
        }
        w32 w32VarB2 = b(w32Var);
        boolean zBooleanValue = false;
        if (w32VarB2 != null) {
            if (!w32VarB2.k.x) {
                rl2.b("visitAncestors called on an unattached node");
            }
            kq3 kq3Var = w32VarB2.k.o;
            i63 i63VarQ = t60.Q(w32VarB2);
            loop0: while (i63VarQ != null) {
                if ((i63VarQ.P.f.n & 1024) != 0) {
                    while (kq3Var != null) {
                        if ((kq3Var.m & 1024) != 0) {
                            kq3 kq3VarM = kq3Var;
                            nu3 nu3Var = null;
                            while (kq3VarM != null) {
                                if (kq3VarM instanceof w32) {
                                    w32 w32Var2 = (w32) kq3VarM;
                                    if (w32Var2.g1().a) {
                                        obj = w32Var2;
                                        break loop0;
                                    }
                                } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                    int i3 = 0;
                                    for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                        if ((kq3Var2.m & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                kq3VarM = kq3Var2;
                                            } else {
                                                if (nu3Var == null) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var.b(kq3Var2);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                kq3VarM = t60.M(nu3Var);
                            }
                        }
                        kq3Var = kq3Var.o;
                    }
                }
                i63VarQ = i63VarQ.u();
                kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
            }
        }
        if (obj != null && obj != w32Var) {
            zBooleanValue = ((Boolean) p6Var.A(obj)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static final w32 e(w32 w32Var) {
        boolean z = w32Var.k.x;
        if (z) {
            if (!z) {
                rl2.b("visitChildren called on an unattached node");
            }
            nu3 nu3Var = new nu3(0, new kq3[16]);
            kq3 kq3Var = w32Var.k;
            kq3 kq3Var2 = kq3Var.p;
            if (kq3Var2 == null) {
                t60.i(nu3Var, kq3Var);
            } else {
                nu3Var.b(kq3Var2);
            }
            while (true) {
                int i = nu3Var.m;
                if (i == 0) {
                    break;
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
                                    w32 w32Var2 = (w32) kq3VarM;
                                    if (w32Var2.k.x) {
                                        int iOrdinal = w32Var2.j1().ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return w32Var2;
                                        }
                                        if (iOrdinal != 3) {
                                            bv1.p();
                                            return null;
                                        }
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
        return null;
    }

    public static final boolean f(w32 w32Var) {
        i63 i63Var;
        qz3 qz3Var;
        i63 i63Var2;
        qz3 qz3Var2 = w32Var.r;
        return (qz3Var2 == null || (i63Var = qz3Var2.E) == null || !i63Var.J() || (qz3Var = w32Var.r) == null || (i63Var2 = qz3Var.E) == null || !i63Var2.I()) ? false : true;
    }
}
