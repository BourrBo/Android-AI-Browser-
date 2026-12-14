package com.aibrowser.runtime;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.MediaStore;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jc {
    public final Context a;

    public /* synthetic */ jc(Context context) {
        this.a = context;
    }

    public Boolean a() {
        return Boolean.valueOf(((ActivityManager) this.a.getSystemService(ActivityManager.class)).clearApplicationUserData());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x01ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0133  */
    /* JADX WARN: Code duplicated, block: B:72:0x0196  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f2 A[Catch: all -> 0x0205, TRY_LEAVE, TryCatch #1 {, blocks: (B:77:0x01ea, B:79:0x01f2, B:84:0x0207, B:86:0x020d, B:88:0x0211, B:91:0x0224), top: B:110:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0207 A[Catch: all -> 0x0205, TRY_ENTER, TryCatch #1 {, blocks: (B:77:0x01ea, B:79:0x01f2, B:84:0x0207, B:86:0x020d, B:88:0x0211, B:91:0x0224), top: B:110:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0224 A[Catch: all -> 0x0205, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:77:0x01ea, B:79:0x01f2, B:84:0x0207, B:86:0x020d, B:88:0x0211, B:91:0x0224), top: B:110:0x01ea }] */
    public Object b(Uri uri, y yVar) throws Throwable {
        cw1 cw1Var;
        int iC;
        Matrix matrix;
        si8 si8Var;
        long jElapsedRealtime;
        g88 g88Var;
        pt8 pt8Var;
        long jElapsedRealtime2;
        HashMap map;
        String strA;
        final jk8 jk8Var;
        pt8 pt8Var2;
        Bitmap bitmapCreateBitmap;
        Context context = this.a;
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        ej2 ej2Var = ej2.b;
        ContentResolver contentResolver = context.getContentResolver();
        ej2Var.getClass();
        hc2 hc2Var = ej2.a;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            if (bitmap == null) {
                throw new IOException("The image Uri could not be resolved.");
            }
            byte b = 0;
            Matrix matrix2 = null;
            if ("content".equals(uri.getScheme()) || "file".equals(uri.getScheme())) {
                try {
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            cw1Var = new cw1(inputStreamOpenInputStream);
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    throw th;
                                } catch (Exception unused) {
                                    throw th;
                                }
                            }
                        }
                    } else {
                        cw1Var = null;
                    }
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e) {
                            e = e;
                            hc2Var.a("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), e);
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    cw1Var = null;
                }
                iC = cw1Var == null ? 0 : cw1Var.c();
            }
            Matrix matrix3 = new Matrix();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            switch (iC) {
                case 2:
                    matrix2 = new Matrix();
                    matrix2.postScale(-1.0f, 1.0f);
                    matrix = matrix2;
                    break;
                case 3:
                    matrix3.postRotate(180.0f);
                    matrix = matrix3;
                    break;
                case 4:
                    matrix3.postScale(1.0f, -1.0f);
                    matrix = matrix3;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    matrix3.postRotate(90.0f);
                    matrix3.postScale(-1.0f, 1.0f);
                    matrix = matrix3;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    matrix3.postRotate(90.0f);
                    matrix = matrix3;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    matrix3.postRotate(-90.0f);
                    matrix3.postScale(-1.0f, 1.0f);
                    matrix = matrix3;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    matrix3.postRotate(-90.0f);
                    matrix = matrix3;
                    break;
                default:
                    matrix = matrix2;
                    break;
            }
            if (matrix != null && bitmap != (bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true))) {
                bitmap.recycle();
                bitmap = bitmapCreateBitmap;
            }
            final fm2 fm2Var = new fm2(bitmap);
            int height2 = bitmap.getHeight();
            int width2 = bitmap.getWidth();
            int allocationByteCount = bitmap.getAllocationByteCount();
            synchronized (lj8.class) {
                vh8 vh8Var = new vh8();
                synchronized (lj8.class) {
                    try {
                        kj8 kj8Var = lj8.a;
                        if (kj8Var == null) {
                            kj8Var = new kj8(b);
                            lj8.a = kj8Var;
                        }
                        si8Var = (si8) kj8Var.e(vh8Var);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                g88Var = g88.INPUT_IMAGE_CONSTRUCTION;
                pt8Var = si8Var.e;
                jElapsedRealtime2 = SystemClock.elapsedRealtime();
                map = si8Var.i;
                byte b2 = 1;
                if (map.get(g88Var) != null || jElapsedRealtime2 - ((Long) map.get(g88Var)).longValue() > 30000) {
                    map.put(g88Var, Long.valueOf(jElapsedRealtime2));
                    zz zzVar = new zz((byte) 4);
                    zzVar.n = w68.BITMAP;
                    zzVar.m = n78.FILEPATH;
                    zzVar.o = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
                    zzVar.q = Integer.valueOf(height2 & Integer.MAX_VALUE);
                    zzVar.p = Integer.valueOf(width2 & Integer.MAX_VALUE);
                    zzVar.l = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
                    zzVar.r = 0;
                    s78 s78Var = new s78(zzVar);
                    os5 os5Var = new os5();
                    os5Var.c = s78Var;
                    wx6 wx6Var = new wx6();
                    wx6Var.l = new oe8();
                    wx6Var.k = os5Var;
                    vj8.u();
                    if (pt8Var.e()) {
                        strA = (String) pt8Var.c();
                    } else {
                        strA = yc3.c.a(si8Var.g);
                    }
                    ak7.a(1, new ya1(si8Var, wx6Var, strA));
                }
                bc6 bc6Var = bc6.b;
                dm8 dm8Var = (dm8) ip3.c().a(dm8.class);
                cc6 cc6Var = (cc6) dm8Var.a.e(bc6Var);
                uv1 uv1Var = dm8Var.b;
                bc6Var.getClass();
                jk8Var = new jk8(cc6Var, (Executor) uv1Var.a.get(), ys8.b(bc6Var.b()), bc6Var);
                jl0 jl0Var = new jl0(1, vp2.n(yVar));
                jl0Var.t();
                synchronized (jk8Var) {
                    if (jk8Var.k.get()) {
                        jp3 jp3Var = new jp3(14, "This detector is already closed!");
                        pt8Var2 = new pt8();
                        pt8Var2.f(jp3Var);
                    } else if (fm2Var.b >= 32 || fm2Var.c < 32) {
                        jp3 jp3Var2 = new jp3(3, "InputImage width and height should be at least 32!");
                        pt8Var2 = new pt8();
                        pt8Var2.f(jp3Var2);
                    } else {
                        pt8Var2 = jk8Var.l.a(jk8Var.n, new Callable() { // from class: com.aibrowser.runtime.dj7
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                mh8 mh8Var;
                                jk8 jk8Var2 = jk8Var;
                                fm2 fm2Var2 = fm2Var;
                                HashMap map2 = mh8.p;
                                vj8.u();
                                int i = sj8.a;
                                vj8.u();
                                if (Boolean.parseBoolean("")) {
                                    HashMap map3 = mh8.p;
                                    if (map3.get("detectorTaskWithResource#run") == null) {
                                        map3.put("detectorTaskWithResource#run", new mh8("detectorTaskWithResource#run"));
                                    }
                                    mh8Var = (mh8) map3.get("detectorTaskWithResource#run");
                                } else {
                                    mh8Var = hh8.q;
                                }
                                mh8Var.a();
                                try {
                                    a66 a66VarB = jk8Var2.l.b(fm2Var2);
                                    mh8Var.close();
                                    return a66VarB;
                                } catch (Throwable th4) {
                                    try {
                                        mh8Var.close();
                                    } catch (Throwable th5) {
                                        try {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th4, th5);
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        }, jk8Var.m.a);
                    }
                }
                pt8Var2.getClass();
                fr2 fr2Var = new fr2((Object) new kp3(jl0Var, b), (byte) 7);
                ss8 ss8Var = m56.a;
                pt8Var2.b.a(new y28(ss8Var, fr2Var));
                pt8Var2.k();
                pt8Var2.b.a(new y28(ss8Var, new al0(jl0Var)));
                pt8Var2.k();
                pt8Var2.a(new ln3(jk8Var, b2));
                return jl0Var.p();
            }
            jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            g88Var = g88.INPUT_IMAGE_CONSTRUCTION;
            pt8Var = si8Var.e;
            jElapsedRealtime2 = SystemClock.elapsedRealtime();
            map = si8Var.i;
            byte b3 = 1;
            if (map.get(g88Var) != null) {
                map.put(g88Var, Long.valueOf(jElapsedRealtime2));
                zz zzVar2 = new zz((byte) 4);
                zzVar2.n = w68.BITMAP;
                zzVar2.m = n78.FILEPATH;
                zzVar2.o = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
                zzVar2.q = Integer.valueOf(height2 & Integer.MAX_VALUE);
                zzVar2.p = Integer.valueOf(width2 & Integer.MAX_VALUE);
                zzVar2.l = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
                zzVar2.r = 0;
                s78 s78Var2 = new s78(zzVar2);
                os5 os5Var2 = new os5();
                os5Var2.c = s78Var2;
                wx6 wx6Var2 = new wx6();
                wx6Var2.l = new oe8();
                wx6Var2.k = os5Var2;
                vj8.u();
                if (pt8Var.e()) {
                    strA = (String) pt8Var.c();
                } else {
                    strA = yc3.c.a(si8Var.g);
                }
                ak7.a(1, new ya1(si8Var, wx6Var2, strA));
            } else {
                map.put(g88Var, Long.valueOf(jElapsedRealtime2));
                zz zzVar3 = new zz((byte) 4);
                zzVar3.n = w68.BITMAP;
                zzVar3.m = n78.FILEPATH;
                zzVar3.o = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
                zzVar3.q = Integer.valueOf(height2 & Integer.MAX_VALUE);
                zzVar3.p = Integer.valueOf(width2 & Integer.MAX_VALUE);
                zzVar3.l = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
                zzVar3.r = 0;
                s78 s78Var3 = new s78(zzVar3);
                os5 os5Var3 = new os5();
                os5Var3.c = s78Var3;
                wx6 wx6Var3 = new wx6();
                wx6Var3.l = new oe8();
                wx6Var3.k = os5Var3;
                vj8.u();
                if (pt8Var.e()) {
                    strA = (String) pt8Var.c();
                } else {
                    strA = yc3.c.a(si8Var.g);
                }
                ak7.a(1, new ya1(si8Var, wx6Var3, strA));
            }
            bc6 bc6Var2 = bc6.b;
            dm8 dm8Var2 = (dm8) ip3.c().a(dm8.class);
            cc6 cc6Var2 = (cc6) dm8Var2.a.e(bc6Var2);
            uv1 uv1Var2 = dm8Var2.b;
            bc6Var2.getClass();
            jk8Var = new jk8(cc6Var2, (Executor) uv1Var2.a.get(), ys8.b(bc6Var2.b()), bc6Var2);
            jl0 jl0Var2 = new jl0(1, vp2.n(yVar));
            jl0Var2.t();
            synchronized (jk8Var) {
                if (jk8Var.k.get()) {
                    jp3 jp3Var3 = new jp3(14, "This detector is already closed!");
                    pt8Var2 = new pt8();
                    pt8Var2.f(jp3Var3);
                } else if (fm2Var.b >= 32) {
                    jp3 jp3Var4 = new jp3(3, "InputImage width and height should be at least 32!");
                    pt8Var2 = new pt8();
                    pt8Var2.f(jp3Var4);
                } else {
                    jp3 jp3Var5 = new jp3(3, "InputImage width and height should be at least 32!");
                    pt8Var2 = new pt8();
                    pt8Var2.f(jp3Var5);
                }
                pt8Var2.getClass();
                fr2 fr2Var2 = new fr2((Object) new kp3(jl0Var2, b), (byte) 7);
                ss8 ss8Var2 = m56.a;
                pt8Var2.b.a(new y28(ss8Var2, fr2Var2));
                pt8Var2.k();
                pt8Var2.b.a(new y28(ss8Var2, new al0(jl0Var2)));
                pt8Var2.k();
                pt8Var2.a(new ln3(jk8Var, b3));
                return jl0Var2.p();
            }
        } catch (FileNotFoundException e3) {
            hc2Var.a("MLKitImageUtils", "Could not open file: ".concat(String.valueOf(uri)), e3);
            throw e3;
        }
    }
}
