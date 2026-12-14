package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u98 {
    public static final Object a(hc1 hc1Var, z72 z72Var, h11 h11Var) {
        Object obj;
        qz3 qz3VarP;
        Object objX0;
        jz3 jz3Var;
        if (((kq3) hc1Var).k.x) {
            kq3 kq3Var = (kq3) hc1Var;
            if (!kq3Var.k.x) {
                rl2.b("visitAncestors called on an unattached node");
            }
            kq3 kq3Var2 = kq3Var.k.o;
            i63 i63VarQ = t60.Q(hc1Var);
            loop0: while (true) {
                obj = null;
                if (i63VarQ == null) {
                    break;
                }
                if ((i63VarQ.P.f.n & 524288) != 0) {
                    while (kq3Var2 != null) {
                        if ((kq3Var2.m & 524288) != 0) {
                            kq3 kq3VarM = kq3Var2;
                            nu3 nu3Var = null;
                            while (kq3VarM != null) {
                                if (kq3VarM instanceof o70) {
                                    obj = kq3VarM;
                                    break loop0;
                                }
                                if ((kq3VarM.m & 524288) != 0 && (kq3VarM instanceof ic1)) {
                                    int i = 0;
                                    for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                        if ((kq3Var3.m & 524288) != 0) {
                                            i++;
                                            if (i == 1) {
                                                kq3VarM = kq3Var3;
                                            } else {
                                                if (nu3Var == null) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var.b(kq3Var3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                kq3VarM = t60.M(nu3Var);
                            }
                        }
                        kq3Var2 = kq3Var2.o;
                    }
                }
                i63VarQ = i63VarQ.u();
                kq3Var2 = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
            }
            o70 o70Var = (o70) obj;
            if (o70Var != null && (objX0 = o70Var.x0((qz3VarP = t60.P(hc1Var)), new f8(z72Var, qz3VarP, (byte) 11), h11Var)) == e31.k) {
                return objX0;
            }
        }
        return nm6.a;
    }

    public static final boolean b(s43 s43Var, zi6 zi6Var, Set set) {
        boolean zB;
        if (qp2.o(s43Var.o0(), zi6Var)) {
            return true;
        }
        pq0 pq0VarA = s43Var.o0().A();
        qq0 qq0Var = pq0VarA instanceof qq0 ? (qq0) pq0VarA : null;
        List listL0 = qq0Var != null ? qq0Var.l0() : null;
        Iterable iterableO1 = is0.o1(s43Var.m0());
        if (!(iterableO1 instanceof Collection) || !((Collection) iterableO1).isEmpty()) {
            Iterator it = iterableO1.iterator();
            do {
                x0 x0Var = (x0) it;
                if (((Iterator) x0Var.m).hasNext()) {
                    jk2 jk2Var = (jk2) x0Var.next();
                    int i = jk2Var.a;
                    zj6 zj6Var = (zj6) jk2Var.b;
                    tj6 tj6Var = listL0 != null ? (tj6) is0.G0(i, listL0) : null;
                    if ((tj6Var == null || set == null || !set.contains(tj6Var)) && !zj6Var.c()) {
                        s43 s43VarB = zj6Var.b();
                        s43VarB.getClass();
                        zB = b(s43VarB, zi6Var, set);
                    } else {
                        zB = false;
                    }
                }
            } while (!zB);
            return true;
        }
        return false;
    }

    public static final jy5 c(s43 s43Var, yp6 yp6Var, tj6 tj6Var) {
        s43Var.getClass();
        if ((tj6Var != null ? tj6Var.D() : null) == yp6Var) {
            yp6Var = yp6.m;
        }
        return new jy5(s43Var, yp6Var);
    }

    public static final void d(s43 s43Var, zr5 zr5Var, LinkedHashSet linkedHashSet, Set set) {
        pq0 pq0VarA = s43Var.o0().A();
        if (pq0VarA instanceof tj6) {
            if (!qp2.o(s43Var.o0(), zr5Var.o0())) {
                linkedHashSet.add(pq0VarA);
                return;
            }
            for (s43 s43Var2 : ((tj6) pq0VarA).getUpperBounds()) {
                s43Var2.getClass();
                d(s43Var2, zr5Var, linkedHashSet, set);
            }
            return;
        }
        pq0 pq0VarA2 = s43Var.o0().A();
        qq0 qq0Var = pq0VarA2 instanceof qq0 ? (qq0) pq0VarA2 : null;
        List listL0 = qq0Var != null ? qq0Var.l0() : null;
        int i = 0;
        for (zj6 zj6Var : s43Var.m0()) {
            int i2 = i + 1;
            tj6 tj6Var = listL0 != null ? (tj6) is0.G0(i, listL0) : null;
            if ((tj6Var == null || set == null || !set.contains(tj6Var)) && !zj6Var.c() && !is0.y0(linkedHashSet, zj6Var.b().o0().A()) && !qp2.o(zj6Var.b().o0(), zr5Var.o0())) {
                s43 s43VarB = zj6Var.b();
                s43VarB.getClass();
                d(s43VarB, zr5Var, linkedHashSet, set);
            }
            i = i2;
        }
    }

    public static final y23 e(s43 s43Var) {
        s43Var.getClass();
        y23 y23VarF = s43Var.o0().f();
        y23VarF.getClass();
        return y23VarF;
    }

    public static final s43 f(tj6 tj6Var) {
        Object obj;
        List upperBounds = tj6Var.getUpperBounds();
        upperBounds.getClass();
        upperBounds.isEmpty();
        List upperBounds2 = tj6Var.getUpperBounds();
        upperBounds2.getClass();
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            pq0 pq0VarA = ((s43) next).o0().A();
            uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
            if (uq3Var != null && uq3Var.f0() != cq0.l && uq3Var.f0() != cq0.o) {
                obj = next;
                break;
            }
        }
        s43 s43Var = (s43) obj;
        if (s43Var != null) {
            return s43Var;
        }
        List upperBounds3 = tj6Var.getUpperBounds();
        upperBounds3.getClass();
        Object objD0 = is0.D0(upperBounds3);
        objD0.getClass();
        return (s43) objD0;
    }

    public static final boolean g(tj6 tj6Var, zi6 zi6Var, Set set) {
        tj6Var.getClass();
        List<s43> upperBounds = tj6Var.getUpperBounds();
        upperBounds.getClass();
        if (upperBounds.isEmpty()) {
            return false;
        }
        for (s43 s43Var : upperBounds) {
            s43Var.getClass();
            if (b(s43Var, tj6Var.Z().o0(), set) && (zi6Var == null || qp2.o(s43Var.o0(), zi6Var))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean h(s43 s43Var, s43 s43Var2) {
        s43Var.getClass();
        s43Var2.getClass();
        return u43.a.b(s43Var, s43Var2);
    }

    public static final pn6 i(s43 s43Var) {
        s43Var.getClass();
        pn6 pn6VarG = lk6.g(s43Var, true);
        pn6VarG.getClass();
        return pn6VarG;
    }

    public static final s43 j(s43 s43Var, wn wnVar) {
        return (s43Var.getAnnotations().isEmpty() && wnVar.isEmpty()) ? s43Var : s43Var.r0().u0(d98.a(s43Var.n0(), wnVar));
    }

    public static final pn6 k(s43 s43Var) {
        zr5 zr5Var;
        pn6 pn6VarE;
        s43Var.getClass();
        pn6 pn6VarR0 = s43Var.r0();
        if (pn6VarR0 instanceof k02) {
            k02 k02Var = (k02) pn6VarR0;
            zr5 zr5VarE = k02Var.l;
            if (!zr5VarE.o0().g().isEmpty() && zr5VarE.o0().A() != null) {
                List listG = zr5VarE.o0().g();
                listG.getClass();
                ArrayList arrayList = new ArrayList(js0.p0(listG, 10));
                Iterator it = listG.iterator();
                while (it.hasNext()) {
                    arrayList.add(new jy5((tj6) it.next()));
                }
                zr5VarE = r98.e(zr5VarE, arrayList, null, 2);
            }
            zr5 zr5VarE2 = k02Var.m;
            if (!zr5VarE2.o0().g().isEmpty() && zr5VarE2.o0().A() != null) {
                List listG2 = zr5VarE2.o0().g();
                listG2.getClass();
                ArrayList arrayList2 = new ArrayList(js0.p0(listG2, 10));
                Iterator it2 = listG2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new jy5((tj6) it2.next()));
                }
                zr5VarE2 = r98.e(zr5VarE2, arrayList2, null, 2);
            }
            pn6VarE = yo8.a(zr5VarE, zr5VarE2);
        } else {
            if (!(pn6VarR0 instanceof zr5)) {
                bv1.p();
                return null;
            }
            zr5Var = (zr5) pn6VarR0;
            if (!zr5Var.o0().g().isEmpty() && zr5Var.o0().A() != null) {
                pn6VarE = zr5Var;
                pn6VarE = zr5Var;
                List listG3 = zr5Var.o0().g();
                listG3.getClass();
                ArrayList arrayList3 = new ArrayList(js0.p0(listG3, 10));
                Iterator it3 = listG3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new jy5((tj6) it3.next()));
                }
                pn6VarE = r98.e(zr5Var, arrayList3, null, 2);
            }
        }
        pn6VarE = zr5Var;
        pn6VarE = zr5Var;
        pn6VarE = zr5Var;
        return v98.c(pn6VarE, pn6VarR0);
    }
}
