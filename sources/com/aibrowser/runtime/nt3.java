package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nt3 extends zk3 {
    public final em4 m;
    public Object n;

    public nt3(em4 em4Var, Object obj, Object obj2) {
        super(obj, obj2);
        this.m = em4Var;
        this.n = obj2;
    }

    @Override // com.aibrowser.runtime.zk3, java.util.Map.Entry
    public final Object getValue() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.zk3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.n;
        this.n = obj;
        cm4 cm4Var = (cm4) this.m.l;
        yl4 yl4Var = cm4Var.n;
        Object obj3 = this.k;
        if (!yl4Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = cm4Var.m;
        if (!z) {
            yl4Var.put(obj3, obj);
        } else {
            if (!z) {
                zu3.r();
                return null;
            }
            kh6 kh6Var = cm4Var.k[cm4Var.l];
            Object obj4 = kh6Var.k[kh6Var.m];
            yl4Var.put(obj3, obj);
            cm4Var.c(obj4 != null ? obj4.hashCode() : 0, yl4Var.l, obj4, 0);
        }
        cm4Var.q = yl4Var.n;
        return obj2;
    }
}
