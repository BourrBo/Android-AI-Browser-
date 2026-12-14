package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vt0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ yt0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vt0(yt0 yt0Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = yt0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        yt0 yt0Var = this.m;
        switch (b) {
            case 0:
                return new vt0(yt0Var, g11Var, (byte) 0);
            default:
                return new vt0(yt0Var, g11Var, (byte) 1);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((vt0) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Exception {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        yt0 yt0Var = this.m;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                gq2 gq2VarF = ((x75) yt0Var.e).f();
                String[] strArr = (String[]) yt0Var.b;
                v12 v12VarA = gq2VarF.a((String[]) Arrays.copyOf(strArr, strArr.length), false);
                lg lgVar = new lg(yt0Var, (byte) 7);
                this.l = true;
                return v12VarA.f0(lgVar, this) == e31Var ? e31Var : nm6Var;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    gq2 gq2VarF2 = ((x75) yt0Var.e).f();
                    String[] strArr2 = (String[]) yt0Var.b;
                    String[] strArr3 = (String[]) Arrays.copyOf(strArr2, strArr2.length);
                    this.l = true;
                    hw2.y(gq2VarF2.a);
                    obj = gq2VarF2.b.c(strArr3, gq2VarF2.f, gq2VarF2.g, this);
                    if (obj == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    return nm6Var;
                }
                ((q50) yt0Var.c).b();
                return nm6Var;
        }
    }
}
