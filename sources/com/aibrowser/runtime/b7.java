package com.aibrowser.runtime;

import com.aibrowser.feature.password.AiBrowserAutofillService;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b7 extends h11 {
    public String k;
    public String l;
    public String m;
    public /* synthetic */ Object n;
    public final /* synthetic */ AiBrowserAutofillService o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(AiBrowserAutofillService aiBrowserAutofillService, h11 h11Var) {
        super(h11Var);
        this.o = aiBrowserAutofillService;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        Set set = AiBrowserAutofillService.q;
        return this.o.d(null, null, null, this);
    }
}
