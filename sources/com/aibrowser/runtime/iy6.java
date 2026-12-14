package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iy6 implements td3, x82 {
    public final /* synthetic */ ox0 k;

    public iy6(ox0 ox0Var) {
        this.k = ox0Var;
    }

    @Override // com.aibrowser.runtime.x82
    public final w82 b() {
        return new j92(1, this.k, ox0.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof td3) && (obj instanceof x82)) {
            return b().equals(((x82) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return b().hashCode();
    }
}
