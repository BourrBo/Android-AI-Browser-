package com.aibrowser.runtime;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w04 {
    public final NotificationManager a;

    static {
        new HashSet();
    }

    public w04(Context context) {
        this.a = (NotificationManager) context.getSystemService("notification");
    }
}
