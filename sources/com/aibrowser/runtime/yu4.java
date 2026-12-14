package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yu4 extends ek0 implements yz2 {
    public final boolean q;

    public yu4(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.q = false;
    }

    @Override // com.aibrowser.runtime.ek0
    public final ey2 S() {
        return this.q ? this : super.S();
    }

    @Override // com.aibrowser.runtime.ek0
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final yz2 V() {
        if (!this.q) {
            return (yz2) super.V();
        }
        lw.w("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yu4) {
            yu4 yu4Var = (yu4) obj;
            return U().equals(yu4Var.U()) && this.n.equals(yu4Var.n) && this.o.equals(yu4Var.o) && qp2.o(this.l, yu4Var.l);
        }
        if (obj instanceof yz2) {
            return obj.equals(S());
        }
        return false;
    }

    public final int hashCode() {
        return this.o.hashCode() + ps4.c(U().hashCode() * 31, this.n, 31);
    }

    public final String toString() {
        ey2 ey2VarS = S();
        return ey2VarS != this ? ey2VarS.toString() : ps4.n(new StringBuilder("property "), this.n, " (Kotlin reflection is not available)");
    }
}
