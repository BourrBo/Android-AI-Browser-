package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ck3 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ MainActivity l;

    public /* synthetic */ ck3(MainActivity mainActivity, byte b) {
        this.k = b;
        this.l = mainActivity;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        MainActivity mainActivity = this.l;
        byte b2 = 1;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = MainActivity.Z;
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    rx4 rx4VarA = h84.a.a(mainActivity.r());
                    zn1 zn1Var = h84.b;
                    l84 l84Var = mainActivity.R;
                    if (l84Var == null) {
                        qp2.m0("ownedActivityResults");
                        throw null;
                    }
                    b91.g(new rx4[]{rx4VarA, zn1Var.a(l84Var)}, ds3.e0(1724066183, new ck3(mainActivity, b2), z92Var), z92Var, 48);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = MainActivity.Z;
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    tv tvVarS = mainActivity.s();
                    ga0 ga0Var = mainActivity.W;
                    String str = (String) mainActivity.T.getValue();
                    boolean zH = z92Var2.h(mainActivity);
                    Object objK = z92Var2.K();
                    if (zH || objK == dx0.a) {
                        objK = new dk3(mainActivity, (byte) 1);
                        z92Var2.g0(objK);
                    }
                    pj6.F(tvVarS, ga0Var, str, (z72) objK, z92Var2, 8);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
        }
    }
}
