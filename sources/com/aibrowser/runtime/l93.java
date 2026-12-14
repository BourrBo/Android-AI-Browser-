package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class l93 extends m93 implements xz2 {
    public final String l;

    public l93(String str, z72 z72Var) {
        super(z72Var);
        this.l = str;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((xz2) w()).A(obj);
    }

    @Override // com.aibrowser.runtime.yz2
    public final wz2 b() {
        return ((xz2) w()).b();
    }

    @Override // com.aibrowser.runtime.xz2
    public final Object get(Object obj) {
        return ((xz2) w()).get(obj);
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return this.l;
    }
}
