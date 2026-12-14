package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a53 implements y82, Serializable {
    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    public a53(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.y82
    public final int getArity() {
        return this.k;
    }

    public final String toString() {
        String strJ = f35.a.j(this);
        strJ.getClass();
        return strJ;
    }
}
