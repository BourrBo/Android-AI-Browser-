package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rq8 {
    public static wm3 a(on8 on8Var) {
        if (on8Var instanceof uw2) {
            uw2 uw2Var = (uw2) on8Var;
            String str = uw2Var.b;
            String str2 = uw2Var.c;
            str.getClass();
            str2.getClass();
            return new wm3(str.concat(str2));
        }
        if (!(on8Var instanceof tw2)) {
            bv1.p();
            return null;
        }
        tw2 tw2Var = (tw2) on8Var;
        String str3 = tw2Var.b;
        String str4 = tw2Var.c;
        str3.getClass();
        str4.getClass();
        return new wm3(str3 + '#' + str4);
    }
}
