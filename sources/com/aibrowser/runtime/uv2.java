package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uv2 extends au3 {
    public static final uv2 r = new uv2(vv2.class, "jvmFlags", "getJvmFlags(Lkotlin/metadata/KmProperty;)I", 1);

    @Override // com.aibrowser.runtime.au3, com.aibrowser.runtime.iz2
    public final void G(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        yz2[] yz2VarArr = vv2.a;
        an8.d((l23) obj).a = iIntValue;
    }

    @Override // com.aibrowser.runtime.au3, com.aibrowser.runtime.xz2
    public final Object get(Object obj) {
        yz2[] yz2VarArr = vv2.a;
        return Integer.valueOf(an8.d((l23) obj).a);
    }
}
