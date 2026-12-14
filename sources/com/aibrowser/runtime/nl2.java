package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nl2 extends so4 {
    public final boolean l;

    public nl2(String str, ol2 ol2Var) {
        super(str, ol2Var, 1);
        this.l = true;
    }

    @Override // com.aibrowser.runtime.so4
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nl2) {
            nn5 nn5Var = (nn5) obj;
            if (this.a.equals(nn5Var.a())) {
                nl2 nl2Var = (nl2) obj;
                if (nl2Var.l && Arrays.equals((nn5[]) this.j.getValue(), (nn5[]) nl2Var.j.getValue())) {
                    int iE = nn5Var.e();
                    int i = this.c;
                    if (i == iE) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (qp2.o(i(i2).a(), nn5Var.i(i2).a()) && qp2.o(i(i2).h(), nn5Var.i(i2).h())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.so4
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean j() {
        return this.l;
    }
}
