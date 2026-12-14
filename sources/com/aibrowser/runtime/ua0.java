package com.aibrowser.runtime;

import android.content.Context;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ua0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ ua0(m46 m46Var, q90 q90Var, uk ukVar, oa0 oa0Var, z72 z72Var, y5 y5Var, lq3 lq3Var, int i) {
        this.k = (byte) 2;
        this.m = m46Var;
        this.n = q90Var;
        this.p = ukVar;
        this.o = oa0Var;
        this.q = z72Var;
        this.s = y5Var;
        this.r = lq3Var;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.l;
        Object obj3 = this.r;
        Object obj4 = this.s;
        Object obj5 = this.q;
        Object obj6 = this.o;
        Object obj7 = this.p;
        Object obj8 = this.n;
        Object obj9 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                uc0.o((m46) obj9, (q90) obj8, (oa0) obj6, (yb0) obj7, (z72) obj5, (m8) obj3, (y5) obj4, (z92) obj, hw2.z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                uc0.m((Context) obj9, (wc0) obj8, (uk) obj6, (cp) obj7, (r46) obj5, (String) obj3, (ls1) obj4, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                uc0.f((m46) obj9, (q90) obj8, (uk) obj7, (oa0) obj6, (z72) obj5, (y5) obj4, (lq3) obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ ua0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable, Object obj6, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
        this.q = obj5;
        this.r = serializable;
        this.s = obj6;
        this.l = i;
    }
}
