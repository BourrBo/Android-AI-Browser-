package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/cg2;", "Lcom/aibrowser/runtime/gs6;", "home"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class cg2 extends gs6 {
    public final ac5 b;
    public final gm2 c;
    public final mz4 d;
    public final mz4 e;
    public final mz4 f;
    public final mz4 g;

    public cg2(ac5 ac5Var, g71 g71Var, gm2 gm2Var, hs1 hs1Var) {
        ac5Var.getClass();
        g71Var.getClass();
        hs1Var.getClass();
        this.b = ac5Var;
        this.c = gm2Var;
        mz4 mz4VarB = ac5Var.b("privacy_notice_visible", Boolean.TRUE);
        mz4 mz4VarB2 = ac5Var.b("home_address", "");
        this.d = mz4VarB2;
        b71 b71Var = g71Var.e;
        nr0 nr0VarD = b91.D(this);
        hq3 hq3Var = qq5.a;
        kg5 kg5Var = kg5.r;
        mz4 mz4VarI0 = qp2.i0(b71Var, nr0VarD, hq3Var, kg5Var);
        this.e = mz4VarI0;
        mz4 mz4VarI1 = qp2.i0(g71Var.f, b91.D(this), hq3Var, null);
        this.f = mz4VarI1;
        this.g = qp2.i0(rl3.v(mz4VarB2, mz4VarB, mz4VarI0, mz4VarI1, hs1Var.e, new bg2(null)), b91.D(this), new qy5(5000L, Long.MAX_VALUE), new zf2("", true, kg5Var, null, true, true, true));
    }

    public final aa0 e(String str) {
        str.getClass();
        if (zs8.I0(str)) {
            qp2.U(b91.D(this), null, null, new ag2(this, str, null, (byte) 0), 3);
        }
        return zs8.S0(str, (kg5) this.e.k.getValue(), (String) this.f.k.getValue());
    }
}
