package com.aibrowser.runtime;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u04 {
    public final Bundle a;
    public IconCompat b;
    public final boolean c;
    public final int d;
    public final CharSequence e;
    public final PendingIntent f;

    public u04(String str, PendingIntent pendingIntent) {
        IconCompat iconCompatA = IconCompat.a(R.drawable.common_full_open_on_phone);
        Bundle bundle = new Bundle();
        this.c = true;
        this.b = iconCompatA;
        if (iconCompatA != null) {
            int i = iconCompatA.a;
            if ((i == -1 ? ((Icon) iconCompatA.b).getType() : i) == 2) {
                this.d = iconCompatA.b();
            }
        }
        this.e = v04.a(str);
        this.f = pendingIntent;
        this.a = bundle;
        this.c = true;
    }
}
