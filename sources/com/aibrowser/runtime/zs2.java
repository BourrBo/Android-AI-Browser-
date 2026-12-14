package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zs2 extends p4 {
    public static final zs2 n = new zs2("protected_and_package", true);

    @Override // com.aibrowser.runtime.p4
    public final Integer a(p4 p4Var) {
        p4Var.getClass();
        if (this == p4Var) {
            return 0;
        }
        if (p4Var == ht6.n) {
            return null;
        }
        vk3 vk3Var = pt6.a;
        return (p4Var == kt6.n || p4Var == lt6.n) ? 1 : -1;
    }

    @Override // com.aibrowser.runtime.p4
    public final String d() {
        return "protected/*protected and package*/";
    }

    @Override // com.aibrowser.runtime.p4
    public final p4 l() {
        return mt6.n;
    }
}
