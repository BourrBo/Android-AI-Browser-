package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class av2 implements nn5 {
    public static final av2 b = new av2();
    public static final String c = "com.aibrowser.runtime.yu2";
    public final /* synthetic */ zd2 a;

    public av2() {
        e06 e06Var = e06.a;
        iu2 iu2Var = iu2.a;
        nn5 nn5VarD = e06Var.d();
        nn5 nn5VarD2 = iu2Var.d();
        nn5VarD.getClass();
        nn5VarD2.getClass();
        this.a = new zd2("kotlin.collections.LinkedHashMap", nn5VarD, nn5VarD2);
    }

    @Override // com.aibrowser.runtime.nn5
    public final String a() {
        return c;
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean c() {
        return false;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // com.aibrowser.runtime.nn5
    public final int e() {
        return 2;
    }

    @Override // com.aibrowser.runtime.nn5
    public final String f(int i) {
        return String.valueOf(i);
    }

    @Override // com.aibrowser.runtime.nn5
    public final List g(int i) {
        this.a.g(i);
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.nn5
    public final List getAnnotations() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.nn5
    public final et2 h() {
        return s06.d;
    }

    @Override // com.aibrowser.runtime.nn5
    public final nn5 i(int i) {
        return this.a.i(i);
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean k(int i) {
        this.a.k(i);
        return false;
    }
}
