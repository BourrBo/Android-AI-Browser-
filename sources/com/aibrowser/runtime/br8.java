package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class br8 {
    public static yo3 a(yo3 yo3Var, p53 p53Var, jc6 jc6Var, wc1 wc1Var, g42 g42Var) {
        if (yo3Var != null && p53Var == yo3Var.a && ip2.H(jc6Var, p53Var).equals(yo3Var.b) && wc1Var.a() == yo3Var.c.k && g42Var == yo3Var.d) {
            return yo3Var;
        }
        yo3 yo3Var2 = yo3.h;
        if (yo3Var2 != null && p53Var == yo3Var2.a && ip2.H(jc6Var, p53Var).equals(yo3Var2.b) && wc1Var.a() == yo3Var2.c.k && g42Var == yo3Var2.d) {
            return yo3Var2;
        }
        yo3 yo3Var3 = new yo3(p53Var, ip2.H(jc6Var, p53Var), new zc1(wc1Var.a(), wc1Var.e0()), g42Var);
        yo3.h = yo3Var3;
        return yo3Var3;
    }
}
