package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pv0 implements u82 {
    @Override // com.aibrowser.runtime.u82
    public final Object P(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, z92 z92Var, Integer num) {
        int i;
        String str = (String) obj;
        boolean zBooleanValue = bool.booleanValue();
        a11 a11Var = (a11) obj2;
        p82 p82Var = (p82) obj3;
        z72 z72Var = (z72) obj4;
        int iIntValue = num.intValue();
        int i2 = iIntValue & 6;
        iq3 iq3Var = iq3.k;
        if (i2 == 0) {
            i = (z92Var.f(iq3Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= z92Var.f(str) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= z92Var.g(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= z92Var.f(a11Var) ? 2048 : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i |= z92Var.h(p82Var) ? 16384 : 8192;
        }
        if ((iIntValue & 196608) == 0) {
            i |= z92Var.h(z72Var) ? 131072 : 65536;
        }
        if (z92Var.N(i & 1, (599187 & i) != 599186)) {
            d11.c(str, zBooleanValue, a11Var, iq3Var, p82Var, z72Var, z92Var, (i & 458752) | ((i >> 3) & 1022) | ((i << 9) & 7168) | (57344 & i));
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
