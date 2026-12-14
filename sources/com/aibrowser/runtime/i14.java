package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i14 implements zz2 {
    public final zz2 a;
    public final on5 b;

    public i14(zz2 zz2Var) {
        this.a = zz2Var;
        this.b = new on5(zz2Var.d());
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        if (obj != null) {
            heVar.Q(this.a, obj);
        } else {
            heVar.N();
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        if (t91Var.q()) {
            return t91Var.n(this.a);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && i14.class == obj.getClass() && this.a.equals(((i14) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
