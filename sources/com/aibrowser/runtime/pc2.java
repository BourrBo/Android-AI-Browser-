package com.aibrowser.runtime;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.google.ai.edge.litertlm.R;
import java.io.EOFException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class pc2 implements m11, xc1, t41, xa5, zw6, cg6, a20, t21, n05, at6, mn {
    public static pc2 l;
    public static final pc2 m = new pc2(1);
    public static final pc2 n = new pc2(2);
    public static final pc2 o = new pc2(3);
    public static final pc2 p = new pc2(4);
    public static final pc2 q = new pc2(5);
    public static final pc2 r = new pc2(7);
    public static final pc2 s = new pc2(8);
    public static final pc2 t = new pc2(10);
    public static final pc2 u = new pc2(11);
    public static final b35 v = new b35((byte) 4);
    public static final b35 w = new b35((byte) 5);
    public static final pc2 x = new pc2(13);
    public static final /* synthetic */ pc2 y = new pc2(14);
    public final /* synthetic */ byte k;

    public /* synthetic */ pc2(byte b) {
        this.k = b;
    }

    public static uq3 c(uq3 uq3Var) {
        d62 d62VarF = rf1.f(uq3Var);
        String str = os2.a;
        c62 c62VarI = os2.i(d62VarF);
        if (c62VarI != null) {
            return tf1.e(uq3Var).j(c62VarI);
        }
        lw.v("Given class ", uq3Var, " is not a read-only collection");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6 A[RETURN] */
    public static xf0 d(String str) {
        int i;
        char cCharAt;
        str.getClass();
        byte[] bArr = a.a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 >= length) {
                int i7 = i4 % 4;
                if (i7 != 1) {
                    if (i7 == 2) {
                        bArrCopyOf[i6] = (byte) ((i5 << 12) >> 16);
                        i6++;
                    } else if (i7 == 3) {
                        int i8 = i5 << 6;
                        int i9 = i6 + 1;
                        bArrCopyOf[i6] = (byte) (i8 >> 16);
                        i6 += 2;
                        bArrCopyOf[i9] = (byte) (i8 >> 8);
                    }
                    if (i6 != i2) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                    }
                }
                if (bArrCopyOf != null) {
                    return new xf0(bArrCopyOf);
                }
                return null;
            }
            char cCharAt2 = str.charAt(i3);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        break;
                    }
                } else {
                    i = 63;
                }
                i3++;
            }
            i5 = (i5 << 6) | i;
            i4++;
            if (i4 % 4 == 0) {
                bArrCopyOf[i6] = (byte) (i5 >> 16);
                int i10 = i6 + 2;
                bArrCopyOf[i6 + 1] = (byte) (i5 >> 8);
                i6 += 3;
                bArrCopyOf[i10] = (byte) i5;
            }
            i3++;
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new xf0(bArrCopyOf);
        }
        return null;
    }

    public static xf0 f(String str) {
        if (str.length() % 2 != 0) {
            lw.e("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (nv7.a(str.charAt(i2 + 1)) + (nv7.a(str.charAt(i2)) << 4));
        }
        return new xf0(bArr);
    }

    public static xf0 h(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(ho0.a);
        bytes.getClass();
        xf0 xf0Var = new xf0(bytes);
        xf0Var.m = str;
        return xf0Var;
    }

    public static fq3 j(bw4 bw4Var) {
        int i = bw4Var == null ? -1 : jx4.a[bw4Var.ordinal()];
        fq3 fq3Var = fq3.l;
        if (i == 1) {
            return fq3Var;
        }
        if (i == 2) {
            return fq3.n;
        }
        if (i != 3) {
            return i != 4 ? fq3Var : fq3.m;
        }
        return fq3.o;
    }

    public static xf0 m(byte[] bArr) {
        xf0 xf0Var = xf0.n;
        int length = bArr.length;
        hw7.b(bArr.length, 0L, length);
        return new xf0(ix.B0(bArr, 0, length));
    }

    public static final t88 n(PackageInfo packageInfo, t88... t88VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            wb8 wb8Var = new wb8(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < t88VarArr.length; i++) {
                if (t88VarArr[i].equals(wb8Var)) {
                    return t88VarArr[i];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[RETURN] */
    public static final boolean o(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z;
        t88 t88VarN;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                packageInfo2 = packageInfo;
            } else {
                packageInfo2 = packageInfo;
            }
            if (packageInfo != null && packageInfo2.signatures != null) {
                if (z) {
                    t88VarN = n(packageInfo2, uh8.a);
                } else {
                    t88VarN = n(packageInfo2, uh8.a[0]);
                }
                if (t88VarN != null) {
                    return true;
                }
            }
            return false;
        }
        packageInfo2 = null;
        z = true;
        if (packageInfo != null) {
            if (z) {
                t88VarN = n(packageInfo2, uh8.a);
            } else {
                t88VarN = n(packageInfo2, uh8.a[0]);
            }
            if (t88VarN != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.zw6
    public vw6 a(ContextWrapper contextWrapper, xc1 xc1Var) {
        Context baseContext = contextWrapper;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                baseContext = contextWrapper;
                break;
            }
            if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService)) {
                break;
            }
            ContextWrapper contextWrapper2 = (ContextWrapper) baseContext;
            if (contextWrapper2.getBaseContext() == null) {
                break;
            }
            baseContext = contextWrapper2.getBaseContext();
            baseContext.getClass();
        }
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            b70.a.getClass();
            return new vw6(new z60((Build.VERSION.SDK_INT >= 30 ? c70.k : qe0.m).b(activity)), xc1Var.b(activity));
        }
        if (!(baseContext instanceof InputMethodService) && !(baseContext instanceof Application)) {
            lw.n("Must provide a UiContext or Application Context");
            return null;
        }
        Object systemService = contextWrapper.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getClass();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new vw6(new Rect(0, 0, point.x, point.y), xc1Var.b(contextWrapper));
    }

    @Override // com.aibrowser.runtime.xa5
    public Object apply(Object obj) {
        switch (this.k) {
            case lo8.b /* 10 */:
                Cursor cursor = (Cursor) obj;
                cr1 cr1Var = za5.o;
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    String string = cursor.getString(1);
                    byte[] bArrDecode = null;
                    if (string == null) {
                        zu3.f("Null backendName");
                        return null;
                    }
                    ot4 ot4VarB = pt4.b(cursor.getInt(2));
                    String string2 = cursor.getString(3);
                    if (string2 != null) {
                        bArrDecode = Base64.decode(string2, 0);
                    }
                    arrayList.add(new h00(string, bArrDecode, ot4VarB));
                }
                return arrayList;
            default:
                return (byte[]) obj;
        }
    }

    @Override // com.aibrowser.runtime.xc1
    public float b(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) throws ProtocolException {
        switch (this.k) {
            case xb8.e /* 15 */:
                kd1Var.getClass();
                if (kd1Var.b() == 1) {
                    return Boolean.valueOf(kd1Var.b.d() != 0);
                }
                throw new ProtocolException("unexpected length: " + kd1Var.b() + " at " + kd1Var);
            default:
                kd1Var.getClass();
                id0 id0Var = new id0();
                long jE = kd1Var.e();
                if (0 <= jE && jE < 40) {
                    id0Var.m0(0L);
                    id0Var.l0(46);
                    id0Var.m0(jE);
                } else if (40 > jE || jE >= 80) {
                    id0Var.m0(2L);
                    id0Var.l0(46);
                    id0Var.m0(jE - 80);
                } else {
                    id0Var.m0(1L);
                    id0Var.l0(46);
                    id0Var.m0(jE - 40);
                }
                while (kd1Var.a() < kd1Var.c) {
                    id0Var.l0(46);
                    id0Var.m0(kd1Var.e());
                }
                return id0Var.O();
        }
    }

    @Override // com.aibrowser.runtime.m11
    public Object e(Object obj) {
        v55 v55Var = (v55) obj;
        try {
            id0 id0Var = new id0();
            v55Var.W().z(id0Var);
            return new u55(v55Var.b(), v55Var.a(), id0Var);
        } finally {
            v55Var.close();
        }
    }

    @Override // com.aibrowser.runtime.at6
    public int g() {
        return R.id.view_tree_navigation_event_dispatcher_owner;
    }

    @Override // com.aibrowser.runtime.n05, com.aibrowser.runtime.mp6
    public s43 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    public void i(View view, Rect rect) {
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        rect.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) throws EOFException {
        switch (this.k) {
            case xb8.e /* 15 */:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ld1Var.getClass();
                ld1Var.m().writeByte(zBooleanValue ? -1 : 0);
                break;
            default:
                String str = (String) obj;
                ld1Var.getClass();
                str.getClass();
                id0 id0Var = new id0();
                id0Var.q0(str);
                long jS = id0Var.S();
                if (id0Var.H() != 46) {
                    lw.n("Failed requirement.");
                } else {
                    ld1Var.r((jS * 40) + id0Var.S());
                    while (!id0Var.w()) {
                        if (id0Var.H() != 46) {
                            lw.n("Failed requirement.");
                        } else {
                            ld1Var.r(id0Var.S());
                        }
                    }
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.t41
    public Iterable l(Object obj) {
        switch (this.k) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                int i = e93.p;
                Collection collectionD = ((uq3) obj).m().d();
                collectionD.getClass();
                return new kx(hn5.O(new os0(collectionD, (byte) 0), lf1.O), (byte) 2);
            default:
                return (Iterable) ty2.r.get((gy2) obj);
        }
    }
}
