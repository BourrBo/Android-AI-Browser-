package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pt0 implements vo1 {
    public final an a;
    public final int b;

    public pt0(int i, String str) {
        this(new an(str), i);
    }

    @Override // com.aibrowser.runtime.vo1
    public final void a(wo1 wo1Var) {
        int i = wo1Var.d;
        an anVar = this.a;
        if (i != -1) {
            wo1Var.d(i, anVar.l, wo1Var.e);
        } else {
            wo1Var.d(wo1Var.b, anVar.l, wo1Var.c);
        }
        int i2 = wo1Var.b;
        int i3 = wo1Var.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int iO = et2.o(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - anVar.l.length(), 0, wo1Var.a.a());
        wo1Var.f(iO, iO);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt0)) {
            return false;
        }
        pt0 pt0Var = (pt0) obj;
        return qp2.o(this.a.l, pt0Var.a.l) && this.b == pt0Var.b;
    }

    public final int hashCode() {
        return (this.a.l.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "CommitTextCommand(text='" + this.a.l + "', newCursorPosition=" + this.b + ")";
    }

    public pt0(an anVar, int i) {
        this.a = anVar;
        this.b = i;
    }
}
