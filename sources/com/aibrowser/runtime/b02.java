package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b02 extends c02 {
    public final ro2[] c;

    /* JADX WARN: Illegal instructions before constructor call */
    public b02(int i, ro2[] ro2VarArr) {
        if (ro2VarArr == null) {
            lw.n("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
            throw null;
        }
        int i2 = 1;
        int length = ro2VarArr.length - 1;
        if (length != 0) {
            for (int i3 = 31; i3 >= 0; i3--) {
                if (((1 << i3) & length) != 0) {
                    i2 = 1 + i3;
                }
            }
            lw.s("Empty enum: ", ro2VarArr.getClass());
            throw null;
        }
        super(i, i2);
        this.c = ro2VarArr;
    }

    @Override // com.aibrowser.runtime.c02
    public final Object d(int i) {
        int i2 = (1 << this.b) - 1;
        int i3 = this.a;
        int i4 = (i & (i2 << i3)) >> i3;
        for (ro2 ro2Var : this.c) {
            if (ro2Var.a() == i4) {
                return ro2Var;
            }
        }
        return null;
    }
}
