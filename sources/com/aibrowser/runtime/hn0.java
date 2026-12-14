package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hn0 implements r92 {
    public final u21 k;
    public final int l;
    public final kd0 m;

    public hn0(u21 u21Var, int i, kd0 kd0Var) {
        this.k = u21Var;
        this.l = i;
        this.m = kd0Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // com.aibrowser.runtime.r92
    public final e12 U(u21 u21Var, int i, kd0 kd0Var) {
        u21 u21Var2 = this.k;
        u21 u21VarT = u21Var.T(u21Var2);
        kd0 kd0Var2 = kd0.k;
        kd0 kd0Var3 = this.m;
        int i2 = this.l;
        if (kd0Var == kd0Var2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            kd0Var = kd0Var3;
        }
        return (qp2.o(u21VarT, u21Var2) && i == i2 && kd0Var == kd0Var3) ? this : c(u21VarT, i, kd0Var);
    }

    public String a() {
        return null;
    }

    public abstract Object b(du4 du4Var, g11 g11Var);

    public abstract hn0 c(u21 u21Var, int i, kd0 kd0Var);

    public e12 d() {
        return null;
    }

    public en0 f(d31 d31Var) {
        int i = this.l;
        if (i == -3) {
            i = -2;
        }
        o82 gn0Var = new gn0((byte) 0, null, this);
        cu4 cu4Var = new cu4(b91.J(d31Var, this.k), qp2.h(i, 4, this.m));
        cu4Var.l0(g31.m, cu4Var, gn0Var);
        return cu4Var;
    }

    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        Object objE = qp2.E(new dm(f12Var, this, null, (byte) 1), g11Var);
        return objE == e31.k ? objE : nm6.a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strA = a();
        if (strA != null) {
            arrayList.add(strA);
        }
        iq1 iq1Var = iq1.k;
        u21 u21Var = this.k;
        if (u21Var != iq1Var) {
            arrayList.add("context=" + u21Var);
        }
        int i = this.l;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        kd0 kd0Var = kd0.k;
        kd0 kd0Var2 = this.m;
        if (kd0Var2 != kd0Var) {
            arrayList.add("onBufferOverflow=" + kd0Var2);
        }
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('[');
        return l8.j(sb, is0.L0(arrayList, ", ", null, null, null, 62), ']');
    }
}
