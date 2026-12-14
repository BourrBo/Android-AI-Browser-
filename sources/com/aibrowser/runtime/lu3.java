package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lu3 extends g83 {
    public final hi4 b;
    public final hi4 c;

    public lu3(Object obj) {
        super((byte) 3);
        this.b = ip2.A(obj);
        this.c = ip2.A(obj);
    }

    @Override // com.aibrowser.runtime.g83
    public final Object g() {
        return this.b.getValue();
    }

    @Override // com.aibrowser.runtime.g83
    public final Object k() {
        return this.c.getValue();
    }

    @Override // com.aibrowser.runtime.g83
    public final void r(Object obj) {
        this.b.setValue(obj);
    }
}
