package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kq3 implements hc1 {
    public e11 l;
    public int m;
    public kq3 o;
    public kq3 p;
    public e24 q;
    public qz3 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public bl w;
    public boolean x;
    public kq3 k = this;
    public int n = -1;

    public final d31 S0() {
        e11 e11Var = this.l;
        if (e11Var != null) {
            return e11Var;
        }
        e11 e11VarJ = qp2.j(((sd) t60.R(this)).getCoroutineContext().T(new dt2((bt2) ((sd) t60.R(this)).getCoroutineContext().b0(lr0.G))));
        this.l = e11VarJ;
        return e11VarJ;
    }

    public boolean T0() {
        return !(this instanceof j10);
    }

    public void U0() {
        if (this.x) {
            rl2.b("node attached multiple times");
        }
        if (this.r == null) {
            rl2.b("attach invoked on a node without a coordinator");
        }
        this.x = true;
        this.u = true;
    }

    public void V0() {
        if (!this.x) {
            rl2.b("Cannot detach a node that is not attached");
        }
        if (this.u) {
            rl2.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.v) {
            rl2.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.x = false;
        e11 e11Var = this.l;
        if (e11Var != null) {
            qp2.u(e11Var, new rq3("The Modifier.Node was detached", (byte) 1));
            this.l = null;
        }
    }

    public void Z0() {
        if (!this.x) {
            rl2.b("reset() called on an unattached node");
        }
        Y0();
    }

    public void a1() {
        if (!this.x) {
            rl2.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.u) {
            rl2.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.u = false;
        W0();
        this.v = true;
    }

    public void b1() {
        if (!this.x) {
            rl2.b("node detached multiple times");
        }
        if (this.r == null) {
            rl2.b("detach invoked on a node without a coordinator");
        }
        if (!this.v) {
            rl2.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.v = false;
        bl blVar = this.w;
        if (blVar != null) {
            blVar.a();
        }
        X0();
    }

    public void c1(kq3 kq3Var) {
        this.k = kq3Var;
    }

    public void d1(qz3 qz3Var) {
        this.r = qz3Var;
    }

    public void W0() {
    }

    public void X0() {
    }

    public void Y0() {
    }
}
