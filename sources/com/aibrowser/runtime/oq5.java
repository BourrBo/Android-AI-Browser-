package com.aibrowser.runtime;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oq5 {
    public static final mu0 b;
    public final Context a;

    static {
        wo0 wo0VarA = mu0.a(oq5.class);
        wo0VarA.a(new bd1(1, 0, ip3.class));
        wo0VarA.a(new bd1(1, 0, Context.class));
        wo0VarA.d = new es3((byte) 24, false);
        b = wo0VarA.b();
    }

    public oq5(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }
}
