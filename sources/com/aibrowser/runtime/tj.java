package com.aibrowser.runtime;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tj implements s21 {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;

    public tj(tj tjVar) {
        this.k = (byte) 2;
        this.l = tjVar;
        this.m = new i53();
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        switch (this.k) {
            case 0:
                break;
            case 1:
                break;
        }
        return t60.H(this, t21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        switch (this.k) {
            case 0:
                break;
            case 1:
                break;
        }
        return o82Var.invoke(obj, this);
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 T(u21 u21Var) {
        switch (this.k) {
            case 0:
                break;
            case 1:
                break;
        }
        return t60.L(this, u21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        switch (this.k) {
            case 0:
                break;
            case 1:
                break;
        }
        return t60.z(this, t21Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final Object c(g11 g11Var, k82 k82Var) {
        mk4 mk4Var;
        boolean z;
        Object objP;
        byte b = 0;
        switch (this.k) {
            case 0:
                qj qjVar = (qj) this.m;
                jl0 jl0Var = new jl0(1, vp2.n(g11Var));
                jl0Var.t();
                sj sjVar = new sj(jl0Var, this, k82Var);
                if (qp2.o(qjVar.m, (Choreographer) this.l)) {
                    synchronized (qjVar.o) {
                        qjVar.q.add(sjVar);
                        if (!qjVar.t) {
                            qjVar.t = true;
                            qjVar.m.postFrameCallback(qjVar.u);
                        }
                        break;
                    }
                    jl0Var.v(new rj(qjVar, sjVar, b));
                } else {
                    ((Choreographer) this.l).postFrameCallback(sjVar);
                    jl0Var.v(new a2(this, sjVar, (byte) 3));
                }
                return jl0Var.p();
            case 1:
                jl0 jl0Var2 = new jl0(1, vp2.n(g11Var));
                jl0Var2.t();
                s00 s00Var = (s00) this.m;
                e80 e80Var = new e80();
                e80Var.a = jl0Var2;
                e80Var.b = k82Var;
                jl0Var2.v(new f80(s00Var.d(e80Var, (t05) this.l), b));
                return jl0Var2.p();
            default:
                if (g11Var instanceof mk4) {
                    mk4Var = (mk4) g11Var;
                    int i = mk4Var.n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        mk4Var.n = i - Integer.MIN_VALUE;
                    } else {
                        mk4Var = new mk4(this, g11Var);
                    }
                } else {
                    mk4Var = new mk4(this, g11Var);
                }
                Object obj = mk4Var.l;
                e31 e31Var = e31.k;
                int i2 = mk4Var.n;
                if (i2 == 0) {
                    et2.M(obj);
                    i53 i53Var = (i53) this.m;
                    mk4Var.k = k82Var;
                    mk4Var.n = 1;
                    synchronized (i53Var.b) {
                        z = i53Var.a;
                    }
                    if (z) {
                        objP = nm6.a;
                    } else {
                        jl0 jl0Var3 = new jl0(1, vp2.n(mk4Var));
                        jl0Var3.t();
                        synchronized (i53Var.b) {
                            ((ArrayList) i53Var.c).add(jl0Var3);
                        }
                        jl0Var3.v(new a2(i53Var, jl0Var3, (byte) 7));
                        objP = jl0Var3.p();
                        if (objP != e31Var) {
                            objP = nm6.a;
                        }
                    }
                    if (objP != e31Var) {
                    }
                    return e31Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k82Var = mk4Var.k;
                et2.M(obj);
                tj tjVar = (tj) this.l;
                mk4Var.k = null;
                mk4Var.n = 2;
                Object objC = tjVar.c(mk4Var, k82Var);
                if (objC != e31Var) {
                    return objC;
                }
                return e31Var;
        }
    }

    @Override // com.aibrowser.runtime.s21
    public t21 getKey() {
        return hq3.o;
    }

    public tj(Choreographer choreographer, qj qjVar) {
        this.k = (byte) 0;
        this.l = choreographer;
        this.m = qjVar;
    }

    public tj(t05 t05Var) {
        this.k = (byte) 1;
        this.l = t05Var;
        this.m = new s00();
    }
}
