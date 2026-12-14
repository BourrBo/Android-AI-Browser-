package com.aibrowser.runtime;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.aibrowser.app.AiBrowserApplication;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s6 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ s6(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:211:0x03f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:215:0x0403  */
    /* JADX WARN: Code duplicated, block: B:217:0x0418  */
    /* JADX WARN: Code duplicated, block: B:219:0x0421  */
    /* JADX WARN: Code duplicated, block: B:222:0x043e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0447  */
    /* JADX WARN: Code duplicated, block: B:227:0x0451  */
    /* JADX WARN: Code duplicated, block: B:234:0x046b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0479  */
    /* JADX WARN: Code duplicated, block: B:245:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:247:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:249:0x04b5  */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        vv1 vv1Var;
        boolean z;
        Bitmap bitmapDecodeStream;
        Exception exc;
        Matrix matrix;
        float width;
        float height;
        RectF rectF;
        float f;
        Bitmap.Config config;
        Bitmap bitmapCreateBitmap;
        boolean z2;
        int i;
        int iMin;
        double dMax;
        int i2;
        int largeMemoryClass;
        tx0 tx0Var;
        byte b = this.k;
        byte b2 = 1;
        nm6 nm6Var = nm6.a;
        Object obj = this.l;
        switch (b) {
            case 0:
                h7 h7Var = ((AiBrowserApplication) obj).o;
                if (h7Var != null) {
                    return h7Var;
                }
                qp2.m0("imageCallFactory");
                throw null;
            case 1:
                qp2.u(((lh) obj).m, null);
                return nm6Var;
            case 2:
                return ((n66) obj).T();
            case 3:
                ct ctVar = (ct) obj;
                ctVar.b.setValue(Boolean.valueOf(!((Boolean) ctVar.b.getValue()).booleanValue()));
                return nm6Var;
            case 4:
                vs vsVar = (vs) obj;
                vsVar.a.a();
                vsVar.b.a();
                ((z72) ((o) vsVar.e.p).l).a();
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((m10) obj).y.getClass();
                throw new ClassCastException();
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                x40 x40Var = (x40) obj;
                BitmapFactory.Options options = new BitmapFactory.Options();
                a74 a74Var = x40Var.b;
                u40 u40Var = new u40(((dj2) x40Var.d).W());
                oz4 oz4Var = new oz4(u40Var);
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(new hd0(new oz4(new ql4(oz4Var)), (byte) 1), null, options);
                Exception exc2 = (Exception) u40Var.m;
                if (exc2 != null) {
                    throw exc2;
                }
                options.inJustDecodeBounds = false;
                Paint paint = fw1.a;
                String str = options.outMimeType;
                ((ew1) x40Var.e).getClass();
                if (str != null && (str.equals("image/jpeg") || str.equals("image/webp") || str.equals("image/heic") || str.equals("image/heif"))) {
                    cw1 cw1Var = new cw1(new dw1(new hd0(new oz4(new ql4(oz4Var)), (byte) 1)));
                    int iC = cw1Var.c();
                    boolean z3 = iC == 2 || iC == 7 || iC == 4 || iC == 5;
                    switch (cw1Var.c()) {
                        case 3:
                        case 4:
                            i2 = 180;
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            i2 = 270;
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            i2 = 90;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    vv1Var = new vv1(z3, i2);
                } else {
                    vv1Var = vv1.c;
                }
                int i3 = vv1Var.a;
                boolean z4 = vv1Var.b;
                Exception exc3 = (Exception) u40Var.m;
                if (exc3 != null) {
                    throw exc3;
                }
                options.inMutable = false;
                k3 k3Var = bj2.c;
                ColorSpace colorSpace = (ColorSpace) ji8.b(a74Var, k3Var);
                Context context = a74Var.a;
                if (colorSpace != null) {
                    options.inPreferredColorSpace = (ColorSpace) ji8.b(a74Var, k3Var);
                }
                options.inPremultiplied = ((Boolean) ji8.b(a74Var, bj2.d)).booleanValue();
                Bitmap.Config config2 = (Bitmap.Config) ji8.b(a74Var, bj2.b);
                if ((z4 || i3 > 0) && (config2 == null || config2 == Bitmap.Config.HARDWARE)) {
                    config2 = Bitmap.Config.ARGB_8888;
                }
                if (((Boolean) ji8.b(a74Var, bj2.h)).booleanValue() && config2 == Bitmap.Config.ARGB_8888 && qp2.o(options.outMimeType, "image/jpeg")) {
                    config2 = Bitmap.Config.RGB_565;
                }
                Bitmap.Config config3 = options.outConfig;
                Bitmap.Config config4 = Bitmap.Config.RGBA_F16;
                if (config3 == config4 && config2 != Bitmap.Config.HARDWARE) {
                    config2 = config4;
                }
                options.inPreferredConfig = config2;
                int i4 = options.outWidth;
                if (i4 <= 0 || (i = options.outHeight) <= 0) {
                    options.inSampleSize = b2;
                    z = false;
                    options.inScaled = false;
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(new hd0(oz4Var, b2), null, options);
                        oz4Var.close();
                        exc = (Exception) u40Var.m;
                        if (exc == null) {
                            throw exc;
                        }
                        if (bitmapDecodeStream != null) {
                            bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                            if (z4 || i3 > 0) {
                                matrix = new Matrix();
                                width = bitmapDecodeStream.getWidth() / 2.0f;
                                height = bitmapDecodeStream.getHeight() / 2.0f;
                                if (z4) {
                                    matrix.postScale(-1.0f, 1.0f, width, height);
                                }
                                if (i3 > 0) {
                                    matrix.postRotate(i3, width, height);
                                }
                                rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                                matrix.mapRect(rectF);
                                f = rectF.left;
                                if (f == 0.0f || rectF.top != 0.0f) {
                                    matrix.postTranslate(-f, -rectF.top);
                                }
                                if (i3 != 90 || i3 == 270) {
                                    int height2 = bitmapDecodeStream.getHeight();
                                    int width2 = bitmapDecodeStream.getWidth();
                                    config = bitmapDecodeStream.getConfig();
                                    if (config == null) {
                                        config = Bitmap.Config.ARGB_8888;
                                    }
                                    bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config);
                                } else {
                                    int width3 = bitmapDecodeStream.getWidth();
                                    int height3 = bitmapDecodeStream.getHeight();
                                    Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                                    if (config5 == null) {
                                        config5 = Bitmap.Config.ARGB_8888;
                                    }
                                    bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                                }
                                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, fw1.a);
                                bitmapDecodeStream.recycle();
                                bitmapDecodeStream = bitmapCreateBitmap;
                            }
                            ni2 ni2VarB = gl8.b(new BitmapDrawable(context.getResources(), bitmapDecodeStream));
                            if (options.inSampleSize <= 1 || options.inScaled) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            return new q91(ni2VarB, z2);
                        }
                        lw.r("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            t60.r(oz4Var, th);
                            throw th2;
                        }
                    }
                } else {
                    int i5 = (i3 == 90 || i3 == 270) ? i : i4;
                    if (i3 != 90 && i3 != 270) {
                        i4 = i;
                    }
                    jt5 jt5Var = a74Var.b;
                    dd5 dd5Var = a74Var.c;
                    k3 k3Var2 = aj2.b;
                    long jA = bf8.a(i5, i4, jt5Var, dd5Var, (jt5) ji8.b(a74Var, k3Var2));
                    u40Var = u40Var;
                    int i6 = (int) (jA >> 32);
                    int i7 = (int) (jA & 4294967295L);
                    int iHighestOneBit = Integer.highestOneBit(i5 / i6);
                    int iHighestOneBit2 = Integer.highestOneBit(i4 / i7);
                    int iOrdinal = dd5Var.ordinal();
                    if (iOrdinal == 0) {
                        iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                    } else if (iOrdinal == 1) {
                        iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                    } else {
                        bv1.p();
                    }
                    if (iMin < 1) {
                        iMin = 1;
                    }
                    options.inSampleSize = iMin;
                    double d = i5;
                    double d2 = iMin;
                    double d3 = d / d2;
                    double d4 = ((double) i4) / d2;
                    z4 = z4;
                    jt5 jt5Var2 = (jt5) ji8.b(a74Var, k3Var2);
                    double d5 = ((double) i6) / d3;
                    double d6 = ((double) i7) / d4;
                    int iOrdinal2 = dd5Var.ordinal();
                    if (iOrdinal2 == 0) {
                        dMax = Math.max(d5, d6);
                    } else if (iOrdinal2 == 1) {
                        dMax = Math.min(d5, d6);
                    } else {
                        bv1.p();
                    }
                    wh1 wh1Var = jt5Var2.a;
                    if (wh1Var instanceof uh1) {
                        double d7 = ((double) ((uh1) wh1Var).a) / d3;
                        if (dMax > d7) {
                            dMax = d7;
                        }
                    }
                    wh1 wh1Var2 = jt5Var2.b;
                    if (wh1Var2 instanceof uh1) {
                        double d8 = ((double) ((uh1) wh1Var2).a) / d4;
                        if (dMax > d8) {
                            dMax = d8;
                        }
                    }
                    if (a74Var.d == rr4.l && dMax > r4) {
                        dMax = 1.0d;
                    }
                    boolean z5 = dMax == r4;
                    options.inScaled = !z5;
                    if (!z5) {
                        if (dMax > r4) {
                            options.inDensity = rl3.T(2.147483647E9d / dMax);
                            options.inTargetDensity = Integer.MAX_VALUE;
                        } else {
                            options.inDensity = Integer.MAX_VALUE;
                            options.inTargetDensity = rl3.T(2.147483647E9d * dMax);
                        }
                    }
                    b2 = 1;
                    z = false;
                    bitmapDecodeStream = BitmapFactory.decodeStream(new hd0(oz4Var, b2), null, options);
                    oz4Var.close();
                    exc = (Exception) u40Var.m;
                    if (exc == null) {
                        throw exc;
                    }
                    if (bitmapDecodeStream != null) {
                        bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                        if (z4) {
                            matrix = new Matrix();
                            width = bitmapDecodeStream.getWidth() / 2.0f;
                            height = bitmapDecodeStream.getHeight() / 2.0f;
                            if (z4) {
                                matrix.postScale(-1.0f, 1.0f, width, height);
                            }
                            if (i3 > 0) {
                                matrix.postRotate(i3, width, height);
                            }
                            rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                            matrix.mapRect(rectF);
                            f = rectF.left;
                            if (f == 0.0f) {
                                matrix.postTranslate(-f, -rectF.top);
                            } else {
                                matrix.postTranslate(-f, -rectF.top);
                            }
                            if (i3 != 90) {
                                int height4 = bitmapDecodeStream.getHeight();
                                int width4 = bitmapDecodeStream.getWidth();
                                config = bitmapDecodeStream.getConfig();
                                if (config == null) {
                                    config = Bitmap.Config.ARGB_8888;
                                }
                                bitmapCreateBitmap = Bitmap.createBitmap(height4, width4, config);
                            } else {
                                int height5 = bitmapDecodeStream.getHeight();
                                int width5 = bitmapDecodeStream.getWidth();
                                config = bitmapDecodeStream.getConfig();
                                if (config == null) {
                                    config = Bitmap.Config.ARGB_8888;
                                }
                                bitmapCreateBitmap = Bitmap.createBitmap(height5, width5, config);
                            }
                            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, fw1.a);
                            bitmapDecodeStream.recycle();
                            bitmapDecodeStream = bitmapCreateBitmap;
                        } else {
                            matrix = new Matrix();
                            width = bitmapDecodeStream.getWidth() / 2.0f;
                            height = bitmapDecodeStream.getHeight() / 2.0f;
                            if (z4) {
                                matrix.postScale(-1.0f, 1.0f, width, height);
                            }
                            if (i3 > 0) {
                                matrix.postRotate(i3, width, height);
                            }
                            rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                            matrix.mapRect(rectF);
                            f = rectF.left;
                            if (f == 0.0f) {
                                matrix.postTranslate(-f, -rectF.top);
                            } else {
                                matrix.postTranslate(-f, -rectF.top);
                            }
                            if (i3 != 90) {
                                int height6 = bitmapDecodeStream.getHeight();
                                int width6 = bitmapDecodeStream.getWidth();
                                config = bitmapDecodeStream.getConfig();
                                if (config == null) {
                                    config = Bitmap.Config.ARGB_8888;
                                }
                                bitmapCreateBitmap = Bitmap.createBitmap(height6, width6, config);
                            } else {
                                int height7 = bitmapDecodeStream.getHeight();
                                int width7 = bitmapDecodeStream.getWidth();
                                config = bitmapDecodeStream.getConfig();
                                if (config == null) {
                                    config = Bitmap.Config.ARGB_8888;
                                }
                                bitmapCreateBitmap = Bitmap.createBitmap(height7, width7, config);
                            }
                            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, fw1.a);
                            bitmapDecodeStream.recycle();
                            bitmapDecodeStream = bitmapCreateBitmap;
                        }
                        ni2 ni2VarB2 = gl8.b(new BitmapDrawable(context.getResources(), bitmapDecodeStream));
                        if (options.inSampleSize <= 1) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        return new q91(ni2VarB2, z2);
                    }
                    lw.r("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                }
                return null;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return (c15) obj;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((ti) obj).d(null, false);
                return nm6Var;
            case lo8.a /* 9 */:
                fa0 fa0Var = (fa0) obj;
                fa0Var.m = true;
                fa0Var.a();
                return nm6Var;
            case lo8.b /* 10 */:
                View view = (View) obj;
                view.getClass();
                view.setVisibility(4);
                view.setImportantForAccessibility(4);
                view.clearFocus();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                if (layoutParams2 != null && view.isAttachedToWindow()) {
                    layoutParams2.flags |= 8216;
                    Object systemService = view.getContext().getSystemService("window");
                    systemService.getClass();
                    ((WindowManager) systemService).updateViewLayout(view, layoutParams2);
                }
                return nm6Var;
            case 11:
                Window window = (Window) obj;
                window.addFlags(8216);
                View decorView = window.getDecorView();
                decorView.getClass();
                decorView.setVisibility(4);
                decorView.setImportantForAccessibility(4);
                decorView.clearFocus();
                return nm6Var;
            case lo8.c /* 12 */:
                ((zc0) obj).b.setValue(null);
                return nm6Var;
            case 13:
                return ((Iterable) obj).iterator();
            case 14:
                vx5 vx5Var = (vx5) ((yt0) obj).i;
                if (vx5Var != null) {
                    vx5Var.a(null);
                }
                return nm6Var;
            case xb8.e /* 15 */:
                return qp2.V((gh4) obj);
            case 16:
                List<Certificate> listA = ((sd2) obj).a();
                ArrayList arrayList = new ArrayList(js0.p0(listA, 10));
                for (Certificate certificate : listA) {
                    certificate.getClass();
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case 17:
                return ((eh0) obj).q(":memory:");
            case 18:
                return ((uc3) obj).d();
            case 19:
                t60.N((q21) obj);
                return nm6Var;
            case 20:
                return ((b41) obj).a();
            case 21:
                ((z66) obj).close();
                return nm6Var;
            case 22:
                return new gn1((hn1) obj);
            case 23:
                ((w32) obj).g1();
                return nm6Var;
            case 24:
                if (((ke2) obj).F != null) {
                    return nm6Var;
                }
                ul2.b("Font resolution state is not set.");
                lw.m();
                return null;
            case 25:
                lh2 lh2Var = (lh2) obj;
                lh2Var.getClass();
                try {
                    lh2Var.H.t(2, 0, false);
                    break;
                } catch (IOException e) {
                    ju1 ju1Var = ju1.PROTOCOL_ERROR;
                    lh2Var.a(ju1Var, ju1Var, e);
                }
                return nm6Var;
            case 26:
                Context context2 = (Context) ((o) obj).l;
                double d9 = 0.2d;
                try {
                    Object systemService2 = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService2.getClass();
                    if (((ActivityManager) systemService2).isLowRamDevice()) {
                        d9 = 0.15d;
                    }
                } catch (Exception unused) {
                }
                if (0.0d > d9 || d9 > 1.0d) {
                    lw.n("percent must be in the range [0.0, 1.0].");
                    return null;
                }
                oa oaVar = new oa();
                try {
                    Object systemService3 = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService3.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService3;
                    largeMemoryClass = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    break;
                } catch (Exception unused2) {
                    largeMemoryClass = 256;
                }
                return new e05(new pt((long) (d9 * ((long) largeMemoryClass) * 1048576), oaVar), oaVar);
            case 27:
                Object systemService4 = ((View) ((gm2) obj).k).getContext().getSystemService("input_method");
                systemService4.getClass();
                return (InputMethodManager) systemService4;
            case 28:
                Object obj2 = ((c03) obj).k;
                j33 j33Var = obj2 instanceof j33 ? (j33) obj2 : null;
                if (j33Var != null) {
                    return j33Var.w();
                }
                return null;
            default:
                o63 o63Var = (o63) obj;
                if (!((Boolean) o63Var.g.getValue()).booleanValue() && (tx0Var = o63Var.c) != null) {
                    tx0Var.l();
                }
                return nm6Var;
        }
    }
}
