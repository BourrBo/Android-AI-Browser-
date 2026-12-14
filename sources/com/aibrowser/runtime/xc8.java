package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xc8 {
    public static boolean A(aj6 aj6Var) {
        if (aj6Var instanceof zi6) {
            return ((zi6) aj6Var).F();
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return false;
    }

    public static boolean B(w43 w43Var) {
        w43Var.getClass();
        if (w43Var instanceof s43) {
            return zo8.a((s43) w43Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return false;
    }

    public static boolean C(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof zi6) {
            pq0 pq0VarA = ((zi6) aj6Var).A();
            uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
            return (uq3Var != null ? uq3Var.u0() : null) instanceof vl2;
        }
        lw.e(gt2.i(f35.a, aj6Var.getClass(), l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ")));
        return false;
    }

    public static boolean D(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof zi6) {
            return aj6Var instanceof jo2;
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return false;
    }

    public static boolean E(aj6 aj6Var) {
        if (aj6Var instanceof zi6) {
            return aj6Var instanceof gp2;
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return false;
    }

    public static boolean F(w43 w43Var) {
        w43Var.getClass();
        return (w43Var instanceof zr5) && ((zr5) w43Var).p0();
    }

    public static boolean G(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof zi6) {
            return y23.I((zi6) aj6Var, dy5.b);
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return false;
    }

    public static boolean H(w43 w43Var) {
        w43Var.getClass();
        if (w43Var instanceof s43) {
            return lk6.e((s43) w43Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean I(bs5 bs5Var) {
        if (bs5Var instanceof s43) {
            return y23.G((s43) bs5Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(bs5Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, bs5Var.getClass(), sb));
        return false;
    }

    public static boolean J(em0 em0Var) {
        if (em0Var instanceof vy3) {
            return ((vy3) em0Var).q;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(em0Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, em0Var.getClass(), sb));
        return false;
    }

    public static boolean K(ti6 ti6Var) {
        ti6Var.getClass();
        if (ti6Var instanceof zj6) {
            return ((zj6) ti6Var).c();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ti6Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, ti6Var.getClass(), sb));
        return false;
    }

    public static void L(d75 d75Var) {
        d75Var.getClass();
        if (d75Var instanceof zr5) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(d75Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
    }

    public static void M(d75 d75Var) {
        if (d75Var instanceof zr5) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(d75Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
    }

    public static zr5 N(n02 n02Var) {
        if (n02Var instanceof k02) {
            return ((k02) n02Var).l;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(n02Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, n02Var.getClass(), sb));
        return null;
    }

    public static pn6 O(em0 em0Var) {
        if (em0Var instanceof vy3) {
            return ((vy3) em0Var).n;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(em0Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, em0Var.getClass(), sb));
        return null;
    }

    public static pn6 P(w43 w43Var) {
        if (w43Var instanceof pn6) {
            return kw7.b((pn6) w43Var, false);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return null;
    }

    public static int Q(aj6 aj6Var) {
        if (aj6Var instanceof zi6) {
            return ((zi6) aj6Var).g().size();
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return 0;
    }

    public static Collection R(oq0 oq0Var, d75 d75Var) {
        aj6 aj6VarU = oq0Var.u(d75Var);
        if (aj6VarU instanceof jo2) {
            return ((jo2) aj6VarU).k;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(d75Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
        return null;
    }

    public static zj6 S(dm0 dm0Var) {
        if (dm0Var instanceof wy3) {
            return ((wy3) dm0Var).k;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(dm0Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, dm0Var.getClass(), sb));
        return null;
    }

    public static s43 T(gk6 gk6Var, w43 w43Var) {
        gk6Var.getClass();
        w43Var.getClass();
        if (w43Var instanceof pn6) {
            return gk6Var.f((s43) w43Var, yp6.m);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static nq0 U(oq0 oq0Var, d75 d75Var) {
        if (d75Var instanceof zr5) {
            s43 s43Var = (s43) d75Var;
            return new nq0(oq0Var, new gk6(bj6.b.a(s43Var.o0(), s43Var.m0())));
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(d75Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
        return null;
    }

    public static Collection V(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof zi6) {
            Collection collectionD = ((zi6) aj6Var).d();
            collectionD.getClass();
            return collectionD;
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return null;
    }

    public static wy3 W(em0 em0Var) {
        if (em0Var instanceof vy3) {
            return ((vy3) em0Var).m;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(em0Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, em0Var.getClass(), sb));
        return null;
    }

    public static zi6 X(d75 d75Var) {
        d75Var.getClass();
        if (d75Var instanceof zr5) {
            return ((zr5) d75Var).o0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(d75Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
        return null;
    }

    public static zr5 Y(n02 n02Var) {
        if (n02Var instanceof k02) {
            return ((k02) n02Var).m;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(n02Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, n02Var.getClass(), sb));
        return null;
    }

    public static w43 Z(oq0 oq0Var, w43 w43Var) {
        if (w43Var instanceof d75) {
            return oq0Var.g((d75) w43Var);
        }
        if (w43Var instanceof n02) {
            n02 n02Var = (n02) w43Var;
            return oq0Var.s(oq0Var.g((d75) oq0Var.h(n02Var)), oq0Var.g((d75) oq0Var.i(n02Var)));
        }
        lw.r("sealed");
        return null;
    }

    public static boolean a(aj6 aj6Var, aj6 aj6Var2) {
        aj6Var.getClass();
        aj6Var2.getClass();
        if (!(aj6Var instanceof zi6)) {
            StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
            lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
            return false;
        }
        if (aj6Var2 instanceof zi6) {
            return aj6Var.equals(aj6Var2);
        }
        StringBuilder sbL2 = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var2, ", ");
        lw.e(gt2.i(f35.a, aj6Var2.getClass(), sbL2));
        return false;
    }

    public static zr5 a0(d75 d75Var, boolean z) {
        d75Var.getClass();
        if (d75Var instanceof zr5) {
            return ((zr5) d75Var).s0(z);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(d75Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
        return null;
    }

    public static int b(w43 w43Var) {
        w43Var.getClass();
        if (w43Var instanceof s43) {
            return ((s43) w43Var).m0().size();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return 0;
    }

    public static void b0(int i, int i2) {
        String strB;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strB = yc8.b("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    lw.n(ps4.h(i2, "negative size: "));
                    return;
                }
                strB = yc8.b("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static si6 c(d75 d75Var) {
        d75Var.getClass();
        if (d75Var instanceof zr5) {
            return (si6) d75Var;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(d75Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
        return null;
    }

    public static void c0(int i, int i2, int i3) {
        String strD0;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strD0 = d0(i, "start index", i3);
            } else {
                strD0 = (i2 < 0 || i2 > i3) ? d0(i2, "end index", i3) : yc8.b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strD0);
        }
    }

    public static em0 d(oq0 oq0Var, bs5 bs5Var) {
        if (bs5Var instanceof zr5) {
            if (bs5Var instanceof ds5) {
                return oq0Var.K(((ds5) bs5Var).l);
            }
            if (bs5Var instanceof vy3) {
                return (vy3) bs5Var;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(bs5Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, bs5Var.getClass(), sb));
        return null;
    }

    public static String d0(int i, String str, int i2) {
        if (i < 0) {
            return yc8.b("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return yc8.b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        lw.n(ps4.h(i2, "negative size: "));
        return null;
    }

    public static dc1 e(d75 d75Var) {
        d75Var.getClass();
        if (d75Var instanceof zr5) {
            if (d75Var instanceof dc1) {
                return (dc1) d75Var;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(d75Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
        return null;
    }

    public static k02 f(w43 w43Var) {
        w43Var.getClass();
        if (w43Var instanceof s43) {
            pn6 pn6VarR0 = ((s43) w43Var).r0();
            if (pn6VarR0 instanceof k02) {
                return (k02) pn6VarR0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return null;
    }

    public static zr5 g(w43 w43Var) {
        w43Var.getClass();
        if (w43Var instanceof s43) {
            pn6 pn6VarR0 = ((s43) w43Var).r0();
            if (pn6VarR0 instanceof zr5) {
                return (zr5) pn6VarR0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return null;
    }

    public static jy5 h(w43 w43Var) {
        if (w43Var instanceof s43) {
            return new jy5((s43) w43Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return null;
    }

    public static zr5 i(d75 d75Var) {
        List listM0;
        ArrayList arrayList;
        cg1 cg1Var = null;
        if (!(d75Var instanceof zr5)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(d75Var);
            sb.append(", ");
            lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
            return null;
        }
        zr5 zr5Var = (zr5) d75Var;
        k2 k2Var = k2.c;
        if (zr5Var.m0().size() == zr5Var.o0().g().size() && ((listM0 = zr5Var.m0()) == null || !listM0.isEmpty())) {
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                yp6 yp6VarA = ((zj6) it.next()).a();
                yp6 yp6Var = yp6.m;
                if (yp6VarA != yp6Var) {
                    List listG = zr5Var.o0().g();
                    listG.getClass();
                    ArrayList<gh4> arrayListP1 = is0.p1(listM0, listG);
                    arrayList = new ArrayList(js0.p0(arrayListP1, 10));
                    for (gh4 gh4Var : arrayListP1) {
                        zj6 jy5Var = (zj6) gh4Var.k;
                        tj6 tj6Var = (tj6) gh4Var.l;
                        if (jy5Var.a() != yp6Var) {
                            pn6 pn6VarR0 = (jy5Var.c() || jy5Var.a() != yp6.n) ? null : jy5Var.b().r0();
                            tj6Var.getClass();
                            jy5Var = new jy5(new vy3(tl0.k, new wy3(jy5Var, cg1Var, tj6Var, 6), pn6VarR0, (ui6) null, false, 56));
                        }
                        arrayList.add(jy5Var);
                    }
                    gk6 gk6Var = new gk6(bj6.b.a(zr5Var.o0(), arrayList));
                    int size = listM0.size();
                    for (int i = 0; i < size; i++) {
                        zj6 zj6Var = (zj6) listM0.get(i);
                        zj6 zj6Var2 = (zj6) arrayList.get(i);
                        if (zj6Var.a() != yp6Var) {
                            List upperBounds = ((tj6) zr5Var.o0().g().get(i)).getUpperBounds();
                            upperBounds.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(k2Var.c(gk6Var.f((s43) it2.next(), yp6Var).r0()));
                            }
                            if (!zj6Var.c() && zj6Var.a() == yp6.o) {
                                arrayList2.add(k2Var.c(zj6Var.b().r0()));
                            }
                            s43 s43VarB = zj6Var2.b();
                            s43VarB.getClass();
                            wy3 wy3Var = ((vy3) s43VarB).m;
                            wy3Var.getClass();
                            wy3Var.l = new cg1(arrayList2, (byte) 2);
                        }
                    }
                }
            }
            arrayList = null;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            return yo8.c(zr5Var.n0(), zr5Var.o0(), arrayList, zr5Var.p0());
        }
        return null;
    }

    public static tl0 j(em0 em0Var) {
        if (em0Var instanceof vy3) {
            return ((vy3) em0Var).l;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(em0Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, em0Var.getClass(), sb));
        return null;
    }

    public static pn6 k(oq0 oq0Var, d75 d75Var, d75 d75Var2) {
        d75Var.getClass();
        d75Var2.getClass();
        if (!(d75Var instanceof zr5)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(oq0Var);
            sb.append(", ");
            lw.e(gt2.i(f35.a, oq0Var.getClass(), sb));
            return null;
        }
        if (d75Var2 instanceof zr5) {
            return yo8.a((zr5) d75Var, (zr5) d75Var2);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(oq0Var);
        sb2.append(", ");
        lw.e(gt2.i(f35.a, oq0Var.getClass(), sb2));
        return null;
    }

    public static ti6 l(w43 w43Var, int i) {
        w43Var.getClass();
        if (w43Var instanceof s43) {
            return (ti6) ((s43) w43Var).m0().get(i);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return null;
    }

    public static List m(w43 w43Var) {
        w43Var.getClass();
        if (w43Var instanceof s43) {
            return ((s43) w43Var).m0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w43Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, w43Var.getClass(), sb));
        return null;
    }

    public static vj6 n(aj6 aj6Var, int i) {
        if (aj6Var instanceof zi6) {
            Object obj = ((zi6) aj6Var).g().get(i);
            obj.getClass();
            return (vj6) obj;
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return null;
    }

    public static List o(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof zi6) {
            List listG = ((zi6) aj6Var).g();
            listG.getClass();
            return listG;
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return null;
    }

    public static s43 p(vj6 vj6Var) {
        vj6Var.getClass();
        if (vj6Var instanceof tj6) {
            return u98.f((tj6) vj6Var);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(vj6Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, vj6Var.getClass(), sb));
        return null;
    }

    public static pn6 q(oq0 oq0Var, ti6 ti6Var) {
        ti6Var.getClass();
        if (oq0Var.v(ti6Var)) {
            return null;
        }
        if (ti6Var instanceof zj6) {
            return ((zj6) ti6Var).b().r0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ti6Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, ti6Var.getClass(), sb));
        return null;
    }

    public static tj6 r(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof zi6) {
            pq0 pq0VarA = ((zi6) aj6Var).A();
            if (pq0VarA instanceof tj6) {
                return (tj6) pq0VarA;
            }
            return null;
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return null;
    }

    public static mk6 s(ti6 ti6Var) {
        ti6Var.getClass();
        if (ti6Var instanceof zj6) {
            yp6 yp6VarA = ((zj6) ti6Var).a();
            yp6VarA.getClass();
            return s98.a(yp6VarA);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ti6Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, ti6Var.getClass(), sb));
        return null;
    }

    public static mk6 t(vj6 vj6Var) {
        if (vj6Var instanceof tj6) {
            yp6 yp6VarD = ((tj6) vj6Var).D();
            yp6VarD.getClass();
            return s98.a(yp6VarD);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(vj6Var);
        sb.append(", ");
        lw.e(gt2.i(f35.a, vj6Var.getClass(), sb));
        return null;
    }

    public static boolean u(s43 s43Var, c62 c62Var) {
        return s43Var.getAnnotations().J(c62Var);
    }

    public static boolean v(vj6 vj6Var, aj6 aj6Var) {
        if (!(vj6Var instanceof tj6)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(vj6Var);
            sb.append(", ");
            lw.e(gt2.i(f35.a, vj6Var.getClass(), sb));
            return false;
        }
        tj6 tj6Var = (tj6) vj6Var;
        if (aj6Var == null ? true : aj6Var instanceof zi6) {
            return u98.g(tj6Var, (zi6) aj6Var, null);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(tj6Var);
        sb2.append(", ");
        lw.e(gt2.i(f35.a, tj6Var.getClass(), sb2));
        return false;
    }

    public static boolean w(d75 d75Var, d75 d75Var2) {
        d75Var.getClass();
        d75Var2.getClass();
        if (!(d75Var instanceof zr5)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(d75Var);
            sb.append(", ");
            lw.e(gt2.i(f35.a, d75Var.getClass(), sb));
            return false;
        }
        if (d75Var2 instanceof zr5) {
            return ((zr5) d75Var).m0() == ((zr5) d75Var2).m0();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(d75Var2);
        sb2.append(", ");
        lw.e(gt2.i(f35.a, d75Var2.getClass(), sb2));
        return false;
    }

    public static boolean x(aj6 aj6Var) {
        if (aj6Var instanceof zi6) {
            return y23.I((zi6) aj6Var, dy5.a);
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return false;
    }

    public static boolean y(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof zi6) {
            return ((zi6) aj6Var).A() instanceof uq3;
        }
        StringBuilder sbL = l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ");
        lw.e(gt2.i(f35.a, aj6Var.getClass(), sbL));
        return false;
    }

    public static boolean z(aj6 aj6Var) {
        if (aj6Var instanceof zi6) {
            pq0 pq0VarA = ((zi6) aj6Var).A();
            uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
            return (uq3Var == null || uq3Var.n() != fq3.l || uq3Var.f0() == cq0.m || uq3Var.f0() == cq0.n || uq3Var.f0() == cq0.o) ? false : true;
        }
        lw.e(gt2.i(f35.a, aj6Var.getClass(), l8.l("ClassicTypeSystemContext couldn't handle: ", aj6Var, ", ")));
        return false;
    }
}
