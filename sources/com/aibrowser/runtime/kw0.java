package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@ox3("composable")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/kw0;", "Lcom/aibrowser/runtime/px3;", "Lcom/aibrowser/runtime/jw0;", "navigation-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class kw0 extends px3 {
    public final hi4 c = ip2.A(Boolean.FALSE);

    @Override // com.aibrowser.runtime.px3
    public final bw3 a() {
        return new jw0(this, gl7.a);
    }

    @Override // com.aibrowser.runtime.px3
    public final void d(List list, yw3 yw3Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pv3 pv3Var = (pv3) it.next();
            tv3 tv3VarB = b();
            vy5 vy5Var = tv3VarB.e.k;
            pv3Var.getClass();
            xy5 xy5Var = tv3VarB.c;
            Iterable iterable = (Iterable) xy5Var.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((pv3) it2.next()) == pv3Var) {
                            Iterable iterable2 = (Iterable) vy5Var.getValue();
                            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                Iterator it3 = iterable2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (((pv3) it3.next()) == pv3Var) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            pv3 pv3Var2 = (pv3) is0.O0((List) vy5Var.getValue());
            if (pv3Var2 != null) {
                xy5Var.j(null, ko5.D((Set) xy5Var.getValue(), pv3Var2));
            }
            xy5Var.j(null, ko5.D((Set) xy5Var.getValue(), pv3Var));
            tv3VarB.f(pv3Var);
        }
        this.c.setValue(Boolean.FALSE);
    }

    @Override // com.aibrowser.runtime.px3
    public final void e(pv3 pv3Var, boolean z) {
        b().e(pv3Var, z);
        this.c.setValue(Boolean.TRUE);
    }

    public final void g(pv3 pv3Var) {
        tv3 tv3VarB = b();
        pv3Var.getClass();
        xy5 xy5Var = tv3VarB.c;
        xy5Var.j(null, ko5.D((Set) xy5Var.getValue(), pv3Var));
        wv3 wv3Var = tv3VarB.h.b;
        wv3Var.getClass();
        if (!wv3Var.f.contains(pv3Var)) {
            lw.r("Cannot transition entry that is not in the back stack");
        } else {
            pv3Var.w = cd3.n;
            pv3Var.c();
        }
    }
}
