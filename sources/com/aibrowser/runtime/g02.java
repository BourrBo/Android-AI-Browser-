package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g02 {
    public int a;
    public int b;
    public boolean c;
    public final List d;
    public final Object e;
    public Object f;

    public g02(ss4 ss4Var, List list) {
        this.f = ss4Var;
        this.d = list;
        this.e = new List[list.size()];
        if (list.isEmpty()) {
            ul2.a("NestedPrefetchController shouldn't be created with no states");
        }
    }

    public void a(ef4 ef4Var) {
        uw uwVar = (uw) this.d;
        oz5 oz5Var = (oz5) this.e;
        ef4Var.getClass();
        this.c = true;
        if (!(ef4Var instanceof af4)) {
            if (ef4Var instanceof ye4) {
                oz5Var.K(null, lg3.c);
                throw null;
            }
            if (ef4Var instanceof bf4) {
                bf4 bf4Var = (bf4) ef4Var;
                oz5Var.H(bf4Var.a);
                this.f = bf4Var.b;
                return;
            } else {
                if (!(ef4Var instanceof df4)) {
                    bv1.p();
                    return;
                }
                uwVar.clear();
                this.b = 0;
                this.a = 0;
                uwVar.addLast(new xf6(0, ((df4) ef4Var).a));
                return;
            }
        }
        af4 af4Var = (af4) ef4Var;
        mg3 mg3Var = af4Var.e;
        int i = af4Var.c;
        int i2 = af4Var.d;
        List list = af4Var.b;
        oz5Var.H(mg3Var);
        this.f = af4Var.f;
        int iOrdinal = af4Var.a.ordinal();
        if (iOrdinal == 0) {
            uwVar.clear();
            this.b = i2;
            this.a = i;
            uwVar.addAll(list);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                bv1.p();
                return;
            } else {
                this.b = i2;
                uwVar.addAll(list);
                return;
            }
        }
        this.a = i;
        int size = list.size() - 1;
        xn2 xn2Var = new xn2(size, vp2.j(size, 0, -1), -1);
        while (xn2Var.m) {
            uwVar.addFirst(list.get(xn2Var.nextInt()));
        }
    }

    public List b() {
        uw uwVar = (uw) this.d;
        if (!this.c) {
            return lq1.k;
        }
        ArrayList arrayList = new ArrayList();
        mg3 mg3VarM = ((oz5) this.e).M();
        if (uwVar.isEmpty()) {
            arrayList.add(new bf4(mg3VarM, (mg3) this.f));
            return arrayList;
        }
        arrayList.add(new af4(ng3.k, is0.j1(uwVar), this.a, this.b, mg3VarM, (mg3) this.f));
        return arrayList;
    }

    public g02() {
        this.d = new uw();
        this.e = new oz5((byte) 20);
    }
}
