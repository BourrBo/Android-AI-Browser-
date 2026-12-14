package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ub1 implements ks6 {
    public static final ub1 b = new ub1(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ub1(byte b2) {
        this.a = b2;
    }

    @Override // com.aibrowser.runtime.ks6
    public final gs6 a(Class cls) {
        switch (this.a) {
            case 0:
                return ao2.o(cls);
            default:
                return new pg3();
        }
    }
}
