package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class at3 implements k82 {
    public final /* synthetic */ byte k = 1;
    public final c62 l;
    public final gy2 m;

    public at3(c62 c62Var, gy2 gy2Var) {
        this.l = c62Var;
        this.m = gy2Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        gy2 gy2VarF;
        switch (this.k) {
            case 0:
                gy2 gy2Var = this.m;
                c62 c62Var = this.l;
                zs3 zs3Var = (zs3) obj;
                zs3Var.getClass();
                List typeParameters = gy2Var.getTypeParameters();
                ArrayList arrayList = new ArrayList(js0.p0(typeParameters, 10));
                Iterator it = typeParameters.iterator();
                while (it.hasNext()) {
                    String str = ((c03) it.next()).m;
                    j03 j03Var = (qp2.o(c62Var, dy5.J) || qp2.o(c62Var, dy5.I)) ? j03.m : j03.k;
                    str.getClass();
                    c03 c03Var = new c03(null, zs3Var, str, j03Var);
                    c03Var.p = qp2.V(by5.b);
                    arrayList.add(c03Var);
                }
                return arrayList;
            default:
                c62 c62Var2 = this.l;
                gy2 gy2Var2 = this.m;
                zs3 zs3Var2 = (zs3) obj;
                zs3Var2.getClass();
                if (qp2.o(c62Var2, dy5.K)) {
                    a03 a03VarB = f35.b(Iterable.class, f03.c);
                    g35 g35Var = f35.a;
                    gy2VarF = ((v0) g35Var.d(a03VarB)).f();
                    if (gy2VarF == null) {
                        throw new h31(gt2.i(g35Var, Iterable.class, new StringBuilder("No mutable collection class found: ")));
                    }
                } else if (qp2.o(c62Var2, dy5.L)) {
                    a03 a03VarB2 = f35.b(Collection.class, f03.c);
                    g35 g35Var2 = f35.a;
                    gy2VarF = ((v0) g35Var2.d(a03VarB2)).f();
                    if (gy2VarF == null) {
                        throw new h31(gt2.i(g35Var2, Collection.class, new StringBuilder("No mutable collection class found: ")));
                    }
                } else if (qp2.o(c62Var2, dy5.N)) {
                    a03 a03VarB3 = f35.b(Collection.class, f03.c);
                    g35 g35Var3 = f35.a;
                    gy2VarF = ((v0) g35Var3.d(a03VarB3)).f();
                    if (gy2VarF == null) {
                        throw new h31(gt2.i(g35Var3, Collection.class, new StringBuilder("No mutable collection class found: ")));
                    }
                } else if (qp2.o(c62Var2, dy5.M)) {
                    a03 a03VarB4 = f35.b(Iterator.class, f03.c);
                    g35 g35Var4 = f35.a;
                    gy2VarF = ((v0) g35Var4.d(a03VarB4)).f();
                    if (gy2VarF == null) {
                        throw new h31(gt2.i(g35Var4, Iterator.class, new StringBuilder("No mutable collection class found: ")));
                    }
                } else {
                    gy2VarF = null;
                }
                List<c03> list = zs3Var2.m;
                ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
                for (c03 c03Var2 : list) {
                    f03 f03Var = f03.c;
                    arrayList2.add(co8.a(ao8.c(c03Var2, null, false, 7)));
                }
                ArrayList arrayListI0 = ix.I0(new gy2[]{gy2Var2, gy2VarF});
                ArrayList arrayList3 = new ArrayList(js0.p0(arrayListI0, 10));
                Iterator it2 = arrayListI0.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(ao8.c((gy2) it2.next(), arrayList2, false, 6));
                }
                return arrayList3;
        }
    }

    public at3(gy2 gy2Var, c62 c62Var) {
        this.m = gy2Var;
        this.l = c62Var;
    }
}
