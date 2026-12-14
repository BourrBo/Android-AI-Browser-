package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.aibrowser.runtime.ji5[], still in use, count: 1, list:
  (r0v1 com.aibrowser.runtime.ji5[]) from 0x003b: CONSTRUCTOR (r0v1 com.aibrowser.runtime.ji5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:60) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ji5 {
    ANY(null),
    /* JADX INFO: Fake field, exist only in values array */
    DAY("day"),
    /* JADX INFO: Fake field, exist only in values array */
    WEEK("week"),
    /* JADX INFO: Fake field, exist only in values array */
    MONTH("month"),
    /* JADX INFO: Fake field, exist only in values array */
    YEAR("year");

    public static final /* synthetic */ wt1 n;
    public final String k;

    static {
        n = new wt1(ji5VarArr);
    }

    public ji5(String str) {
        super(str, i);
        this.k = str;
    }

    public static ji5 valueOf(String str) {
        return (ji5) Enum.valueOf(ji5.class, str);
    }

    public static ji5[] values() {
        return (ji5[]) m.clone();
    }
}
