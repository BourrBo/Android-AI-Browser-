package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cz5 implements bz5 {
    public final ky k = new ky(0);

    public final boolean d(int i) {
        return (this.k.get() & i) != 0;
    }

    public final void f(int i) {
        ky kyVar;
        int i2;
        do {
            kyVar = this.k;
            i2 = kyVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!kyVar.compareAndSet(i2, i2 | i));
    }
}
