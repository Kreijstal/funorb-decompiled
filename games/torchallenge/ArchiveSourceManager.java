/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ArchiveSourceManager {
    private CachedArchiveSource[] field_b;
    private PacketBuffer field_f;
    private DiskCacheWorker field_j;
    static Sprite field_e;
    private java.math.BigInteger field_h;
    private java.math.BigInteger field_i;
    static int field_g;
    static ProgressDialog field_k;
    private ArchiveNetworkClient field_c;
    private NetworkArchiveRequest field_d;
    static int[] field_a;

    ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    final CachedArchiveSource getOrCreateArchiveSource(int param0, SectorCacheStore param1, boolean param2, byte param3, SectorCacheStore param4) {
        CachedArchiveSource stackIn_9_0 = null;
        CachedArchiveSource stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        try {
          if (this.field_f == null) {
            throw new RuntimeException();
          }
          if (param0 >= 0 &&
            param0 < this.field_b.length) {
            if (this.field_b[param0] != null) {
              stackIn_9_0 = this.field_b[param0];
              return stackIn_9_0;
            }
            if (param3 != 15) {
              this.loadMasterIndex(87);
            }
            this.field_f.position = 6 + 72 * param0;
            var6_int = this.field_f.readInt(param3 ^ 41);
            var7 = this.field_f.readInt(97);
            var13 = new byte[64];
            this.field_f.readBytes(84, var13, 64, 0);
            var9 = new CachedArchiveSource(param0, param1, param4, this.field_c, this.field_j, var6_int, var13, var7, param2);
            this.field_b[param0] = var9;
            stackIn_13_0 = var9;
            return stackIn_13_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("oa.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= 78) {
          field_k = null;
          field_a = null;
          field_e = null;
          return;
        }
        field_a = (int[]) null;
        field_k = null;
        field_a = null;
        field_e = null;
    }

    final static ReceivedChatMessage decodeIncomingChatMessage(boolean param0, boolean param1) {
        boolean stackIn_3_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_24_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        Random var8 = null;
        IsaacPacketBuffer var9 = null;
        QuickChatPhrase var10 = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        var9 = ClientTimingAndPacketState.field_b;
        var3 = var9.readUnsignedByte(-98);
        stackIn_3_0 = (0 != (128 & var3));
        ShortValueRequest.field_m = stackIn_3_0;
        DraggableWidgetContainer.field_L = 127 & var3;
        GuestPlayConfirmationForm.field_K = var9.readUnsignedByte(-85);
        GameOverlayController.field_b = var9.readLong(-123);
        if (DraggableWidgetContainer.field_L != 2) {
          CheckboxWidget.field_O = 0;
          AchievementAndSavedProgressSupport.field_e = 0;
        } else {
          CheckboxWidget.field_O = var9.readUnsignedShort(false);
          AchievementAndSavedProgressSupport.field_e = var9.readUnsignedMedium(0);
        }
        if (!param1) {
          var8 = (Random) null;
          ArchiveSourceManager.nextBoundedRandomInt((byte) -112, 80, (Random) null);
        }
        stackIn_11_0 = (1 != var9.readUnsignedByte(-111)) ? 0 : 1;
        var4 = stackIn_11_0;
        ChecksumAndOverlayState.field_f = var9.readString(false);
        if (var4 == 0) {
          SpriteLoader.field_b = ChecksumAndOverlayState.field_f;
        } else {
          SpriteLoader.field_b = var9.readString(false);
        }
        if (DraggableWidgetContainer.field_L == 1) {
          var9.readUnsignedShort(false);
          var9.readString(false);
        } else {
          if (DraggableWidgetContainer.field_L == 4) {
            var9.readUnsignedShort(false);
            var9.readString(false);
          }
        }
        if (!param0) {
          WhirlpoolHasher.field_q = EmailLoginCredentials.readHuffmanCompressedText(var9, -77, 80);
          SavedGameLoadRequest.field_k = null;
          return new ReceivedChatMessage(param0);
        }
        var5 = var9.readUnsignedShort(false);
        try {
          var10 = RasterStateAndInterfaceResources.field_a.getPhraseDefinition(var5, (byte) -104);
          WhirlpoolHasher.field_q = var10.getPhrasePreviewText(true);
          if (SpriteLoader.field_b.equals(LevelDecoder.field_a)) {
            stackIn_24_0 = null;
          } else {
            stackIn_24_0 = var10.field_x;
          }
          SavedGameLoadRequest.field_k = stackIn_24_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          WhirlpoolHasher.reportClientError("CC1", (Throwable) ((Object) var6), (byte) -80);
          SavedGameLoadRequest.field_k = null;
          WhirlpoolHasher.field_q = null;
        }
        return new ReceivedChatMessage(param0);
    }

    final void pollArchiveSources(byte param0) {
        int var2;
        int var3;
        CachedArchiveSource stackIn_12_0 = null;
        int var2Lifetime1;
        var3 = TorChallenge.field_F ? 1 : 0;
        if (this.field_b == null) {
          return;
        }
        for (var2 = 0; this.field_b.length > var2; var2++) {
          if (this.field_b[var2] != null) {
            this.field_b[var2].pollGroupPrefetches((byte) -112);
          }
        }
        for (var2Lifetime1 = 0; this.field_b.length > var2Lifetime1; var2Lifetime1++) {
          stackIn_12_0 = this.field_b[var2Lifetime1];
          if (stackIn_12_0 != null) {
            this.field_b[var2Lifetime1].pollBackgroundRequests(-91);
          }
        }
        if (param0 < -94) {
          return;
        }
        ArchiveSourceManager.decodeIncomingChatMessage(true, false);
    }

    final boolean loadMasterIndex(int param0) {
        int var3;
        byte[] var4;
        byte[] var5;
        int var7;
        int var8;
        byte[] var9;
        PacketBuffer var10;
        byte[] var11;
        byte[] var13;
        byte[] var14;
        java.math.BigInteger var7_ref_java_math_BigInteger;
        java.math.BigInteger var12;
        byte[] var15;
        byte[] var17;
        int var7Lifetime1;
        int var7Lifetime2;
        byte[] var5Lifetime1;
        byte[] var5Lifetime2;
        byte[] var9Lifetime1;
        var8 = TorChallenge.field_F ? 1 : 0;
        if (this.field_f != null) {
          return true;
        }
        if (null == this.field_d) {
          if (this.field_c.isPriorityQueueFull((byte) 100)) {
            return false;
          }
          this.field_d = this.field_c.enqueueRequest(true, 255, 255, (byte) 0, 101);
        }
        if (this.field_d.field_v) {
          return false;
        }
        var10 = new PacketBuffer(this.field_d.getData(2));
        var10.position = 5;
        var3 = var10.readUnsignedByte(-87);
        var10.position = var10.position + 72 * var3;
        var13 = new byte[-var10.position + var10.payload.length];
        var11 = var13;
        var4 = var11;
        var10.readBytes(param0 + 12048, var4, var13.length, 0);
        if (this.field_i == null) {
          var5 = var4;
          if (var5.length != 65) {
            throw new RuntimeException();
          }
          var14 = InterfaceAndGamePacketState.whirlpoolDigest(var10.payload, -5 + (-var13.length + var10.position), (byte) -66, 5);
          var9 = var14;
          var7 = 0;
          if (param0 != -11982) {
            return false;
          }
          while (var7 < 64) {
            if (var14[var7] != var5[var7 + 1]) {
              throw new RuntimeException();
            }
            var7++;
          }
          this.field_b = new CachedArchiveSource[var3];
          this.field_f = var10;
          return true;
        }
        if (this.field_h == null) {
          var5Lifetime1 = var4;
          if (var5Lifetime1.length != 65) {
            throw new RuntimeException();
          }
          var15 = InterfaceAndGamePacketState.whirlpoolDigest(var10.payload, -5 + (-var13.length + var10.position), (byte) -66, 5);
          var9Lifetime1 = var15;
          var7Lifetime1 = 0;
          if (param0 != -11982) {
            return false;
          }
          while (var7Lifetime1 < 64) {
            if (var15[var7Lifetime1] != var5Lifetime1[var7Lifetime1 + 1]) {
              throw new RuntimeException();
            }
            var7Lifetime1++;
          }
          this.field_b = new CachedArchiveSource[var3];
          this.field_f = var10;
          return true;
        }
        var12 = new java.math.BigInteger(var13);
        var7_ref_java_math_BigInteger = var12.modPow(this.field_i, this.field_h);
        var5Lifetime2 = var7_ref_java_math_BigInteger.toByteArray();
        if (var5Lifetime2.length != 65) {
          throw new RuntimeException();
        }
        var17 = InterfaceAndGamePacketState.whirlpoolDigest(var10.payload, -5 + (-var13.length + var10.position), (byte) -66, 5);
        var7Lifetime2 = 0;
        if (param0 != -11982) {
          return false;
        }
        while (var7Lifetime2 < 64) {
          if (var17[var7Lifetime2] != var5Lifetime2[var7Lifetime2 + 1]) {
            throw new RuntimeException();
          }
          var7Lifetime2++;
        }
        this.field_b = new CachedArchiveSource[var3];
        this.field_f = var10;
        return true;
    }

    final static int nextBoundedRandomInt(byte param0, int param1, Random param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_7_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1 <= 0) {
            throw new IllegalArgumentException();
          }
          if (AccountNameAvailabilityValidator.hasSingleBitSetOrZero(17004, param1)) {
            stackIn_7_0 = (int)((4294967295L & (long)param2.nextInt()) * (long)param1 >> 32);
            return stackIn_7_0;
          }
          if (param0 > -72) {
            field_g = 77;
          }
          var3_int = -2147483648 - (int)(4294967296L % (long)param1);
          do {
            var4 = param2.nextInt();
          } while (var3_int <= var4);
          stackIn_13_0 = ResizableModalDialog.floorModByPositiveDivisor(-110, var4, param1);
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("oa.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_i = param2;
          this.field_h = param3;
          this.field_c = param0;
          this.field_j = param1;
          if (!this.field_c.isPriorityQueueFull((byte) 100)) {
            this.field_d = this.field_c.enqueueRequest(true, 255, 255, (byte) 0, 71);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("oa.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
        field_g = -1;
        field_e = new Sprite(160, 160);
        field_a = new int[]{416, 433, 180, 39};
    }
}
