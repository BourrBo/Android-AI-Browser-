package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zv2 extends y23 {
    public static final /* synthetic */ yz2[] h = {new xu4(zv2.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0)};
    public xv2 f;
    public final ai3 g;

    public zv2(ci3 ci3Var) {
        super(ci3Var);
        this.g = new ai3(ci3Var, new h2(this, ci3Var, (byte) 14));
    }

    public final cw2 K() {
        return (cw2) c48.a(this.g, h[0]);
    }

    @Override // com.aibrowser.runtime.y23
    public final e6 d() {
        return K();
    }

    @Override // com.aibrowser.runtime.y23
    public final Iterable m() {
        Iterable iterableM = super.m();
        yq3 yq3VarL = l();
        yq3VarL.getClass();
        return is0.S0(iterableM, new wv2(this.d, yq3VarL));
    }

    @Override // com.aibrowser.runtime.y23
    public final rn4 q() {
        return K();
    }
}
