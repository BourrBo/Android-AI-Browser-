package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wz1 extends au3 {
    public static final wz1 r = new wz1(l23.class, "flags", "getFlags$org_jetbrains_kotlin_kotlin_metadata()I", 0);

    @Override // com.aibrowser.runtime.au3, com.aibrowser.runtime.iz2
    public final void G(Object obj, Object obj2) {
        ((l23) obj).a = ((Number) obj2).intValue();
    }

    @Override // com.aibrowser.runtime.au3, com.aibrowser.runtime.xz2
    public final Object get(Object obj) {
        return Integer.valueOf(((l23) obj).a);
    }
}
