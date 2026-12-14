package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class iw3 {
    public final fw3 a;
    public final ax5 b = new ax5(0);
    public int c;
    public String d;
    public String e;

    public iw3(fw3 fw3Var) {
        this.a = fw3Var;
    }

    public final bw3 a(int i) {
        return c(i, this.a, null, false);
    }

    public final bw3 b(String str, boolean z) {
        Object next;
        fw3 fw3Var;
        bw3 bw3Var;
        str.getClass();
        Iterator it = ((sz0) hn5.G(new x0(this.b, (byte) 3))).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            bw3Var = (bw3) next;
            if (q06.V((String) bw3Var.l.e, str, false)) {
                break;
            }
        } while (bw3Var.l.a(str) == null);
        bw3 bw3Var2 = (bw3) next;
        if (bw3Var2 != null) {
            return bw3Var2;
        }
        if (!z || (fw3Var = this.a.m) == null) {
            return null;
        }
        iw3 iw3Var = fw3Var.p;
        iw3Var.getClass();
        if (j06.o0(str)) {
            return null;
        }
        return iw3Var.b(str, true);
    }

    public final bw3 c(int i, bw3 bw3Var, bw3 bw3Var2, boolean z) {
        ax5 ax5Var = this.b;
        bw3 bw3VarC = (bw3) qp2.z(ax5Var, i);
        if (bw3Var2 != null) {
            if (qp2.o(bw3VarC, bw3Var2) && qp2.o(bw3VarC.m, bw3Var2.m)) {
                return bw3VarC;
            }
            bw3VarC = null;
        } else if (bw3VarC != null) {
            return bw3VarC;
        }
        fw3 fw3Var = this.a;
        if (z) {
            Iterator it = ((sz0) hn5.G(new x0(ax5Var, (byte) 3))).iterator();
            do {
                if (!it.hasNext()) {
                    bw3VarC = null;
                    break;
                }
                bw3 bw3Var3 = (bw3) it.next();
                bw3VarC = (!(bw3Var3 instanceof fw3) || bw3Var3.equals(bw3Var)) ? null : ((fw3) bw3Var3).p.c(i, fw3Var, bw3Var2, true);
            } while (bw3VarC == null);
        }
        if (bw3VarC != null) {
            return bw3VarC;
        }
        fw3 fw3Var2 = fw3Var.m;
        if (fw3Var2 == null || fw3Var2.equals(bw3Var)) {
            return null;
        }
        fw3 fw3Var3 = fw3Var.m;
        fw3Var3.getClass();
        return fw3Var3.p.c(i, fw3Var, bw3Var2, z);
    }

    public final aw3 d(aw3 aw3Var, kr krVar, boolean z, bw3 bw3Var) {
        aw3 aw3VarE;
        ArrayList arrayList = new ArrayList();
        fw3 fw3Var = this.a;
        Iterator it = fw3Var.iterator();
        while (true) {
            hw3 hw3Var = (hw3) it;
            aw3VarE = null;
            if (!hw3Var.hasNext()) {
                break;
            }
            bw3 bw3Var2 = (bw3) hw3Var.next();
            aw3VarE = qp2.o(bw3Var2, bw3Var) ? null : bw3Var2.c(krVar);
            if (aw3VarE != null) {
                arrayList.add(aw3VarE);
            }
        }
        aw3 aw3Var2 = (aw3) is0.P0(arrayList);
        fw3 fw3Var2 = fw3Var.m;
        if (fw3Var2 != null && z && !fw3Var2.equals(bw3Var)) {
            aw3VarE = fw3Var2.e(krVar, fw3Var);
        }
        return (aw3) is0.P0(ix.I0(new aw3[]{aw3Var, aw3Var2, aw3VarE}));
    }
}
