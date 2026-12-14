package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kp5 extends x26 implements o82 {
    public boolean k;
    public final /* synthetic */ String l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ String o;
    public final /* synthetic */ String p;
    public final /* synthetic */ av5 q;
    public final /* synthetic */ up5 r;
    public final /* synthetic */ ku3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp5(String str, String str2, String str3, String str4, String str5, av5 av5Var, up5 up5Var, ku3 ku3Var, g11 g11Var) {
        super(2, g11Var);
        this.l = str;
        this.m = str2;
        this.n = str3;
        this.o = str4;
        this.p = str5;
        this.q = av5Var;
        this.r = up5Var;
        this.s = ku3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new kp5(this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((kp5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z = this.k;
        nm6 nm6Var = nm6.a;
        if (!z) {
            et2.M(obj);
            po5 po5Var = ((mp5) this.s.getValue()).f;
            int i = po5Var == null ? -1 : jp5.a[po5Var.ordinal()];
            if (i != -1) {
                if (i == 1) {
                    str = this.l;
                } else if (i == 2) {
                    str = this.m;
                } else if (i == 3) {
                    str = this.n;
                } else if (i == 4) {
                    str = this.o;
                } else {
                    if (i != 5) {
                        lw.q();
                        return null;
                    }
                    str = this.p;
                }
                this.k = true;
                Object objB = av5.b(this.q, str, this);
                e31 e31Var = e31.k;
                if (objB == e31Var) {
                    return e31Var;
                }
            }
            return nm6Var;
        }
        if (!z) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        xy5 xy5Var = this.r.m;
        xy5Var.j(null, lp5.a((lp5) xy5Var.getValue(), null, false, false, null, 7));
        return nm6Var;
    }
}
