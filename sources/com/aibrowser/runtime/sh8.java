package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sh8 {
    public static final vj6 a(w43 w43Var) {
        boolean z;
        pn6 pn6VarR0;
        k02 k02VarF;
        zr5 zr5VarG = xc8.g(w43Var);
        if (zr5VarG == null && ((k02VarF = xc8.f(w43Var)) == null || (zr5VarG = xc8.N(k02VarF)) == null)) {
            zr5VarG = xc8.g(w43Var);
            zr5VarG.getClass();
        }
        tj6 tj6VarR = xc8.r(xc8.X(zr5VarG));
        if (tj6VarR != null) {
            return tj6VarR;
        }
        if (w43Var instanceof s43) {
            z = y23.z((s43) w43Var);
        } else {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(w43Var);
            sb.append(", ");
            lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
            z = false;
        }
        if (z) {
            ti6 ti6Var = (ti6) is0.Z0(xc8.m(w43Var));
            ti6Var.getClass();
            if (xc8.K(ti6Var)) {
                pn6VarR0 = null;
            } else {
                if (!(ti6Var instanceof zj6)) {
                    StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb2.append(ti6Var);
                    sb2.append(", ");
                    lw.e(gt2.i(f35.a, ti6Var.getClass(), sb2));
                    return null;
                }
                pn6VarR0 = ((zj6) ti6Var).b().r0();
            }
            if (pn6VarR0 != null) {
                return a(pn6VarR0);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d4  */
    public static final w43 b(w43 w43Var, HashSet hashSet) {
        zr5 zr5Var;
        vj6 vj6VarA;
        w43 w43VarC;
        w43 w43VarB;
        zi6 zi6VarM;
        zs8 zs8Var = zs8.v;
        aj6 aj6VarS0 = zs8Var.s0(w43Var);
        if (hashSet.add(aj6VarS0)) {
            tj6 tj6VarR = xc8.r(aj6VarS0);
            boolean z = true;
            int i = 0;
            if (tj6VarR != null) {
                w43 w43VarP = xc8.p(tj6VarR);
                w43 w43VarB2 = b(w43VarP, hashSet);
                if (w43VarB2 != null) {
                    if (!xc8.C(zs8Var.s0(w43VarP)) && (!(w43VarP instanceof bs5) || !xc8.I((bs5) w43VarP))) {
                        z = false;
                    }
                    if ((w43VarB2 instanceof bs5) && xc8.I((bs5) w43VarB2) && xc8.H(w43Var) && z) {
                        return zs8Var.M0(w43VarP);
                    }
                    return (xc8.H(w43VarB2) || !xc8.F(w43Var)) ? w43VarB2 : zs8Var.M0(w43VarB2);
                }
            } else {
                if (!xc8.C(aj6VarS0)) {
                    return w43Var;
                }
                List<vj6> listO = xc8.o(zs8Var.s0(w43Var));
                List listM = xc8.m(w43Var);
                ArrayList arrayList = new ArrayList(js0.p0(listM, 10));
                for (Object obj : listM) {
                    int i2 = i + 1;
                    if (i < 0) {
                        qp2.l0();
                        throw null;
                    }
                    vm vmVarQ = xc8.q(zs8Var, (ti6) obj);
                    if (vmVarQ == null) {
                        vmVarQ = xc8.p((vj6) listO.get(i));
                    }
                    arrayList.add(vmVarQ);
                    i = i2;
                }
                ArrayList arrayList2 = new ArrayList(js0.p0(listO, 10));
                for (vj6 vj6Var : listO) {
                    vj6Var.getClass();
                    if (vj6Var instanceof tj6) {
                        zi6VarM = ((tj6) vj6Var).m();
                        zi6VarM.getClass();
                    } else {
                        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb.append(vj6Var);
                        sb.append(", ");
                        lw.e(gt2.i(f35.a, vj6Var.getClass(), sb));
                        zi6VarM = null;
                    }
                    arrayList2.add(zi6VarM);
                }
                Map mapX = il3.X(is0.p1(arrayList2, arrayList));
                ArrayList arrayList3 = new ArrayList(mapX.size());
                for (Map.Entry entry : mapX.entrySet()) {
                    aj6 aj6Var = (aj6) entry.getKey();
                    w43 w43Var2 = (w43) entry.getValue();
                    aj6Var.getClass();
                    w43Var2.getClass();
                    arrayList3.add(new gh4((zi6) aj6Var, new jy5((s43) w43Var2)));
                }
                gk6 gk6Var = new gk6(new ky5(il3.X(arrayList3), (byte) 1));
                w43Var.getClass();
                if (w43Var instanceof s43) {
                    int i3 = wl2.a;
                    pq0 pq0VarA = ((s43) w43Var).o0().A();
                    uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
                    if (uq3Var != null) {
                        int i4 = tf1.a;
                        lp6 lp6VarU0 = uq3Var.u0();
                        vl2 vl2Var = lp6VarU0 instanceof vl2 ? (vl2) lp6VarU0 : null;
                        zr5Var = vl2Var != null ? (zr5) vl2Var.b : null;
                    }
                    if (zr5Var == null) {
                        w43VarC = null;
                    } else {
                        vj6VarA = a(zr5Var);
                        if (vj6VarA == null) {
                            w43VarC = xc8.T(gk6Var, zr5Var);
                        } else {
                            w43VarC = c(zr5Var, xc8.T(gk6Var, xc8.p(vj6VarA)));
                        }
                    }
                    if (w43VarC != null && (w43VarB = b(w43VarC, hashSet)) != null) {
                        if (!xc8.H(w43Var)) {
                            return w43VarB;
                        }
                        if (xc8.H(w43VarB)) {
                            return w43Var;
                        }
                        return ((w43VarB instanceof bs5) || !xc8.I((bs5) w43VarB)) ? zs8Var.M0(w43VarB) : w43Var;
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb2.append(w43Var);
                    sb2.append(", ");
                    lw.e(gt2.i(f35.a, w43Var.getClass(), sb2));
                }
                if (zr5Var == null) {
                    w43VarC = null;
                } else {
                    vj6VarA = a(zr5Var);
                    if (vj6VarA == null) {
                        w43VarC = xc8.T(gk6Var, zr5Var);
                    } else {
                        w43VarC = c(zr5Var, xc8.T(gk6Var, xc8.p(vj6VarA)));
                    }
                }
                if (w43VarC != null) {
                    if (!xc8.H(w43Var)) {
                        return w43VarB;
                    }
                    if (xc8.H(w43VarB)) {
                        return w43Var;
                    }
                    if (w43VarB instanceof bs5) {
                    }
                }
            }
        }
        return null;
    }

    public static final w43 c(w43 w43Var, w43 w43Var2) {
        k02 k02VarF;
        zs8 zs8Var = zs8.v;
        zr5 zr5VarG = xc8.g(w43Var);
        if (zr5VarG == null && ((k02VarF = xc8.f(w43Var)) == null || (zr5VarG = xc8.N(k02VarF)) == null)) {
            zr5VarG = xc8.g(w43Var);
            zr5VarG.getClass();
        }
        if (xc8.r(xc8.X(zr5VarG)) != null) {
            return xc8.H(w43Var) ? zs8Var.M0(w43Var2) : w43Var2;
        }
        ti6 ti6Var = (ti6) is0.Z0(xc8.m(w43Var));
        if (hw1.a[xc8.s(ti6Var).ordinal()] == 1) {
            zs8Var.f();
            throw null;
        }
        pn6 pn6VarQ = xc8.q(zs8Var, ti6Var);
        pn6VarQ.getClass();
        w43 w43VarC = c(pn6VarQ, w43Var2);
        w43VarC.getClass();
        if (w43VarC instanceof s43) {
            zs8Var.f();
            throw null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(zs8Var);
        sb.append(", ");
        throw new IllegalArgumentException(gt2.i(f35.a, zs8Var.getClass(), sb).toString());
    }
}
