package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.aibrowser.runtime.xu[], still in use, count: 1, list:
  (r0v1 com.aibrowser.runtime.xu[]) from 0x0037: CONSTRUCTOR (r0v1 com.aibrowser.runtime.xu[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:56) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
@tn5
public final class xu {
    m("IMMEDIATELY"),
    n("ONE_MINUTE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("FIVE_MINUTES"),
    /* JADX INFO: Fake field, exist only in values array */
    EF44("FIFTEEN_MINUTES");

    public static final wu Companion = new wu();
    public static final b73 l = hw2.t(fc3.k, new t6(13));
    public static final /* synthetic */ wt1 p;
    public final int k;

    static {
        p = new wt1(new xu[]{r0, r1, new xu("FIVE_MINUTES"), new xu("FIFTEEN_MINUTES")});
    }

    public xu(String str) {
        super(str, i);
        this.k = (int) j;
    }

    public static xu valueOf(String str) {
        return (xu) Enum.valueOf(xu.class, str);
    }

    public static xu[] values() {
        return (xu[]) o.clone();
    }
}
