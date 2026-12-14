package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cz4 extends vw0 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ ln3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz4(ln3 ln3Var, byte b) {
        super((byte) 1);
        this.l = b;
        this.m = ln3Var;
    }

    @Override // com.aibrowser.runtime.vw0
    public final void d(String[] strArr) {
        byte b = this.l;
        ln3 ln3Var = this.m;
        switch (b) {
            case 0:
                if (strArr == null) {
                    lw.n("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                } else {
                    ((dz4) ln3Var.l).n = strArr;
                }
                break;
            default:
                if (strArr == null) {
                    lw.n("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                } else {
                    ((dz4) ln3Var.l).o = strArr;
                }
                break;
        }
    }
}
