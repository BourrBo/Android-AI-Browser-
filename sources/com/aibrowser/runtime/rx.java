package com.aibrowser.runtime;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rx implements yx1 {
    public final /* synthetic */ byte a;
    public final vn6 b;
    public final a74 c;

    public /* synthetic */ rx(vn6 vn6Var, a74 a74Var, byte b) {
        this.a = b;
        this.b = vn6Var;
        this.c = a74Var;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0331  */
    /* JADX WARN: Code duplicated, block: B:218:0x0516  */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:231:0x0597  */
    @Override // com.aibrowser.runtime.yx1
    public final Object a(ss1 ss1Var) throws XmlPullParserException, IOException {
        String mimeTypeFromExtension;
        List listG;
        int size;
        Bundle bundle;
        Object obj;
        AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile;
        int iL0;
        int i;
        int i2;
        byte[] bArr;
        int i3;
        boolean z;
        int i4;
        int i5;
        Integer numD0;
        String mimeTypeFromExtension2;
        Drawable drawable;
        byte b = this.a;
        char c = 6;
        int i6 = 0;
        j51 j51Var = j51.m;
        vn6 vn6Var = this.b;
        a74 a74Var = this.c;
        String mimeTypeFromExtension3 = null;
        switch (b) {
            case 0:
                String strL0 = is0.L0(is0.A0(1, ea8.g(vn6Var)), "/", null, null, null, 62);
                sw5 sw5Var = new sw5(new oz4(ls8.a(a74Var.a.getAssets().open(strL0))), a74Var.f, new px(strL0));
                if (j06.o0(strL0)) {
                    mimeTypeFromExtension = null;
                } else {
                    String strH0 = j06.H0(j06.H0(strL0, '#'), '?');
                    String strE0 = j06.E0('.', j06.E0('/', strH0, strH0), "");
                    if (j06.o0(strE0)) {
                        mimeTypeFromExtension = null;
                    } else {
                        String lowerCase = strE0.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        mimeTypeFromExtension = (String) xo3.a.get(lowerCase);
                        if (mimeTypeFromExtension == null) {
                            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                        }
                    }
                }
                return new rw5(sw5Var, mimeTypeFromExtension, j51Var);
            case 1:
                Uri uri = Uri.parse(vn6Var.a);
                ContentResolver contentResolver = a74Var.a.getContentResolver();
                String str = vn6Var.d;
                if (qp2.o(str, "com.android.contacts") && qp2.o(is0.O0(ea8.g(vn6Var)), "display_photo")) {
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        lw.p("Unable to find a contact photo associated with '", uri, "'.");
                        return null;
                    }
                } else if (qp2.o(str, "media") && (size = (listG = ea8.g(vn6Var)).size()) >= 3 && qp2.o(listG.get(size - 3), "audio") && qp2.o(listG.get(size - 2), "albums")) {
                    jt5 jt5Var = a74Var.b;
                    wh1 wh1Var = jt5Var.a;
                    uh1 uh1Var = wh1Var instanceof uh1 ? (uh1) wh1Var : null;
                    if (uh1Var != null) {
                        int i7 = uh1Var.a;
                        wh1 wh1Var2 = jt5Var.b;
                        uh1 uh1Var2 = wh1Var2 instanceof uh1 ? (uh1) wh1Var2 : null;
                        if (uh1Var2 != null) {
                            int i8 = uh1Var2.a;
                            Bundle bundle2 = new Bundle(1);
                            bundle2.putParcelable("android.content.extra.SIZE", new Point(i7, i8));
                            bundle = bundle2;
                        } else {
                            bundle = null;
                        }
                    } else {
                        bundle = null;
                    }
                    obj = null;
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        lw.p("Unable to find a music thumbnail associated with '", uri, "'.");
                        return obj;
                    }
                } else {
                    obj = null;
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        lw.p("Unable to open '", uri, "'.");
                        return obj;
                    }
                }
                return new rw5(new sw5(new oz4(ls8.a(assetFileDescriptorOpenTypedAssetFile.createInputStream())), a74Var.f, new o01(assetFileDescriptorOpenTypedAssetFile)), contentResolver.getType(uri), j51Var);
            case 2:
                String str2 = vn6Var.a;
                int iM0 = j06.m0(str2, ";base64,", 0, false, 6);
                if (iM0 == -1 || (iL0 = j06.l0(str2, ':', 0, 6)) == -1) {
                    zu3.g("invalid data uri: ", vn6Var);
                } else {
                    String strSubstring = str2.substring(iL0 + 1, iM0);
                    o10 o10Var = q10.e;
                    int i9 = iM0 + 8;
                    int length = str2.length();
                    o10Var.getClass();
                    boolean z2 = o10Var.b;
                    b91.o(i9, length, str2.length());
                    byte[] bytes = str2.substring(i9, length).getBytes(ho0.d);
                    bytes.getClass();
                    int length2 = bytes.length;
                    b91.o(0, length2, bytes.length);
                    int i10 = -2;
                    if (length2 == 0) {
                        i2 = 0;
                    } else if (length2 != 1) {
                        if (z2) {
                            i = length2;
                            int i11 = 0;
                            while (true) {
                                char c2 = c;
                                if (i11 < length2) {
                                    int i12 = r10.b[bytes[i11] & 255];
                                    if (i12 < 0) {
                                        if (i12 == -2) {
                                            i -= length2 - i11;
                                        } else {
                                            i--;
                                        }
                                    }
                                    i11++;
                                    c = c2;
                                }
                            }
                        } else if (bytes[length2 - 1] == 61) {
                            i = length2 - 1;
                            if (bytes[length2 - 2] == 61) {
                                i = length2 - 2;
                            }
                        } else {
                            i = length2;
                        }
                        i2 = (int) ((((long) i) * 6) / 8);
                    } else {
                        lw.n(ps4.h(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                    }
                    byte[] bArr2 = new byte[i2];
                    int[] iArr = o10Var.a ? r10.d : r10.b;
                    int i13 = -8;
                    int i14 = 8;
                    int i15 = 0;
                    int i16 = 0;
                    int i17 = -8;
                    while (true) {
                        if (i6 < length2) {
                            if (i17 != i13 || (i5 = i6 + 3) >= length2) {
                                bArr = bytes;
                            } else {
                                bArr = bytes;
                                int i18 = i6 + 4;
                                int i19 = (iArr[bArr[i6 + 2] & 255] << 6) | (iArr[bytes[i6 + 1] & 255] << 12) | (iArr[bytes[i6] & 255] << 18) | iArr[bArr[i5] & 255];
                                if (i19 >= 0) {
                                    bArr2[i15] = (byte) (i19 >> 16);
                                    int i20 = i15 + 2;
                                    bArr2[i15 + 1] = (byte) (i19 >> 8);
                                    i15 += 3;
                                    bArr2[i20] = (byte) i19;
                                    bytes = bArr;
                                    i6 = i18;
                                }
                                i10 = -2;
                                i13 = -8;
                            }
                            int i21 = bArr[i6] & 255;
                            int i22 = iArr[i21];
                            if (i22 >= 0) {
                                i6++;
                                i16 = (i16 << 6) | i22;
                                int i23 = i17 + 6;
                                if (i23 >= 0) {
                                    bArr2[i15] = (byte) (i16 >>> i23);
                                    i16 &= (1 << i23) - 1;
                                    i17 -= 2;
                                    i15++;
                                } else {
                                    i17 = i23;
                                }
                                bytes = bArr;
                                i10 = -2;
                                i13 = -8;
                                i14 = 8;
                            } else if (i22 == -2) {
                                if (i17 == -8) {
                                    lw.n(ps4.h(i6, "Redundant pad character at index "));
                                } else if (i17 == -6) {
                                    i4 = i6 + 1;
                                    i3 = i4;
                                    z = true;
                                    i10 = -2;
                                } else if (i17 == -4) {
                                    int i24 = i6 + 1;
                                    if (z2) {
                                        while (i24 < length2) {
                                            if (r10.b[bArr[i24] & 255] == -1) {
                                                i24++;
                                            }
                                        }
                                    }
                                    if (i24 == length2 || bArr[i24] != 61) {
                                        lw.n(ps4.h(i24, "Missing one pad character at index "));
                                    } else {
                                        i4 = i24 + 1;
                                        i3 = i4;
                                        z = true;
                                        i10 = -2;
                                    }
                                } else if (i17 == -2) {
                                    i4 = i6 + 1;
                                    i3 = i4;
                                    z = true;
                                    i10 = -2;
                                } else {
                                    lw.r("Unreachable");
                                }
                            } else {
                                if (!z2) {
                                    char c3 = (char) i21;
                                    rl3.u(i14);
                                    String string = Integer.toString(i21, i14);
                                    string.getClass();
                                    throw new IllegalArgumentException("Invalid symbol '" + c3 + "'(" + string + ") at index " + i6);
                                }
                                i6++;
                                bytes = bArr;
                                i10 = -2;
                                i13 = -8;
                            }
                        } else {
                            bArr = bytes;
                            i3 = i6;
                            z = false;
                        }
                    }
                    if (i17 == i10) {
                        lw.n("The last unit of input does not have enough bits");
                    } else if (i17 != -8 && !z) {
                        lw.n("The padding option is set to PRESENT, but the input is not properly padded");
                    } else if (i16 == 0) {
                        if (z2) {
                            while (i3 < length2) {
                                if (r10.b[bArr[i3] & 255] == -1) {
                                    i3++;
                                }
                            }
                        }
                        if (i3 < length2) {
                            int i25 = bArr[i3] & 255;
                            StringBuilder sb = new StringBuilder("Symbol '");
                            sb.append((char) i25);
                            sb.append("'(");
                            rl3.u(8);
                            String string2 = Integer.toString(i25, 8);
                            string2.getClass();
                            sb.append(string2);
                            sb.append(") at index ");
                            lw.n(gt2.k(sb, i3 - 1, " is prohibited after the pad character"));
                        } else {
                            if (i15 == i2) {
                                id0 id0Var = new id0();
                                id0Var.j0(i2, bArr2);
                                return new rw5(new sw5(id0Var, a74Var.f, null), strSubstring, j51.l);
                            }
                            lw.r("Check failed.");
                        }
                    } else {
                        lw.n("The pad bits must be zeros");
                    }
                }
                return null;
            case 3:
                String str3 = pj4.l;
                String strF = ea8.f(vn6Var);
                if (strF == null) {
                    lw.r("filePath == null");
                    return null;
                }
                pj4 pj4VarF0 = zs8.F0(strF);
                jy1 jy1VarA = fl8.a(pj4VarF0, a74Var.f, null, null, 28);
                String strE1 = j06.E0('.', pj4VarF0.b(), "");
                if (!j06.o0(strE1)) {
                    String lowerCase2 = strE1.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    mimeTypeFromExtension3 = (String) xo3.a.get(lowerCase2);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase2);
                    }
                }
                return new rw5(jy1VarA, mimeTypeFromExtension3, j51Var);
            case 4:
                String str4 = vn6Var.e;
                if (str4 == null) {
                    str4 = "";
                }
                int iL1 = j06.l0(str4, '!', 0, 6);
                if (iL1 == -1) {
                    zu3.g("Invalid jar:file URI: ", vn6Var);
                    return null;
                }
                String str5 = pj4.l;
                pj4 pj4VarF1 = zs8.F0(str4.substring(0, iL1));
                pj4 pj4VarF2 = zs8.F0(str4.substring(iL1 + 1, str4.length()));
                ty1 ty1Var = a74Var.f;
                ty1Var.getClass();
                jy1 jy1VarA2 = fl8.a(pj4VarF2, gc8.d(pj4VarF1, ty1Var, new au6((byte) 5)), null, null, 28);
                String strE2 = j06.E0('.', pj4VarF2.b(), "");
                if (!j06.o0(strE2)) {
                    String lowerCase3 = strE2.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    mimeTypeFromExtension3 = (String) xo3.a.get(lowerCase3);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase3);
                    }
                }
                return new rw5(jy1VarA2, mimeTypeFromExtension3, j51Var);
            default:
                String str6 = vn6Var.d;
                if (str6 != null) {
                    if (j06.o0(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        String str7 = (String) is0.O0(ea8.g(vn6Var));
                        if (str7 == null || (numD0 = q06.d0(str7)) == null) {
                            lw.o("Invalid android.resource URI: ", vn6Var);
                            return null;
                        }
                        int iIntValue = numD0.intValue();
                        Context context = a74Var.a;
                        Resources resources = str6.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str6);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        String string3 = typedValue.string.toString();
                        if (j06.o0(string3)) {
                            mimeTypeFromExtension2 = null;
                        } else {
                            String strH1 = j06.H0(j06.H0(string3, '#'), '?');
                            String strE3 = j06.E0('.', j06.E0('/', strH1, strH1), "");
                            if (j06.o0(strE3)) {
                                mimeTypeFromExtension2 = null;
                            } else {
                                String lowerCase4 = strE3.toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                mimeTypeFromExtension2 = (String) xo3.a.get(lowerCase4);
                                if (mimeTypeFromExtension2 == null) {
                                    mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase4);
                                }
                            }
                        }
                        if (!qp2.o(mimeTypeFromExtension2, "text/xml")) {
                            return new rw5(new sw5(new oz4(ls8.a(resources.openRawResource(iIntValue, new TypedValue()))), a74Var.f, new n55(iIntValue, str6)), mimeTypeFromExtension2, j51Var);
                        }
                        if (str6.equals(context.getPackageName())) {
                            drawable = a88.a(context, iIntValue);
                            if (drawable == null) {
                                zu3.e(ps4.h(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = q55.a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                zu3.e(ps4.h(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        }
                        Bitmap.Config[] configArr = dp6.a;
                        boolean z3 = drawable instanceof VectorDrawable;
                        if (z3) {
                            drawable = new BitmapDrawable(context.getResources(), lg8.a(drawable, (Bitmap.Config) ji8.b(a74Var, bj2.b), a74Var.b, a74Var.c, (jt5) ji8.b(a74Var, aj2.b), a74Var.d == rr4.l));
                        }
                        return new pi2(gl8.b(drawable), z3, j51Var);
                    }
                }
                lw.o("Invalid android.resource URI: ", vn6Var);
                return null;
        }
    }
}
