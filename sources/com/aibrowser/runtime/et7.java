package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class et7 {
    public static final nv5 a = new nv5("STATE_REG", (byte) 6);
    public static final nv5 b = new nv5("STATE_COMPLETED", (byte) 6);
    public static final nv5 c = new nv5("STATE_CANCELLED", (byte) 6);
    public static final nv5 d = new nv5("NO_RESULT", (byte) 6);
    public static final nv5 e = new nv5("PARAM_CLAUSE_0", (byte) 6);

    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    public static String a(String str) {
        Object a65Var;
        String strX0;
        String string;
        if (str != null) {
            try {
                String string2 = j06.K0(str).toString();
                if (string2 == null) {
                    strX0 = null;
                } else {
                    if (j06.o0(string2)) {
                        string2 = null;
                    }
                    if (string2 != null) {
                        yh2 yh2Var = new yh2();
                        yh2Var.d(null, string2);
                        zh2 zh2VarB = yh2Var.b();
                        if (qp2.o(zh2VarB.a, "https") && zh2VarB.b.length() == 0 && zh2VarB.c.length() == 0 && zh2VarB.b().equals("/")) {
                            List list = zh2VarB.g;
                            if (list == null) {
                                string = null;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                vk8.a(sb, list);
                                string = sb.toString();
                            }
                            if (string != null || zh2VarB.h != null) {
                                zh2VarB = null;
                            }
                        } else {
                            zh2VarB = null;
                        }
                        if (zh2VarB != null) {
                            strX0 = j06.x0(zh2VarB.i, "/");
                        } else {
                            strX0 = null;
                        }
                    } else {
                        strX0 = null;
                    }
                }
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
        } else {
            strX0 = null;
        }
        a65Var = strX0;
        return (String) (a65Var instanceof a65 ? null : a65Var);
    }
}
