package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.aibrowser.runtime.my6[], still in use, count: 1, list:
  (r0v1 com.aibrowser.runtime.my6[]) from 0x0038: CONSTRUCTOR (r0v1 com.aibrowser.runtime.my6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class my6 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');

    public static final /* synthetic */ wt1 r;
    public final char k;
    public final char l;

    static {
        r = new wt1(my6VarArr);
    }

    public my6(char c, char c2) {
        super(str, i);
        this.k = c;
        this.l = c2;
    }

    public static my6 valueOf(String str) {
        return (my6) Enum.valueOf(my6.class, str);
    }

    public static my6[] values() {
        return (my6[]) q.clone();
    }
}
