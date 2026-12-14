package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketException;
import java.util.AbstractList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ld1 implements th8 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public ld1(id0 id0Var) {
        this.a = (byte) 0;
        this.c = qp2.Y(id0Var);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public static IOException d(ld1 ld1Var, boolean z, IOException iOException, int i) {
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & 8) == 0;
        if (iOException != null) {
            ld1Var.o(iOException);
        }
        if (z3) {
            cv1 cv1Var = ((sz4) ld1Var.c).n;
            if (iOException != null) {
                cv1Var.getClass();
            } else {
                cv1Var.getClass();
            }
        }
        if (z2) {
            cv1 cv1Var2 = ((sz4) ld1Var.c).n;
            if (iOException != null) {
                cv1Var2.getClass();
            } else {
                cv1Var2.getClass();
            }
        }
        return ((sz4) ld1Var.c).h(ld1Var, z3 && !z, z2 && !z, z2 && z, z3 && z, iOException);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0297  */
    @Override // com.aibrowser.runtime.th8
    public a66 a(fm2 fm2Var) throws jp3 {
        String str;
        if (((x28) this.e) == null) {
            zzb();
        }
        if (((x28) this.e) == null) {
            throw new jp3(14, "Waiting for the text recognition module to be downloaded. Please wait.");
        }
        y14 y14Var = new y14(fm2Var.a);
        int i = fm2Var.b;
        int i2 = fm2Var.c;
        try {
            x28 x28Var = (x28) this.e;
            ip2.i(x28Var);
            Parcel parcelD = x28Var.d();
            int i3 = eo7.a;
            parcelD.writeStrongBinder(y14Var);
            char c = 1;
            parcelD.writeInt(1);
            int iE = xr7.e(parcelD, 20293);
            int i4 = 4;
            char c2 = 2;
            xr7.g(parcelD, 2, 4);
            parcelD.writeInt(i);
            char c3 = 3;
            xr7.g(parcelD, 3, 4);
            parcelD.writeInt(i2);
            xr7.g(parcelD, 4, 4);
            int i5 = 0;
            parcelD.writeInt(0);
            xr7.g(parcelD, 5, 8);
            parcelD.writeLong(0L);
            xr7.g(parcelD, 6, 4);
            parcelD.writeInt(0);
            xr7.f(parcelD, iE);
            Parcel parcelE = x28Var.e(parcelD, 1);
            ve8[] ve8VarArr = (ve8[]) parcelE.createTypedArray(ve8.CREATOR);
            parcelE.recycle();
            SparseArray sparseArray = new SparseArray();
            for (ve8 ve8Var : ve8VarArr) {
                SparseArray sparseArray2 = (SparseArray) sparseArray.get(ve8Var.t);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    sparseArray.append(ve8Var.t, sparseArray2);
                }
                sparseArray2.append(ve8Var.u, ve8Var);
            }
            Object[] objArrCopyOf = new Object[4];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                byte b = 7;
                if (i6 >= sparseArray.size()) {
                    qo7 qo7VarG = vm7.g(i7, objArrCopyOf);
                    return new a66(wd8.j(md8.b(qo7VarG, new nb5((byte) 7))), qo7VarG);
                }
                SparseArray sparseArray3 = (SparseArray) sparseArray.valueAt(i6);
                Object[] objArrCopyOf2 = new Object[i4];
                int i8 = i5;
                int i9 = i8;
                while (i8 < sparseArray3.size()) {
                    ve8 ve8Var2 = (ve8) sparseArray3.valueAt(i8);
                    ve8Var2.getClass();
                    char c4 = c3;
                    int i10 = i9 + 1;
                    char c5 = c;
                    int length = objArrCopyOf2.length;
                    if (length < i10) {
                        int i11 = length + (length >> 1) + 1;
                        if (i11 < i10) {
                            int iHighestOneBit = Integer.highestOneBit(i9);
                            i11 = iHighestOneBit + iHighestOneBit;
                        }
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, i11 < 0 ? Integer.MAX_VALUE : i11);
                    }
                    objArrCopyOf2[i9] = ve8Var2;
                    i8++;
                    c = c5;
                    i9 = i10;
                    c3 = c4;
                }
                char c6 = c3;
                char c7 = c;
                qo7 qo7VarG2 = vm7.g(i9, objArrCopyOf2);
                AbstractList abstractListB = md8.b(qo7VarG2, new pb5(b));
                tw7 tw7Var = ((ve8) qo7VarG2.get(i5)).l;
                pm7 pm7VarListIterator = qo7VarG2.listIterator(i5);
                int iMax = Integer.MIN_VALUE;
                int iMax2 = Integer.MIN_VALUE;
                int iMin = Integer.MAX_VALUE;
                int iMin2 = Integer.MAX_VALUE;
                while (pm7VarListIterator.hasNext()) {
                    int i12 = i5;
                    tw7 tw7Var2 = ((ve8) pm7VarListIterator.next()).l;
                    char c8 = c2;
                    int i13 = tw7Var.k;
                    float f = tw7Var.o;
                    int i14 = -tw7Var.l;
                    double d = f;
                    double dSin = Math.sin(Math.toRadians(d));
                    double dCos = Math.cos(Math.toRadians(d));
                    SparseArray sparseArray4 = sparseArray;
                    Point[] pointArr = new Point[4];
                    int i15 = tw7Var2.k;
                    pm7 pm7Var = pm7VarListIterator;
                    int i16 = tw7Var2.n;
                    int i17 = tw7Var2.m;
                    Point point = new Point(i15, tw7Var2.l);
                    pointArr[i12] = point;
                    point.offset(-i13, i14);
                    Point point2 = pointArr[i12];
                    int i18 = point2.x;
                    int i19 = i6;
                    double d2 = point2.y;
                    int i20 = (int) ((((double) i18) * dCos) + (d2 * dSin));
                    point2.x = i20;
                    int i21 = (int) ((((double) (-i18)) * dSin) + (d2 * dCos));
                    point2.y = i21;
                    int i22 = i20 + i17;
                    pointArr[c7] = new Point(i22, i21);
                    int i23 = i21 + i16;
                    pointArr[c8] = new Point(i22, i23);
                    pointArr[c6] = new Point(i20, i23);
                    for (int i24 = i12; i24 < 4; i24++) {
                        Point point3 = pointArr[i24];
                        iMin = Math.min(iMin, point3.x);
                        iMax = Math.max(iMax, point3.x);
                        iMin2 = Math.min(iMin2, point3.y);
                        iMax2 = Math.max(iMax2, point3.y);
                    }
                    i6 = i19;
                    c2 = c8;
                    i5 = i12;
                    sparseArray = sparseArray4;
                    pm7VarListIterator = pm7Var;
                }
                SparseArray sparseArray5 = sparseArray;
                int i25 = i5;
                int i26 = i6;
                char c9 = c2;
                int i27 = tw7Var.k;
                float f2 = tw7Var.o;
                int i28 = tw7Var.l;
                double d3 = f2;
                double dSin2 = Math.sin(Math.toRadians(d3));
                double dCos2 = Math.cos(Math.toRadians(d3));
                Point[] pointArr2 = {new Point(iMin, iMin2), new Point(iMax, iMin2), new Point(iMax, iMax2), new Point(iMin, iMax2)};
                int i29 = i25;
                while (i29 < 4) {
                    Point point4 = pointArr2[i29];
                    double d4 = point4.x;
                    double d5 = d4 * dCos2;
                    double d6 = dCos2;
                    double d7 = point4.y;
                    point4.x = (int) (d5 - (d7 * dSin2));
                    point4.y = (int) ((d4 * dSin2) + (d7 * d6));
                    point4.offset(i27, i28);
                    i29++;
                    dCos2 = d6;
                }
                List listAsList = Arrays.asList(pointArr2);
                String strJ = wd8.j(md8.b(abstractListB, new qd5((byte) 7)));
                Rect rectC = gd8.c(listAsList);
                HashMap map = new HashMap();
                Iterator it = abstractListB.iterator();
                while (it.hasNext()) {
                    String str2 = (String) ((y56) it.next()).b;
                    map.put(str2, Integer.valueOf((map.containsKey(str2) ? ((Integer) map.get(str2)).intValue() : i25) + 1));
                }
                Set setEntrySet = map.entrySet();
                if (setEntrySet.isEmpty()) {
                    str = "und";
                } else {
                    str = (String) ((Map.Entry) Collections.max(setEntrySet, kv7.a)).getKey();
                    if (be8.c(str)) {
                        str = "und";
                    }
                }
                z56 z56Var = new z56(strJ, rectC, listAsList, str, null);
                int i30 = i7 + 1;
                int length2 = objArrCopyOf.length;
                if (length2 < i30) {
                    int i31 = length2 + (length2 >> 1) + 1;
                    if (i31 < i30) {
                        int iHighestOneBit2 = Integer.highestOneBit(i7);
                        i31 = iHighestOneBit2 + iHighestOneBit2;
                    }
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i31 < 0 ? Integer.MAX_VALUE : i31);
                }
                objArrCopyOf[i7] = z56Var;
                i6 = i26 + 1;
                c3 = c6;
                c = c7;
                i7 = i30;
                c2 = c9;
                i5 = i25;
                sparseArray = sparseArray5;
                i4 = 4;
            }
        } catch (RemoteException e) {
            throw new jp3("Failed to run legacy text recognizer.", e);
        }
    }

    @Override // com.aibrowser.runtime.th8
    public void b() {
        switch (this.a) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                synchronized (this.c) {
                    try {
                        if (((ArrayDeque) this.d).isEmpty()) {
                            this.b = false;
                            return;
                        } else {
                            ht8 ht8Var = (ht8) ((ArrayDeque) this.d).remove();
                            s(ht8Var.a, ht8Var.b);
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                x28 x28Var = (x28) this.e;
                if (x28Var != null) {
                    try {
                        x28Var.f(x28Var.d(), 2);
                        break;
                    } catch (RemoteException e) {
                        Log.e("LegacyTextDelegate", "Failed to release legacy text recognizer.", e);
                    }
                    this.e = null;
                    return;
                }
                return;
        }
    }

    public void c() {
        li1 li1Var = (li1) this.e;
        synchronized (li1Var) {
            try {
                if (this.b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (qp2.o(((ei1) this.c).g, this)) {
                    li1Var.b(this, false);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        li1 li1Var = (li1) this.e;
        synchronized (li1Var) {
            try {
                if (this.b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (qp2.o(((ei1) this.c).g, this)) {
                    li1Var.b(this, true);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(boolean z) {
        mi1 mi1Var = (mi1) this.e;
        synchronized (mi1Var.r) {
            try {
                if (this.b) {
                    throw new IllegalStateException("editor is closed");
                }
                if (qp2.o(((fi1) this.c).g, this)) {
                    mi1Var.a(this, z);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g() {
        ei1 ei1Var = (ei1) this.c;
        if (qp2.o(ei1Var.g, this)) {
            li1 li1Var = (li1) this.e;
            if (li1Var.v) {
                li1Var.b(this, false);
            } else {
                ei1Var.f = true;
            }
        }
    }

    public pj4 h(int i) {
        pj4 pj4Var;
        mi1 mi1Var = (mi1) this.e;
        synchronized (mi1Var.r) {
            if (this.b) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.d)[i] = true;
            Object obj = ((fi1) this.c).d.get(i);
            ui8.a(mi1Var.A, (pj4) obj);
            pj4Var = (pj4) obj;
        }
        return pj4Var;
    }

    public tz4 i() {
        lv1 lv1VarJ = ((mv1) this.e).j();
        tz4 tz4Var = lv1VarJ instanceof tz4 ? (tz4) lv1VarJ : null;
        if (tz4Var != null) {
            return tz4Var;
        }
        lw.r("no connection for CONNECT tunnels");
        return null;
    }

    public xs5 j(int i) {
        li1 li1Var = (li1) this.e;
        synchronized (li1Var) {
            try {
                if (this.b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!qp2.o(((ei1) this.c).g, this)) {
                    return new d50();
                }
                if (!((ei1) this.c).e) {
                    boolean[] zArr = (boolean[]) this.d;
                    zArr.getClass();
                    zArr[i] = true;
                }
                pj4 pj4Var = (pj4) ((ei1) this.c).d.get(i);
                try {
                    ji1 ji1Var = li1Var.l;
                    ji1Var.getClass();
                    pj4Var.getClass();
                    return new rx1(ji1Var.J(pj4Var, false), new v(li1Var, this, (byte) 28));
                } catch (FileNotFoundException unused) {
                    return new d50();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public f05 k(t55 t55Var) throws IOException {
        ld1 ld1Var;
        try {
            String strA = t55Var.p.a("Content-Type");
            if (strA == null) {
                strA = null;
            }
            long jG = ((mv1) this.e).g(t55Var);
            ld1Var = this;
            try {
                return new f05(strA, jG, new oz4(new kv1(ld1Var, ((mv1) this.e).f(t55Var), jG, false)));
            } catch (IOException e) {
                e = e;
                IOException iOException = e;
                ((sz4) ld1Var.c).n.getClass();
                ld1Var.o(iOException);
                throw iOException;
            }
        } catch (IOException e2) {
            e = e2;
            ld1Var = this;
        }
    }

    public r55 l(boolean z) throws IOException {
        try {
            r55 r55VarE = ((mv1) this.e).e(z);
            if (r55VarE == null) {
                return r55VarE;
            }
            r55VarE.n = this;
            return r55VarE;
        } catch (IOException e) {
            ((sz4) this.c).n.getClass();
            o(e);
            throw e;
        }
    }

    public vd0 m() {
        return (vd0) ps4.e(1, (ArrayList) this.c);
    }

    public void n(Executor executor, Runnable runnable) {
        synchronized (this.c) {
            try {
                if (this.b) {
                    ((ArrayDeque) this.d).add(new ht8(executor, runnable));
                } else {
                    this.b = true;
                    s(executor, runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(IOException iOException) {
        this.b = true;
        ((mv1) this.e).j().d((sz4) this.c, iOException);
    }

    public ba1 p() throws SocketException {
        sz4 sz4Var = (sz4) this.c;
        if (sz4Var.t) {
            lw.r("Check failed.");
            return null;
        }
        sz4Var.t = true;
        sz4Var.o.i();
        synchronized (sz4Var) {
            if (sz4Var.B == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (sz4Var.x || sz4Var.y) {
                throw new IllegalStateException("Check failed.");
            }
            if (sz4Var.v) {
                throw new IllegalStateException("Check failed.");
            }
            if (!sz4Var.w) {
                throw new IllegalStateException("Check failed.");
            }
            sz4Var.w = false;
            sz4Var.x = true;
            sz4Var.y = true;
        }
        lv1 lv1VarJ = ((mv1) this.e).j();
        lv1VarJ.getClass();
        tz4 tz4Var = (tz4) lv1VarJ;
        tz4Var.e.setSoTimeout(0);
        tz4Var.f();
        return new ba1(this);
    }

    public void q(String str, int i, long j, k82 k82Var) {
        str.getClass();
        id0 id0Var = new id0();
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.add(id0Var);
        this.b = false;
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.add(str);
        try {
            k82Var.A(id0Var);
            int i2 = this.b ? 32 : 0;
            this.b = true;
            arrayList.remove(arrayList.size() - 1);
            arrayList2.remove(arrayList2.size() - 1);
            vd0 vd0VarM = m();
            if (j < 31) {
                vd0VarM.writeByte(i | i2 | ((int) j));
            } else {
                vd0VarM.writeByte(i | i2 | 31);
                r(j);
            }
            long j2 = id0Var.l;
            if (j2 >= 128) {
                int iNumberOfLeadingZeros = (71 - Long.numberOfLeadingZeros(j2)) / 8;
                vd0VarM.writeByte(iNumberOfLeadingZeros | 128);
                int i3 = (iNumberOfLeadingZeros - 1) * 8;
                int iJ = vp2.j(i3, 0, -8);
                if (iJ <= i3) {
                    while (true) {
                        vd0VarM.writeByte((int) (j2 >> i3));
                        if (i3 == iJ) {
                            break;
                        } else {
                            i3 -= 8;
                        }
                    }
                }
            } else {
                vd0VarM.writeByte((int) j2);
            }
            vd0VarM.E(id0Var);
        } catch (Throwable th) {
            arrayList.remove(arrayList.size() - 1);
            arrayList2.remove(arrayList2.size() - 1);
            throw th;
        }
    }

    public void r(long j) {
        vd0 vd0VarM = m();
        int iNumberOfLeadingZeros = (((70 - Long.numberOfLeadingZeros(j)) / 7) - 1) * 7;
        int iJ = vp2.j(iNumberOfLeadingZeros, 0, -7);
        if (iJ > iNumberOfLeadingZeros) {
            return;
        }
        while (true) {
            vd0VarM.writeByte((iNumberOfLeadingZeros == 0 ? 0 : 128) | ((int) ((j >> iNumberOfLeadingZeros) & 127)));
            if (iNumberOfLeadingZeros == iJ) {
                return;
            } else {
                iNumberOfLeadingZeros -= 7;
            }
        }
    }

    public void s(Executor executor, Runnable runnable) {
        try {
            executor.execute(new j4((byte) 18, this, runnable, false));
        } catch (RejectedExecutionException unused) {
            b();
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return is0.L0((ArrayList) this.e, " / ", null, null, null, 62);
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.th8
    public void zzb() throws jp3 {
        vb8 y58Var;
        Context context = (Context) this.c;
        if (((x28) this.e) != null) {
            return;
        }
        try {
            IBinder iBinderB = fo1.c(context, fo1.b, "com.google.android.gms.vision.dynamite").b("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator");
            int i = r88.d;
            if (iBinderB == null) {
                y58Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
                y58Var = iInterfaceQueryLocalInterface instanceof vb8 ? (vb8) iInterfaceQueryLocalInterface : new y58(iBinderB, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator", (byte) 2);
            }
            x28 x28VarG = ((y58) y58Var).g(new y14(context), (sn8) this.d);
            this.e = x28VarG;
            if (x28VarG != null || this.b) {
                return;
            }
            Log.d("LegacyTextDelegate", "Request OCR optional module download.");
            w64.a(context, "ocr");
            this.b = true;
        } catch (RemoteException e) {
            throw new jp3("Failed to create legacy text recognizer.", e);
        } catch (bo1 e2) {
            throw new jp3("Failed to load deprecated vision dynamite module.", e2);
        }
    }

    public ld1(Context context) {
        this.a = (byte) 6;
        this.d = new sn8(null);
        this.c = context;
    }

    public ld1() {
        this.a = (byte) 5;
        this.c = new Object();
        this.d = new ArrayDeque();
        this.e = new AtomicReference();
    }

    public ld1(ov3 ov3Var) {
        this.a = (byte) 4;
        this.d = ov3Var;
        this.e = new ce5();
        this.c = new ArrayList();
    }

    public ld1(sz4 sz4Var, nv1 nv1Var, mv1 mv1Var) {
        this.a = (byte) 3;
        nv1Var.getClass();
        this.c = sz4Var;
        this.d = nv1Var;
        this.e = mv1Var;
    }

    public ld1(mi1 mi1Var, fi1 fi1Var) {
        this.a = (byte) 2;
        this.e = mi1Var;
        this.c = fi1Var;
        this.d = new boolean[2];
    }

    public ld1(li1 li1Var, ei1 ei1Var) {
        boolean[] zArr;
        this.a = (byte) 1;
        this.e = li1Var;
        this.c = ei1Var;
        if (ei1Var.e) {
            zArr = null;
        } else {
            li1Var.getClass();
            zArr = new boolean[2];
        }
        this.d = zArr;
    }
}
