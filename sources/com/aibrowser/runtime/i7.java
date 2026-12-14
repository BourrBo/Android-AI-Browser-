package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i7 extends x26 implements o82 {
    public String k;
    public zh2 l;
    public boolean m;
    public final /* synthetic */ String n;
    public final /* synthetic */ String o;
    public final /* synthetic */ int p;
    public final /* synthetic */ mf5 q;
    public final /* synthetic */ String r;
    public final /* synthetic */ ob5 s;
    public final /* synthetic */ u95 t;
    public final /* synthetic */ ji5 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(String str, String str2, int i, mf5 mf5Var, String str3, ob5 ob5Var, u95 u95Var, ji5 ji5Var, g11 g11Var) {
        super(2, g11Var);
        this.n = str;
        this.o = str2;
        this.p = i;
        this.q = mf5Var;
        this.r = str3;
        this.s = ob5Var;
        this.t = u95Var;
        this.u = ji5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new i7(this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((i7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws IOException {
        int i;
        zh2 zh2VarB;
        String str;
        boolean z = this.m;
        if (!z) {
            et2.M(obj);
            kg5.n.getClass();
            String strH = wz7.h(this.n);
            if (strH == null) {
                lw.n("Required value was null.");
                return null;
            }
            String str2 = this.o;
            if (j06.o0(str2) || (i = this.p) <= 0) {
                lw.n("Failed requirement.");
                return null;
            }
            String strConcat = strH.concat("/search");
            yh2 yh2Var = new yh2();
            yh2Var.d(null, strConcat);
            yh2 yh2VarG = yh2Var.b().g();
            yh2VarG.a("q", str2);
            yh2VarG.a("format", "json");
            yh2VarG.a("pageno", String.valueOf(i));
            yh2VarG.a("categories", this.q.k);
            yh2VarG.a("language", j06.J0(32, this.r));
            yh2VarG.a("safesearch", this.s.k);
            String str3 = this.u.k;
            if (str3 != null) {
                yh2VarG.a("time_range", str3);
            }
            zh2VarB = yh2VarG.b();
            rr rrVar = new rr((byte) 6);
            rrVar.l = zh2VarB;
            rrVar.g("Accept", "application/json");
            rrVar.e();
            t45 t45Var = new t45(rrVar);
            oz5 oz5Var = (oz5) this.t.l;
            this.k = strH;
            this.l = zh2VarB;
            this.m = true;
            Object objZ = oz5Var.z(strH, t45Var, this);
            e31 e31Var = e31.k;
            if (objZ == e31Var) {
                return e31Var;
            }
            obj = objZ;
            str = strH;
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zh2VarB = this.l;
            str = this.k;
            et2.M(obj);
        }
        t55 t55VarE = ((sz4) obj).e();
        try {
            if (!u95.V(t55VarE.k.a, zh2VarB)) {
                throw new IOException("Private search redirected to another origin.");
            }
            if (!t55VarE.A) {
                throw new IOException("Private search returned HTTP " + t55VarE.n + ".");
            }
            v55 v55Var = t55VarE.q;
            if (v55Var.a() > 2097152) {
                throw new IOException("Search response is too large.");
            }
            n7 n7VarB = m7.a.b(u95.W(v55Var, 2097152L), str);
            t55VarE.close();
            return n7VarB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(t55VarE, th);
                throw th2;
            }
        }
    }
}
