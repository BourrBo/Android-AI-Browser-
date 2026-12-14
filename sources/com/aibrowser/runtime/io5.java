package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class io5 implements vo1 {
    public final int a;
    public final int b;

    public io5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // com.aibrowser.runtime.vo1
    public final void a(wo1 wo1Var) {
        int iO = et2.o(this.a, 0, wo1Var.a.a());
        int iO2 = et2.o(this.b, 0, wo1Var.a.a());
        if (iO < iO2) {
            wo1Var.f(iO, iO2);
        } else {
            wo1Var.f(iO2, iO);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io5)) {
            return false;
        }
        io5 io5Var = (io5) obj;
        return this.a == io5Var.a && this.b == io5Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return ps4.j("SetSelectionCommand(start=", this.a, ", end=", this.b, ")");
    }
}
