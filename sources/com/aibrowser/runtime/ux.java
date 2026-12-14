package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ux {
    public static final ux a = new ux();

    public final boolean a(Object obj, Object obj2) {
        if (this == obj2) {
            return true;
        }
        if (!(obj instanceof yi2) || !(obj2 instanceof yi2)) {
            return qp2.o(obj, obj2);
        }
        yi2 yi2Var = (yi2) obj;
        yi2 yi2Var2 = (yi2) obj2;
        return qp2.o(yi2Var.a, yi2Var2.a) && yi2Var.b.equals(yi2Var2.b) && yi2Var.d.equals(yi2Var2.d) && qp2.o(yi2Var.o, yi2Var2.o) && yi2Var.p == yi2Var2.p && yi2Var.q == yi2Var2.q;
    }

    public final int b(Object obj) {
        if (!(obj instanceof yi2)) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
        yi2 yi2Var = (yi2) obj;
        return yi2Var.q.hashCode() + ((yi2Var.p.hashCode() + ((yi2Var.o.hashCode() + ((yi2Var.d.hashCode() + ((yi2Var.b.hashCode() + (yi2Var.a.hashCode() * 31)) * 961)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        return "AsyncImageModelEqualityDelegate.Default";
    }
}
