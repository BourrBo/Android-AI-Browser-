package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pu4 implements sx {
    public final iz2 k;
    public final String l;

    public pu4(iz2 iz2Var, String str) {
        iz2Var.getClass();
        str.getClass();
        this.k = iz2Var;
        this.l = str;
    }

    public final Object a(Object obj) {
        Object obj2 = this.k.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        lw.r(ps4.n(new StringBuilder("Field "), this.l, " is not set"));
        return null;
    }

    @Override // com.aibrowser.runtime.sx
    public final Object o(Object obj, Object obj2) {
        iz2 iz2Var = this.k;
        Object obj3 = iz2Var.get(obj);
        if (obj3 == null) {
            iz2Var.G(obj, obj2);
            return null;
        }
        if (obj3.equals(obj2)) {
            return null;
        }
        return obj3;
    }
}
