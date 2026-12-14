package com.aibrowser.runtime;

import java.io.IOException;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l21 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l21(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                l21 l21Var = new l21((fp4) obj4, (i76) obj3, (y96) obj2, g11Var, (byte) 0);
                l21Var.l = obj;
                return l21Var;
            default:
                l21 l21Var2 = new l21((String) obj4, (LinkedHashSet) obj3, (String) obj2, g11Var, (byte) 1);
                l21Var2.l = obj;
                return l21Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws IOException {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                ((l21) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                break;
            default:
                ((l21) create((yt3) obj, (g11) obj2)).invokeSuspend(nm6Var);
                break;
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws IOException {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                et2.M(obj);
                d31 d31Var = (d31) this.l;
                fp4 fp4Var = (fp4) obj4;
                k21 k21Var = new k21(fp4Var, (i76) obj3, null, (byte) 0);
                g31 g31Var = g31.n;
                qp2.U(d31Var, null, g31Var, k21Var, 1);
                qp2.U(d31Var, null, g31Var, new w(fp4Var, (y96) obj2, null, (byte) 27), 1);
                break;
            default:
                yt3 yt3Var = (yt3) this.l;
                et2.M(obj);
                yt3Var.e(g71.j, (String) obj4);
                Boolean bool = Boolean.TRUE;
                yt3Var.e(g71.k, bool);
                yt3Var.e(g71.l, is0.L0(is0.c1((LinkedHashSet) obj3), ",", null, null, null, 62));
                yt3Var.e(g71.m, bool);
                yt3Var.e(g71.n, (String) obj2);
                yt3Var.e(g71.i, "ai_browser");
                break;
        }
        return nm6Var;
    }
}
