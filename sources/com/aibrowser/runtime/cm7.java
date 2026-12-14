package com.aibrowser.runtime;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.google.ai.edge.litertlm.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cm7 {
    public static final mv0 a = new mv0(-1599303132, false, new yv0((byte) 29));
    public static final mv0 b;
    public static final mv0 c;

    static {
        final byte b2 = 0;
        b = new mv0(1435490686, false, new p82() { // from class: com.aibrowser.runtime.dw0
            @Override // com.aibrowser.runtime.p82
            public final Object f(Object obj, Object obj2, Object obj3) {
                byte b3 = b2;
                nm6 nm6Var = nm6.a;
                switch (b3) {
                    case 0:
                        z92 z92Var = (z92) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((ma5) obj).getClass();
                        if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                            z92Var.Q();
                        } else {
                            mb6.b(ao2.B(R.string.web_apps_open, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                        }
                        break;
                    default:
                        z92 z92Var2 = (z92) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        ((ma5) obj).getClass();
                        if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                            z92Var2.Q();
                        } else {
                            mb6.b(ao2.B(R.string.web_apps_remove, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                        }
                        break;
                }
                return nm6Var;
            }
        });
        final byte b3 = 1;
        c = new mv0(-1356450649, false, new p82() { // from class: com.aibrowser.runtime.dw0
            @Override // com.aibrowser.runtime.p82
            public final Object f(Object obj, Object obj2, Object obj3) {
                byte b4 = b3;
                nm6 nm6Var = nm6.a;
                switch (b4) {
                    case 0:
                        z92 z92Var = (z92) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((ma5) obj).getClass();
                        if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                            z92Var.Q();
                        } else {
                            mb6.b(ao2.B(R.string.web_apps_open, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                        }
                        break;
                    default:
                        z92 z92Var2 = (z92) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        ((ma5) obj).getClass();
                        if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                            z92Var2.Q();
                        } else {
                            mb6.b(ao2.B(R.string.web_apps_remove, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                        }
                        break;
                }
                return nm6Var;
            }
        });
    }

    public static final void a(k66 k66Var, final Context context, final boolean z, final CharSequence charSequence, final long j) {
        if (zb6.d(j) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) ds7.a.A(context);
        if (list.isEmpty()) {
            return;
        }
        k66Var.a();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            z58.b(k66Var, new xt4(i), resolveInfo.loadLabel(packageManager).toString(), 0, new k82() { // from class: com.aibrowser.runtime.yt4
                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj) {
                    ds7.b.K(context, resolveInfo, Boolean.valueOf(z), charSequence, new zb6(j));
                    ((z66) obj).close();
                    return nm6.a;
                }
            });
        }
        k66Var.a();
    }
}
