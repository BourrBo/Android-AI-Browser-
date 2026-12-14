package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pk6 {
    public static final es3 a;
    public static final rj3 b;
    public static Paint c;

    static {
        et2.j("TypefaceCompat static init");
        if (Build.VERSION.SDK_INT >= 31) {
            a = new qk6((byte) 21);
        } else {
            a = new es3((byte) 21);
        }
        b = new rj3(16);
        c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, m52[] m52VarArr, int i) {
        et2.j("TypefaceCompat.createFromFontInfo");
        try {
            es3 es3Var = a;
            es3Var.getClass();
            Typeface typefaceBuild = null;
            try {
                FontFamily fontFamilyQ = es3Var.q(m52VarArr, context.getContentResolver());
                if (fontFamilyQ != null) {
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyQ).setStyle(es3.p(fontFamilyQ, i).getStyle()).build();
                }
            } catch (Exception e) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            }
            Trace.endSection();
            return typefaceBuild;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x01d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01de  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface b(Context context, b52 b52Var, Resources resources, int i, String str, int i2, int i3, uq uqVar, boolean z) {
        Typeface typefaceC;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        boolean z2 = b52Var instanceof e52;
        rj3 rj3Var = b;
        Typeface typefaceBuild2 = null;
        if (z2) {
            e52 e52Var = (e52) b52Var;
            String strC = e52Var.c();
            if (TextUtils.isEmpty(strC) || (typefaceBuild = e(strC)) == null) {
                ArrayList arrayList = (ArrayList) e52Var.b();
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList.size()) {
                                        u42 u42Var = (u42) arrayList.get(i5);
                                        if (i5 == arrayList.size() - 1 && TextUtils.isEmpty(u42Var.f)) {
                                            customFallbackBuilder.setSystemFallback(u42Var.e);
                                        } else {
                                            String str2 = u42Var.e;
                                            String str3 = u42Var.f;
                                            Font fontF = f(e(str2));
                                            if (fontF == null) {
                                                Log.w("TypefaceCompat", "Unable identify the primary font for " + u42Var.e + ". Falling back to provider font.");
                                            } else {
                                                if (TextUtils.isEmpty(str3)) {
                                                    fontFamilyBuild = new FontFamily.Builder(fontF).build();
                                                } else {
                                                    try {
                                                        gt2.l();
                                                        fontFamilyBuild = new FontFamily.Builder(wd5.c(fontF).setFontVariationSettings(str3).build()).build();
                                                    } catch (IOException unused) {
                                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                    }
                                                }
                                                if (customFallbackBuilder == null) {
                                                    customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                                                } else {
                                                    customFallbackBuilder.addCustomFallback(fontFamilyBuild);
                                                }
                                                i5++;
                                            }
                                        }
                                    }
                                    typefaceBuild = customFallbackBuilder.build();
                                    break;
                                }
                            }
                            if (e(((u42) arrayList.get(i4)).e) != null) {
                                i4++;
                            }
                            typefaceBuild = null;
                            break;
                        }
                    }
                    typefaceBuild = null;
                    break;
                }
                typefaceBuild = e(((u42) arrayList.get(0)).e);
            }
            if (typefaceBuild != null) {
                if (uqVar != null) {
                    uqVar.b(typefaceBuild);
                }
                rj3Var.d(d(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            Object[] objArr = !z ? uqVar != null : e52Var.a() != 0;
            int iD = z ? e52Var.d() : -1;
            Handler handlerM = uq.m();
            fr2 fr2Var = new fr2(uqVar, (byte) 26);
            List listB = e52Var.b();
            eh0 eh0Var = new eh0(fr2Var, kn7.a(handlerM), (byte) 20);
            if (objArr == true) {
                ArrayList arrayList2 = (ArrayList) listB;
                if (arrayList2.size() > 1) {
                    lw.n("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                typefaceC = a52.d(context, (u42) arrayList2.get(0), eh0Var, i3, iD);
            } else {
                typefaceC = a52.c(context, listB, i3, eh0Var);
            }
        } else {
            c52 c52Var = (c52) b52Var;
            a.getClass();
            try {
                FontFamily.Builder builder = null;
                for (d52 d52Var : c52Var.a()) {
                    try {
                        try {
                            try {
                                Font fontBuild = new Font.Builder(resources, d52Var.a()).setWeight(d52Var.d()).setSlant(d52Var.e() ? 1 : 0).setTtcIndex(d52Var.b()).setFontVariationSettings(d52Var.c()).build();
                                if (builder == null) {
                                    builder = new FontFamily.Builder(fontBuild);
                                } else {
                                    builder.addFont(fontBuild);
                                }
                            } catch (IOException unused2) {
                            }
                        } catch (Exception e) {
                            e = e;
                            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                            if (uqVar != null) {
                                if (typefaceBuild2 != null) {
                                    uqVar.b(typefaceBuild2);
                                } else {
                                    uqVar.a(-3);
                                }
                            }
                            typefaceC = typefaceBuild2;
                            if (typefaceC != null) {
                                rj3Var.d(d(resources, i, str, i2, i3), typefaceC);
                            }
                            return typefaceC;
                        }
                    } catch (IOException unused3) {
                    }
                }
                if (builder != null) {
                    FontFamily fontFamilyBuild2 = builder.build();
                    typefaceBuild2 = new Typeface.CustomFallbackBuilder(fontFamilyBuild2).setStyle(es3.p(fontFamilyBuild2, i3).getStyle()).build();
                }
            } catch (Exception e2) {
                e = e2;
            }
            if (uqVar != null) {
                if (typefaceBuild2 != null) {
                    uqVar.b(typefaceBuild2);
                } else {
                    uqVar.a(-3);
                }
            }
            typefaceC = typefaceBuild2;
        }
        if (typefaceC != null) {
            rj3Var.d(d(resources, i, str, i2, i3), typefaceC);
        }
        return typefaceC;
    }

    public static Typeface c(Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceBuild;
        a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            b.d(d(resources, i, str, i2, i3), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static String d(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface e(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font f(Typeface typeface) {
        Paint paint = c;
        if (paint == null) {
            paint = new Paint();
            c = paint;
        }
        paint.setTextSize(10.0f);
        c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
