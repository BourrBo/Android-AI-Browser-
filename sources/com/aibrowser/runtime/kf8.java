package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kf8 {
    public static final String a(uq3 uq3Var, vj8 vj8Var) {
        vj8Var.getClass();
        f91 f91VarQ = uq3Var.q();
        f91VarQ.getClass();
        cv3 name = uq3Var.getName();
        cv3 cv3Var = kx5.a;
        if (name == null || name.l) {
            name = kx5.c;
        }
        String strC = name.c();
        if (f91VarQ instanceof ie4) {
            c62 c62Var = ((je4) ((ie4) f91VarQ)).o;
            if (c62Var.a.c()) {
                return strC;
            }
            return q06.Z(c62Var.a.a, '.', '/') + '/' + strC;
        }
        uq3 uq3Var2 = f91VarQ instanceof uq3 ? (uq3) f91VarQ : null;
        if (uq3Var2 == null) {
            b35.e("Unexpected container: ", f91VarQ, " for ", uq3Var);
            return null;
        }
        return a(uq3Var2, vj8Var) + '$' + strC;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[LOOP:1: B:79:0x01ef->B:162:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f5  */
    public static final Object b(s43 s43Var, rj6 rj6Var, p82 p82Var) {
        mt4 mt4VarU;
        mt4 mt4VarS;
        boolean z;
        d62 d62VarF;
        aq0 aq0VarH;
        Object xx2Var;
        List list;
        Iterator it;
        yx2 yx2Var;
        boolean z2;
        s43 s43Var2;
        rj6 rj6Var2;
        Object objB;
        k02 k02VarF;
        vj8 vj8Var = vj8.y;
        s43Var.getClass();
        p82Var.getClass();
        if (xj8.i(s43Var)) {
            ys3 ys3Var = w26.a;
            xj8.i(s43Var);
            y23 y23VarE = u98.e(s43Var);
            wn annotations = s43Var.getAnnotations();
            s43 s43VarF = xj8.f(s43Var);
            List listD = xj8.d(s43Var);
            List listG = xj8.g(s43Var);
            ArrayList arrayList = new ArrayList(js0.p0(listG, 10));
            Iterator it2 = listG.iterator();
            while (it2.hasNext()) {
                arrayList.add(((zj6) it2.next()).b());
            }
            ui6.l.getClass();
            ui6 ui6Var = ui6.m;
            zi6 zi6VarM = w26.a.m();
            xj8.h(s43Var);
            s43 s43VarB = ((zj6) is0.N0(s43Var.m0())).b();
            s43VarB.getClass();
            ArrayList arrayListU0 = is0.U0(arrayList, yo8.c(ui6Var, zi6VarM, qp2.V(new jy5(s43VarB)), false));
            zr5 zr5VarP = u98.e(s43Var).p();
            zr5VarP.getClass();
            return b(xj8.b(y23VarE, annotations, s43VarF, listD, arrayListU0, zr5VarP, false).s0(s43Var.p0()), rj6Var, p82Var);
        }
        zr5 zr5VarG = xc8.g(s43Var);
        if (zr5VarG == null && ((k02VarF = xc8.f(s43Var)) == null || (zr5VarG = xc8.N(k02VarF)) == null)) {
            zr5VarG = xc8.g(s43Var);
            zr5VarG.getClass();
        }
        zi6 zi6VarX = xc8.X(zr5VarG);
        if (xc8.y(zi6VarX)) {
            zi6VarX.getClass();
            if (zi6VarX instanceof zi6) {
                pq0 pq0VarA = zi6VarX.A();
                pq0VarA.getClass();
                mt4VarU = y23.u((uq3) pq0VarA);
            } else {
                lw.e(gt2.i(f35.a, zi6VarX.getClass(), l8.l("ClassicTypeSystemContext couldn't handle: ", zi6VarX, ", ")));
                mt4VarU = null;
            }
            if (mt4VarU != null) {
                switch (mt4VarU.ordinal()) {
                    case 0:
                        yx2Var = zx2.a;
                        break;
                    case 1:
                        yx2Var = zx2.b;
                        break;
                    case 2:
                        yx2Var = zx2.c;
                        break;
                    case 3:
                        yx2Var = zx2.d;
                        break;
                    case 4:
                        yx2Var = zx2.e;
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        yx2Var = zx2.f;
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        yx2Var = zx2.g;
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        yx2Var = zx2.h;
                        break;
                    default:
                        bv1.p();
                        return null;
                }
                if (xc8.H(s43Var)) {
                    z2 = true;
                } else {
                    c62 c62Var = sv2.q;
                    c62Var.getClass();
                    if (xc8.u(s43Var, c62Var)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                xx2Var = p98.a(yx2Var, z2);
            } else {
                zi6VarX.getClass();
                if (zi6VarX instanceof zi6) {
                    pq0 pq0VarA2 = zi6VarX.A();
                    pq0VarA2.getClass();
                    mt4VarS = y23.s((uq3) pq0VarA2);
                } else {
                    lw.e(gt2.i(f35.a, zi6VarX.getClass(), l8.l("ClassicTypeSystemContext couldn't handle: ", zi6VarX, ", ")));
                    mt4VarS = null;
                }
                if (mt4VarS != null) {
                    cx2 cx2Var = (cx2) cx2.x.get(mt4VarS);
                    if (cx2Var == null) {
                        cx2.a(6);
                        throw null;
                    }
                    xx2Var = qe0.m("[".concat(cx2Var.m));
                } else {
                    zi6VarX.getClass();
                    if (zi6VarX instanceof zi6) {
                        pq0 pq0VarA3 = zi6VarX.A();
                        if (pq0VarA3 != null && y23.J(pq0VarA3)) {
                            z = true;
                        }
                        if (z) {
                            zi6VarX.getClass();
                            if (zi6VarX instanceof zi6) {
                                pq0 pq0VarA4 = zi6VarX.A();
                                pq0VarA4.getClass();
                                int i = tf1.a;
                                d62VarF = rf1.f((uq3) pq0VarA4);
                                d62VarF.getClass();
                            } else {
                                lw.e(gt2.i(f35.a, zi6VarX.getClass(), l8.l("ClassicTypeSystemContext couldn't handle: ", zi6VarX, ", ")));
                                d62VarF = null;
                            }
                            String str = os2.a;
                            aq0VarH = os2.h(d62VarF);
                            if (aq0VarH == null) {
                                xx2Var = null;
                            } else {
                                if (!rj6Var.d && ((list = os2.o) == null || !list.isEmpty())) {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((ns2) it.next()).a.equals(aq0VarH)) {
                                                xx2Var = null;
                                            }
                                        }
                                    }
                                }
                                xx2Var = new xx2(iw2.c(aq0VarH));
                            }
                        } else {
                            xx2Var = null;
                        }
                    } else {
                        lw.e(gt2.i(f35.a, zi6VarX.getClass(), l8.l("ClassicTypeSystemContext couldn't handle: ", zi6VarX, ", ")));
                    }
                    z = false;
                    if (z) {
                        zi6VarX.getClass();
                        if (zi6VarX instanceof zi6) {
                            pq0 pq0VarA5 = zi6VarX.A();
                            pq0VarA5.getClass();
                            int i2 = tf1.a;
                            d62VarF = rf1.f((uq3) pq0VarA5);
                            d62VarF.getClass();
                        } else {
                            lw.e(gt2.i(f35.a, zi6VarX.getClass(), l8.l("ClassicTypeSystemContext couldn't handle: ", zi6VarX, ", ")));
                            d62VarF = null;
                        }
                        String str2 = os2.a;
                        aq0VarH = os2.h(d62VarF);
                        if (aq0VarH == null) {
                            xx2Var = null;
                        } else {
                            if (!rj6Var.d) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((ns2) it.next()).a.equals(aq0VarH)) {
                                            xx2Var = null;
                                        }
                                    }
                                }
                            }
                            xx2Var = new xx2(iw2.c(aq0VarH));
                        }
                    } else {
                        xx2Var = null;
                    }
                }
            }
        } else {
            xx2Var = null;
        }
        if (xx2Var != null) {
            Object objA = p98.a(xx2Var, rj6Var.a);
            p82Var.f(s43Var, objA, rj6Var);
            return objA;
        }
        zi6 zi6VarO0 = s43Var.o0();
        if (zi6VarO0 instanceof gp2) {
            gp2 gp2Var = (gp2) zi6VarO0;
            s43 s43Var3 = gp2Var.k;
            if (s43Var3 != null) {
                return b(u98.k(s43Var3), rj6Var, p82Var);
            }
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: ".concat(is0.L0(gp2Var.l, null, null, null, null, 63)));
        }
        pq0 pq0VarA6 = zi6VarO0.A();
        if (pq0VarA6 == null) {
            b35.g("no descriptor for type constructor of ", s43Var);
            return null;
        }
        if (xu1.f(pq0VarA6)) {
            return new xx2("error/NonExistentClass");
        }
        boolean z3 = pq0VarA6 instanceof uq3;
        if (z3 && y23.z(s43Var)) {
            if (s43Var.m0().size() != 1) {
                lw.w("arrays must have one type argument");
                return null;
            }
            zj6 zj6Var = (zj6) s43Var.m0().get(0);
            s43 s43VarB2 = zj6Var.b();
            s43VarB2.getClass();
            if (zj6Var.a() == yp6.n) {
                objB = new xx2("java/lang/Object");
            } else {
                yp6 yp6VarA = zj6Var.a();
                yp6VarA.getClass();
                int iOrdinal = yp6VarA.ordinal();
                if (iOrdinal == 0 ? (rj6Var2 = rj6Var.f) != null : iOrdinal == 1 ? (rj6Var2 = rj6Var.e) != null : (rj6Var2 = rj6Var.c) != null) {
                    rj6Var = rj6Var2;
                }
                objB = b(s43VarB2, rj6Var, p82Var);
            }
            return qe0.m("[".concat(qe0.w((zx2) objB)));
        }
        if (!z3) {
            if (pq0VarA6 instanceof tj6) {
                s43 s43VarF2 = u98.f((tj6) pq0VarA6);
                if (s43Var.p0()) {
                    s43VarF2 = u98.i(s43VarF2);
                }
                return b(s43VarF2, rj6Var, zk0.m);
            }
            if ((pq0VarA6 instanceof vg1) && rj6Var.g) {
                return b(((vg1) pq0VarA6).u0(), rj6Var, p82Var);
            }
            b35.g("Unknown type ", s43Var);
            return null;
        }
        if (wl2.a(pq0VarA6) && !rj6Var.b && (s43Var2 = (s43) sh8.b(s43Var, new HashSet())) != null) {
            return b(s43Var2, new rj6(rj6Var.a, true, rj6Var.c, rj6Var.d, rj6Var.e, rj6Var.f, rj6Var.g, rj6Var.h), p82Var);
        }
        uq3 uq3Var = (uq3) pq0VarA6;
        uq3Var.s0().getClass();
        if (uq3Var.f0() == cq0.n) {
            f91 f91VarQ = uq3Var.q();
            f91VarQ.getClass();
            uq3Var = (uq3) f91VarQ;
        }
        uq3 uq3VarS0 = uq3Var.s0();
        uq3VarS0.getClass();
        xx2 xx2Var2 = new xx2(a(uq3VarS0, vj8Var));
        p82Var.f(s43Var, xx2Var2, rj6Var);
        return xx2Var2;
    }
}
