package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eo5 implements vo1 {
    public final int a;
    public final int b;

    public eo5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // com.aibrowser.runtime.vo1
    public final void a(wo1 wo1Var) {
        boolean z = wo1Var.d != -1;
        ti4 ti4Var = wo1Var.a;
        if (z) {
            wo1Var.d = -1;
            wo1Var.e = -1;
        }
        int iO = et2.o(this.a, 0, ti4Var.a());
        int iO2 = et2.o(this.b, 0, ti4Var.a());
        if (iO != iO2) {
            if (iO < iO2) {
                wo1Var.e(iO, iO2);
            } else {
                wo1Var.e(iO2, iO);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eo5)) {
            return false;
        }
        eo5 eo5Var = (eo5) obj;
        return this.a == eo5Var.a && this.b == eo5Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return ps4.j("SetComposingRegionCommand(start=", this.a, ", end=", this.b, ")");
    }
}
