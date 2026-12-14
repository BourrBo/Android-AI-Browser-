package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sk5 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    public /* synthetic */ sk5(Object obj, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        int i = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                return Integer.valueOf(((jk5) obj).f.b.d(i));
            default:
                ((d86) obj).k1(i);
                return Boolean.TRUE;
        }
    }
}
