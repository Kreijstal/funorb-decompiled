/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSourceManager {
    private PacketBuffer field_d;
    private java.math.BigInteger field_i;
    private CachedArchiveSource[] field_b;
    private DiskCacheWorker field_a;
    static PlatformTaskDispatcher field_g;
    private NetworkArchiveRequest field_e;
    private ArchiveNetworkClient field_f;
    static byte[] field_c;
    private java.math.BigInteger field_h;

    public static void clearPacketAndSignLinkReferences(int param0) {
        field_c = null;
        if (param0 != 5) {
          String var2 = (String) null;
          ArchiveSourceManager.beginLoginWithServerToken((String) null, (byte) 54);
        }
        field_g = null;
    }

    final void pollArchiveSources(int param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = Vertigo2.field_L ? 1 : 0;
        if (this.field_b == null) {
          return;
        }
        if (param0 <= 33) {
          return;
        }
        for (var2 = 0; this.field_b.length > var2; var2++) {
          if (this.field_b[var2] != null) {
            this.field_b[var2].pollGroupPrefetches((byte) -94);
          }
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < this.field_b.length; var2Lifetime1++) {
          if (null != this.field_b[var2Lifetime1]) {
            this.field_b[var2Lifetime1].pollBackgroundRequests(104);
          }
        }
    }

    final CachedArchiveSource getOrCreateArchiveSource(int param0, SectorCacheStore param1, boolean param2, int param3, SectorCacheStore param4) {
        CachedArchiveSource stackIn_10_0 = null;
        CachedArchiveSource stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        try {
          if (null == this.field_d) {
            throw new RuntimeException();
          }
          if (param3 >= 0 &&
            param3 < this.field_b.length) {
            if (null != this.field_b[param3]) {
              stackIn_10_0 = this.field_b[param3];
              return stackIn_10_0;
            }
            this.field_d.position = param3 * 72 + 6;
            var6_int = this.field_d.readInt(true);
            var7 = this.field_d.readInt(true);
            var13 = new byte[64];
            this.field_d.readBytes(0, var13, 64, 67);
            var9 = new CachedArchiveSource(param3, param4, param1, this.field_f, this.field_a, var6_int, var13, var7, param2);
            if (param0 != 18162) {
              ArchiveSourceManager.createIndexedSpritesFromDecodedSheet((byte) -3);
            }
            this.field_b[param3] = var9;
            stackIn_14_0 = var9;
            return stackIn_14_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_17_0 = var6;
          stackIn_17_1 = new StringBuilder().append("kr.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static void beginLoginWithServerToken(String param0, byte param1) {
        AnimatedMenuBackdrop.setOptionalLoginPacketText(1, param0);
        if (param1 > -3) {
          return;
        }
        try {
          SecondaryNodeHashTable.showLoginProgressDialog(31820, false, LobbyAndLoginResources.field_a);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "kr.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static IndexedSprite[] createIndexedSpritesFromDecodedSheet(byte param0) {
        int var2 = 0;
        int var3 = Vertigo2.field_L ? 1 : 0;
        IndexedSprite[] var1 = new IndexedSprite[RetryAndFullscreenState.field_m];
        for (var2 = 0; RetryAndFullscreenState.field_m > var2; var2++) {
          var1[var2] = new IndexedSprite(BirthDateChatEnableForm.field_M, DisplayNameSuggestionSupport.field_c, LobbyLayoutAndPacketState.field_a[var2], SpriteOffsetsAndLobbyNotice.field_a[var2], SpriteWidthsAndLobbySetup.field_c[var2], CampaignScoreSubmission.field_w[var2], SlopeMagnitudeTextureFilter.field_y[var2], ChatHistoryAndClientUi.field_c);
        }
        FixedCapacityNodeCache.clearDecodedSpriteScratch((byte) 17);
        if (param0 >= -19) {
          ArchiveSourceManager.createIndexedSpritesFromDecodedSheet((byte) 26);
        }
        return var1;
    }

    final static void measureAudioOptionLabels(int param0) {
        GameShell.field_x = DefaultTextWidgetRenderer.field_s.measureTextWidth(1, RichTextLayout.field_q[20]);
        int var1 = DefaultTextWidgetRenderer.field_s.measureTextWidth(1, RichTextLayout.field_q[21]);
        if (!(GameShell.field_x >= var1)) {
          GameShell.field_x = var1;
        }
        if (param0 != -3645) {
          ArchiveSourceManager.measureAudioOptionLabels(85);
        }
    }

    ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        try {
          this.field_f = param0;
          this.field_i = param2;
          this.field_a = param1;
          this.field_h = param3;
          if (!this.field_f.isPriorityQueueFull(20)) {
            this.field_e = this.field_f.enqueueRequest(255, 255, true, (byte) 0, false);
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "kr.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean loadMasterIndex(int param0) {
        int var8 = 0;
        int var3;
        byte[] var4;
        int var5;
        byte[] var6;
        java.math.BigInteger var8_ref_java_math_BigInteger;
        int var9;
        PacketBuffer var11;
        byte[] var12;
        java.math.BigInteger var13;
        byte[] var14;
        byte[] var16;
        var9 = Vertigo2.field_L ? 1 : 0;
        if (this.field_d != null) {
          return true;
        }
        if (null == this.field_e) {
          if (this.field_f.isPriorityQueueFull(20)) {
            return false;
          }
          this.field_e = this.field_f.enqueueRequest(255, 255, true, (byte) 0, false);
        }
        if (this.field_e.field_z) {
          return false;
        }
        var11 = new PacketBuffer(this.field_e.getData((byte) -106));
        var11.position = 5;
        var3 = var11.readUnsignedByte(-11);
        var11.position = var11.position + var3 * 72;
        var5 = 13 % ((-4 - param0) / 48);
        var14 = new byte[var11.payload.length - var11.position];
        var12 = var14;
        var4 = var12;
        var11.readBytes(0, var4, var14.length, 61);
        if (null != this.field_i &&
          null != this.field_h) {
          var13 = new java.math.BigInteger(var14);
          var8_ref_java_math_BigInteger = var13.modPow(this.field_i, this.field_h);
          var6 = var8_ref_java_math_BigInteger.toByteArray();
        } else {
          var6 = var4;
        }
        if (var6.length != 65) {
          throw new RuntimeException();
        }
        var16 = DebouncedFieldValidator.whirlpoolDigest(5, (byte) -110, var11.position - var14.length - 5, var11.payload);
        for (var8 = 0; var8 < 64; var8++) {
          if (var6[var8 + 1] != var16[var8]) {
            throw new RuntimeException();
          }
        }
        this.field_d = var11;
        this.field_b = new CachedArchiveSource[var3];
        return true;
    }

    static {
    }
}
