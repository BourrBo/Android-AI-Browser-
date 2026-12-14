package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eb2 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k82 l;

    public /* synthetic */ eb2(k82 k82Var, byte b) {
        this.k = b;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        boolean z = false;
        nm6 nm6Var = nm6.a;
        k82 k82Var = this.l;
        switch (b) {
            case 0:
                dh6 dh6Var = (dh6) obj;
                if (dh6Var instanceof db2) {
                    return Boolean.valueOf(((Boolean) k82Var.A(((db2) dh6Var).y)).booleanValue());
                }
                lw.r("Node is not a GestureNode instance");
                return null;
            case 1:
                ya3 ya3Var = (ya3) obj;
                ya3Var.getClass();
                List list = xf2.a;
                wf2 wf2Var = wf2.r;
                ya3Var.N(list.size(), new p8(list, (byte) 8), new p8(list, (byte) 9, z), new mv0(802480018, true, new ij4(list, k82Var, (byte) 1)));
                return nm6Var;
            case 2:
                ab5 ab5Var = (ab5) obj;
                ab5Var.getClass();
                k82Var.A(new z30(ab5Var, (byte) 0));
                return nm6Var;
            default:
                String str = (String) obj;
                str.getClass();
                k82Var.A(kg5.r.a(str, null));
                return nm6Var;
        }
    }
}
