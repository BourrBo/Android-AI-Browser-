package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.aibrowser.runtime.qm3[], still in use, count: 1, list:
  (r0v1 com.aibrowser.runtime.qm3[]) from 0x0028: CONSTRUCTOR (r0v1 com.aibrowser.runtime.qm3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:41) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qm3 {
    /* JADX INFO: Fake field, exist only in values array */
    DECLARATION(0),
    /* JADX INFO: Fake field, exist only in values array */
    FAKE_OVERRIDE(1),
    /* JADX INFO: Fake field, exist only in values array */
    DELEGATION(2),
    /* JADX INFO: Fake field, exist only in values array */
    SYNTHESIZED(3);

    public static final /* synthetic */ wt1 m;
    public final zz1 k;

    static {
        m = new wt1(qm3VarArr);
    }

    public qm3(int i) {
        super(str, i);
        b02 b02Var = d02.q;
        b02Var.getClass();
        this.k = new zz1(b02Var, i);
    }

    public static qm3 valueOf(String str) {
        return (qm3) Enum.valueOf(qm3.class, str);
    }

    public static qm3[] values() {
        return (qm3[]) l.clone();
    }
}
