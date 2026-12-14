package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class f32 {
    public final k32 a;
    public final sd b;
    public final eu3 c;
    public final eu3 d;
    public boolean e;

    public f32(k32 k32Var, sd sdVar) {
        this.a = k32Var;
        this.b = sdVar;
        eu3 eu3Var = hd5.a;
        this.c = new eu3();
        this.d = new eu3();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        nd ndVar = new nd(0, this, f32.class, "invalidateNodes", "invalidateNodes()V", 0, (byte) 1);
        tt3 tt3Var = this.b.A0;
        if (!tt3Var.e(ndVar)) {
            tt3Var.a(ndVar);
        }
        this.e = true;
    }
}
