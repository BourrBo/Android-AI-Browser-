package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tv3 {
    public final es3 a;
    public final xy5 b;
    public final xy5 c;
    public boolean d;
    public final mz4 e;
    public final mz4 f;
    public final px3 g;
    public final /* synthetic */ lw3 h;

    public tv3(lw3 lw3Var, px3 px3Var) {
        px3Var.getClass();
        this.h = lw3Var;
        this.a = new es3((byte) 20, false);
        xy5 xy5VarM = rl3.m(lq1.k);
        this.b = xy5VarM;
        xy5 xy5VarM2 = rl3.m(sq1.k);
        this.c = xy5VarM2;
        this.e = qp2.q(xy5VarM);
        this.f = qp2.q(xy5VarM2);
        this.g = px3Var;
    }

    public final void a(pv3 pv3Var) {
        pv3Var.getClass();
        synchronized (this.a) {
            xy5 xy5Var = this.b;
            xy5Var.j(null, is0.U0((Collection) xy5Var.getValue(), pv3Var));
        }
    }

    public final pv3 b(bw3 bw3Var, Bundle bundle) {
        wv3 wv3Var = this.h.b;
        wv3Var.getClass();
        cw cwVar = wv3Var.a.c;
        cd3 cd3VarG = wv3Var.g();
        ln3 ln3Var = wv3Var.o;
        String strA = rr8.a();
        cd3VarG.getClass();
        return new pv3(cwVar, bw3Var, bundle, cd3VarG, ln3Var, strA, null);
    }

    public final void c(pv3 pv3Var) {
        ln3 ln3Var;
        pv3Var.getClass();
        wv3 wv3Var = this.h.b;
        xy5 xy5Var = wv3Var.h;
        String str = pv3Var.p;
        LinkedHashMap linkedHashMap = wv3Var.w;
        boolean zO = qp2.o(linkedHashMap.get(pv3Var), Boolean.TRUE);
        xy5 xy5Var2 = this.c;
        xy5Var2.j(null, ko5.B((Set) xy5Var2.getValue(), pv3Var));
        linkedHashMap.remove(pv3Var);
        uw uwVar = wv3Var.f;
        if (uwVar.contains(pv3Var)) {
            if (this.d) {
                return;
            }
            wv3Var.q();
            xy5 xy5Var3 = wv3Var.g;
            ArrayList arrayList = new ArrayList(uwVar);
            xy5Var3.getClass();
            xy5Var3.j(null, arrayList);
            ArrayList arrayListN = wv3Var.n();
            xy5Var.getClass();
            xy5Var.j(null, arrayListN);
            return;
        }
        wv3Var.p(pv3Var);
        if (pv3Var.u.i.compareTo(cd3.m) >= 0) {
            pv3Var.w = cd3.k;
            pv3Var.c();
        }
        if (!uwVar.isEmpty()) {
            Iterator it = uwVar.iterator();
            while (it.hasNext()) {
                if (((pv3) it.next()).p.equals(str)) {
                }
            }
            if (!zO) {
                ln3Var.g(str);
            }
        } else if (!zO && (ln3Var = wv3Var.o) != null) {
            ln3Var.g(str);
        }
        wv3Var.q();
        ArrayList arrayListN2 = wv3Var.n();
        xy5Var.getClass();
        xy5Var.j(null, arrayListN2);
    }

    public final void d(pv3 pv3Var, boolean z) {
        pv3Var.getClass();
        wv3 wv3Var = this.h.b;
        bl blVar = new bl(this, pv3Var, z);
        wv3Var.getClass();
        px3 px3VarB = wv3Var.s.b(pv3Var.l.k);
        wv3Var.w.put(pv3Var, Boolean.valueOf(z));
        if (!px3VarB.equals(this.g)) {
            Object obj = wv3Var.t.get(px3VarB);
            obj.getClass();
            ((tv3) obj).d(pv3Var, z);
            return;
        }
        rn3 rn3Var = wv3Var.v;
        if (rn3Var != null) {
            rn3Var.A(pv3Var);
            blVar.a();
            return;
        }
        p73 p73Var = new p73(blVar, (byte) 6);
        uw uwVar = wv3Var.f;
        int iIndexOf = uwVar.indexOf(pv3Var);
        if (iIndexOf < 0) {
            cq8.a("Ignoring pop of " + pv3Var + " as it was not found on the current back stack");
            return;
        }
        int i = iIndexOf + 1;
        if (i != uwVar.m) {
            wv3Var.k(((pv3) uwVar.get(i)).l.l.a, true, false);
        }
        wv3.m(wv3Var, pv3Var);
        p73Var.a();
        wv3Var.b.a();
        wv3Var.b();
    }

    public final void e(pv3 pv3Var, boolean z) {
        Object objPrevious;
        pv3Var.getClass();
        vy5 vy5Var = this.e.k;
        xy5 xy5Var = this.c;
        Iterable iterable = (Iterable) xy5Var.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((pv3) it.next()) == pv3Var) {
                    Iterable iterable2 = (Iterable) vy5Var.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((pv3) it2.next()) == pv3Var) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        xy5Var.j(null, ko5.D((Set) xy5Var.getValue(), pv3Var));
        List list = (List) vy5Var.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            pv3 pv3Var2 = (pv3) objPrevious;
            if (!qp2.o(pv3Var2, pv3Var) && ((List) vy5Var.getValue()).lastIndexOf(pv3Var2) < ((List) vy5Var.getValue()).lastIndexOf(pv3Var)) {
                break;
            }
        }
        pv3 pv3Var3 = (pv3) objPrevious;
        if (pv3Var3 != null) {
            xy5Var.j(null, ko5.D((Set) xy5Var.getValue(), pv3Var3));
        }
        d(pv3Var, z);
    }

    public final void f(pv3 pv3Var) {
        pv3Var.getClass();
        wv3 wv3Var = this.h.b;
        wv3Var.getClass();
        px3 px3VarB = wv3Var.s.b(pv3Var.l.k);
        if (!px3VarB.equals(this.g)) {
            Object obj = wv3Var.t.get(px3VarB);
            if (obj != null) {
                ((tv3) obj).f(pv3Var);
                return;
            } else {
                zu3.e(ps4.l("NavigatorBackStack for ", pv3Var.l.k, " should already be created"));
                return;
            }
        }
        k82 k82Var = wv3Var.u;
        if (k82Var != null) {
            k82Var.A(pv3Var);
            a(pv3Var);
            return;
        }
        cq8.a("Ignoring add of destination " + pv3Var.l + " outside of the call to navigate(). ");
    }
}
