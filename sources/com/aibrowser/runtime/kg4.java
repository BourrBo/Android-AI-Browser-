package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kg4 {
    public final byte a;
    public final int b;
    public final boolean c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public kg4(int i, int i2, int i3) {
        int i4 = (i3 & 2) != 0 ? i : i2;
        boolean z = (i3 & 4) != 0;
        this.a = i;
        this.b = i4;
        this.c = z;
        this.d = i * 3;
        if (z || i4 != 0) {
            return;
        }
        lw.n("Placeholders and prefetch are the only ways to trigger loading of more data in PagingData, so either placeholders must be enabled, or prefetch distance must be > 0.");
        throw null;
    }
}
