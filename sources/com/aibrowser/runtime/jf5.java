package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jf5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ kf5 l;

    public /* synthetic */ jf5(kf5 kf5Var, byte b) {
        this.k = b;
        this.l = kf5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        kf5 kf5Var = this.l;
        hq0 hq0Var = (hq0) obj;
        switch (b) {
            case 0:
                hq0Var.getClass();
                hq0Var.a("type", e06.b);
                hq0Var.a("value", hq2.k("kotlinx.serialization.Sealed<" + kf5Var.a.C() + '>', rn5.b, new nn5[0], new jf5(kf5Var, (byte) 1)));
                hq0Var.b = lq1.k;
                break;
            default:
                hq0Var.getClass();
                for (Map.Entry entry : kf5Var.d.entrySet()) {
                    hq0Var.a((String) entry.getKey(), ((zz2) entry.getValue()).d());
                }
                break;
        }
        return nm6Var;
    }
}
