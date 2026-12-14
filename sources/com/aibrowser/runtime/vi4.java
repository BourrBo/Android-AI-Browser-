package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vi4 implements vy4, rp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vi4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.rp4
    public final Object b(String str, k82 k82Var, h11 h11Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((zi4) obj).b(str, k82Var, h11Var);
            default:
                return ((yp4) obj).b(str, k82Var, h11Var);
        }
    }

    @Override // com.aibrowser.runtime.vy4
    public final va5 c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((zi4) obj).b;
            default:
                return ((yp4) obj).b;
        }
    }
}
