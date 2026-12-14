package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.aibrowser.runtime.qt6[], still in use, count: 1, list:
  (r0v1 com.aibrowser.runtime.qt6[]) from 0x003e: CONSTRUCTOR (r0v1 com.aibrowser.runtime.qt6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:63) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qt6 {
    INTERNAL(0),
    PRIVATE(1),
    /* JADX INFO: Fake field, exist only in values array */
    PROTECTED(2),
    PUBLIC(3),
    /* JADX INFO: Fake field, exist only in values array */
    PRIVATE_TO_THIS(4),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL(5);

    public static final /* synthetic */ wt1 p;
    public final zz1 k;

    static {
        p = new wt1(qt6VarArr);
    }

    public qt6(int i) {
        super(str, i);
        b02 b02Var = d02.d;
        b02Var.getClass();
        this.k = new zz1(b02Var, i);
    }

    public static qt6 valueOf(String str) {
        return (qt6) Enum.valueOf(qt6.class, str);
    }

    public static qt6[] values() {
        return (qt6[]) o.clone();
    }
}
