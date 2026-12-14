package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qx5 implements mz1 {
    public final float a;
    public final float b;
    public final Object c;

    public qx5(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    @Override // com.aibrowser.runtime.nm
    public final hq6 a(ji6 ji6Var) {
        Object obj = this.c;
        return new nv5(this.a, this.b, obj == null ? null : (tm) ji6Var.a.A(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qx5) {
            qx5 qx5Var = (qx5) obj;
            if (qx5Var.a == this.a && qx5Var.b == this.b && qp2.o(qx5Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + l8.b(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ qx5(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
