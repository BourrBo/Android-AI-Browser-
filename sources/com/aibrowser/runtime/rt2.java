package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rt2 implements nn5 {
    public static final rt2 b = new rt2();
    public static final String c = "com.aibrowser.runtime.pt2";
    public final /* synthetic */ tw a;

    public rt2() {
        nn5 nn5VarD = iu2.a.d();
        nn5VarD.getClass();
        this.a = new tw(nn5VarD, (byte) 1);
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
        return 1;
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
        return s06.c;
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
