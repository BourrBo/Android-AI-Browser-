package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 extends kt2 implements g11, d31 {
    public final u21 n;

    public m0(u21 u21Var, boolean z) {
        super(z);
        O((bt2) u21Var.b0(lr0.G));
        this.n = u21Var.T(this);
    }

    @Override // com.aibrowser.runtime.kt2
    public final void N(lu0 lu0Var) {
        be8.a(this.n, lu0Var);
    }

    @Override // com.aibrowser.runtime.kt2
    public String Y() {
        return super.Y();
    }

    @Override // com.aibrowser.runtime.kt2
    public final void c0(Object obj) {
        if (!(obj instanceof ku0)) {
            k0(obj);
        } else {
            ku0 ku0Var = (ku0) obj;
            j0(ku0Var.a, mx.a.getIntVolatile(ku0Var, ku0.b) == 1);
        }
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return this.n;
    }

    public final void l0(g31 g31Var, m0 m0Var, o82 o82Var) {
        Object objInvoke;
        int iOrdinal = g31Var.ordinal();
        nm6 nm6Var = nm6.a;
        if (iOrdinal == 0) {
            try {
                he.g0(vp2.n(vp2.g(m0Var, this, o82Var)), nm6Var);
                return;
            } catch (Throwable th) {
                th = th;
                if (th instanceof ni1) {
                    th = ((ni1) th).k;
                }
                resumeWith(new a65(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                o82Var.getClass();
                vp2.n(vp2.g(m0Var, this, o82Var)).resumeWith(nm6Var);
                return;
            }
            if (iOrdinal != 3) {
                lw.q();
                return;
            }
            try {
                u21 u21Var = this.n;
                Object objQ = y75.Q(u21Var, null);
                try {
                    if (o82Var instanceof s10) {
                        pj6.S(2, o82Var);
                        objInvoke = o82Var.invoke(m0Var, this);
                    } else {
                        objInvoke = vp2.C(o82Var, m0Var, this);
                    }
                    y75.K(u21Var, objQ);
                    if (objInvoke != e31.k) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th2) {
                    y75.K(u21Var, objQ);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                if (th instanceof ni1) {
                    th = ((ni1) th).k;
                }
                resumeWith(new a65(th));
            }
        }
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) {
        Throwable thA = b65.a(obj);
        if (thA != null) {
            obj = new ku0(thA, false);
        }
        Object objW = W(obj);
        if (objW == t60.z) {
            return;
        }
        o(objW);
    }

    @Override // com.aibrowser.runtime.d31
    public final u21 w() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.kt2
    public final String y() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void k0(Object obj) {
    }

    public void j0(Throwable th, boolean z) {
    }
}
