package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nv2 extends h11 {
    public w91 k;
    public oa l;
    public LinkedHashMap m;
    public String n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ oa q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv2(oa oaVar, s10 s10Var) {
        super(s10Var);
        this.q = oaVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.m(null, this);
    }
}
