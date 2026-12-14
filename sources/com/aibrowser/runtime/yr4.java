package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class yr4 implements k82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ yr4(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        switch (this.k) {
            case 0:
                or5 or5Var = (or5) obj;
                or5Var.getClass();
                or5Var.c("java/lang/Object", zr4.b);
                return nm6.a;
            default:
                c62 c62Var = (c62) obj;
                if (c62Var != null) {
                    return Boolean.valueOf(!c62Var.equals(dy5.y));
                }
                lw.n("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
                return null;
        }
    }
}
