package com.aibrowser.runtime;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o98 {
    public static a50 a(xf xfVar) {
        Bitmap bitmap = xfVar.a;
        a50 a50Var = new a50(xfVar, (((long) bitmap.getWidth()) << 32) | (((long) bitmap.getHeight()) & 4294967295L));
        a50Var.r = true;
        return a50Var;
    }

    public static final oz5 b(zr5 zr5Var, qq0 qq0Var, int i) {
        if (qq0Var == null || xu1.f(qq0Var)) {
            return null;
        }
        int size = qq0Var.l0().size() + i;
        if (qq0Var.o()) {
            List listSubList = zr5Var.m0().subList(i, size);
            f91 f91VarQ = qq0Var.q();
            return new oz5(qq0Var, listSubList, b(zr5Var, f91VarQ instanceof qq0 ? (qq0) f91VarQ : null, size));
        }
        if (size != zr5Var.m0().size()) {
            rf1.m(qq0Var);
        }
        return new oz5(qq0Var, zr5Var.m0().subList(i, zr5Var.m0().size()), (oz5) null);
    }

    public static final List c(qq0 qq0Var) {
        List listG;
        Object next;
        zi6 zi6VarM;
        List listL0 = qq0Var.l0();
        listL0.getClass();
        if (!qq0Var.o() && !(qq0Var.q() instanceof ak0)) {
            return listL0;
        }
        int i = tf1.a;
        lf1 lf1Var = lf1.o;
        List listQ = hn5.Q(new i02(new fz1(new nj1(hn5.H(hn5.L(qq0Var, lf1Var), 1), dj6.p), true, dj6.q), dj6.r, ln5.r));
        Iterator it = hn5.H(hn5.L(qq0Var, lf1Var), 1).iterator();
        do {
            listG = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof uq3));
        uq3 uq3Var = (uq3) next;
        if (uq3Var != null && (zi6VarM = uq3Var.m()) != null) {
            listG = zi6VarM.g();
        }
        if (listG == null) {
            listG = lq1.k;
        }
        if (listQ.isEmpty() && listG.isEmpty()) {
            List listL1 = qq0Var.l0();
            listL1.getClass();
            return listL1;
        }
        ArrayList<tj6> arrayListT0 = is0.T0(listQ, listG);
        ArrayList arrayList = new ArrayList(js0.p0(arrayListT0, 10));
        for (tj6 tj6Var : arrayListT0) {
            tj6Var.getClass();
            arrayList.add(new fm0(tj6Var, qq0Var, listL0.size()));
        }
        return is0.T0(listL0, arrayList);
    }
}
