package com.aibrowser.runtime;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class be5 implements de5 {
    public final ScrollFeedbackProvider k;

    public be5(NestedScrollView nestedScrollView) {
        this.k = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // com.aibrowser.runtime.de5
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.k.onScrollLimit(i, i2, i3, z);
    }

    @Override // com.aibrowser.runtime.de5
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.k.onScrollProgress(i, i2, i3, i4);
    }
}
