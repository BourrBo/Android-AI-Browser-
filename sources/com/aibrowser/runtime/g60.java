package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g60 extends rz0 {
    public final /* synthetic */ byte b = 1;

    public g60(double d) {
        super(Double.valueOf(d));
    }

    @Override // com.aibrowser.runtime.rz0
    public final s43 a(xq3 xq3Var) {
        switch (this.b) {
            case 0:
                xq3Var.getClass();
                y23 y23VarF = xq3Var.f();
                y23VarF.getClass();
                return y23VarF.t(mt4.BOOLEAN);
            case 1:
                xq3Var.getClass();
                y23 y23VarF2 = xq3Var.f();
                y23VarF2.getClass();
                return y23VarF2.t(mt4.DOUBLE);
            default:
                xq3Var.getClass();
                y23 y23VarF3 = xq3Var.f();
                y23VarF3.getClass();
                return y23VarF3.t(mt4.FLOAT);
        }
    }

    @Override // com.aibrowser.runtime.rz0
    public String toString() {
        byte b = this.b;
        Object obj = this.a;
        switch (b) {
            case 1:
                return ((Number) obj).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) obj).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ g60(Object obj) {
        super(obj);
    }

    public g60(float f) {
        super(Float.valueOf(f));
    }
}
