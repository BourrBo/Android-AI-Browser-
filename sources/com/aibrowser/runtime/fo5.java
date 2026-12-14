package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fo5 implements vo1 {
    public final an a;
    public final int b;

    public fo5(int i, String str) {
        this.a = new an(str);
        this.b = i;
    }

    @Override // com.aibrowser.runtime.vo1
    public final void a(wo1 wo1Var) {
        String str = this.a.l;
        int i = wo1Var.d;
        if (i != -1) {
            wo1Var.d(i, str, wo1Var.e);
            if (str.length() > 0) {
                wo1Var.e(i, str.length() + i);
            }
        } else {
            int i2 = wo1Var.b;
            wo1Var.d(i2, str, wo1Var.c);
            if (str.length() > 0) {
                wo1Var.e(i2, str.length() + i2);
            }
        }
        int i3 = wo1Var.b;
        int i4 = wo1Var.c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int iO = et2.o(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - str.length(), 0, wo1Var.a.a());
        wo1Var.f(iO, iO);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fo5)) {
            return false;
        }
        fo5 fo5Var = (fo5) obj;
        return qp2.o(this.a.l, fo5Var.a.l) && this.b == fo5Var.b;
    }

    public final int hashCode() {
        return (this.a.l.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "SetComposingTextCommand(text='" + this.a.l + "', newCursorPosition=" + this.b + ")";
    }
}
