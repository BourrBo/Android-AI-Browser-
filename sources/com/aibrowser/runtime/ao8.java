package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ao8 {
    public static final void a(int i, int i2) {
        if (i == i2) {
            return;
        }
        lw.n(ps4.j("Class declares ", i, " type parameters, but ", i2, " were provided."));
    }

    public static final v0 b(vy2 vy2Var, List list, boolean z, List list2) {
        vy2Var.getClass();
        list.getClass();
        list2.getClass();
        return d(vy2Var, list, z, list2, null);
    }

    public static /* synthetic */ v0 c(vy2 vy2Var, List list, boolean z, int i) {
        int i2 = i & 1;
        lq1 lq1Var = lq1.k;
        if (i2 != 0) {
            list = lq1Var;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return b(vy2Var, list, z, lq1Var);
    }

    public static final v0 d(vy2 vy2Var, List list, boolean z, List list2, gy2 gy2Var) {
        pq0 pq0VarI0;
        jy5 jy5Var;
        vy2Var.getClass();
        list.getClass();
        list2.getClass();
        if (!v36.a) {
            gy2 gy2Var2 = vy2Var instanceof gy2 ? (gy2) vy2Var : null;
            List listA = gy2Var2 != null ? xl0.a(gy2Var2) : null;
            if (listA == null) {
                listA = lq1.k;
            }
            a(listA.size(), list.size());
            return new wr5(vy2Var, list, z, list2, null, false, false, false, gy2Var, null);
        }
        if (vy2Var instanceof oy2) {
            pq0VarI0 = ((oy2) vy2Var).i0();
            if (gy2Var != null) {
                d62 d62VarF = rf1.f(pq0VarI0);
                String str = os2.a;
                c62 c62VarI = os2.i(d62VarF);
                if (c62VarI == null) {
                    lw.v("Given class ", pq0VarI0, " is not a read-only collection");
                    return null;
                }
                pq0VarI0 = tf1.e(pq0VarI0).j(c62VarI);
            }
        } else {
            if (!(vy2Var instanceof c03)) {
                StringBuilder sb = new StringBuilder("Cannot create type for an unsupported classifier: ");
                sb.append(vy2Var);
                Class<?> cls = vy2Var.getClass();
                sb.append(" (");
                sb.append(cls);
                sb.append(')');
                throw new h31(sb.toString());
            }
            c03 c03Var = (c03) vy2Var;
            tj6 tj6Var = c03Var.o;
            if (tj6Var == null) {
                lw.i("Descriptor-less type parameter: ", c03Var);
                return null;
            }
            pq0VarI0 = tj6Var;
        }
        a(pq0VarI0.m().g().size(), list.size());
        zi6 zi6VarM = pq0VarI0.m();
        zi6VarM.getClass();
        List listG = zi6VarM.g();
        listG.getClass();
        ui6.l.getClass();
        ui6 ui6Var = ui6.m;
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                qp2.l0();
                throw null;
            }
            f03 f03Var = (f03) obj;
            cf1 cf1Var = (cf1) f03Var.b;
            s43 s43Var = cf1Var != null ? cf1Var.l : null;
            j03 j03Var = f03Var.a;
            int i3 = j03Var == null ? -1 : cy2.a[j03Var.ordinal()];
            if (i3 == -1) {
                Object obj2 = listG.get(i);
                obj2.getClass();
                jy5Var = new jy5((tj6) obj2);
            } else if (i3 == 1) {
                s43Var.getClass();
                jy5Var = new jy5(s43Var, yp6.m);
            } else if (i3 == 2) {
                s43Var.getClass();
                jy5Var = new jy5(s43Var, yp6.n);
            } else {
                if (i3 != 3) {
                    bv1.p();
                    return null;
                }
                s43Var.getClass();
                jy5Var = new jy5(s43Var, yp6.o);
            }
            arrayList.add(jy5Var);
            i = i2;
        }
        return new cf1(yo8.c(ui6Var, zi6VarM, arrayList, z), null, false);
    }
}
