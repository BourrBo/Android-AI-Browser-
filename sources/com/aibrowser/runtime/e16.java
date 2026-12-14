package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e16 {
    public final h16 a;
    public x63 b;
    public final c16 c;
    public final c16 d;
    public final c16 e;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.aibrowser.runtime.c16] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aibrowser.runtime.c16] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.aibrowser.runtime.c16] */
    public e16(h16 h16Var) {
        this.a = h16Var;
        final byte b = 0;
        this.c = new o82(this) { // from class: com.aibrowser.runtime.c16
            public final /* synthetic */ e16 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                byte b2 = b;
                nm6 nm6Var = nm6.a;
                e16 e16Var = this.l;
                switch (b2) {
                    case 0:
                        h16 h16Var2 = e16Var.a;
                        i63 i63Var = (i63) obj;
                        x63 x63Var = i63Var.R;
                        if (x63Var == null) {
                            x63Var = new x63(i63Var, h16Var2);
                            i63Var.R = x63Var;
                        }
                        e16Var.b = x63Var;
                        e16Var.a().h();
                        x63 x63VarA = e16Var.a();
                        if (x63VarA.m != h16Var2) {
                            x63VarA.m = h16Var2;
                            x63VarA.i(false);
                            i63.W(x63VarA.k, false, 7);
                        }
                        break;
                    case 1:
                        e16Var.a().l = (ox0) obj2;
                        break;
                    default:
                        x63 x63VarA2 = e16Var.a();
                        ((i63) obj).d0(new t63(x63VarA2, (o82) obj2, x63VarA2.z));
                        break;
                }
                return nm6Var;
            }
        };
        final byte b2 = 1;
        this.d = new o82(this) { // from class: com.aibrowser.runtime.c16
            public final /* synthetic */ e16 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                byte b3 = b2;
                nm6 nm6Var = nm6.a;
                e16 e16Var = this.l;
                switch (b3) {
                    case 0:
                        h16 h16Var2 = e16Var.a;
                        i63 i63Var = (i63) obj;
                        x63 x63Var = i63Var.R;
                        if (x63Var == null) {
                            x63Var = new x63(i63Var, h16Var2);
                            i63Var.R = x63Var;
                        }
                        e16Var.b = x63Var;
                        e16Var.a().h();
                        x63 x63VarA = e16Var.a();
                        if (x63VarA.m != h16Var2) {
                            x63VarA.m = h16Var2;
                            x63VarA.i(false);
                            i63.W(x63VarA.k, false, 7);
                        }
                        break;
                    case 1:
                        e16Var.a().l = (ox0) obj2;
                        break;
                    default:
                        x63 x63VarA2 = e16Var.a();
                        ((i63) obj).d0(new t63(x63VarA2, (o82) obj2, x63VarA2.z));
                        break;
                }
                return nm6Var;
            }
        };
        final byte b3 = 2;
        this.e = new o82(this) { // from class: com.aibrowser.runtime.c16
            public final /* synthetic */ e16 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.o82
            public final Object invoke(Object obj, Object obj2) {
                byte b4 = b3;
                nm6 nm6Var = nm6.a;
                e16 e16Var = this.l;
                switch (b4) {
                    case 0:
                        h16 h16Var2 = e16Var.a;
                        i63 i63Var = (i63) obj;
                        x63 x63Var = i63Var.R;
                        if (x63Var == null) {
                            x63Var = new x63(i63Var, h16Var2);
                            i63Var.R = x63Var;
                        }
                        e16Var.b = x63Var;
                        e16Var.a().h();
                        x63 x63VarA = e16Var.a();
                        if (x63VarA.m != h16Var2) {
                            x63VarA.m = h16Var2;
                            x63VarA.i(false);
                            i63.W(x63VarA.k, false, 7);
                        }
                        break;
                    case 1:
                        e16Var.a().l = (ox0) obj2;
                        break;
                    default:
                        x63 x63VarA2 = e16Var.a();
                        ((i63) obj).d0(new t63(x63VarA2, (o82) obj2, x63VarA2.z));
                        break;
                }
                return nm6Var;
            }
        };
    }

    public final x63 a() {
        x63 x63Var = this.b;
        if (x63Var != null) {
            return x63Var;
        }
        lw.n("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
