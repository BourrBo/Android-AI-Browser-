package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lg6 implements kg6 {
    public final Object a;
    public final Object b;

    public lg6(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // com.aibrowser.runtime.kg6
    public final Object a() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.kg6
    public final Object c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kg6)) {
            return false;
        }
        kg6 kg6Var = (kg6) obj;
        return qp2.o(this.a, kg6Var.a()) && qp2.o(this.b, kg6Var.c());
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
