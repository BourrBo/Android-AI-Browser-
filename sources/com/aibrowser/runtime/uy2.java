package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uy2 {
    public static final vs0 a = vs0.z;
    public static final vs0 b;
    public static final vs0 c;
    public static final vs0 d;
    public static final vs0 e;
    public static final vs0 f;

    static {
        vs0 vs0Var = vs0.r;
        b = vs0Var;
        c = vs0.A;
        vs0 vs0Var2 = vs0.s;
        d = vs0Var2;
        e = vs0Var;
        f = vs0Var2;
    }

    public static final v0 a(gy2 gy2Var) {
        gy2Var.getClass();
        List listA = xl0.a(gy2Var);
        ArrayList arrayList = new ArrayList(js0.p0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new f03(ao8.c((c03) it.next(), null, false, 7), j03.k));
        }
        return ao8.c(gy2Var, arrayList, false, 6);
    }

    public static va4 b(v84 v84Var, vh0 vh0Var, dc4 dc4Var) {
        rh0 rh0Var;
        ci0 ci0Var = ci0.F2;
        byte b2 = 0;
        if (vh0Var.k.containsKey(ci0Var) && (rh0Var = (rh0) vh0Var.l0(ci0Var)) != null) {
            ArrayList arrayList = rh0Var.k;
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    th0 th0VarJ0 = rh0Var.j0(i);
                    if ((th0VarJ0 instanceof vh0) && ((vh0) th0VarJ0).v0(ci0.O4) != null) {
                        return new dc4(v84Var, vh0Var, dc4Var);
                    }
                }
            }
        }
        String strC = c(vh0Var);
        if ("Ch".equals(strC)) {
            return (vh0Var.r0(ci0.D1, null, 0) & 131072) != 0 ? new y94(v84Var, vh0Var, dc4Var) : new xb4(v84Var, vh0Var, dc4Var);
        }
        if ("Tx".equals(strC)) {
            return new rd4(v84Var, vh0Var, dc4Var);
        }
        if ("Sig".equals(strC)) {
            return new cd4(v84Var, vh0Var, dc4Var);
        }
        if (!"Btn".equals(strC)) {
            return null;
        }
        int iR0 = vh0Var.r0(ci0.D1, null, 0);
        if ((32768 & iR0) != 0) {
            return new t94(v84Var, vh0Var, dc4Var, (byte) 2);
        }
        return (iR0 & 65536) != 0 ? new t94(v84Var, vh0Var, dc4Var, (byte) 1) : new t94(v84Var, vh0Var, dc4Var, b2);
    }

    public static String c(vh0 vh0Var) {
        String strU0 = vh0Var.u0(ci0.Y1);
        if (strU0 == null) {
            th0 th0VarM0 = vh0Var.m0(ci0.P3, ci0.K3);
            if (th0VarM0 instanceof vh0) {
                return c((vh0) th0VarM0);
            }
        }
        return strU0;
    }

    public static final ArrayList d(gy2 gy2Var) {
        gy2Var.getClass();
        Collection collectionN = gy2Var.N();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionN) {
            if (obj instanceof zy2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final boolean e(gy2 gy2Var, gy2 gy2Var2) {
        gy2Var2.getClass();
        if (gy2Var.equals(gy2Var2)) {
            return true;
        }
        List listV = qp2.V(gy2Var);
        ty2 ty2Var = ty2.r;
        return qe8.c(listV, new pc2((byte) 25), new m(gy2Var2, (byte) 18)).booleanValue();
    }
}
