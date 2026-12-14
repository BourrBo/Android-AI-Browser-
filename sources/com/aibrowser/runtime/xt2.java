package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xt2 implements np6 {
    public static final xt2 b = new xt2(0);
    public static final xt2 c = new xt2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ xt2(byte b2) {
        this.a = b2;
    }

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                yt2 yt2Var = zt2.e;
                ((op6) obj2).b((String) obj);
                break;
            default:
                yt2 yt2Var2 = zt2.e;
                ((op6) obj2).c(((Boolean) obj).booleanValue());
                break;
        }
    }
}
