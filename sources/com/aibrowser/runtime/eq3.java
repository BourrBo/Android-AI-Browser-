package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.aibrowser.runtime.eq3[], still in use, count: 1, list:
  (r0v1 com.aibrowser.runtime.eq3[]) from 0x0030: CONSTRUCTOR (r0v1 com.aibrowser.runtime.eq3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class eq3 {
    FINAL(0),
    OPEN(1),
    ABSTRACT(2),
    SEALED(3);

    public static final /* synthetic */ wt1 q;
    public final zz1 k;

    static {
        q = new wt1(eq3VarArr);
    }

    public eq3(int i) {
        super(str, i);
        b02 b02Var = d02.e;
        b02Var.getClass();
        this.k = new zz1(b02Var, i);
    }

    public static eq3 valueOf(String str) {
        return (eq3) Enum.valueOf(eq3.class, str);
    }

    public static eq3[] values() {
        return (eq3[]) p.clone();
    }
}
