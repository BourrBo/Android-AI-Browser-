package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class os3 extends g83 {
    public final du3 b;
    public final ArrayList c;
    public final du3 d;
    public final c44 e;

    public os3() {
        super((byte) 2);
        this.b = ao2.m();
        this.c = new ArrayList();
        this.d = new du3();
        ik3 ik3Var = new ik3(this, (byte) 27);
        sv5.b(sv5.a);
        synchronized (sv5.c) {
            sv5.h = is0.U0(sv5.h, ik3Var);
        }
        this.e = new c44(ik3Var);
    }

    @Override // com.aibrowser.runtime.g83
    public final void a(dn5 dn5Var) {
        this.c.add(new ms3(dn5Var));
    }

    @Override // com.aibrowser.runtime.g83
    public final void b() {
        synchronized (this.a) {
            try {
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ns3 ns3Var = (ns3) arrayList.get(i);
                    if (ns3Var instanceof ls3) {
                        ao2.i(this.b, ((ls3) ns3Var).a, ((ls3) ns3Var).b);
                    } else {
                        if (!(ns3Var instanceof ms3)) {
                            throw new lu0();
                        }
                        ao2.z(this.b, ((ms3) ns3Var).a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.clear();
    }

    @Override // com.aibrowser.runtime.g83
    public final void d() {
        this.e.a();
        this.c.clear();
        this.d.a();
        synchronized (this.a) {
            this.b.a();
        }
    }

    @Override // com.aibrowser.runtime.g83
    public final k82 p(dn5 dn5Var) {
        du3 du3Var = this.d;
        k82 gl1Var = (k82) du3Var.g(dn5Var);
        if (gl1Var == null) {
            gl1Var = new gl1(this, dn5Var, (byte) 10);
            int iF = du3Var.f(dn5Var);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = du3Var.c;
            Object obj = objArr[iF];
            du3Var.b[iF] = dn5Var;
            objArr[iF] = gl1Var;
        }
        return gl1Var;
    }

    @Override // com.aibrowser.runtime.g83
    public final void q(en0 en0Var) {
        this.d.l(en0Var);
        a(en0Var);
        b();
    }

    public final void w(dn5 dn5Var, Object obj) {
        this.c.add(new ls3(dn5Var, obj));
    }
}
