package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ha8 {
    public static int a(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int b(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            if (b > -12) {
                return -1;
            }
            return b;
        }
        if (i3 == 1) {
            return a(b, bArr[i]);
        }
        if (i3 != 2) {
            throw new AssertionError();
        }
        byte b2 = bArr[i];
        byte b3 = bArr[i + 1];
        if (b > -12 || b2 > -65 || b3 > -65) {
            return -1;
        }
        return (b3 << 16) ^ ((b2 << 8) ^ b);
    }

    public static int c(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return 0;
        }
        while (i < i2) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                i = i3;
            } else if (b < -32) {
                if (i3 >= i2) {
                    return b;
                }
                if (b < -62) {
                    return -1;
                }
                i += 2;
                if (bArr[i3] > -65) {
                    return -1;
                }
            } else if (b < -16) {
                if (i3 >= i2 - 1) {
                    return b(bArr, i3, i2);
                }
                int i4 = i + 2;
                byte b2 = bArr[i3];
                if (b2 > -65) {
                    return -1;
                }
                if (b == -32 && b2 < -96) {
                    return -1;
                }
                if (b == -19 && b2 >= -96) {
                    return -1;
                }
                i += 3;
                if (bArr[i4] > -65) {
                    return -1;
                }
            } else {
                if (i3 >= i2 - 2) {
                    return b(bArr, i3, i2);
                }
                int i5 = i + 2;
                byte b3 = bArr[i3];
                if (b3 > -65) {
                    return -1;
                }
                if ((((b3 + 112) + (b << 28)) >> 30) != 0) {
                    return -1;
                }
                int i6 = i + 3;
                if (bArr[i5] > -65) {
                    return -1;
                }
                i += 4;
                if (bArr[i6] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    public static final z72 d(k82 k82Var, k82 k82Var2, z92 z92Var) {
        k82Var.getClass();
        k82Var2.getClass();
        Object baseContext = (Context) z92Var.j(ie.b);
        final String strB = ao2.B(R.string.browser_tools_qr_activity_unavailable, z92Var);
        final String strB2 = ao2.B(R.string.browser_tools_qr_empty, z92Var);
        final String strB3 = ao2.B(R.string.browser_tools_qr_unavailable, z92Var);
        final ku3 ku3VarE = ip2.E(k82Var, z92Var);
        final ku3 ku3VarE2 = ip2.E(k82Var2, z92Var);
        boolean zF = z92Var.f(baseContext);
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (zF || objK == obj) {
            while (true) {
                if (!(baseContext instanceof Activity)) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        objK = null;
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    baseContext.getClass();
                } else {
                    objK = (Activity) baseContext;
                    break;
                }
            }
            z92Var.g0(objK);
        }
        final Activity activity = (Activity) objK;
        final j84 j84VarA = h84.a(z92Var);
        Object objK2 = z92Var.K();
        if (objK2 == obj) {
            objK2 = new gc2(256);
            z92Var.g0(objK2);
        }
        final gc2 gc2Var = (gc2) objK2;
        gc2Var.getClass();
        boolean zF2 = z92Var.f(activity) | z92Var.f(j84VarA) | z92Var.f(gc2Var) | z92Var.f(ku3VarE) | z92Var.f(ku3VarE2) | z92Var.f(strB) | z92Var.f(strB2) | z92Var.f(strB3);
        Object objK3 = z92Var.K();
        if (zF2 || objK3 == obj) {
            Object obj2 = new z72() { // from class: com.aibrowser.runtime.ad0
                @Override // com.aibrowser.runtime.z72
                public final Object a() {
                    Object a65Var;
                    j84 j84Var = j84VarA;
                    gc2 gc2Var2 = gc2Var;
                    String str = strB2;
                    ku3 ku3Var = ku3VarE;
                    String str2 = strB3;
                    Activity activity2 = activity;
                    ku3 ku3Var2 = ku3VarE2;
                    nm6 nm6Var = nm6.a;
                    if (activity2 == null) {
                        ((k82) ku3Var2.getValue()).A(strB);
                        return nm6Var;
                    }
                    try {
                        ut7 ut7Var = new ut7(activity2, gc2Var2);
                        p6 p6Var = new p6((Object) ku3Var2, (Object) str, (Object) ku3Var, (byte) 10);
                        f8 f8Var = new f8(ku3Var2, str2);
                        j84Var.getClass();
                        j84Var.b(new p6((Object) ut7Var, (Object) p6Var, (Object) f8Var, (byte) 24));
                        a65Var = nm6Var;
                    } catch (Throwable th) {
                        a65Var = new a65(th);
                    }
                    if (b65.a(a65Var) != null) {
                        ((k82) ku3Var2.getValue()).A(str2);
                    }
                    return nm6Var;
                }
            };
            z92Var.g0(obj2);
            objK3 = obj2;
        }
        return (z72) objK3;
    }

    public static final z72 e(k82 k82Var, k82 k82Var2, z92 z92Var, int i) {
        k82Var.getClass();
        k82Var2.getClass();
        Object obj = (Context) z92Var.j(ie.b);
        Object objB = ao2.B(R.string.browser_tools_voice_prompt, z92Var);
        String strB = ao2.B(R.string.browser_tools_voice_unavailable, z92Var);
        ku3 ku3VarE = ip2.E(k82Var, z92Var);
        Object objE = ip2.E(k82Var2, z92Var);
        boolean zF = z92Var.f(ku3VarE);
        Object objK = z92Var.K();
        Object obj2 = dx0.a;
        if (zF || objK == obj2) {
            objK = new e8(ku3VarE, (byte) 11);
            z92Var.g0(objK);
        }
        k82 k82Var3 = (k82) objK;
        k82Var3.getClass();
        Object objB2 = h84.b(new g5((byte) 1), null, k82Var3, z92Var, 0, 2);
        boolean zF2 = z92Var.f(obj) | z92Var.f(objB2) | z92Var.f(objE) | z92Var.f(objB) | z92Var.f(strB);
        Object objK2 = z92Var.K();
        if (zF2 || objK2 == obj2) {
            Object phVar = new ph(obj, objE, strB, objB, objB2, (byte) 3);
            z92Var.g0(phVar);
            objK2 = phVar;
        }
        return (z72) objK2;
    }
}
