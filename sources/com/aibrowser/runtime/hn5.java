package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class hn5 extends in5 {
    public static fn5 G(Iterator it) {
        it.getClass();
        return new sz0(new os0(it, (byte) 1));
    }

    public static fn5 H(fn5 fn5Var, int i) {
        if (i < 0) {
            lw.e(ps4.i("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return fn5Var;
        }
        return fn5Var instanceof qn1 ? ((qn1) fn5Var).b(i) : new pn1(fn5Var, i);
    }

    public static Object I(fn5 fn5Var) {
        Iterator it = fn5Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final i02 J(fn5 fn5Var) {
        uc5 uc5Var = new uc5((byte) 26);
        return fn5Var instanceof eg6 ? ((eg6) fn5Var).c(uc5Var) : new i02(fn5Var, new uc5((byte) 27), uc5Var);
    }

    public static fn5 K(z72 z72Var) {
        return new sz0(new va2(z72Var, new b6(z72Var, (byte) 25)));
    }

    public static fn5 L(Object obj, k82 k82Var) {
        k82Var.getClass();
        return obj == null ? rq1.a : new va2(new ne5(obj, (byte) 2), k82Var);
    }

    public static String M(fn5 fn5Var, String str, int i) {
        l44 l44Var = l44.r;
        if ((i & 32) != 0) {
            l44Var = null;
        }
        fn5Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : fn5Var) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            fo2.e(sb, obj, l44Var);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static Object N(fn5 fn5Var) {
        Iterator it = fn5Var.iterator();
        if (!it.hasNext()) {
            zu3.n("Sequence is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static fz1 O(fn5 fn5Var, k82 k82Var) {
        return new fz1(new eg6(fn5Var, k82Var), false, new uc5((byte) 28));
    }

    public static fn5 P(fn5 fn5Var, int i) {
        if (i < 0) {
            lw.e(ps4.i("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return rq1.a;
        }
        return fn5Var instanceof qn1 ? ((qn1) fn5Var).a(i) : new u46(fn5Var, i);
    }

    public static List Q(fn5 fn5Var) {
        fn5Var.getClass();
        Iterator it = fn5Var.iterator();
        if (!it.hasNext()) {
            return lq1.k;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return qp2.V(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
