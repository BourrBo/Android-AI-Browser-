package com.aibrowser.runtime;

import android.view.inputmethod.ExtractedText;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ml8 {
    public static final ExtractedText a(bb6 bb6Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = bb6Var.a.l;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = bb6Var.b;
        extractedText.selectionStart = zb6.g(j);
        extractedText.selectionEnd = zb6.f(j);
        extractedText.flags = !j06.g0(bb6Var.a.l, '\n') ? 1 : 0;
        return extractedText;
    }
}
