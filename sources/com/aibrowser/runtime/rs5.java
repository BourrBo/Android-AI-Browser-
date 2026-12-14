package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rs5 extends g83 {
    public Object b;
    public Object c;
    public eu3 d;
    public eu3 e;
    public dn5 f;
    public final b6 g;
    public final c44 h;

    public rs5() {
        super((byte) 2);
        this.g = new b6(this, (byte) 26);
        i0 i0Var = new i0(this, (byte) 12);
        sv5.b(sv5.a);
        synchronized (sv5.c) {
            sv5.h = is0.U0(sv5.h, i0Var);
        }
        this.h = new c44(i0Var);
    }

    @Override // com.aibrowser.runtime.g83
    public final void a(dn5 dn5Var) {
        this.c = null;
        this.e = null;
    }

    @Override // com.aibrowser.runtime.g83
    public final void b() {
        synchronized (this.a) {
            try {
                this.b = this.c;
                if (this.e == null) {
                    this.d = null;
                } else {
                    eu3 eu3Var = this.d;
                    if (eu3Var == null) {
                        eu3 eu3Var2 = hd5.a;
                        eu3Var = new eu3();
                        this.d = eu3Var;
                    }
                    this.d = this.e;
                    this.e = eu3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final void d() {
        this.h.a();
        this.c = null;
        this.e = null;
        synchronized (this.a) {
            this.f = null;
            this.b = null;
            this.d = null;
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final k82 p(dn5 dn5Var) {
        dn5 dn5Var2 = this.f;
        if (dn5Var2 != null && !dn5Var2.equals(dn5Var)) {
            ur4.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.f = dn5Var;
        return this.g;
    }

    @Override // com.aibrowser.runtime.g83
    public final void q(en0 en0Var) {
        this.f = null;
        this.c = null;
        this.e = null;
        b();
    }
}
