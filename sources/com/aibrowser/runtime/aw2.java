package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class aw2 implements z72 {
    public final /* synthetic */ byte k;
    public final cw2 l;

    public /* synthetic */ aw2(cw2 cw2Var, byte b) {
        this.k = b;
        this.l = cw2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        cw2 cw2Var = this.l;
        switch (b) {
            case 0:
                List listV = qp2.V(tn.a(cw2Var.k.n, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                return listV.isEmpty() ? pm8.m : new yn(listV, (byte) 0);
            default:
                return cw2Var.k.n.e();
        }
    }
}
