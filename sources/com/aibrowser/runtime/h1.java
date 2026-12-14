package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h1 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Collection l;

    public /* synthetic */ h1(Collection collection, byte b) {
        this.k = b;
        this.l = collection;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean zContains;
        byte b = this.k;
        Collection<?> collection = this.l;
        switch (b) {
            case 0:
                zContains = collection.contains(obj);
                break;
            case 1:
                zContains = collection.contains(obj);
                break;
            default:
                zContains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
