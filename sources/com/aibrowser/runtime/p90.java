package com.aibrowser.runtime;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/p90;", "Lcom/aibrowser/runtime/gs6;", "tabs"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class p90 extends gs6 {
    public final cp b;

    public p90(Context context, eh0 eh0Var) {
        this.b = new cp(context, eh0Var);
    }

    @Override // com.aibrowser.runtime.gs6
    public final void d() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b.d;
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((uk) it.next()).d();
        }
        linkedHashMap.clear();
    }
}
