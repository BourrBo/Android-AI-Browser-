package com.aibrowser.runtime;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gp1 implements va1 {
    public final /* synthetic */ rd3 k;

    public gp1(EmojiCompatInitializer emojiCompatInitializer, rd3 rd3Var) {
        this.k = rd3Var;
    }

    @Override // com.aibrowser.runtime.va1
    public final void onResume(od3 od3Var) {
        gy0.a(Looper.getMainLooper()).postDelayed(new jp1(), 500L);
        this.k.f(this);
    }
}
