package com.aibrowser.runtime;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x15 extends j92 implements k82 {
    public static final x15 r = new x15(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        Member member = (Member) obj;
        member.getClass();
        return Boolean.valueOf(member.isSynthetic());
    }
}
