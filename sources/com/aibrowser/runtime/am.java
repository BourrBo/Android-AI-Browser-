package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class am extends a53 implements z72 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ am(Object obj, byte b) {
        super(0);
        this.l = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        Object obj = this.m;
        switch (b) {
            case 0:
                ((ku3) obj).setValue(Boolean.FALSE);
                break;
            default:
                nq5 nq5Var = (nq5) obj;
                hi4 hi4Var = nq5Var.b;
                Boolean bool = Boolean.FALSE;
                hi4Var.setValue(bool);
                nq5Var.n(false);
                yt0 yt0Var = nq5Var.c;
                ((hi4) yt0Var.b).setValue(bool);
                ((hi4) yt0Var.d).setValue(bool);
                ((hi4) yt0Var.f).setValue(bool);
                ((hi4) yt0Var.h).setValue(bool);
                nq5Var.e = ps0.f;
                nq5Var.f = 1.0f;
                nq5Var.g = 1.0f;
                uq6 uq6Var = nq5Var.j;
                if (uq6Var != null) {
                    i51[] i51VarArr = uq6Var.d;
                    ix.E0(0, i51VarArr.length, null, i51VarArr);
                    uq6Var.e = 0;
                }
                nq5Var.h = wf6.b;
                nq5Var.i = 0L;
                break;
        }
        return nm6Var;
    }
}
