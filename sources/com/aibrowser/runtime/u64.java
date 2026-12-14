package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u64 implements xz3 {
    public final String a;
    public final dy0 b;
    public final ArrayList c;

    public u64(String str, dy0 dy0Var) {
        this.a = str;
        this.b = dy0Var;
        df3 df3VarF = qp2.F();
        rj8.a(df3VarF, dy0Var);
        df3 df3VarT = qp2.t(df3VarF);
        ArrayList arrayList = new ArrayList(js0.p0(df3VarT, 10));
        ListIterator listIterator = df3VarT.listIterator(0);
        while (true) {
            ef2 ef2Var = (ef2) listIterator;
            if (!ef2Var.hasNext()) {
                break;
            } else {
                arrayList.add(((cy1) ef2Var.next()).c());
            }
        }
        List<q0> listJ1 = is0.j1(is0.m1(arrayList));
        ArrayList arrayList2 = new ArrayList(js0.p0(listJ1, 10));
        for (q0 q0Var : listJ1) {
            q0Var.getClass();
            Object objB = q0Var.b();
            if (objB == null) {
                zu3.h("The field '", q0Var.c(), "' does not define a default value");
                throw null;
            }
            arrayList2.add(new t64(q0Var.a(), objB));
        }
        this.c = arrayList2;
    }

    @Override // com.aibrowser.runtime.u52
    public final ey0 a() {
        ey0 ey0VarA = this.b.a();
        ArrayList<t64> arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        for (t64 t64Var : arrayList) {
            arrayList2.add(new bu0(t64Var.b, new m8(1, t64Var.a, pu4.class, "getter", "getter(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 24)));
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        di6 di6Var = di6.a;
        Object my0Var = zIsEmpty ? di6Var : arrayList2.size() == 1 ? (bs4) is0.Z0(arrayList2) : new my0(arrayList2);
        if (my0Var instanceof di6) {
            return new ey0();
        }
        qp2.W(new gh4(new m8(1, my0Var, bs4.class, "test", "test(Ljava/lang/Object;)Z", 0, (byte) 25), new ey0()), new gh4(new m8(1, di6Var, di6.class, "test", "test(Ljava/lang/Object;)Z", 0, (byte) 26), ey0VarA));
        return new ey0();
    }

    @Override // com.aibrowser.runtime.u52
    public final qi4 b() {
        qi4 qi4VarB = this.b.b();
        qi4 qi4VarB2 = new pz0(this.a).b();
        boolean zIsEmpty = this.c.isEmpty();
        lq1 lq1Var = lq1.k;
        return new qi4(lq1Var, qp2.W(qi4VarB, xk7.a(qp2.W(qi4VarB2, new qi4(zIsEmpty ? lq1Var : qp2.V(new em6(new rm1(this, (byte) 19))), lq1Var)))));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u64)) {
            return false;
        }
        u64 u64Var = (u64) obj;
        return this.a.equals(u64Var.a) && this.b.equals(u64Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Optional(" + this.a + ", " + this.b + ')';
    }
}
