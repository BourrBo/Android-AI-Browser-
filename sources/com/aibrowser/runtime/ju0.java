package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ju0 implements g11 {
    public static final ju0 l = new ju0(0);
    public static final ju0 m = new ju0(1);
    public final /* synthetic */ byte k;

    public /* synthetic */ ju0(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return iq1.k;
        }
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.k) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
