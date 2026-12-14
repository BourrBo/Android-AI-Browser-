package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xj8 {
    public static final int a(s43 s43Var) {
        s43Var.getClass();
        jn jnVarH = s43Var.getAnnotations().H(dy5.q);
        if (jnVarH == null) {
            return 0;
        }
        rz0 rz0Var = (rz0) il3.S(ey5.e, jnVarH.f());
        rz0Var.getClass();
        return ((Number) ((io2) rz0Var).a).intValue();
    }

    public static final zr5 b(y23 y23Var, wn wnVar, s43 s43Var, List list, ArrayList arrayList, s43 s43Var2, boolean z) {
        uq3 uq3VarK;
        wn ynVar = pm8.m;
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (s43Var != null ? 1 : 0) + 1);
        ArrayList arrayList3 = new ArrayList(js0.p0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s43 s43Var3 = (s43) it.next();
            s43Var3.getClass();
            arrayList3.add(new jy5(s43Var3));
        }
        arrayList2.addAll(arrayList3);
        jy5 jy5Var = s43Var != null ? new jy5(s43Var) : null;
        if (jy5Var != null) {
            arrayList2.add(jy5Var);
        }
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                qp2.l0();
                throw null;
            }
            s43 s43Var4 = (s43) obj;
            s43Var4.getClass();
            arrayList2.add(new jy5(s43Var4));
            i = i2;
        }
        arrayList2.add(new jy5(s43Var2));
        int size = list.size() + arrayList.size() + (s43Var == null ? 0 : 1);
        if (z) {
            uq3VarK = y23Var.w(size);
        } else {
            cv3 cv3Var = ey5.a;
            uq3VarK = y23Var.k("Function" + size);
        }
        if (s43Var != null) {
            c62 c62Var = dy5.p;
            if (!wnVar.J(c62Var)) {
                ArrayList arrayListS0 = is0.S0(wnVar, new ae0(y23Var, c62Var, mq1.k));
                wnVar = arrayListS0.isEmpty() ? ynVar : new yn(arrayListS0, (byte) 0);
            }
        }
        if (!list.isEmpty()) {
            int size2 = list.size();
            c62 c62Var2 = dy5.q;
            if (!wnVar.J(c62Var2)) {
                Map mapSingletonMap = Collections.singletonMap(ey5.e, new io2(size2));
                mapSingletonMap.getClass();
                ArrayList arrayListS1 = is0.S0(wnVar, new ae0(y23Var, c62Var2, mapSingletonMap));
                if (!arrayListS1.isEmpty()) {
                    ynVar = new yn(arrayListS1, (byte) 0);
                }
                wnVar = ynVar;
            }
        }
        return yo8.b(d98.b(wnVar), uq3VarK, arrayList2);
    }

    public static final cv3 c(s43 s43Var) {
        String str;
        jn jnVarH = s43Var.getAnnotations().H(dy5.r);
        if (jnVarH != null) {
            Object objA1 = is0.a1(jnVarH.f().values());
            i06 i06Var = objA1 instanceof i06 ? (i06) objA1 : null;
            if (i06Var != null && (str = (String) i06Var.a) != null) {
                if (!cv3.f(str)) {
                    str = null;
                }
                if (str != null) {
                    return cv3.e(str);
                }
            }
        }
        return null;
    }

    public static final List d(s43 s43Var) {
        s43Var.getClass();
        h(s43Var);
        int iA = a(s43Var);
        if (iA == 0) {
            return lq1.k;
        }
        List listSubList = s43Var.m0().subList(0, iA);
        ArrayList arrayList = new ArrayList(js0.p0(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((zj6) it.next()).b());
        }
        return arrayList;
    }

    public static final o92 e(d62 d62Var) {
        if (!d62Var.d() || d62Var.c()) {
            return null;
        }
        q92 q92Var = q92.b;
        c62 c62VarB = d62Var.i().b();
        String strB = d62Var.g().b();
        strB.getClass();
        q92Var.getClass();
        p92 p92VarA = q92Var.a(c62VarB, strB);
        if (p92VarA != null) {
            return p92VarA.a;
        }
        return null;
    }

    public static final s43 f(s43 s43Var) {
        s43Var.getClass();
        h(s43Var);
        if (s43Var.getAnnotations().H(dy5.p) == null) {
            return null;
        }
        return ((zj6) s43Var.m0().get(a(s43Var))).b();
    }

    public static final List g(s43 s43Var) {
        s43Var.getClass();
        h(s43Var);
        List listM0 = s43Var.m0();
        return listM0.subList(((!h(s43Var) || s43Var.getAnnotations().H(dy5.p) == null) ? 0 : 1) + a(s43Var), listM0.size() - 1);
    }

    public static final boolean h(s43 s43Var) {
        o92 o92VarE;
        s43Var.getClass();
        pq0 pq0VarA = s43Var.o0().A();
        if (pq0VarA == null) {
            return false;
        }
        if ((pq0VarA instanceof uq3) && y23.J(pq0VarA)) {
            int i = tf1.a;
            d62 d62VarF = rf1.f(pq0VarA);
            d62VarF.getClass();
            o92VarE = e(d62VarF);
        } else {
            o92VarE = null;
        }
        return qp2.o(o92VarE, k92.d) || qp2.o(o92VarE, n92.d);
    }

    public static final boolean i(s43 s43Var) {
        s43Var.getClass();
        pq0 pq0VarA = s43Var.o0().A();
        o92 o92VarE = null;
        if (pq0VarA != null && (pq0VarA instanceof uq3) && y23.J(pq0VarA)) {
            int i = tf1.a;
            d62 d62VarF = rf1.f(pq0VarA);
            d62VarF.getClass();
            o92VarE = e(d62VarF);
        }
        return qp2.o(o92VarE, n92.d);
    }
}
