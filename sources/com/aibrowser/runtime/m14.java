package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m14 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ m14(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.l = i;
        this.o = obj3;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        Object obj = this.o;
        int i = this.l;
        Object obj2 = this.n;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                return "Can not interpret the string '" + ((String) obj3) + "' as " + ((j14) ((n14) obj2).a.get(i)).b + ": " + ((k14) obj).d();
            default:
                return "Expected " + ((g06) obj3).b + " but got " + ((CharSequence) obj2).subSequence(i, ((k15) obj).k).toString();
        }
    }
}
