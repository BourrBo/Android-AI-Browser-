package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class os5 implements sr0 {
    public static os5 d;
    public Object a;
    public Object b;
    public Object c;

    public os5(byte b) {
        switch (b) {
            case lo8.a /* 9 */:
                this.a = new HashMap();
                this.b = null;
                this.c = null;
                break;
            default:
                this.a = null;
                break;
        }
    }

    public static os5 j(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new os5(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    @Override // com.aibrowser.runtime.sr0
    public ArrayList a(int i) {
        ur0 ur0Var = (ur0) this.a;
        Integer num = (Integer) ((ec2) this.b).j.get(Integer.valueOf(i));
        if (num == null) {
            Log.w("PdfBox-Android", "Trying to un-substitute a never-before-seen gid: " + i);
        } else {
            i = num.intValue();
        }
        return ur0Var.a(i);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[LOOP:8: B:34:0x0092->B:38:0x00a2, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    @Override // com.aibrowser.runtime.sr0
    public int b(int i) {
        String str;
        int length;
        int i2;
        String str2;
        String str3;
        ?? Values;
        int i3;
        Iterator it;
        int i4;
        int iBinarySearch;
        int iB = ((ur0) this.a).b(i);
        HashMap map = e54.a;
        int i5 = 0;
        if (i < 0 || i > 1114111) {
            lw.n(ps4.h(i, "Invalid codepoint: "));
            return 0;
        }
        if (i < 0 || i > 1114111) {
            lw.n(ps4.h(i, "Invalid codepoint: "));
            return 0;
        }
        if (Character.getType(i) == 0) {
            str = "Unknown";
        } else {
            int iBinarySearch2 = Arrays.binarySearch(e54.b, i);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-iBinarySearch2) - 2;
            }
            str = e54.c[iBinarySearch2];
        }
        String[] strArr = (String[]) e54.a.get(str);
        ec2 ec2Var = (ec2) this.b;
        List list = (List) this.c;
        HashMap map2 = ec2Var.i;
        if (iB == -1) {
            return -1;
        }
        Integer num = (Integer) map2.get(Integer.valueOf(iB));
        if (num != null) {
            return num.intValue();
        }
        byte b = 1;
        if (strArr.length != 1) {
            length = strArr.length;
            i2 = 0;
            while (true) {
                if (i2 < length) {
                    str2 = strArr[0];
                    break;
                }
                str3 = strArr[i2];
                if (ec2Var.f.containsKey(str3)) {
                    ec2Var.k = str3;
                    str2 = str3;
                    break;
                }
                i2++;
            }
        } else {
            String str4 = strArr[0];
            if (!"Inherited".equals(str4) && (!"DFLT".equals(str4) || ec2Var.f.containsKey(str4))) {
                length = strArr.length;
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                        str2 = strArr[0];
                        break;
                    }
                    str3 = strArr[i2];
                    if (ec2Var.f.containsKey(str3)) {
                        ec2Var.k = str3;
                        str2 = str3;
                        break;
                    }
                    i2++;
                }
            } else {
                str2 = ec2Var.k;
                if (str2 == null) {
                    str2 = (String) ec2Var.f.keySet().iterator().next();
                    ec2Var.k = str2;
                }
            }
        }
        ?? arrayList = Collections.EMPTY_LIST;
        dc2 dc2Var = (dc2) ec2Var.f.get(str2);
        if (dc2Var == null) {
            Values = arrayList;
        } else if (dc2Var.a == null) {
            Values = dc2Var.b.values();
        } else {
            ArrayList arrayList2 = new ArrayList(dc2Var.b.values());
            arrayList2.add(dc2Var.a);
            Values = arrayList2;
        }
        if (!Values.isEmpty()) {
            arrayList = new ArrayList();
            for (zb2 zb2Var : Values) {
                int i6 = zb2Var.a;
                if (i6 != 65535) {
                    yb2[] yb2VarArr = ec2Var.g;
                    if (i6 < yb2VarArr.length) {
                        arrayList.add(yb2VarArr[i6]);
                    }
                }
                for (int i7 : zb2Var.b) {
                    yb2[] yb2VarArr2 = ec2Var.g;
                    if (i7 < yb2VarArr2.length && (list == null || list.contains(yb2VarArr2[i7].a))) {
                        arrayList.add(ec2Var.g[i7]);
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((yb2) it2.next()).a.equals("vrt2")) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((yb2) it3.next()).a.equals("vert")) {
                            it3.remove();
                        }
                    }
                    break;
                }
            }
            if (list != null && arrayList.size() > 1) {
                Collections.sort(arrayList, new ix1(list, b));
            }
        }
        Iterator it4 = arrayList.iterator();
        int iA = iB;
        while (it4.hasNext()) {
            yb2 yb2Var = (yb2) it4.next();
            int[] iArr = (int[]) yb2Var.b.l;
            int length2 = iArr.length;
            int i8 = i5;
            while (i8 < length2) {
                u92 u92Var = ec2Var.h[iArr[i8]];
                if (u92Var.b != b) {
                    Log.d("PdfBox-Android", "Skipping GSUB feature '" + yb2Var.a + "' because it requires unsupported lookup table type " + u92Var.b);
                } else {
                    ac2[] ac2VarArr = (ac2[]) u92Var.c;
                    int length3 = ac2VarArr.length;
                    int i9 = i5;
                    while (true) {
                        if (i9 < length3) {
                            ac2 ac2Var = ac2VarArr[i9];
                            i3 = i5;
                            xb2 xb2Var = ac2Var.b;
                            switch (xb2Var.b) {
                                case 0:
                                    it = it4;
                                    i4 = iB;
                                    iBinarySearch = Arrays.binarySearch((int[]) xb2Var.c, iA);
                                    break;
                                default:
                                    do1[] do1VarArr = (do1[]) xb2Var.c;
                                    int length4 = do1VarArr.length;
                                    int i10 = i3;
                                    while (true) {
                                        if (i10 >= length4) {
                                            it = it4;
                                            i4 = iB;
                                            iBinarySearch = -1;
                                        } else {
                                            it = it4;
                                            do1 do1Var = do1VarArr[i10];
                                            i4 = iB;
                                            int i11 = do1Var.b;
                                            if (i11 <= iA && iA <= do1Var.c) {
                                                iBinarySearch = (do1Var.d + iA) - i11;
                                            } else {
                                                i10++;
                                                it4 = it;
                                                iB = i4;
                                            }
                                        }
                                        break;
                                    }
                                    break;
                            }
                            if (iBinarySearch >= 0) {
                                iA = ac2Var.a(iA, iBinarySearch);
                            } else {
                                i9++;
                                i5 = i3;
                                it4 = it;
                                iB = i4;
                            }
                        }
                    }
                    i8++;
                    i5 = i3;
                    it4 = it;
                    iB = i4;
                    b = 1;
                }
                it = it4;
                i4 = iB;
                i3 = i5;
                i8++;
                i5 = i3;
                it4 = it;
                iB = i4;
                b = 1;
            }
        }
        int i12 = iB;
        map2.put(Integer.valueOf(i12), Integer.valueOf(iA));
        ec2Var.j.put(Integer.valueOf(iA), Integer.valueOf(i12));
        return iA;
    }

    public ColorStateList c(int i) {
        int resourceId;
        ColorStateList colorStateListD;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListD = g58.d((Context) this.a, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListD;
    }

    public Drawable d(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : a88.a((Context) this.a, resourceId);
    }

    public Drawable e(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.b).hasValue(i) || (resourceId = ((TypedArray) this.b).getResourceId(i, 0)) == 0) {
            return null;
        }
        yp ypVarA = yp.a();
        Context context = (Context) this.a;
        synchronized (ypVarA) {
            drawableE = ypVarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public Typeface f(int i, int i2, uq uqVar) {
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.b).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.c;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.c = typedValue;
            }
            Context context = (Context) this.a;
            ThreadLocal threadLocal = q55.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    uqVar.a(-3);
                    return null;
                }
                Typeface typeface = (Typeface) pk6.b.c(pk6.d(resources, resourceId, string, typedValue.assetCookie, i2));
                if (typeface != null) {
                    uqVar.b(typeface);
                    return typeface;
                }
                try {
                    try {
                        if (!string.toLowerCase().endsWith(".xml")) {
                            Typeface typefaceC = pk6.c(resources, resourceId, string, typedValue.assetCookie, i2);
                            if (typefaceC != null) {
                                uqVar.b(typefaceC);
                            } else {
                                uqVar.a(-3);
                            }
                            return typefaceC;
                        }
                        b52 b52VarA = qj8.a(resources.getXml(resourceId), resources);
                        if (b52VarA != null) {
                            return pk6.b(context, b52VarA, resources, resourceId, string, typedValue.assetCookie, i2, uqVar, true);
                        }
                        try {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            uqVar.a(-3);
                            return null;
                        } catch (IOException e) {
                            iOException = e;
                        } catch (XmlPullParserException e2) {
                            xmlPullParserException = e2;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                            uqVar.a(-3);
                            return null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        iOException = e;
                    } catch (XmlPullParserException e4) {
                        e = e4;
                        xmlPullParserException = e;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                        uqVar.a(-3);
                        return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                } catch (XmlPullParserException e6) {
                    e = e6;
                }
                iOException = e;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                uqVar.a(-3);
                return null;
            }
        }
        return null;
    }

    public ah6 g(cr1 cr1Var, cg6 cg6Var) {
        Set set = (Set) this.a;
        if (set.contains(cr1Var)) {
            return new ah6((h00) this.b, cr1Var, cg6Var, (bh6) this.c);
        }
        bv1.n("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{cr1Var, set});
        return null;
    }

    public boolean h() {
        if (((uy5) this.a).getValue() != this.c) {
            return true;
        }
        os5 os5Var = (os5) this.b;
        return os5Var != null && os5Var.h();
    }

    public void i(long j, int i) {
        this.b = new ny6();
        ((HashMap) this.a).put(Long.valueOf(j), (ny6) this.b);
        ((ny6) this.b).getClass();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object k(bt2 bt2Var, h11 h11Var) {
        ms5 ms5Var;
        bv3 bv3Var;
        if (h11Var instanceof ms5) {
            ms5Var = (ms5) h11Var;
            int i = ms5Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ms5Var.o = i - Integer.MIN_VALUE;
            } else {
                ms5Var = new ms5(this, h11Var);
            }
        } else {
            ms5Var = new ms5(this, h11Var);
        }
        Object obj = ms5Var.m;
        int i2 = ms5Var.o;
        if (i2 == 0) {
            et2.M(obj);
            bv3Var = (bv3) this.b;
            ms5Var.k = bt2Var;
            ms5Var.l = bv3Var;
            ms5Var.o = 1;
            Object objA = bv3Var.a(ms5Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv3 bv3Var2 = ms5Var.l;
            bt2 bt2Var2 = ms5Var.k;
            et2.M(obj);
            bv3Var = bv3Var2;
            bt2Var = bt2Var2;
        }
        try {
            if (bt2Var == ((bt2) this.c)) {
                this.c = null;
            }
            return nm6.a;
        } finally {
            bv3Var.b(null);
        }
    }

    public void l() {
        ((TypedArray) this.b).recycle();
    }

    public void m(long j) {
        HashMap map = (HashMap) this.a;
        if (((ny6) this.c) != null) {
            Log.w("PdfBox-Android", "Method must be called only ones with last startxref value.");
            return;
        }
        ny6 ny6Var = new ny6();
        this.c = ny6Var;
        ny6Var.a = new vh0();
        ny6 ny6Var2 = (ny6) map.get(Long.valueOf(j));
        ArrayList arrayList = new ArrayList();
        if (ny6Var2 == null) {
            Log.w("PdfBox-Android", "Did not found XRef object at specified startxref position " + j);
            arrayList.addAll(map.keySet());
            Collections.sort(arrayList);
        } else {
            ((ny6) this.c).getClass();
            arrayList.add(Long.valueOf(j));
            do {
                vh0 vh0Var = ny6Var2.a;
                if (vh0Var == null) {
                    break;
                }
                long jT0 = vh0Var.t0(ci0.Y3);
                if (jT0 == -1) {
                    break;
                }
                ny6Var2 = (ny6) map.get(Long.valueOf(jT0));
                if (ny6Var2 == null) {
                    Log.w("PdfBox-Android", "Did not found XRef object pointed to by 'Prev' key at position " + jT0);
                    break;
                }
                arrayList.add(Long.valueOf(jT0));
            } while (arrayList.size() < map.size());
            Collections.reverse(arrayList);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ny6 ny6Var3 = (ny6) map.get((Long) it.next());
            vh0 vh0Var2 = ny6Var3.a;
            if (vh0Var2 != null) {
                ((ny6) this.c).a.f0(vh0Var2);
            }
            ((ny6) this.c).b.putAll(ny6Var3.b);
        }
    }

    public void n(gi0 gi0Var, long j) {
        ny6 ny6Var = (ny6) this.b;
        if (ny6Var != null) {
            if (ny6Var.b.containsKey(gi0Var)) {
                return;
            }
            ((ny6) this.b).b.put(gi0Var, Long.valueOf(j));
        } else {
            Log.w("PdfBox-Android", "Cannot add XRef entry for '" + gi0Var.k + "' because XRef start was not signalled.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.aibrowser.runtime.bt2] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aibrowser.runtime.bt2] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public Object o(bt2 bt2Var, h11 h11Var) {
        ns5 ns5Var;
        ?? r1;
        ?? r0;
        if (h11Var instanceof ns5) {
            ns5Var = (ns5) h11Var;
            int i = ns5Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ns5Var.o = i - Integer.MIN_VALUE;
            } else {
                ns5Var = new ns5(this, h11Var);
            }
        } else {
            ns5Var = new ns5(this, h11Var);
        }
        Object obj = ns5Var.m;
        int i2 = ns5Var.o;
        e31 e31Var = e31.k;
        try {
            if (i2 == 0) {
                et2.M(obj);
                bv3 bv3Var = (bv3) this.b;
                ns5Var.k = bt2Var;
                ns5Var.l = bv3Var;
                ns5Var.o = 1;
                if (bv3Var.a(ns5Var) != e31Var) {
                    r1 = bt2Var;
                    bt2Var = bv3Var;
                }
                return e31Var;
            }
            if (i2 == 1) {
                yu3 yu3Var = ns5Var.l;
                bt2 bt2Var2 = ns5Var.k;
                et2.M(obj);
                r1 = bt2Var2;
                bt2Var = yu3Var;
            } else {
                if (i2 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu3 yu3Var2 = ns5Var.l;
                bt2 bt2Var3 = ns5Var.k;
                et2.M(obj);
                r0 = bt2Var3;
                bt2Var = yu3Var2;
            }
            r1 = r0;
            this.c = r1;
            bt2Var.b(null);
            return true;
            bt2 bt2Var4 = (bt2) this.c;
            if (bt2Var4 != null) {
                bt2Var4.b();
            }
            if (bt2Var4 != null) {
                bt2Var4.a(new ls5((ln3) this.a));
            }
            if (bt2Var4 != null) {
                ns5Var.k = r1;
                ns5Var.l = bt2Var;
                ns5Var.o = 2;
                if (bt2Var4.m(ns5Var) != e31Var) {
                    r0 = r1;
                    bt2Var = bt2Var;
                    r1 = r0;
                }
                return e31Var;
            }
            this.c = r1;
            bt2Var.b(null);
            return true;
        } catch (Throwable th) {
            bt2Var.b(null);
            throw th;
        }
    }

    public os5(yn2 yn2Var, Method[] methodArr, Method method) {
        yn2Var.getClass();
        this.a = yn2Var;
        this.b = methodArr;
        this.c = method;
    }

    public os5(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public os5(uk6 uk6Var, os5 os5Var) {
        this.a = uk6Var;
        this.b = os5Var;
        this.c = uk6Var.k;
    }

    public /* synthetic */ os5(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
