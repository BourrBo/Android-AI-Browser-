package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ll3 extends a1 {
    public final /* synthetic */ nl3 k;

    public ll3(nl3 nl3Var) {
        this.k = nl3Var;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.k.a.groupCount() + 1;
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        String strGroup = this.k.a.group(i);
        return strGroup == null ? "" : strGroup;
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
