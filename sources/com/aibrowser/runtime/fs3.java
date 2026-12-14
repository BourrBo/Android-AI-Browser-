package com.aibrowser.runtime;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fs3 extends Binder implements fi2 {
    public final /* synthetic */ MultiInstanceInvalidationService c;

    public fs3(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.c = multiInstanceInvalidationService;
        attachInterface(this, fi2.b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        gs3 gs3Var;
        String str = fi2.b;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i3 = 0;
        ei2 ei2Var = null;
        ei2 ei2Var2 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(ei2.a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ei2)) {
                    di2 di2Var = new di2();
                    di2Var.c = strongBinder;
                    ei2Var = di2Var;
                } else {
                    ei2Var = (ei2) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            ei2Var.getClass();
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.c;
                synchronized (multiInstanceInvalidationService.m) {
                    try {
                        int i4 = multiInstanceInvalidationService.k + 1;
                        multiInstanceInvalidationService.k = i4;
                        if (multiInstanceInvalidationService.m.register(ei2Var, Integer.valueOf(i4))) {
                            multiInstanceInvalidationService.l.put(Integer.valueOf(i4), string);
                            i3 = i4;
                        } else {
                            multiInstanceInvalidationService.k--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(ei2.a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof ei2)) {
                    di2 di2Var2 = new di2();
                    di2Var2.c = strongBinder2;
                    ei2Var2 = di2Var2;
                } else {
                    ei2Var2 = (ei2) iInterfaceQueryLocalInterface2;
                }
            }
            int i5 = parcel.readInt();
            ei2Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.c;
            synchronized (multiInstanceInvalidationService2.m) {
                multiInstanceInvalidationService2.m.unregister(ei2Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i6 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        strArrCreateStringArray.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.c;
        synchronized (multiInstanceInvalidationService3.m) {
            try {
                String str2 = (String) multiInstanceInvalidationService3.l.get(Integer.valueOf(i6));
                if (str2 == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                } else {
                    int iBeginBroadcast = multiInstanceInvalidationService3.m.beginBroadcast();
                    while (true) {
                        gs3Var = multiInstanceInvalidationService3.m;
                        if (i3 >= iBeginBroadcast) {
                            break;
                        }
                        try {
                            Object broadcastCookie = gs3Var.getBroadcastCookie(i3);
                            broadcastCookie.getClass();
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str3 = (String) multiInstanceInvalidationService3.l.get(num);
                            if (i6 != iIntValue && str2.equals(str3)) {
                                try {
                                    ((ei2) multiInstanceInvalidationService3.m.getBroadcastItem(i3)).b(strArrCreateStringArray);
                                } catch (RemoteException e) {
                                    Log.w("ROOM", "Error invoking a remote callback", e);
                                }
                            }
                            i3++;
                        } catch (Throwable th2) {
                            multiInstanceInvalidationService3.m.finishBroadcast();
                            throw th2;
                        }
                    }
                    gs3Var.finishBroadcast();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
