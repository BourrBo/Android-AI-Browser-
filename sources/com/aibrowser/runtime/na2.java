package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class na2 extends qa2 {
    public final fy1 k;

    public na2(ma2 ma2Var) {
        ma2Var.l.f();
        ma2Var.m = false;
        this.k = ma2Var.l;
    }

    public final boolean i() {
        iu5 iu5Var = this.k.a;
        for (int i = 0; i < iu5Var.l.size(); i++) {
            if (!fy1.e((Map.Entry) iu5Var.l.get(i))) {
                return false;
            }
        }
        Iterator it = iu5Var.c().iterator();
        while (it.hasNext()) {
            if (!fy1.e((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int j() {
        iu5 iu5Var = this.k.a;
        int iD = 0;
        for (int i = 0; i < iu5Var.l.size(); i++) {
            Map.Entry entry = (Map.Entry) iu5Var.l.get(i);
            iD += fy1.d((oa2) entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : iu5Var.c()) {
            iD += fy1.d((oa2) entry2.getKey(), entry2.getValue());
        }
        return iD;
    }

    public final Object k(pa2 pa2Var) {
        o(pa2Var);
        oa2 oa2Var = pa2Var.d;
        Object obj = this.k.a.get(oa2Var);
        if (obj == null) {
            return pa2Var.b;
        }
        if (!oa2Var.m) {
            return pa2Var.a(obj);
        }
        if (oa2Var.l.k != tx6.s) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(pa2Var.a(it.next()));
        }
        return arrayList;
    }

    public final boolean l(pa2 pa2Var) {
        o(pa2Var);
        oa2 oa2Var = pa2Var.d;
        fy1 fy1Var = this.k;
        fy1Var.getClass();
        if (!oa2Var.m) {
            return fy1Var.a.get(oa2Var) != null;
        }
        lw.n("hasField() can only be called on non-repeated fields.");
        return false;
    }

    public final void m() {
        this.k.f();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0019  */
    public final boolean n(yr0 yr0Var, uq uqVar, nw1 nw1Var, int i) throws zp2 {
        boolean z;
        boolean z2;
        Object objD;
        d1 d1Var;
        int i2 = i & 7;
        pa2 pa2Var = (pa2) nw1Var.a.get(new mw1(i >>> 3, a()));
        if (pa2Var == null) {
            z2 = true;
            z = false;
        } else {
            oa2 oa2Var = pa2Var.d;
            rx6 rx6Var = oa2Var.l;
            fy1 fy1Var = fy1.c;
            if (i2 == rx6Var.l) {
                z2 = false;
                z = false;
            } else if (oa2Var.m && rx6Var.a() && i2 == 2) {
                z = true;
                z2 = false;
            } else {
                z2 = true;
                z = false;
            }
        }
        if (z2) {
            return yr0Var.q(i, uqVar);
        }
        ja2 ja2VarD = null;
        fy1 fy1Var2 = this.k;
        if (z) {
            int iE = yr0Var.e(yr0Var.k());
            oa2 oa2Var2 = pa2Var.d;
            if (oa2Var2.l != rx6.q) {
                while (yr0Var.c() > 0) {
                    fy1Var2.a(oa2Var2, fy1.h(yr0Var, oa2Var2.l));
                }
            } else if (yr0Var.c() > 0) {
                yr0Var.k();
                throw null;
            }
            yr0Var.d(iE);
            return true;
        }
        oa2 oa2Var3 = pa2Var.d;
        rx6 rx6Var2 = oa2Var3.l;
        boolean z3 = oa2Var3.m;
        rx6 rx6Var3 = oa2Var3.l;
        int iOrdinal = rx6Var2.k.ordinal();
        if (iOrdinal == 7) {
            yr0Var.k();
            throw null;
        }
        if (iOrdinal != 8) {
            objD = fy1.h(yr0Var, rx6Var3);
        } else {
            if (!z3 && (d1Var = (d1) fy1Var2.a.get(oa2Var3)) != null) {
                ja2VarD = d1Var.e();
            }
            if (ja2VarD == null) {
                ja2VarD = pa2Var.c.d();
            }
            if (rx6Var3 == rx6.o) {
                short s = oa2Var3.k;
                yr0Var.b();
                yr0Var.i++;
                ja2VarD.e(yr0Var, nw1Var);
                yr0Var.a((s << 3) | 4);
                yr0Var.i--;
            } else {
                int iK = yr0Var.k();
                yr0Var.b();
                int iE2 = yr0Var.e(iK);
                yr0Var.i++;
                ja2VarD.e(yr0Var, nw1Var);
                yr0Var.a(0);
                yr0Var.i--;
                yr0Var.d(iE2);
            }
            objD = ja2VarD.d();
        }
        if (z3) {
            fy1Var2.a(oa2Var3, pa2Var.b(objD));
            return true;
        }
        fy1Var2.i(oa2Var3, pa2Var.b(objD));
        return true;
    }

    public final void o(pa2 pa2Var) {
        if (pa2Var.a == a()) {
            return;
        }
        lw.n("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
    }

    public na2() {
        this.k = new fy1();
    }
}
