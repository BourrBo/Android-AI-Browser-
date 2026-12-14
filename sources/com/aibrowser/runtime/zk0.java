package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zk0 implements p82 {
    public static final zk0 l = new zk0(0);
    public static final zk0 m = new zk0(1);
    public static final zk0 n = new zk0(2);
    public final /* synthetic */ byte k;

    public /* synthetic */ zk0(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                try {
                    gt2.z((t55) obj2);
                    break;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return nm6Var;
            case 1:
                return nm6Var;
            default:
                return null;
        }
    }
}
