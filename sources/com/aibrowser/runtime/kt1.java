package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kt1 extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ um4 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kt1(um4 um4Var, byte b) {
        super(1);
        this.l = b;
        this.m = um4Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        um4 um4Var = this.m;
        switch (b) {
            case 0:
                tm4.f((tm4) obj, um4Var, 0, 0);
                break;
            default:
                tm4.f((tm4) obj, um4Var, 0, 0);
                break;
        }
        return nm6Var;
    }
}
