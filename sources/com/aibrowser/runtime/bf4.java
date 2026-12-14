package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bf4 extends ef4 {
    public final mg3 a;
    public final mg3 b;

    public bf4(mg3 mg3Var, mg3 mg3Var2) {
        this.a = mg3Var;
        this.b = mg3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf4)) {
            return false;
        }
        bf4 bf4Var = (bf4) obj;
        return this.a.equals(bf4Var.a) && qp2.o(this.b, bf4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mg3 mg3Var = this.b;
        return iHashCode + (mg3Var == null ? 0 : mg3Var.hashCode());
    }

    public final String toString() {
        String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.a + "\n                    ";
        mg3 mg3Var = this.b;
        if (mg3Var != null) {
            str = str + "|   mediatorLoadStates: " + mg3Var + '\n';
        }
        return k06.O(str.concat("|)"));
    }
}
