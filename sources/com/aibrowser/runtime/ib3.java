package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ib3 implements je5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ib3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj2;
        this.b = obj;
    }

    public static int b(ib3 ib3Var, int i) {
        Object obj;
        nb3 nb3Var = (nb3) ib3Var.c;
        fb3 fb3VarJ = nb3Var.j();
        if (!fb3VarJ.l.isEmpty()) {
            int iH = nb3Var.h();
            if (i > ib3Var.c() || iH > i) {
                return ((i - nb3Var.h()) * op8.a(fb3VarJ)) - nb3Var.i();
            }
            List list = fb3VarJ.l;
            int size = list.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = list.get(i2);
                if (((gb3) obj).a == i) {
                    break;
                }
                i2++;
            }
            gb3 gb3Var = (gb3) obj;
            if (gb3Var != null) {
                return gb3Var.l;
            }
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.je5
    public final float a(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((je5) obj).a(f);
            default:
                hf5 hf5Var = (hf5) obj;
                if (Math.abs(f) == 0.0f || ((Boolean) hf5Var.h.a()).booleanValue()) {
                    return hf5Var.e(hf5Var.h(((ff5) this.c).a(hf5Var.f(hf5Var.i(f)), 2)));
                }
                throw new s02("The fling animation was cancelled");
        }
    }

    public int c() {
        gb3 gb3Var = (gb3) is0.O0(((nb3) this.c).j().l);
        if (gb3Var != null) {
            return gb3Var.a;
        }
        return 0;
    }
}
