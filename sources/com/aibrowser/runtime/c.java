package com.aibrowser.runtime;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final xf0 a;
    public static final xf0 b;
    public static final xf0 c;
    public static final xf0 d;
    public static final xf0 e;

    static {
        xf0 xf0Var = xf0.n;
        a = pc2.h("/");
        b = pc2.h("\\");
        c = pc2.h("/\\");
        d = pc2.h(".");
        e = pc2.h("..");
    }

    public static final pj4 a(pj4 pj4Var, pj4 pj4Var2, boolean z) {
        pj4Var2.getClass();
        if (c(pj4Var2) != -1 || pj4Var2.f() != null) {
            return pj4Var2;
        }
        xf0 xf0VarB = b(pj4Var);
        if (xf0VarB == null && (xf0VarB = b(pj4Var2)) == null) {
            xf0VarB = f(pj4.l);
        }
        id0 id0Var = new id0();
        id0Var.k0(pj4Var.k);
        if (id0Var.l > 0) {
            id0Var.k0(xf0VarB);
        }
        id0Var.k0(pj4Var2.k);
        return d(id0Var, z);
    }

    public static final xf0 b(pj4 pj4Var) {
        xf0 xf0Var = pj4Var.k;
        xf0 xf0Var2 = a;
        if (xf0.g(xf0Var, xf0Var2) != -1) {
            return xf0Var2;
        }
        xf0 xf0Var3 = pj4Var.k;
        xf0 xf0Var4 = b;
        if (xf0.g(xf0Var3, xf0Var4) != -1) {
            return xf0Var4;
        }
        return null;
    }

    public static final int c(pj4 pj4Var) {
        xf0 xf0Var = pj4Var.k;
        if (xf0Var.d() != 0) {
            if (xf0Var.i(0) != 47) {
                if (xf0Var.i(0) == 92) {
                    if (xf0Var.d() > 2 && xf0Var.i(1) == 92) {
                        xf0 xf0Var2 = b;
                        xf0Var2.getClass();
                        int iF = xf0Var.f(2, xf0Var2.h());
                        return iF == -1 ? xf0Var.d() : iF;
                    }
                } else if (xf0Var.d() > 2 && xf0Var.i(1) == 58 && xf0Var.i(2) == 92) {
                    char cI = (char) xf0Var.i(0);
                    if ('a' <= cI && cI < '{') {
                        return 3;
                    }
                    if ('A' <= cI && cI < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0110 A[EDGE_INSN: B:98:0x0110->B:81:0x0110 BREAK  A[LOOP:1: B:53:0x00ab->B:112:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00fe A[SYNTHETIC] */
    public static final pj4 d(id0 id0Var, boolean z) throws EOFException {
        xf0 xf0Var;
        long j;
        char cX;
        boolean z2;
        ArrayList arrayList;
        boolean zW;
        xf0 xf0Var2;
        int size;
        int i;
        long jD;
        xf0 xf0VarP;
        xf0 xf0Var3;
        id0 id0Var2 = new id0();
        xf0 xf0VarE = null;
        int i2 = 0;
        while (true) {
            if (!id0Var.G(a)) {
                xf0Var = b;
                if (!id0Var.G(xf0Var)) {
                    break;
                }
            }
            byte bH = id0Var.H();
            if (xf0VarE == null) {
                xf0VarE = e(bH);
            }
            i2++;
        }
        boolean z3 = i2 >= 2 && qp2.o(xf0VarE, xf0Var);
        xf0 xf0Var4 = c;
        if (z3) {
            xf0VarE.getClass();
            id0Var2.k0(xf0VarE);
            id0Var2.k0(xf0VarE);
        } else {
            if (i2 <= 0) {
                long jD2 = id0Var.D(xf0Var4);
                if (xf0VarE == null) {
                    xf0VarE = jD2 == -1 ? f(pj4.l) : e(id0Var.x(jD2));
                }
                if (qp2.o(xf0VarE, xf0Var) && id0Var.l >= 2) {
                    j = -1;
                    if (id0Var.x(1L) == 58 && (('a' <= (cX = (char) id0Var.x(0L)) && cX < '{') || ('A' <= cX && cX < '['))) {
                        if (jD2 == 2) {
                            id0Var2.N(id0Var, 3L);
                        } else {
                            id0Var2.N(id0Var, 2L);
                        }
                    }
                }
                if (id0Var2.l > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zW = id0Var.w();
                    xf0Var2 = d;
                    if (!zW) {
                        break;
                    }
                    jD = id0Var.D(xf0Var4);
                    if (jD == j) {
                        xf0VarP = id0Var.P(id0Var.l);
                    } else {
                        xf0VarP = id0Var.P(jD);
                        id0Var.H();
                    }
                    xf0Var3 = e;
                    if (qp2.o(xf0VarP, xf0Var3)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || qp2.o(is0.N0(arrayList), xf0Var3)))) {
                                arrayList.add(xf0VarP);
                            } else if (!z3 || arrayList.size() != 1) {
                                ns0.w0(arrayList);
                            }
                        }
                    } else if (qp2.o(xf0VarP, xf0Var2) && !qp2.o(xf0VarP, xf0.n)) {
                        arrayList.add(xf0VarP);
                    }
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    if (i > 0) {
                        id0Var2.k0(xf0VarE);
                    }
                    id0Var2.k0((xf0) arrayList.get(i));
                }
                if (id0Var2.l == 0) {
                    id0Var2.k0(xf0Var2);
                }
                return new pj4(id0Var2.P(id0Var2.l));
            }
            xf0VarE.getClass();
            id0Var2.k0(xf0VarE);
        }
        j = -1;
        if (id0Var2.l > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zW = id0Var.w();
            xf0Var2 = d;
            if (!zW) {
                break;
                break;
            }
            jD = id0Var.D(xf0Var4);
            if (jD == j) {
                xf0VarP = id0Var.P(id0Var.l);
            } else {
                xf0VarP = id0Var.P(jD);
                id0Var.H();
            }
            xf0Var3 = e;
            if (qp2.o(xf0VarP, xf0Var3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(xf0VarP);
            } else if (qp2.o(xf0VarP, xf0Var2)) {
            }
        }
        size = arrayList.size();
        while (i < size) {
            if (i > 0) {
                id0Var2.k0(xf0VarE);
            }
            id0Var2.k0((xf0) arrayList.get(i));
        }
        if (id0Var2.l == 0) {
            id0Var2.k0(xf0Var2);
        }
        return new pj4(id0Var2.P(id0Var2.l));
    }

    public static final xf0 e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        lw.n(ps4.h(b2, "not a directory separator: "));
        return null;
    }

    public static final xf0 f(String str) {
        if (qp2.o(str, "/")) {
            return a;
        }
        if (qp2.o(str, "\\")) {
            return b;
        }
        lw.n(ps4.k("not a directory separator: ", str));
        return null;
    }
}
