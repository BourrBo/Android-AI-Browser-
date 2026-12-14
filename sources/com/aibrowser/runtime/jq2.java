package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jq2 extends ft2 {
    public static final /* synthetic */ long p = mx.a.objectFieldOffset(jq2.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile;
    public final m8 o;

    public jq2(m8 m8Var) {
        this.o = m8Var;
    }

    @Override // com.aibrowser.runtime.ft2
    public final boolean m() {
        return true;
    }

    @Override // com.aibrowser.runtime.ft2
    public final void n(Throwable th) {
        if (mx.a.compareAndSwapInt(this, p, 0, 1)) {
            this.o.A(th);
        }
    }
}
