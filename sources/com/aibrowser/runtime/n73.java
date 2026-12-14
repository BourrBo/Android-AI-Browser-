package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n73 extends wu4 {
    public final /* synthetic */ byte r = 1;

    public n73(di3 di3Var) {
        super(di3Var, b91.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
    }

    @Override // com.aibrowser.runtime.vz2
    public final Object get() {
        byte b = this.r;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((uy5) obj).getValue();
            default:
                return obj.getClass().getSimpleName();
        }
    }

    public /* synthetic */ n73(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
