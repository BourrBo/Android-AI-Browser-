package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o96 implements bf5 {
    public final /* synthetic */ bf5 a;
    public final pd1 b;
    public final pd1 c;

    public o96(bf5 bf5Var, final p96 p96Var) {
        this.a = bf5Var;
        final byte b = 0;
        this.b = zv5.b(new z72() { // from class: com.aibrowser.runtime.n96
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b2 = b;
                p96 p96Var2 = p96Var;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(p96Var2.a.g() < p96Var2.b.g());
                    default:
                        return Boolean.valueOf(p96Var2.a.g() > 0.0f);
                }
            }
        });
        final byte b2 = 1;
        this.c = zv5.b(new z72() { // from class: com.aibrowser.runtime.n96
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b3 = b2;
                p96 p96Var2 = p96Var;
                switch (b3) {
                    case 0:
                        return Boolean.valueOf(p96Var2.a.g() < p96Var2.b.g());
                    default:
                        return Boolean.valueOf(p96Var2.a.g() > 0.0f);
                }
            }
        });
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean a() {
        return this.a.a();
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean b() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean c() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final float d(float f) {
        return this.a.d(f);
    }

    @Override // com.aibrowser.runtime.bf5
    public final Object e(qu3 qu3Var, o82 o82Var, h11 h11Var) {
        return this.a.e(qu3Var, o82Var, h11Var);
    }
}
