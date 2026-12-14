package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k2 extends c48 {
    public static final k2 b = new k2((byte) 0);
    public static final k2 c = new k2((byte) 1);
    public final /* synthetic */ byte a;

    public /* synthetic */ k2(byte b2) {
        this.a = b2;
    }

    public static zr5 d(zr5 zr5Var) {
        s43 s43VarB;
        zi6 zi6VarO0 = zr5Var.o0();
        gp2 gp2Var = null;
        if (zi6VarO0 instanceof bm0) {
            bm0 bm0Var = (bm0) zi6VarO0;
            zj6 zj6Var = bm0Var.k;
            zj6 zj6Var2 = zj6Var.a() == yp6.n ? zj6Var : null;
            pn6 pn6VarR0 = (zj6Var2 == null || (s43VarB = zj6Var2.b()) == null) ? null : s43VarB.r0();
            wy3 wy3Var = bm0Var.l;
            if (wy3Var == null) {
                Collection collectionD = bm0Var.d();
                ArrayList arrayList = new ArrayList(js0.p0(collectionD, 10));
                Iterator it = collectionD.iterator();
                while (it.hasNext()) {
                    arrayList.add(((s43) it.next()).r0());
                }
                wy3Var = new wy3(zj6Var, new cg1(arrayList, (byte) 1), (tj6) null, 8);
                bm0Var.l = wy3Var;
            }
            return new vy3(tl0.k, wy3Var, pn6VarR0, zr5Var.n0(), zr5Var.p0(), 32);
        }
        if (!(zi6VarO0 instanceof gp2) || !zr5Var.p0()) {
            return zr5Var;
        }
        gp2 gp2Var2 = (gp2) zi6VarO0;
        LinkedHashSet linkedHashSet = gp2Var2.l;
        ArrayList arrayList2 = new ArrayList(js0.p0(linkedHashSet, 10));
        Iterator it2 = linkedHashSet.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            arrayList2.add(u98.i((s43) it2.next()));
            z = true;
        }
        if (z) {
            s43 s43Var = gp2Var2.k;
            pn6 pn6VarI = s43Var != null ? u98.i(s43Var) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            gp2 gp2Var3 = new gp2(linkedHashSet2);
            gp2Var3.k = pn6VarI;
            gp2Var = gp2Var3;
        }
        if (gp2Var != null) {
            gp2Var2 = gp2Var;
        }
        return gp2Var2.a();
    }

    @Override // com.aibrowser.runtime.c48
    public final w43 b(w43 w43Var) {
        switch (this.a) {
            case 0:
                w43Var.getClass();
                return w43Var;
            default:
                return c(w43Var);
        }
    }

    public pn6 c(w43 w43Var) {
        pn6 pn6VarA;
        w43Var.getClass();
        if (!(w43Var instanceof s43)) {
            lw.n("Failed requirement.");
            return null;
        }
        pn6 pn6VarR0 = ((s43) w43Var).r0();
        if (pn6VarR0 instanceof zr5) {
            pn6VarA = d((zr5) pn6VarR0);
        } else {
            if (!(pn6VarR0 instanceof k02)) {
                bv1.p();
                return null;
            }
            k02 k02Var = (k02) pn6VarR0;
            zr5 zr5Var = k02Var.m;
            zr5 zr5Var2 = k02Var.l;
            zr5 zr5VarD = d(zr5Var2);
            zr5 zr5VarD2 = d(zr5Var);
            pn6VarA = (zr5VarD == zr5Var2 && zr5VarD2 == zr5Var) ? pn6VarR0 : yo8.a(zr5VarD, zr5VarD2);
        }
        s43 s43VarB = v98.b(pn6VarR0);
        return v98.d(pn6VarA, s43VarB != null ? c(s43VarB) : null);
    }
}
