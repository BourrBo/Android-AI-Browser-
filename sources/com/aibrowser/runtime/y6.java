package com.aibrowser.runtime;

import com.aibrowser.feature.password.AiBrowserAutofillService;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y6 extends h11 {
    public w6 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ AiBrowserAutofillService m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(AiBrowserAutofillService aiBrowserAutofillService, h11 h11Var) {
        super(h11Var);
        this.m = aiBrowserAutofillService;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        Set set = AiBrowserAutofillService.q;
        return this.m.a(null, this);
    }
}
