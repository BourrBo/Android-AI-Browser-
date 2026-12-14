package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hm0 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ cw5 l;

    public /* synthetic */ hm0(cw5 cw5Var, byte b) {
        this.k = b;
        this.l = cw5Var;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        cw5 cw5Var = this.l;
        switch (b) {
            case 0:
                mo2 mo2Var = (mo2) obj;
                if (mo2Var instanceof rg2) {
                    cw5Var.add(mo2Var);
                } else if (mo2Var instanceof sg2) {
                    cw5Var.remove(((sg2) mo2Var).a);
                } else if (mo2Var instanceof c32) {
                    cw5Var.add(mo2Var);
                } else if (mo2Var instanceof d32) {
                    cw5Var.remove(((d32) mo2Var).a);
                } else if (mo2Var instanceof at4) {
                    cw5Var.add(mo2Var);
                } else if (mo2Var instanceof bt4) {
                    cw5Var.remove(((bt4) mo2Var).a);
                } else if (mo2Var instanceof zs4) {
                    cw5Var.remove(((zs4) mo2Var).a);
                } else if (mo2Var instanceof lm1) {
                    cw5Var.add(mo2Var);
                } else if (mo2Var instanceof mm1) {
                    cw5Var.remove(((mm1) mo2Var).a);
                } else if (mo2Var instanceof km1) {
                    cw5Var.remove(((km1) mo2Var).a);
                }
                break;
            default:
                mo2 mo2Var2 = (mo2) obj;
                if (mo2Var2 instanceof rg2) {
                    cw5Var.add(mo2Var2);
                } else if (mo2Var2 instanceof sg2) {
                    cw5Var.remove(((sg2) mo2Var2).a);
                } else if (mo2Var2 instanceof c32) {
                    cw5Var.add(mo2Var2);
                } else if (mo2Var2 instanceof d32) {
                    cw5Var.remove(((d32) mo2Var2).a);
                } else if (mo2Var2 instanceof at4) {
                    cw5Var.add(mo2Var2);
                } else if (mo2Var2 instanceof bt4) {
                    cw5Var.remove(((bt4) mo2Var2).a);
                } else if (mo2Var2 instanceof zs4) {
                    cw5Var.remove(((zs4) mo2Var2).a);
                } else if (mo2Var2 instanceof lm1) {
                    cw5Var.add(mo2Var2);
                } else if (mo2Var2 instanceof mm1) {
                    cw5Var.remove(((mm1) mo2Var2).a);
                } else if (mo2Var2 instanceof km1) {
                    cw5Var.remove(((km1) mo2Var2).a);
                }
                break;
        }
        return nm6Var;
    }
}
