package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pf6 extends d04 {
    public final rd0 f;
    public vx5 g;

    public pf6(hf5 hf5Var, ye5 ye5Var, wc1 wc1Var) {
        super(hf5Var, ye5Var, wc1Var);
        this.f = qp2.h(Integer.MAX_VALUE, 6, null);
    }

    public static nf6 g(rd0 rd0Var) {
        nf6 nf6Var = null;
        gn5 gn5VarP = vp2.p(new f04(new tr3(rd0Var, (byte) 1), null));
        while (gn5VarP.hasNext()) {
            nf6 nf6VarA = (nf6) gn5VarP.next();
            if (nf6Var != null) {
                nf6VarA = nf6Var.a(nf6VarA);
            }
            nf6Var = nf6VarA;
        }
        return nf6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d9, code lost:
    
        if (r18.b.invoke(r4, r3) == r9) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(com.aibrowser.runtime.hf5 r19, com.aibrowser.runtime.nf6 r20, com.aibrowser.runtime.h11 r21) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.pf6.c(com.aibrowser.runtime.hf5, com.aibrowser.runtime.nf6, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public final boolean d(to4 to4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        rd0 rd0Var;
        hf5 hf5Var;
        ap4 ap4Var = (ap4) is0.F0(to4Var.a);
        if (ap4Var != null) {
            List listB = ap4Var.b();
            int size = listB.size();
            int i = 0;
            z3 = false;
            while (true) {
                rd0Var = this.f;
                hf5Var = this.a;
                if (i >= size) {
                    break;
                }
                ve2 ve2Var = (ve2) listB.get(i);
                long j = ve2Var.d ^ (-9223372034707292160L);
                if (!(hf5Var.j(hf5Var.f(j)) == 0.0f)) {
                    z3 = !(rd0Var.l(new nf6(j, ve2Var.a, false)) instanceof qn0) || z3;
                }
                i++;
            }
            z = true;
            z2 = false;
            long j2 = ap4Var.l ^ (-9223372034707292160L);
            boolean z4 = to4Var.f == 12;
            if (!(hf5Var.j(hf5Var.f(j2)) == 0.0f) || z4) {
                if (!(rd0Var.l(new nf6(j2, ap4Var.b, z4)) instanceof qn0) || z3) {
                    z3 = true;
                }
            }
            return (!z3 || this.d) ? z : z2;
        }
        z = true;
        z2 = false;
        z3 = z2;
        if (z3) {
        }
    }

    public final void e(to4 to4Var, uo4 uo4Var, long j) {
        int i = to4Var.f;
        if (i == 10 || i == 11 || i == 12) {
            List list = to4Var.a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((ap4) list.get(i2)).c()) {
                    return;
                }
            }
            if (uo4Var == uo4.k && this.d) {
                d(to4Var);
                d04.a(to4Var);
            }
            if (uo4Var == uo4.l && !this.d && d(to4Var)) {
                d04.a(to4Var);
            }
        }
    }

    public final void f(d31 d31Var) {
        if (this.g == null) {
            this.g = qp2.U(d31Var, null, null, new im1((byte) 10, (g11) null, (Object) this), 3);
        }
    }
}
