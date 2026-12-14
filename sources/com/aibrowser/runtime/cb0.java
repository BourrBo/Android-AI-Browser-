package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cb0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ m46 l;

    public /* synthetic */ cb0(m46 m46Var, byte b) {
        this.k = b;
        this.l = m46Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        hj2 hj2VarB;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        m46 m46Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(1 & iIntValue, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    mb6.b(String.valueOf(m46Var.a.a.size()), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).m, z92Var, 0, 0, 131070);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    if (m46Var.d) {
                        hj2VarB = r98.b();
                    } else {
                        hj2VarB = p98.a;
                        if (hj2VarB == null) {
                            gj2 gj2Var = new gj2("Outlined.BookmarkBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i = dq6.a;
                            lw5 lw5Var = new lw5(ps0.b);
                            zv zvVar = new zv((byte) 2);
                            zvVar.i(17.0f, 3.0f);
                            zvVar.g(7.0f, 3.0f);
                            zvVar.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            zvVar.m(16.0f);
                            zvVar.h(7.0f, -3.0f);
                            zvVar.h(7.0f, 3.0f);
                            zvVar.g(19.0f, 5.0f);
                            zvVar.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                            zvVar.b();
                            zvVar.i(17.0f, 18.0f);
                            zvVar.h(-5.0f, -2.18f);
                            zvVar.g(7.0f, 18.0f);
                            zvVar.g(7.0f, 5.0f);
                            zvVar.f(10.0f);
                            zvVar.m(13.0f);
                            zvVar.b();
                            gj2.a(gj2Var, zvVar.a, lw5Var);
                            hj2VarB = gj2Var.b();
                            p98.a = hj2VarB;
                        }
                    }
                    li2.a(hj2VarB, ao2.B(m46Var.d ? R.string.browser_bookmarked : R.string.browser_bookmark, z92Var2), null, 0L, z92Var2, 0, 12);
                }
                break;
        }
        return nm6Var;
    }
}
