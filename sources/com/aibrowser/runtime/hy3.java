package com.aibrowser.runtime;

import android.util.SparseArray;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 com.aibrowser.runtime.hy3, still in use, count: 1, list:
  (r1v0 com.aibrowser.runtime.hy3) from 0x00fb: INVOKE (r0v17 android.util.SparseArray), (0 int), (r1v0 com.aibrowser.runtime.hy3) VIRTUAL call: android.util.SparseArray.put(int, java.lang.Object):void A[MD:(int, E):void (c)] (LINE:252)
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
public final class hy3 {
    /* JADX INFO: Fake field, exist only in values array */
    LTE_CA(0),
    /* JADX INFO: Fake field, exist only in values array */
    TD_SCDMA(1),
    /* JADX INFO: Fake field, exist only in values array */
    EDGE(2),
    /* JADX INFO: Fake field, exist only in values array */
    UMTS(3),
    /* JADX INFO: Fake field, exist only in values array */
    CDMA(4),
    /* JADX INFO: Fake field, exist only in values array */
    EVDO_0(5),
    /* JADX INFO: Fake field, exist only in values array */
    EVDO_A(6),
    /* JADX INFO: Fake field, exist only in values array */
    RTT(7),
    /* JADX INFO: Fake field, exist only in values array */
    HSDPA(8),
    /* JADX INFO: Fake field, exist only in values array */
    HSUPA(9),
    /* JADX INFO: Fake field, exist only in values array */
    HSPA(10),
    /* JADX INFO: Fake field, exist only in values array */
    IDEN(11),
    /* JADX INFO: Fake field, exist only in values array */
    EVDO_B(12),
    /* JADX INFO: Fake field, exist only in values array */
    LTE(13),
    /* JADX INFO: Fake field, exist only in values array */
    EHRPD(14),
    /* JADX INFO: Fake field, exist only in values array */
    IWLAN(15),
    /* JADX INFO: Fake field, exist only in values array */
    LTE_CA(16),
    /* JADX INFO: Fake field, exist only in values array */
    TD_SCDMA(17),
    /* JADX INFO: Fake field, exist only in values array */
    IWLAN(18),
    /* JADX INFO: Fake field, exist only in values array */
    LTE_CA(19),
    /* JADX INFO: Fake field, exist only in values array */
    COMBINED(100);

    public static final SparseArray k;

    static {
        SparseArray sparseArray = new SparseArray();
        k = sparseArray;
        sparseArray.put(0, hy3Var);
        sparseArray.put(1, hy3Var);
        sparseArray.put(2, hy3Var);
        sparseArray.put(3, hy3Var);
        sparseArray.put(4, hy3Var);
        sparseArray.put(5, hy3Var);
        sparseArray.put(6, hy3Var);
        sparseArray.put(7, hy3Var);
        sparseArray.put(8, hy3Var);
        sparseArray.put(9, hy3Var);
        sparseArray.put(10, hy3Var);
        sparseArray.put(11, hy3Var);
        sparseArray.put(12, hy3Var);
        sparseArray.put(13, hy3Var);
        sparseArray.put(14, hy3Var);
        sparseArray.put(15, hy3Var);
        sparseArray.put(16, hy3Var);
        sparseArray.put(17, hy3Var);
        sparseArray.put(18, hy3Var);
        sparseArray.put(19, hy3Var);
    }

    public hy3(int i) {
        super(str, i);
    }

    public static hy3 valueOf(String str) {
        return (hy3) Enum.valueOf(hy3.class, str);
    }

    public static hy3[] values() {
        return (hy3[]) l.clone();
    }
}
