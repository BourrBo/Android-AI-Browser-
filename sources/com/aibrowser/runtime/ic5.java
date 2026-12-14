package com.aibrowser.runtime;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ic5 {
    public final jc5 a;
    public final ai b;
    public final wz7 c = new wz7((byte) 20);
    public final du3 d;
    public boolean e;
    public Bundle f;
    public boolean g;
    public boolean h;

    public ic5(jc5 jc5Var, ai aiVar) {
        this.a = jc5Var;
        this.b = aiVar;
        long[] jArr = gd5.a;
        this.d = new du3();
        this.h = true;
    }

    public final void a() {
        jc5 jc5Var = this.a;
        if (jc5Var.m().i != cd3.l) {
            lw.r("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                lw.r("SavedStateRegistry was already attached.");
                return;
            }
            this.b.a();
            jc5Var.m().a(new uv3(this, (byte) 1));
            this.e = true;
        }
    }
}
