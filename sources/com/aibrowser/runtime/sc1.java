package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sc1 implements vo1 {
    public final int a;
    public final int b;

    public sc1(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        sl2.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // com.aibrowser.runtime.vo1
    public final void a(wo1 wo1Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = i + 1;
            int i4 = wo1Var.b;
            if (i4 <= i3) {
                i = i4;
                break;
            }
            i = (Character.isHighSurrogate(wo1Var.b((i4 - i3) + (-1))) && Character.isLowSurrogate(wo1Var.b(wo1Var.b - i3))) ? i + 2 : i3;
        }
        int iA = 0;
        for (int i5 = 0; i5 < this.b; i5++) {
            int i6 = iA + 1;
            int i7 = wo1Var.c;
            ti4 ti4Var = wo1Var.a;
            if (i7 + i6 >= ti4Var.a()) {
                iA = ti4Var.a() - wo1Var.c;
                break;
            }
            iA = (Character.isHighSurrogate(wo1Var.b((wo1Var.c + i6) + (-1))) && Character.isLowSurrogate(wo1Var.b(wo1Var.c + i6))) ? iA + 2 : i6;
        }
        int i8 = wo1Var.c;
        wo1Var.a(i8, iA + i8);
        int i9 = wo1Var.b;
        wo1Var.a(i9 - i, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc1)) {
            return false;
        }
        sc1 sc1Var = (sc1) obj;
        return this.a == sc1Var.a && this.b == sc1Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return ps4.j("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=", this.a, ", lengthAfterCursor=", this.b, ")");
    }
}
