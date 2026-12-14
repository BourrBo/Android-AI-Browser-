package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.Content;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l44 extends xu4 {
    public static final l44 r = new l44(Content.Text.class, "text", "getText()Ljava/lang/String;", 0);

    @Override // com.aibrowser.runtime.xu4, com.aibrowser.runtime.xz2
    public final Object get(Object obj) {
        return ((Content.Text) obj).getText();
    }
}
