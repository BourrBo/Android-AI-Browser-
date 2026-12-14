package com.aibrowser.runtime;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dm2 extends InputConnectionWrapper {
    public final /* synthetic */ em2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm2(InputConnection inputConnection, em2 em2Var) {
        super(inputConnection, false);
        this.a = em2Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        if (this.a.b(inputContentInfo == null ? null : new sj3(new u95(inputContentInfo, (byte) 29), (byte) 26), i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
