package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p98 {
    public static hj2 a;

    public static final Object a(Object obj, boolean z) {
        cx2 cx2Var;
        obj.getClass();
        if (z) {
            obj = (zx2) obj;
            if ((obj instanceof yx2) && (cx2Var = ((yx2) obj).i) != null) {
                String strReplace = cx2Var.n.a.a.replace('.', '/');
                if (strReplace != null) {
                    return new xx2(strReplace);
                }
                iw2.a(7);
                throw null;
            }
        }
        return obj;
    }
}
