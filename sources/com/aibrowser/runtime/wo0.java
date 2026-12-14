package com.aibrowser.runtime;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wo0 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public void a(bd1 bd1Var) {
        if (((HashSet) this.b).contains(bd1Var.a)) {
            lw.n("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            ((HashSet) this.c).add(bd1Var);
        }
    }

    public mu0 b() {
        if (!(((dv0) this.d) != null)) {
            lw.r("Missing required property: factory.");
            return null;
        }
        return new mu0(new HashSet((HashSet) this.b), new HashSet((HashSet) this.c), this.a ? 1 : 0, (dv0) this.d, (HashSet) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int c(gm2 gm2Var, sd sdVar, boolean z) {
        int i;
        Object[] objArr;
        int i2;
        int i3;
        df2 df2Var = (df2) this.c;
        gf2 gf2Var = (gf2) this.e;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            bp2 bp2VarO = ((d45) this.d).o(gm2Var, sdVar);
            aj3 aj3Var = bp2VarO.a;
            int iG = aj3Var.g();
            while (true) {
                if (i >= iG) {
                    objArr = true;
                    break;
                }
                ap4 ap4Var = (ap4) aj3Var.h(i);
                i = (ap4Var.d || ap4Var.h) ? 0 : i + 1;
                objArr = false;
                break;
            }
            int iG2 = aj3Var.g();
            for (int i4 = 0; i4 < iG2; i4++) {
                ap4 ap4Var2 = (ap4) aj3Var.h(i4);
                if (objArr != false || qu2.l(ap4Var2)) {
                    ((i63) this.b).B(ap4Var2.c, gf2Var, ap4Var2.i, true);
                    if (!gf2Var.k.i()) {
                        df2Var.a(ap4Var2.a, gf2Var, qu2.l(ap4Var2));
                        gf2Var.clear();
                    }
                }
            }
            boolean zB = df2Var.b(bp2VarO, z);
            if (bp2VarO.c) {
                i2 = 0;
                break;
            }
            int iG3 = aj3Var.g();
            int i5 = 0;
            while (true) {
                if (i5 >= iG3) {
                    i2 = 0;
                    break;
                }
                ap4 ap4Var3 = (ap4) aj3Var.h(i5);
                if (!c34.b(qu2.C(ap4Var3, true), 0L) && ap4Var3.c()) {
                    i2 = 1;
                    break;
                }
                i5++;
            }
            int iG4 = aj3Var.g();
            for (int i6 = 0; i6 < iG4; i6++) {
                if (((ap4) aj3Var.h(i6)).c()) {
                    i3 = 1;
                    return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
                }
            }
            i3 = 0;
            return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
        } finally {
            this.a = false;
        }
    }

    public void d(int i, int i2) {
        if (i < 0.0f) {
            ul2.a("Index should be non-negative (" + i + ")");
        }
        ((ei4) this.b).h(i);
        ((ea3) this.e).a(i);
        ((ei4) this.c).h(i2);
    }
}
