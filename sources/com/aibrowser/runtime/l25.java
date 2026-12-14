package com.aibrowser.runtime;

import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l25 extends n25 {
    public final Class a;

    public l25(Class cls) {
        this.a = cls;
    }

    @Override // com.aibrowser.runtime.n25
    public final Type b() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        return lq1.k;
    }
}
