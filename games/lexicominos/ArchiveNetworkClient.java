/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static String field_c;
    DualLinkDeque field_l;
    static int field_i;
    static java.math.BigInteger field_m;
    static java.awt.Image field_g;
    DualLinkDeque field_k;
    DualLinkDeque field_d;
    DualLinkDeque field_f;
    PacketBuffer field_b;
    int field_e;
    long field_n;
    volatile int field_p;
    byte field_a;
    PacketBuffer field_h;
    volatile int field_j;
    NetworkArchiveRequest field_o;

    final int getPriorityRequestCount(byte param0) {
        if (param0 == 67) {
          return this.field_l.size(97) + this.field_k.size(109);
        }
        this.field_p = -101;
        return this.field_l.size(97) + this.field_k.size(109);
    }

    abstract boolean pollNetwork(byte param0);

    abstract void close(int param0);

    public static void clearStaticReferences(int param0) {
        field_m = null;
        field_c = null;
        field_g = null;
        if (param0 != 5) {
          field_m = (java.math.BigInteger) null;
        }
    }

    final static void finishAccountConnectionAttempt(byte param0) {
        int var1;
        int var2;
        var2 = Lexicominos.field_L ? 1 : 0;
        AccountDialogState.field_d = null;
        AccountRequestValue.field_d = false;
        if (DualLinkNode.field_k) {
          AccountDialogState.field_a.showConnectionFailure(15);
          if (param0 == 50) {
            return;
          }
          field_g = (java.awt.Image) null;
          return;
        }
        var1 = BufferedRandomAccessFile.field_l;
        if (var1 > 0) {
          if (var1 == 1) {
            AccountDialogState.field_d = WordBoardDictionary.field_d;
          } else {
            AccountDialogState.field_d = MouseInputHandler.substituteIndexedPlaceholders(new String[]{Integer.toString(var1)}, PendingIntArrayQuery.field_m, false);
          }
          AccountDialogState.field_d = LoginCredentialsFactory.joinText(new CharSequence[]{(CharSequence) ((Object) AccountDialogState.field_d), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) StrongCacheEntry.field_u)}, 0);
        }
        AccountDialogState.field_a.closeDialog(true);
        BrowserNavigationSupport.showAccountProgressDialog(113);
        if (param0 == 50) {
          return;
        }
        field_g = (java.awt.Image) null;
        return;
    }

    abstract void resetAfterValidationFailure(int param0);

    final static RgbSprite[] buildSolidNineSliceFrame(int param0, int param1, int param2, int param3, int param4) {
        RgbSprite[] var6 = new RgbSprite[9];
        RgbSprite[] var5 = var6;
        RgbSprite dupTemp$0 = ViewportSizingController.createSolidSquareSprite((byte) -76, param2, param0);
        var6[6] = dupTemp$0;
        var5[param4] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        RgbSprite dupTemp$1 = ViewportSizingController.createSolidSquareSprite((byte) -76, param2, param3);
        var6[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        if (param1 != 0) {
          var6[4] = ViewportSizingController.createSolidSquareSprite((byte) -76, 64, param1);
        }
        return var5;
    }

    final int getPrefetchRequestCount(boolean param0) {
        if (param0) {
          return this.field_d.size(97) + this.field_f.size(111);
        }
        this.enqueueRequest(-12, 71, 119, (byte) 102, true);
        return this.field_d.size(97) + this.field_f.size(111);
    }

    final boolean isPriorityQueueFull(int param0) {
        if (param0 == 20) {
          return 20 <= this.getPriorityRequestCount((byte) 67) ? true : false;
        }
        this.isPriorityQueueFull(-75);
        return 20 <= this.getPriorityRequestCount((byte) 67) ? true : false;
    }

    final NetworkArchiveRequest enqueueRequest(int param0, int param1, int param2, byte param3, boolean param4) {
        if (param0 != 5) {
          return (NetworkArchiveRequest) null;
        }
        long var6 = (long)param2 + ((long)param1 << 32);
        NetworkArchiveRequest var8 = new NetworkArchiveRequest();
        var8.field_j = var6;
        var8.field_p = param4 ? true : false;
        var8.field_A = param3;
        if (!param4) {
          if (!(this.getPrefetchRequestCount(true) < 20)) {
            throw new RuntimeException();
          }
          this.field_d.addLast(83, var8);
        } else {
          if (!(this.getPriorityRequestCount((byte) 67) < 20)) {
            throw new RuntimeException();
          }
          this.field_l.addLast(param0 - 74, var8);
        }
        return var8;
    }

    abstract void attachSocket(boolean param0, int param1, Object param2);

    final boolean isPrefetchQueueFull(int param0) {
        if (param0 != 9172) {
          return true;
        }
        return this.getPrefetchRequestCount(true) >= 20 ? true : false;
    }

    ArchiveNetworkClient() {
        this.field_l = new DualLinkDeque();
        this.field_k = new DualLinkDeque();
        this.field_d = new DualLinkDeque();
        this.field_f = new DualLinkDeque();
        this.field_b = new PacketBuffer(6);
        this.field_p = 0;
        this.field_a = (byte) 0;
        this.field_j = 0;
        this.field_h = new PacketBuffer(10);
    }

    static {
        field_i = 0;
        field_c = "Updates will sent to the email address you've given";
        field_m = new java.math.BigInteger("65537");
    }
}
