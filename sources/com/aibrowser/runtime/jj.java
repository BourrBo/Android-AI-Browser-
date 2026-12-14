package com.aibrowser.runtime;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jj extends x26 implements o82 {
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ hu3 m;
    public final /* synthetic */ bg6 n;
    public final /* synthetic */ rb6 o;
    public final /* synthetic */ eh0 p;
    public final /* synthetic */ lh q;
    public final /* synthetic */ rj2 r;
    public final /* synthetic */ k82 s;
    public final /* synthetic */ z72 t;
    public final /* synthetic */ as6 u;
    public final /* synthetic */ k82 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(hu3 hu3Var, bg6 bg6Var, rb6 rb6Var, eh0 eh0Var, lh lhVar, rj2 rj2Var, k82 k82Var, z72 z72Var, as6 as6Var, k82 k82Var2, g11 g11Var) {
        super(2, g11Var);
        this.m = hu3Var;
        this.n = bg6Var;
        this.o = rb6Var;
        this.p = eh0Var;
        this.q = lhVar;
        this.r = rj2Var;
        this.s = k82Var;
        this.t = z72Var;
        this.u = as6Var;
        this.v = k82Var2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        jj jjVar = new jj(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, g11Var);
        jjVar.l = obj;
        return jjVar;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        ((jj) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
        return e31.k;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (z) {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
            bv1.t();
            return null;
        }
        et2.M(obj);
        d31 d31Var = (d31) this.l;
        bg6 bg6Var = this.n;
        eh0 eh0Var = this.p;
        qp2.U(d31Var, null, g31.n, new w(bg6Var, eh0Var, null, (byte) 10), 1);
        hu3 hu3Var = this.m;
        if (hu3Var != null) {
            qp2.U(d31Var, null, null, new mg(hu3Var, eh0Var, null, (byte) 1), 3);
        }
        final b41 b41Var = new b41(bg6Var, this.o, eh0Var, d31Var);
        final bg6 bg6Var2 = this.n;
        final rj2 rj2Var = this.r;
        final eh0 eh0Var2 = this.p;
        final k82 k82Var = this.s;
        final rb6 rb6Var = this.o;
        final z72 z72Var = this.t;
        final as6 as6Var = this.u;
        final k82 k82Var2 = this.v;
        jo4 jo4Var = new jo4() { // from class: com.aibrowser.runtime.gj
            @Override // com.aibrowser.runtime.jo4
            public final InputConnection a(EditorInfo editorInfo) {
                m40 m40Var = new m40();
                bg6 bg6Var3 = bg6Var2;
                m40Var.b = bg6Var3;
                m40Var.d = new nu3(0, new k82[16]);
                ij ijVar = new ij(m40Var, bg6Var3, eh0Var2, k82Var, b41Var, rb6Var, z72Var, as6Var, k82Var2);
                vg8.a(editorInfo, bg6Var3.d(), bg6Var3.d().n, rj2Var);
                return new fz5(ijVar, editorInfo);
            }
        };
        this.k = true;
        this.q.a(jo4Var, this);
        return e31.k;
    }
}
