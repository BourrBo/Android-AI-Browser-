package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ml7 extends hk7 {
    public final Object k;
    public int l;
    public final /* synthetic */ xl7 m;

    public ml7(xl7 xl7Var, int i) {
        this.m = xl7Var;
        Object obj = xl7.t;
        this.k = xl7Var.b()[i];
        this.l = i;
    }

    public final void a() {
        int i = this.l;
        Object obj = this.k;
        xl7 xl7Var = this.m;
        if (i != -1 && i < xl7Var.size()) {
            if (yd8.c(obj, xl7Var.b()[this.l])) {
                return;
            }
        }
        Object obj2 = xl7.t;
        this.l = xl7Var.h(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.k;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        xl7 xl7Var = this.m;
        Map mapD = xl7Var.d();
        if (mapD != null) {
            return mapD.get(this.k);
        }
        a();
        int i = this.l;
        if (i == -1) {
            return null;
        }
        return xl7Var.c()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        xl7 xl7Var = this.m;
        Map mapD = xl7Var.d();
        Object obj2 = this.k;
        if (mapD != null) {
            return mapD.put(obj2, obj);
        }
        a();
        int i = this.l;
        if (i == -1) {
            xl7Var.put(obj2, obj);
            return null;
        }
        Object obj3 = xl7Var.c()[i];
        xl7Var.c()[this.l] = obj;
        return obj3;
    }
}
