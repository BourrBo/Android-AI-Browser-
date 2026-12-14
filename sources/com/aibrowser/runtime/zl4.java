package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zl4 extends am4 implements wx0 {
    public static final zl4 n = new zl4(jh6.e, 0);

    public final zl4 b(ox4 ox4Var, pp6 pp6Var) {
        ex0 ex0VarU = this.k.u(ox4Var.hashCode(), 0, ox4Var, pp6Var);
        return ex0VarU == null ? this : new zl4((jh6) ex0VarU.b, this.l + (ex0VarU.a ? 1 : 0));
    }

    @Override // com.aibrowser.runtime.am4, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof ox4) {
            return super.containsKey((ox4) obj);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.am4, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof pp6) {
            return super.containsValue((pp6) obj);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.am4, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof ox4) {
            return (pp6) super.get((ox4) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof ox4) ? obj2 : (pp6) super.getOrDefault((ox4) obj, (pp6) obj2);
    }
}
