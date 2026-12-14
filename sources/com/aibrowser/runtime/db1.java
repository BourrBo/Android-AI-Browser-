package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class db1 implements bf5 {
    public final k82 a;
    public final cb1 b = new cb1(this);
    public final wu3 c = new wu3();
    public final hi4 d;
    public final hi4 e;
    public final hi4 f;

    public db1(k82 k82Var) {
        this.a = k82Var;
        Boolean bool = Boolean.FALSE;
        this.d = ip2.A(bool);
        this.e = ip2.A(bool);
        this.f = ip2.A(bool);
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final float d(float f) {
        return ((Number) this.a.A(Float.valueOf(f))).floatValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final Object e(qu3 qu3Var, o82 o82Var, h11 h11Var) {
        Object objE = qp2.E(new y((Object) this, (Object) qu3Var, (Object) o82Var, (g11) null, (byte) 14), h11Var);
        return objE == e31.k ? objE : nm6.a;
    }
}
