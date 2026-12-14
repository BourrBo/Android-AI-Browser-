package com.aibrowser.runtime;

import com.aibrowser.feature.settings.AppLockPromptActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rt extends z34 {
    public final /* synthetic */ AppLockPromptActivity d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt(AppLockPromptActivity appLockPromptActivity, String str) {
        super(true);
        this.d = appLockPromptActivity;
        this.e = str;
    }

    @Override // com.aibrowser.runtime.z34
    public final void b() {
        this.d.o().a(this.e, null, ln4.a);
    }
}
