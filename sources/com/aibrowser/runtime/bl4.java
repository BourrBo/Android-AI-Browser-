package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bl4 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ di4 l;

    public /* synthetic */ bl4(di4 di4Var, byte b) {
        this.k = b;
        this.l = di4Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        di4 di4Var = this.l;
        switch (b) {
            case 0:
                float fG = di4Var.g() - 0.25f;
                if (fG < 0.75f) {
                    fG = 0.75f;
                }
                di4Var.h(fG);
                break;
            case 1:
                float fG2 = di4Var.g() + 0.25f;
                if (fG2 > 2.5f) {
                    fG2 = 2.5f;
                }
                di4Var.h(fG2);
                break;
            case 2:
                float fG3 = di4Var.g() - 2.0f;
                if (fG3 < 14.0f) {
                    fG3 = 14.0f;
                }
                di4Var.h(fG3);
                break;
            default:
                float fG4 = di4Var.g() + 2.0f;
                if (fG4 > 32.0f) {
                    fG4 = 32.0f;
                }
                di4Var.h(fG4);
                break;
        }
        return nm6Var;
    }
}
