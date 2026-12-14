package com.aibrowser.runtime;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ro {
    public static final HashSet d = new HashSet();
    public final String a;
    public final String b;
    public final /* synthetic */ byte c;

    public ro(String str, String str2) {
        this.a = str;
        this.b = str2;
        d.add(this);
    }

    public boolean a() {
        HashSet hashSet = qo.a;
        String str = this.b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        return ("eng".equals(str2) || "userdebug".equals(str2)) && hashSet.contains(str.concat(":dev"));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ro(String str, String str2, byte b) {
        this(str, str2);
        this.c = b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ro(String str) {
        this("IMPLEMENTATION_ONLY_FEATURE", str);
        this.c = (byte) 3;
    }
}
