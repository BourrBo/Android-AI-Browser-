package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class el0 implements fl0 {
    public final /* synthetic */ byte k;
    public final Object l;

    public /* synthetic */ el0(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.fl0
    public final void b(Throwable th) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((k82) obj).A(th);
                break;
            default:
                ((gj1) obj).a();
                break;
        }
    }

    public final String toString() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((k82) obj).getClass().getSimpleName() + '@' + b91.z(this) + ']';
            default:
                return "DisposeOnCancel[" + ((gj1) obj) + ']';
        }
    }
}
