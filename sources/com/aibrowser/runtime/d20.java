package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d20 implements cs0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.cs0
    public final int a(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((Character) ((ku3) obj).getValue()).charValue();
            default:
                hj5 hj5Var = (hj5) obj;
                return i == ((ei4) hj5Var.b.o).g() ? i2 : ((Character) hj5Var.a.a()).charValue();
        }
    }
}
