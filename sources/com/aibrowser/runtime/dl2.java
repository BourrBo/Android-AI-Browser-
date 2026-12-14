package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class dl2 implements nm {
    public final vn1 a;

    public dl2(vn1 vn1Var) {
        this.a = vn1Var;
        if (vn1Var instanceof fi6) {
            fi6 fi6Var = (fi6) vn1Var;
            if (fi6Var.a != 0 || fi6Var.b != 0) {
                return;
            }
        } else if (vn1Var instanceof iv5) {
            if (((iv5) vn1Var).a != 0) {
                return;
            }
        } else if (!(vn1Var instanceof b13) || ((b13) vn1Var).a.a != 0) {
            return;
        }
        lw.n("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    @Override // com.aibrowser.runtime.nm
    public final hq6 a(ji6 ji6Var) {
        return new lq6(this.a.a(ji6Var));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof dl2) && ((dl2) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return Long.hashCode(0L) + ((l45.k.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
