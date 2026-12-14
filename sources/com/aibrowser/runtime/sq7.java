package com.aibrowser.runtime;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sq7 extends PhantomReference {
    public final Set a;

    public /* synthetic */ sq7(sq0 sq0Var, ReferenceQueue referenceQueue, Set set, ia iaVar) {
        super(sq0Var, referenceQueue);
        this.a = set;
    }
}
