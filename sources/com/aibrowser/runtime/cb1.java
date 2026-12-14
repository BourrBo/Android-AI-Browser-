package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cb1 implements je5 {
    public final /* synthetic */ db1 a;

    public cb1(db1 db1Var) {
        this.a = db1Var;
    }

    @Override // com.aibrowser.runtime.je5
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        db1 db1Var = this.a;
        float fFloatValue = ((Number) db1Var.a.A(Float.valueOf(f))).floatValue();
        db1Var.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        db1Var.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
