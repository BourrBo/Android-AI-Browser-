package com.aibrowser.runtime;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jp1 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (fp1.d()) {
                fp1.a().e();
            }
        } finally {
            Trace.endSection();
        }
    }
}
