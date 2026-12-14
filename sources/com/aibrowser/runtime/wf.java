package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wf implements rc2 {
    public final sd a;
    public final Object b = new Object();
    public boolean c;
    public final uf d;

    public wf(sd sdVar) {
        this.a = sdVar;
        uf ufVar = new uf();
        this.d = ufVar;
        if (sdVar.isAttachedToWindow()) {
            Context context = sdVar.getContext();
            if (!this.c) {
                context.getApplicationContext().registerComponentCallbacks(ufVar);
                this.c = true;
            }
        }
        sdVar.addOnAttachStateChangeListener(new vf(this, (byte) 0));
    }

    @Override // com.aibrowser.runtime.rc2
    public final void a(sc2 sc2Var) {
        synchronized (this.b) {
            if (!sc2Var.s) {
                sc2Var.s = true;
                sc2Var.b();
            }
        }
    }

    @Override // com.aibrowser.runtime.rc2
    public final sc2 b() {
        sc2 sc2Var;
        synchronized (this.b) {
            this.a.getUniqueDrawingId();
            sc2Var = new sc2(new xc2());
        }
        return sc2Var;
    }
}
