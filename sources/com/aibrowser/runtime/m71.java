package com.aibrowser.runtime;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class m71 {
    public final Context a;
    public final String b;
    public final wz7 c;
    public final ml2 d;
    public final List e;
    public final boolean f;
    public final w75 g;
    public final Executor h;
    public final Executor i;
    public final boolean j;
    public final boolean k;
    public final Set l;
    public final List m;
    public final List n;
    public final boolean o;
    public final wa5 p;

    public m71(Context context, String str, wz7 wz7Var, ml2 ml2Var, List list, boolean z, w75 w75Var, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, List list2, List list3, boolean z4, wa5 wa5Var, u21 u21Var) {
        this.a = context;
        this.b = str;
        this.c = wz7Var;
        this.d = ml2Var;
        this.e = list;
        this.f = z;
        this.g = w75Var;
        this.h = executor;
        this.i = executor2;
        this.j = z2;
        this.k = z3;
        this.l = set;
        this.m = list2;
        this.n = list3;
        this.o = z4;
        this.p = wa5Var;
    }
}
