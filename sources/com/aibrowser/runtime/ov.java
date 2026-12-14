package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ov implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ tv l;

    public /* synthetic */ ov(tv tvVar, byte b) {
        this.k = b;
        this.l = tvVar;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        tv tvVar = this.l;
        switch (b) {
            case 0:
                tvVar.g();
                break;
            default:
                ((Boolean) obj).getClass();
                tvVar.g();
                break;
        }
        return nm6Var;
    }
}
