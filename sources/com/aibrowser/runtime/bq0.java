package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.aibrowser.runtime.bq0[], still in use, count: 1, list:
  (r0v1 com.aibrowser.runtime.bq0[]) from 0x004e: CONSTRUCTOR (r0v1 com.aibrowser.runtime.bq0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:79) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bq0 {
    CLASS(0),
    INTERFACE(1),
    ENUM_CLASS(2),
    ENUM_ENTRY(3),
    ANNOTATION_CLASS(4),
    OBJECT(5),
    COMPANION_OBJECT(6);

    public static final /* synthetic */ wt1 t;
    public final zz1 k;

    static {
        t = new wt1(bq0VarArr);
    }

    public bq0(int i) {
        super(str, i);
        b02 b02Var = d02.f;
        b02Var.getClass();
        this.k = new zz1(b02Var, i);
    }

    public static bq0 valueOf(String str) {
        return (bq0) Enum.valueOf(bq0.class, str);
    }

    public static bq0[] values() {
        return (bq0[]) s.clone();
    }
}
