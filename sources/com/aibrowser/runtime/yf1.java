package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class yf1 implements wn {
    public static final /* synthetic */ yz2[] l = {new xu4(yf1.class, "annotations", "getAnnotations()Ljava/util/List;", 0)};
    public final ai3 k;

    public yf1(ci3 ci3Var, z72 z72Var) {
        ci3Var.getClass();
        this.k = new ai3(ci3Var, z72Var);
    }

    @Override // com.aibrowser.runtime.wn
    public final /* bridge */ jn H(c62 c62Var) {
        return v78.a(this, c62Var);
    }

    @Override // com.aibrowser.runtime.wn
    public final /* bridge */ boolean J(c62 c62Var) {
        return v78.b(this, c62Var);
    }

    @Override // com.aibrowser.runtime.wn
    public boolean isEmpty() {
        l[0].getClass();
        return ((List) this.k.a()).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        l[0].getClass();
        return ((List) this.k.a()).iterator();
    }
}
