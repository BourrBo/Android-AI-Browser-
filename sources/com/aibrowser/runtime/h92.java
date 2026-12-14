package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h92 extends ur5 {
    public h92(f91 f91Var, h92 h92Var, int i, boolean z) {
        super(f91Var, h92Var, pm8.m, r64.g, i, qw5.h);
        this.w = true;
        this.E = z;
        this.F = false;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.e92
    public final boolean F() {
        return false;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.e92
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.km3
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.ur5, com.aibrowser.runtime.g92
    public final g92 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        f91Var.getClass();
        if (i == 0) {
            throw null;
        }
        wnVar.getClass();
        return new h92(f91Var, (h92) e92Var, i, this.E);
    }

    @Override // com.aibrowser.runtime.g92
    public final g92 v0(f92 f92Var) throws fk6 {
        cv3 cv3Var;
        h92 h92Var = (h92) super.v0(f92Var);
        if (h92Var == null) {
            return null;
        }
        List listK = h92Var.K();
        listK.getClass();
        if (listK.isEmpty()) {
            return h92Var;
        }
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            s43 type = ((up6) it.next()).getType();
            type.getClass();
            if (xj8.c(type) != null) {
                List listK2 = h92Var.K();
                listK2.getClass();
                ArrayList arrayList = new ArrayList(js0.p0(listK2, 10));
                Iterator it2 = listK2.iterator();
                while (it2.hasNext()) {
                    s43 type2 = ((up6) it2.next()).getType();
                    type2.getClass();
                    arrayList.add(xj8.c(type2));
                }
                int size = h92Var.K().size() - arrayList.size();
                boolean z = true;
                if (size == 0) {
                    List listK3 = h92Var.K();
                    listK3.getClass();
                    ArrayList<gh4> arrayListP1 = is0.p1(arrayList, listK3);
                    if (arrayListP1.isEmpty()) {
                        return h92Var;
                    }
                    for (gh4 gh4Var : arrayListP1) {
                        if (!qp2.o((cv3) gh4Var.k, ((up6) gh4Var.l).getName())) {
                        }
                    }
                    return h92Var;
                }
                List<up6> listK4 = h92Var.K();
                listK4.getClass();
                ArrayList arrayList2 = new ArrayList(js0.p0(listK4, 10));
                for (up6 up6Var : listK4) {
                    cv3 name = up6Var.getName();
                    name.getClass();
                    int i = up6Var.p;
                    int i2 = i - size;
                    if (i2 >= 0 && (cv3Var = (cv3) arrayList.get(i2)) != null) {
                        name = cv3Var;
                    }
                    arrayList2.add(up6Var.t0(h92Var, name, i));
                }
                f92 f92VarY0 = h92Var.y0(gk6.b);
                if (arrayList.isEmpty()) {
                    z = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((cv3) it3.next()) == null) {
                        }
                    }
                    z = false;
                }
                f92VarY0.F = Boolean.valueOf(z);
                f92VarY0.q = arrayList2;
                f92VarY0.o = h92Var.a();
                g92 g92VarV0 = super.v0(f92VarY0);
                g92VarV0.getClass();
                return g92VarV0;
            }
        }
        return h92Var;
    }
}
