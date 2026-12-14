package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bz4 extends vw0 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ fr2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bz4(fr2 fr2Var, byte b) {
        super((byte) 1);
        this.l = b;
        this.m = fr2Var;
    }

    @Override // com.aibrowser.runtime.vw0
    public final void d(String[] strArr) {
        byte b = this.l;
        fr2 fr2Var = this.m;
        switch (b) {
            case 0:
                if (strArr == null) {
                    lw.n("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                } else {
                    ((dz4) fr2Var.l).n = strArr;
                }
                break;
            default:
                if (strArr == null) {
                    lw.n("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                } else {
                    ((dz4) fr2Var.l).o = strArr;
                }
                break;
        }
    }
}
