package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ja8 {
    public static final ArrayList a(ArrayList arrayList, List list, e92 e92Var) {
        s43 s43VarF;
        list.getClass();
        arrayList.size();
        list.size();
        ArrayList<gh4> arrayListP1 = is0.p1(arrayList, list);
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayListP1, 10));
        for (gh4 gh4Var : arrayListP1) {
            s43 s43Var = (s43) gh4Var.k;
            up6 up6Var = (up6) gh4Var.l;
            int i = up6Var.p;
            wn annotations = up6Var.getAnnotations();
            cv3 name = up6Var.getName();
            name.getClass();
            boolean zU0 = up6Var.u0();
            boolean z = up6Var.r;
            boolean z2 = up6Var.s;
            if (up6Var.t != null) {
                int i2 = tf1.a;
                xq3 xq3VarC = rf1.c(e92Var);
                xq3VarC.getClass();
                s43VarF = xq3VarC.f().f(s43Var);
            } else {
                s43VarF = null;
            }
            s43 s43Var2 = s43VarF;
            qw5 qw5VarD = up6Var.d();
            qw5VarD.getClass();
            arrayList2.add(new up6(e92Var, null, i, annotations, name, s43Var, zU0, z, z2, s43Var2, qw5VarD));
        }
        return arrayList2;
    }

    public static final e93 b(uq3 uq3Var) {
        uq3 uq3Var2;
        uq3Var.getClass();
        int i = tf1.a;
        Iterator it = uq3Var.Z().o0().d().iterator();
        while (true) {
            if (!it.hasNext()) {
                uq3Var2 = null;
                break;
            }
            s43 s43Var = (s43) it.next();
            if (!y23.y(s43Var)) {
                pq0 pq0VarA = s43Var.o0().A();
                if (rf1.l(pq0VarA, cq0.k) || rf1.l(pq0VarA, cq0.m)) {
                    pq0VarA.getClass();
                    uq3Var2 = (uq3) pq0VarA;
                    break;
                }
            }
        }
        if (uq3Var2 == null) {
            return null;
        }
        um3 um3VarO0 = uq3Var2.o0();
        e93 e93Var = um3VarO0 instanceof e93 ? (e93) um3VarO0 : null;
        return e93Var == null ? b(uq3Var2) : e93Var;
    }

    public static final Object c(od2 od2Var, nj njVar) {
        return ka8.c(od2Var, njVar);
    }
}
