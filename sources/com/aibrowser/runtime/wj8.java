package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wj8 {
    public static h92 a(a92 a92Var, boolean z) {
        String lowerCase;
        a92Var.getClass();
        List list = a92Var.u;
        h92 h92Var = new h92(a92Var, null, 1, z);
        e73 e73VarP0 = a92Var.p0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((tj6) obj).D() != yp6.n) {
                break;
            }
            arrayList.add(obj);
        }
        kk2 kk2VarO1 = is0.o1(arrayList);
        ArrayList arrayList2 = new ArrayList(js0.p0(kk2VarO1, 10));
        Iterator it = kk2VarO1.iterator();
        while (true) {
            x0 x0Var = (x0) it;
            if (!((Iterator) x0Var.m).hasNext()) {
                zr5 zr5VarZ = ((tj6) is0.N0(list)).Z();
                fq3 fq3Var = fq3.o;
                uf1 uf1Var = vf1.e;
                lq1 lq1Var = lq1.k;
                h92Var.x0(null, e73VarP0, lq1Var, lq1Var, arrayList2, zr5VarZ, fq3Var, uf1Var);
                h92 h92Var2 = h92Var;
                h92Var2.G = true;
                return h92Var2;
            }
            jk2 jk2Var = (jk2) x0Var.next();
            int i = jk2Var.a;
            tj6 tj6Var = (tj6) jk2Var.b;
            String strB = tj6Var.getName().b();
            strB.getClass();
            if (strB.equals("T")) {
                lowerCase = "instance";
            } else if (strB.equals("E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strB.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            h92 h92Var3 = h92Var;
            vn vnVar = pm8.m;
            cv3 cv3VarE = cv3.e(lowerCase);
            zr5 zr5VarZ2 = tj6Var.Z();
            zr5VarZ2.getClass();
            arrayList2.add(new up6(h92Var3, null, i, vnVar, cv3VarE, zr5VarZ2, false, false, false, null, qw5.h));
            h92Var = h92Var3;
        }
    }
}
