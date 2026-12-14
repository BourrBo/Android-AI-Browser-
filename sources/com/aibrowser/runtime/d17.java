package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.AbstractList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d17 extends s67 implements jd7 {
    public final Context c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;
    public qr5 h;

    public d17(Context context, String str, String str2, String str3, boolean z) {
        super("com.google.mlkit.vision.text.aidls.ITextRecognizer");
        this.c = context;
        this.d = str;
        this.f = str2;
        this.g = str3;
        this.e = z;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:109:0x0306  */
    /* JADX WARN: Code duplicated, block: B:112:0x0341  */
    /* JADX WARN: Code duplicated, block: B:113:0x0348  */
    /* JADX WARN: Code duplicated, block: B:119:0x0363  */
    /* JADX WARN: Code duplicated, block: B:122:0x0371  */
    /* JADX WARN: Code duplicated, block: B:124:0x0387  */
    /* JADX WARN: Code duplicated, block: B:126:0x0397  */
    /* JADX WARN: Code duplicated, block: B:129:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:130:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0400  */
    /* JADX WARN: Code duplicated, block: B:138:0x040d  */
    /* JADX WARN: Code duplicated, block: B:139:0x040f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0429  */
    /* JADX WARN: Code duplicated, block: B:144:0x0443  */
    /* JADX WARN: Code duplicated, block: B:145:0x0449  */
    /* JADX WARN: Code duplicated, block: B:151:0x0482  */
    /* JADX WARN: Code duplicated, block: B:153:0x0491  */
    /* JADX WARN: Code duplicated, block: B:156:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:157:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:231:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x0206  */
    /* JADX WARN: Code duplicated, block: B:80:0x021c  */
    /* JADX WARN: Code duplicated, block: B:81:0x021e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0238  */
    /* JADX WARN: Code duplicated, block: B:84:0x023a  */
    /* JADX WARN: Code duplicated, block: B:86:0x023d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0272  */
    /* JADX WARN: Code duplicated, block: B:93:0x027f  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b9  */
    @Override // com.aibrowser.runtime.s67
    public final boolean a(int i, Parcel parcel, Parcel parcel2) throws RemoteException {
        boolean z;
        e17 e17VarA;
        int i2;
        tb7 tb7VarA;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Matrix matrix;
        qg7<w17> qg7VarP;
        HashMap map;
        HashMap map2;
        HashMap map3;
        int i8;
        int i9;
        xb7 xb7Var;
        int i10;
        Iterator it;
        ec7 ec7VarB;
        nr5 nr5Var;
        AbstractList dc7Var;
        ec7 ec7VarB2;
        int i11;
        int i12;
        w17 w17Var;
        ec7 ec7VarB3;
        Integer numValueOf;
        qd5 qd5Var;
        AbstractList dc7Var2;
        w17 w17Var2;
        Integer numValueOf2;
        ec7 ec7VarB4;
        Integer numValueOf3;
        xb7 xb7Var2;
        w17 w17Var3;
        Integer numValueOf4;
        ec7 ec7VarB5;
        Integer numValueOf5;
        xb7 xb7Var3;
        Integer numValueOf6;
        xb7 xb7Var4;
        int i13;
        int i14 = 1;
        if (i == 1) {
            String str = this.g;
            if (this.h == null) {
                System.loadLibrary("mlkit_google_ocr_pipeline");
                if (str == null || str.isEmpty()) {
                    str = "";
                }
                String str2 = this.d;
                String str3 = this.f;
                boolean z2 = this.e;
                if (str2 == null) {
                    zu3.f("Null configLabel");
                    return false;
                }
                if (str3 == null) {
                    str3 = "mlkit-google-ocr-models";
                }
                qr5 qr5Var = new qr5(this.c, new z87(str2, str3, str, z2));
                this.h = qr5Var;
                r67 r67VarF = qr5Var.f();
                if (r67VarF.b.c()) {
                    throw ((RemoteException) r67VarF.b.a());
                }
            }
            parcel2.writeNoException();
            return true;
        }
        char c = 2;
        if (i == 2) {
            qr5 qr5Var2 = this.h;
            if (qr5Var2 != null) {
                na7 na7Var = (na7) qr5Var2.e;
                if (na7Var != null) {
                    if (qr5Var2.a) {
                        long j = na7Var.c;
                        if (j == 0) {
                            lw.r("Pipeline has been closed or was not initialized");
                            return false;
                        }
                        if (!na7Var.b.stop(j)) {
                            lw.r("Pipeline did not stop successfully.");
                            return false;
                        }
                    }
                    na7 na7Var2 = (na7) qr5Var2.e;
                    synchronized (na7Var2) {
                        long j2 = na7Var2.c;
                        if (j2 != 0) {
                            na7Var2.b.stop(j2);
                            na7Var2.b.close(na7Var2.c, na7Var2.d, na7Var2.e, na7Var2.f, na7Var2.g);
                            na7Var2.c = 0L;
                            na7Var2.b.c();
                        }
                    }
                    qr5Var2.e = null;
                }
                qr5Var2.a = false;
                z = true;
                qr5Var2.b = true;
                this.h = null;
            } else {
                z = true;
            }
            parcel2.writeNoException();
            return z;
        }
        if (i != 3) {
            if (i != 4) {
                return false;
            }
            y14.g(parcel.readStrongBinder());
            Parcelable.Creator<id7> creator = id7.CREATOR;
            int i15 = l77.a;
            id7 id7VarCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
            l77.a(parcel);
            throw new RemoteException("#recognizeBitmap should not be triggered from text thick client.");
        }
        gi2 gi2VarG = y14.g(parcel.readStrongBinder());
        Parcelable.Creator<id7> creator2 = id7.CREATOR;
        int i16 = l77.a;
        id7 id7VarCreateFromParcel2 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
        l77.a(parcel);
        qr5 qr5Var3 = this.h;
        if (qr5Var3 == null) {
            throw new RemoteException("Process is started without initiation.");
        }
        r67 r67VarF2 = qr5Var3.f();
        if (r67VarF2.b.c()) {
            e17VarA = e17.a(r67VarF2);
        } else {
            try {
                int i17 = id7VarCreateFromParcel2.k;
                int i18 = id7VarCreateFromParcel2.n;
                if (i17 == -1) {
                    Log.d("PipelineManager", "Start process bitmap");
                    Bitmap bitmapCopy = (Bitmap) y14.h(gi2VarG);
                    ip2.i(bitmapCopy);
                    Bitmap.Config config = bitmapCopy.getConfig();
                    Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                    if (config != config2) {
                        Log.d("PipelineManager", "Input bitmap is not ARGB_8888 config. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmapCopy.getConfig())));
                        bitmapCopy = bitmapCopy.copy(config2, bitmapCopy.isMutable());
                    }
                    na7 na7Var3 = (na7) qr5Var3.e;
                    ip2.i(na7Var3);
                    long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
                    if (i18 == 1) {
                        i13 = 4;
                    } else if (i18 != 2) {
                        i13 = i18 != 3 ? 1 : 2;
                    } else {
                        i13 = 3;
                    }
                    tb7VarA = na7Var3.b(jElapsedRealtime, bitmapCopy, i13);
                } else if (i17 == 35) {
                    Log.d("PipelineManager", "Start process YUV");
                    Object objH = y14.h(gi2VarG);
                    ip2.i(objH);
                    Image.Plane[] planes = ((Image) objH).getPlanes();
                    na7 na7Var4 = (na7) qr5Var3.e;
                    ip2.i(na7Var4);
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() * 1000;
                    Image.Plane plane = planes[0];
                    ip2.i(plane);
                    ByteBuffer buffer = plane.getBuffer();
                    Image.Plane plane2 = planes[1];
                    ip2.i(plane2);
                    ByteBuffer buffer2 = plane2.getBuffer();
                    Image.Plane plane3 = planes[2];
                    ip2.i(plane3);
                    ByteBuffer buffer3 = plane3.getBuffer();
                    int i19 = id7VarCreateFromParcel2.l;
                    int i20 = id7VarCreateFromParcel2.m;
                    Image.Plane plane4 = planes[0];
                    ip2.i(plane4);
                    int rowStride = plane4.getRowStride();
                    Image.Plane plane5 = planes[1];
                    ip2.i(plane5);
                    int rowStride2 = plane5.getRowStride();
                    Image.Plane plane6 = planes[1];
                    ip2.i(plane6);
                    int pixelStride = plane6.getPixelStride();
                    if (i18 == 1) {
                        i3 = 4;
                    } else if (i18 != 2) {
                        i3 = i18 != 3 ? 1 : 2;
                    } else {
                        i3 = 3;
                    }
                    tb7VarA = na7Var4.c(jElapsedRealtime2, buffer, buffer2, buffer3, i19, i20, rowStride, rowStride2, pixelStride, i3);
                } else {
                    if (i17 == 17) {
                        Log.d("PipelineManager", "Start process NV21");
                        ByteBuffer byteBufferWrap = (ByteBuffer) y14.h(gi2VarG);
                        ip2.i(byteBufferWrap);
                        if (!byteBufferWrap.hasArray()) {
                            byteBufferWrap.rewind();
                            byte[] bArr = new byte[byteBufferWrap.limit()];
                            byteBufferWrap.get(bArr);
                            byteBufferWrap = ByteBuffer.wrap(bArr);
                        }
                        na7 na7Var5 = (na7) qr5Var3.e;
                        ip2.i(na7Var5);
                        tb7VarA = na7Var5.a(uc8.b(byteBufferWrap, id7VarCreateFromParcel2));
                    } else {
                        try {
                            if (i17 != 842094169) {
                                throw new jp3(3, "Unsupported image format: " + id7VarCreateFromParcel2.k);
                            }
                            Log.d("PipelineManager", "Start process YV12");
                            Object objH2 = y14.h(gi2VarG);
                            ip2.i(objH2);
                            ByteBuffer byteBuffer = (ByteBuffer) objH2;
                            byteBuffer.rewind();
                            int iLimit = byteBuffer.limit();
                            int i21 = iLimit / 6;
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLimit);
                            int i22 = 0;
                            while (true) {
                                i2 = i21 * 4;
                                if (i22 >= i2) {
                                    break;
                                }
                                byteBufferAllocate.put(i22, byteBuffer.get(i22));
                                i22++;
                            }
                            int i23 = 0;
                            while (i23 < i21 + i21) {
                                char c2 = c;
                                byteBufferAllocate.put(i2 + i23, byteBuffer.get((i23 / 2) + ((i23 % 2) * i21) + i2));
                                i23++;
                                c = c2;
                            }
                            na7 na7Var6 = (na7) qr5Var3.e;
                            ip2.i(na7Var6);
                            tb7VarA = na7Var6.a(uc8.b(byteBufferAllocate, id7VarCreateFromParcel2));
                        } catch (jp3 e) {
                            e = e;
                            e17VarA = e17.a(new r67(2, new ub7(new RemoteException("Failed to process input image.".concat(String.valueOf(e.getMessage()))))));
                        }
                    }
                    if (tb7VarA.c()) {
                        Log.d("PipelineManager", "OCR process succeeded via visionkit pipeline.");
                        e87 e87Var = (e87) tb7VarA.a();
                        ej2 ej2Var = ej2.b;
                        i4 = id7VarCreateFromParcel2.l;
                        i5 = id7VarCreateFromParcel2.m;
                        ej2Var.getClass();
                        if (i18 == 0) {
                            matrix = null;
                        } else {
                            Matrix matrix2 = new Matrix();
                            matrix2.postTranslate((-i4) / 2.0f, (-i5) / 2.0f);
                            matrix2.postRotate(i18 * 90);
                            i6 = i18 % 2;
                            if (i6 != 0) {
                                i7 = i5;
                            } else {
                                i7 = i4;
                            }
                            if (i6 == 0) {
                                i4 = i5;
                            }
                            matrix2.postTranslate(i7 / 2.0f, i4 / 2.0f);
                            matrix = matrix2;
                        }
                        boolean z3 = qr5Var3.b;
                        r67 r67Var = new r67(0, rb7.k);
                        qg7VarP = e87Var.q().p();
                        map = new HashMap();
                        map2 = new HashMap();
                        map3 = new HashMap();
                        for (w17 w17Var4 : qg7VarP) {
                            if (w17Var4.p() == 6) {
                                xd7 xd7VarE = rc8.e(w17Var4.s());
                                List listF = rc8.f(xd7VarE);
                                sd7 sd7Var = new sd7(w17Var4.o(), rc8.d(listF, matrix), listF, w17Var4.q(), xd7VarE.o());
                                numValueOf6 = Integer.valueOf(w17Var4.r());
                                if (map2.containsKey(numValueOf6)) {
                                    xb7Var4 = (xb7) map2.get(numValueOf6);
                                } else {
                                    xb7 xb7Var5 = new xb7();
                                    map2.put(numValueOf6, xb7Var5);
                                    xb7Var4 = xb7Var5;
                                }
                                ip2.i(xb7Var4);
                                xb7Var4.a(sd7Var);
                            }
                        }
                        i8 = 0;
                        while (i8 < qg7VarP.size()) {
                            w17Var3 = (w17) qg7VarP.get(i8);
                            if (w17Var3.p() != i14) {
                                xd7 xd7VarE2 = rc8.e(w17Var3.s());
                                List listF2 = rc8.f(xd7VarE2);
                                numValueOf4 = Integer.valueOf(i8);
                                if (map2.containsKey(numValueOf4)) {
                                    xb7 xb7Var6 = (xb7) map2.get(numValueOf4);
                                    ip2.i(xb7Var6);
                                    ec7VarB5 = xb7Var6.b();
                                } else {
                                    yb7 yb7Var = ac7.l;
                                    ec7VarB5 = ec7.o;
                                }
                                ec7 ec7Var = ec7VarB5;
                                String strO = w17Var3.o();
                                Rect rectD = rc8.d(listF2, matrix);
                                String strC = sc8.c(w17Var3.t().p());
                                float fQ = w17Var3.q();
                                float fO = xd7VarE2.o();
                                ip2.i(ec7Var);
                                od7 od7Var = new od7(fQ, fO, rectD, strO, strC, listF2, ec7Var);
                                numValueOf5 = Integer.valueOf(w17Var3.r());
                                if (map.containsKey(numValueOf5)) {
                                    xb7Var3 = (xb7) map.get(numValueOf5);
                                } else {
                                    xb7 xb7Var7 = new xb7();
                                    map.put(numValueOf5, xb7Var7);
                                    xb7Var3 = xb7Var7;
                                }
                                ip2.i(xb7Var3);
                                xb7Var3.a(od7Var);
                            }
                            i8++;
                            i14 = 1;
                        }
                        for (i9 = 0; i9 < qg7VarP.size(); i9++) {
                            w17Var2 = (w17) qg7VarP.get(i9);
                            if (w17Var2.p() != 3) {
                                xd7 xd7VarE3 = rc8.e(w17Var2.s());
                                List listF3 = rc8.f(xd7VarE3);
                                numValueOf2 = Integer.valueOf(i9);
                                if (map.containsKey(numValueOf2)) {
                                    xb7 xb7Var8 = (xb7) map.get(numValueOf2);
                                    ip2.i(xb7Var8);
                                    ec7VarB4 = xb7Var8.b();
                                } else {
                                    yb7 yb7Var2 = ac7.l;
                                    ec7VarB4 = ec7.o;
                                }
                                ec7 ec7Var2 = ec7VarB4;
                                String strO2 = w17Var2.o();
                                Rect rectD2 = rc8.d(listF3, matrix);
                                String strC2 = sc8.c(w17Var2.t().p());
                                ip2.i(ec7Var2);
                                pd7 pd7Var = new pd7(w17Var2.q(), xd7VarE3.o(), rectD2, strO2, strC2, listF3, ec7Var2);
                                numValueOf3 = Integer.valueOf(w17Var2.r());
                                if (map3.containsKey(numValueOf3)) {
                                    xb7Var2 = (xb7) map3.get(numValueOf3);
                                } else {
                                    xb7 xb7Var9 = new xb7();
                                    map3.put(Integer.valueOf(w17Var2.r()), xb7Var9);
                                    xb7Var2 = xb7Var9;
                                }
                                ip2.i(xb7Var2);
                                xb7Var2.a(pd7Var);
                            }
                        }
                        xb7Var = new xb7();
                        for (i10 = 0; i10 < qg7VarP.size(); i10++) {
                            w17Var = (w17) qg7VarP.get(i10);
                            if (w17Var.p() != 4) {
                                List listF4 = rc8.f(rc8.e(w17Var.s()));
                                yb7 yb7Var3 = ac7.l;
                                ec7VarB3 = ec7.o;
                                numValueOf = Integer.valueOf(i10);
                                if (map3.containsKey(numValueOf)) {
                                    xb7 xb7Var10 = (xb7) map3.get(numValueOf);
                                    ip2.i(xb7Var10);
                                    ec7VarB3 = xb7Var10.b();
                                    map3.remove(numValueOf);
                                }
                                qd5Var = new qd5((byte) 4);
                                if (ec7VarB3 != null) {
                                    dc7Var2 = new cc7((List) ec7VarB3, (sb7) qd5Var);
                                } else {
                                    dc7Var2 = new dc7((List) ec7VarB3, (sb7) qd5Var);
                                }
                                String strB = vc8.b(dc7Var2);
                                Rect rectD3 = rc8.d(listF4, matrix);
                                String strC3 = sc8.c(w17Var.t().p());
                                ip2.i(ec7VarB3);
                                xb7Var.a(new nd7(strB, rectD3, listF4, strC3, ec7VarB3));
                            }
                        }
                        it = map3.values().iterator();
                        while (it.hasNext()) {
                            ec7VarB2 = ((xb7) it.next()).b();
                            i11 = ec7VarB2.n;
                            i12 = 0;
                            while (i12 < i11) {
                                pd7 pd7Var2 = (pd7) ec7VarB2.get(i12);
                                xb7Var.a(new nd7(pd7Var2.k, pd7Var2.l, pd7Var2.m, pd7Var2.n, new ec7(1, new Object[]{pd7Var2})));
                                i12++;
                                it = it;
                                ec7VarB2 = ec7VarB2;
                            }
                        }
                        ec7VarB = xb7Var.b();
                        nr5Var = new nr5();
                        if (ec7VarB != null) {
                            dc7Var = new cc7(ec7VarB, nr5Var);
                        } else {
                            dc7Var = new dc7(ec7VarB, nr5Var);
                        }
                        qd7 qd7Var = new qd7(vc8.b(dc7Var), ec7VarB);
                        yb7 yb7Var4 = ac7.l;
                        e17 e17Var = new e17(r67Var, qd7Var, ec7.o, z3);
                        qr5Var3.b = false;
                        e17VarA = e17Var;
                    } else {
                        e17VarA = e17.a(new r67(3, new ub7(new RemoteException("VisionKit pipeline returns empty result."))));
                    }
                }
                if (tb7VarA.c()) {
                    e17VarA = e17.a(new r67(3, new ub7(new RemoteException("VisionKit pipeline returns empty result."))));
                } else {
                    Log.d("PipelineManager", "OCR process succeeded via visionkit pipeline.");
                    e87 e87Var2 = (e87) tb7VarA.a();
                    ej2 ej2Var2 = ej2.b;
                    i4 = id7VarCreateFromParcel2.l;
                    i5 = id7VarCreateFromParcel2.m;
                    ej2Var2.getClass();
                    if (i18 == 0) {
                        matrix = null;
                    } else {
                        Matrix matrix3 = new Matrix();
                        matrix3.postTranslate((-i4) / 2.0f, (-i5) / 2.0f);
                        matrix3.postRotate(i18 * 90);
                        i6 = i18 % 2;
                        if (i6 != 0) {
                            i7 = i5;
                        } else {
                            i7 = i4;
                        }
                        if (i6 == 0) {
                            i4 = i5;
                        }
                        matrix3.postTranslate(i7 / 2.0f, i4 / 2.0f);
                        matrix = matrix3;
                    }
                    boolean z4 = qr5Var3.b;
                    r67 r67Var2 = new r67(0, rb7.k);
                    qg7VarP = e87Var2.q().p();
                    map = new HashMap();
                    map2 = new HashMap();
                    map3 = new HashMap();
                    while (r14.hasNext()) {
                        if (w17Var4.p() == 6) {
                            xd7 xd7VarE4 = rc8.e(w17Var4.s());
                            List listF5 = rc8.f(xd7VarE4);
                            sd7 sd7Var2 = new sd7(w17Var4.o(), rc8.d(listF5, matrix), listF5, w17Var4.q(), xd7VarE4.o());
                            numValueOf6 = Integer.valueOf(w17Var4.r());
                            if (map2.containsKey(numValueOf6)) {
                                xb7Var4 = (xb7) map2.get(numValueOf6);
                            } else {
                                xb7 xb7Var11 = new xb7();
                                map2.put(numValueOf6, xb7Var11);
                                xb7Var4 = xb7Var11;
                            }
                            ip2.i(xb7Var4);
                            xb7Var4.a(sd7Var2);
                        }
                    }
                    i8 = 0;
                    while (i8 < qg7VarP.size()) {
                        w17Var3 = (w17) qg7VarP.get(i8);
                        if (w17Var3.p() != i14) {
                            xd7 xd7VarE5 = rc8.e(w17Var3.s());
                            List listF6 = rc8.f(xd7VarE5);
                            numValueOf4 = Integer.valueOf(i8);
                            if (map2.containsKey(numValueOf4)) {
                                xb7 xb7Var12 = (xb7) map2.get(numValueOf4);
                                ip2.i(xb7Var12);
                                ec7VarB5 = xb7Var12.b();
                            } else {
                                yb7 yb7Var5 = ac7.l;
                                ec7VarB5 = ec7.o;
                            }
                            ec7 ec7Var3 = ec7VarB5;
                            String strO3 = w17Var3.o();
                            Rect rectD4 = rc8.d(listF6, matrix);
                            String strC4 = sc8.c(w17Var3.t().p());
                            float fQ2 = w17Var3.q();
                            float fO2 = xd7VarE5.o();
                            ip2.i(ec7Var3);
                            od7 od7Var2 = new od7(fQ2, fO2, rectD4, strO3, strC4, listF6, ec7Var3);
                            numValueOf5 = Integer.valueOf(w17Var3.r());
                            if (map.containsKey(numValueOf5)) {
                                xb7Var3 = (xb7) map.get(numValueOf5);
                            } else {
                                xb7 xb7Var13 = new xb7();
                                map.put(numValueOf5, xb7Var13);
                                xb7Var3 = xb7Var13;
                            }
                            ip2.i(xb7Var3);
                            xb7Var3.a(od7Var2);
                        }
                        i8++;
                        i14 = 1;
                    }
                    while (i9 < qg7VarP.size()) {
                        w17Var2 = (w17) qg7VarP.get(i9);
                        if (w17Var2.p() != 3) {
                            xd7 xd7VarE6 = rc8.e(w17Var2.s());
                            List listF7 = rc8.f(xd7VarE6);
                            numValueOf2 = Integer.valueOf(i9);
                            if (map.containsKey(numValueOf2)) {
                                xb7 xb7Var14 = (xb7) map.get(numValueOf2);
                                ip2.i(xb7Var14);
                                ec7VarB4 = xb7Var14.b();
                            } else {
                                yb7 yb7Var6 = ac7.l;
                                ec7VarB4 = ec7.o;
                            }
                            ec7 ec7Var4 = ec7VarB4;
                            String strO4 = w17Var2.o();
                            Rect rectD5 = rc8.d(listF7, matrix);
                            String strC5 = sc8.c(w17Var2.t().p());
                            ip2.i(ec7Var4);
                            pd7 pd7Var3 = new pd7(w17Var2.q(), xd7VarE6.o(), rectD5, strO4, strC5, listF7, ec7Var4);
                            numValueOf3 = Integer.valueOf(w17Var2.r());
                            if (map3.containsKey(numValueOf3)) {
                                xb7Var2 = (xb7) map3.get(numValueOf3);
                            } else {
                                xb7 xb7Var15 = new xb7();
                                map3.put(Integer.valueOf(w17Var2.r()), xb7Var15);
                                xb7Var2 = xb7Var15;
                            }
                            ip2.i(xb7Var2);
                            xb7Var2.a(pd7Var3);
                        }
                    }
                    xb7Var = new xb7();
                    while (i10 < qg7VarP.size()) {
                        w17Var = (w17) qg7VarP.get(i10);
                        if (w17Var.p() != 4) {
                            List listF8 = rc8.f(rc8.e(w17Var.s()));
                            yb7 yb7Var7 = ac7.l;
                            ec7VarB3 = ec7.o;
                            numValueOf = Integer.valueOf(i10);
                            if (map3.containsKey(numValueOf)) {
                                xb7 xb7Var16 = (xb7) map3.get(numValueOf);
                                ip2.i(xb7Var16);
                                ec7VarB3 = xb7Var16.b();
                                map3.remove(numValueOf);
                            }
                            qd5Var = new qd5((byte) 4);
                            if (ec7VarB3 != null) {
                                dc7Var2 = new cc7((List) ec7VarB3, (sb7) qd5Var);
                            } else {
                                dc7Var2 = new dc7((List) ec7VarB3, (sb7) qd5Var);
                            }
                            String strB2 = vc8.b(dc7Var2);
                            Rect rectD6 = rc8.d(listF8, matrix);
                            String strC6 = sc8.c(w17Var.t().p());
                            ip2.i(ec7VarB3);
                            xb7Var.a(new nd7(strB2, rectD6, listF8, strC6, ec7VarB3));
                        }
                    }
                    it = map3.values().iterator();
                    while (it.hasNext()) {
                        ec7VarB2 = ((xb7) it.next()).b();
                        i11 = ec7VarB2.n;
                        i12 = 0;
                        while (i12 < i11) {
                            pd7 pd7Var4 = (pd7) ec7VarB2.get(i12);
                            xb7Var.a(new nd7(pd7Var4.k, pd7Var4.l, pd7Var4.m, pd7Var4.n, new ec7(1, new Object[]{pd7Var4})));
                            i12++;
                            it = it;
                            ec7VarB2 = ec7VarB2;
                        }
                    }
                    ec7VarB = xb7Var.b();
                    nr5Var = new nr5();
                    if (ec7VarB != null) {
                        dc7Var = new cc7(ec7VarB, nr5Var);
                    } else {
                        dc7Var = new dc7(ec7VarB, nr5Var);
                    }
                    qd7 qd7Var2 = new qd7(vc8.b(dc7Var), ec7VarB);
                    yb7 yb7Var8 = ac7.l;
                    e17 e17Var2 = new e17(r67Var2, qd7Var2, ec7.o, z4);
                    qr5Var3.b = false;
                    e17VarA = e17Var2;
                }
            } catch (jp3 e2) {
                e = e2;
            }
        }
        r67 r67Var3 = e17VarA.a;
        if (r67Var3.b.c()) {
            throw ((RemoteException) r67Var3.b.a());
        }
        qd7 qd7Var3 = e17VarA.b;
        parcel2.writeNoException();
        parcel2.writeInt(1);
        qd7Var3.writeToParcel(parcel2, 1);
        return true;
    }
}
