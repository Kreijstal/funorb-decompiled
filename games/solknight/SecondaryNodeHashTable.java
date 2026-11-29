/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeHashTable {
    private DualLinkNode[] field_d;
    private long field_e;
    private int field_a;
    static BitmapFont field_g;
    private DualLinkNode field_c;
    static Sprite field_b;
    static int field_f;

    final static void initializeMainMenuChoices(int param0) {
        int var1_int = 0;
        int var2_int = 0;
        boolean[] var2 = null;
        int var3 = 0;
        int var4 = SolKnight.field_L ? 1 : 0;
        try {
          LoginCredentialType.field_a = BufferedSocket.field_b.stringWidth(AlphaWidgetContainer.field_I[12]);
          var1_int = BufferedSocket.field_b.stringWidth(AlphaWidgetContainer.field_I[13]);
          if (!(var1_int <= LoginCredentialType.field_a)) {
            LoginCredentialType.field_a = var1_int;
          }
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(32, new int[]{0, 3, 12, 13, 4, 2, 14, 11}, 460, (byte) -127, 150, 0, 180);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(32, new int[]{1, 12, 13, 3, 7}, 288, (byte) 95, 155, 1, 50);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(37, new int[]{15, 5}, 440, (byte) 23, 0, 2, 200);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(37, new int[]{15, 5}, 512, (byte) -128, 406, 3, 260);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(37, new int[]{6}, 468, (byte) 1, 430, 4, 30);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(37, new int[]{17}, 440, (byte) -128, 370, 5, 200);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(37, new int[]{18}, 440, (byte) -127, 200, 6, 200);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(37, new int[]{2, 5}, 498, (byte) -127, 400, 7, 260);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(28, new int[]{15, 16}, 446, (byte) 98, 200, 8, 194);
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(28, new int[]{19, 5}, 288, (byte) -128, 400, 9, 50);
          for (var2_int = 0; IntrusiveNode.field_f.length > var2_int; var2_int++) {
            IntrusiveNode.field_f[var2_int] = false;
          }
          if (param0 != -1) {
            field_b = (Sprite) null;
          }
          IntrusiveNode.field_f[1] = true;
          var2 = IntrusiveNode.field_f;
          var2[0] = true;
          var3 = BufferedSocket.field_b.field_s + (BufferedSocket.field_b.field_m + 4);
          AccountAndGameInputState.field_i[8] = BufferedSocket.field_b.field_s + DialogNoticeAndContinueResources.field_b - (-BufferedSocket.field_b.field_F - var3);
          SingleChildWidgetContainer.field_F[8] = 37 + var3 * 2;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "jh.H(" + param0 + ')');
        }
    }

    final static byte[] decompressArchiveContainer(byte[] param0, int param1) {
        byte[] stackIn_9_0 = null;
        byte[] stackIn_23_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        byte[] var5_ref_byte__ = null;
        byte[] var6 = null;
        Object var7 = null;
        PacketBuffer var9 = null;
        byte[] var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        byte[] var13 = null;
        try {
          var9 = new PacketBuffer(param0);
          if (param1 != 6) {
            field_b = (Sprite) null;
          }
          var3 = var9.readUnsignedByte(param1 + 249);
          var4 = var9.readInt(true);
          if (var4 >= 0 && (0 == EmailLoginCredentials.field_f ||
            !(var4 > EmailLoginCredentials.field_f))) {
            if (var3 == 0) {
              var12 = new byte[var4];
              var10 = var12;
              var5_ref_byte__ = var10;
              var9.readBytes(var4, 0, -123, var12);
              stackIn_9_0 = var5_ref_byte__;
              return stackIn_9_0;
            }
            var5 = var9.readInt(true);
            if (var5 >= 0 && (EmailLoginCredentials.field_f == 0 ||
              !(EmailLoginCredentials.field_f < var5))) {
              var13 = new byte[var5];
              var11 = var13;
              var6 = var11;
              if (var3 != 1) {
                var7 = MusicPatchEnvelope.field_k;
                synchronized (var7) {
                  MusicPatchEnvelope.field_k.decompress((byte) 97, var9, var13);
                }
              } else {
                Bzip2Decompressor.decompress(var13, var5, param0, var4, 9);
              }
              stackIn_23_0 = var6;
              return stackIn_23_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("jh.A(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    final DualLinkNode nextNodeWithMatchingKey(byte param0) {
        DualLinkNode var3 = null;
        int var4 = SolKnight.field_L ? 1 : 0;
        if (param0 != -9) {
          return (DualLinkNode) null;
        }
        if (this.field_c == null) {
          return null;
        }
        DualLinkNode var2 = this.field_d[(int)(this.field_e & (long)(-1 + this.field_a))];
        while (this.field_c != var2) {
          if (this.field_c.secondaryKey == this.field_e) {
            var3 = this.field_c;
            this.field_c = this.field_c.secondaryPrevious;
            return var3;
          }
          this.field_c = this.field_c.secondaryPrevious;
        }
        this.field_c = null;
        return null;
    }

    final static void notifyAppletResize(int param0, int param1) {
        try {
          try {
            JavaScriptBridge.callWithArguments(-4476, ContactListEntry.getActiveApplet(-115), "resizing", new Object[]{new Integer(param0)});
          } catch (Throwable throwable) {
          }
          if (param1 <= 44) {
            field_g = (BitmapFont) null;
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final DualLinkNode findFirstByKey(long param0, boolean param1) {
        DualLinkNode var4;
        DualLinkNode var5;
        int var6;
        DualLinkNode var4Lifetime1;
        DualLinkNode var5Lifetime1;
        var6 = SolKnight.field_L ? 1 : 0;
        this.field_e = param0;
        if (param1) {
          var4 = this.field_d[(int)(param0 & (long)(-1 + this.field_a))];
          this.field_c = var4.secondaryPrevious;
          while (true) {
            if (var4 == this.field_c) {
              this.field_c = null;
              return null;
            }
            if (this.field_c.secondaryKey != param0) {
              this.field_c = this.field_c.secondaryPrevious;
              continue;
            }
            break;
          }
          var5 = this.field_c;
          this.field_c = this.field_c.secondaryPrevious;
          return var5;
        }
        SecondaryNodeHashTable.notifyAppletResize(-76, -128);
        var4Lifetime1 = this.field_d[(int)(param0 & (long)(-1 + this.field_a))];
        this.field_c = var4Lifetime1.secondaryPrevious;
        while (true) {
          if (var4Lifetime1 == this.field_c) {
            this.field_c = null;
            return null;
          }
          if (this.field_c.secondaryKey != param0) {
            this.field_c = this.field_c.secondaryPrevious;
            continue;
          }
          break;
        }
        var5Lifetime1 = this.field_c;
        this.field_c = this.field_c.secondaryPrevious;
        return var5Lifetime1;
    }

    final void put(long param0, byte param1, DualLinkNode param2) {
        DualLinkNode var5 = null;
        DualLinkNode var6 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        try {
          if (param2.secondaryNext != null) {
            param2.unlinkSecondary(97);
          }
          var5 = this.field_d[(int)(param0 & (long)(-1 + this.field_a))];
          param2.secondaryNext = var5.secondaryNext;
          param2.secondaryPrevious = var5;
          param2.secondaryNext.secondaryPrevious = param2;
          param2.secondaryKey = param0;
          param2.secondaryPrevious.secondaryNext = param2;
          if (param1 != -109) {
            var6 = (DualLinkNode) null;
            this.put(-128L, (byte) -79, (DualLinkNode) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_7_0 = var5_ref;
          stackIn_7_1 = new StringBuilder().append("jh.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void snapshotPointerInput(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = MidiNoteMask.field_j;
        synchronized (var1) {
          LoginCredentialType.field_c = AccountControlsAndOrbCoinResources.field_d;
          if (param0 != 406) {
            field_g = (BitmapFont) null;
          }
          BitCountAndViewportState.field_e = BitCountAndViewportState.field_e + 1;
          PacketBuffer.field_j = TextLineMetrics.field_f;
          BufferedSocket.field_m = StripedProgressWidget.field_J;
          ArchiveSourceManager.field_d = WeightedCacheEntry.field_n;
          WeightedCacheEntry.field_n = false;
          MusicPatchNode.field_F = SolKnight.field_G;
          SpriteState.field_o = SocketConnector.field_a;
          StandardContentDialog.field_gb = ArchiveSource.field_d;
          SolKnight.field_G = 0;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_g = null;
        int var1 = -126 / ((-14 - param0) / 43);
    }

    SecondaryNodeHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$0 = null;
        DualLinkNode var3 = null;
        this.field_d = new DualLinkNode[param0];
        this.field_a = param0;
        for (var2 = 0; var2 < param0; var2++) {
          dupTemp$0 = new DualLinkNode();
          var3 = dupTemp$0;
          this.field_d[var2] = dupTemp$0;
          var3.secondaryPrevious = var3;
          var3.secondaryNext = var3;
        }
    }

    final static void updateLogoMeshOrientation(byte param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = SolKnight.field_L ? 1 : 0;
        var2 = 0;
        var3 = BufferedSocket.field_h;
        if (param0 != 126) {
          return;
        }
        if (var3 < 5) {
          var2 = var3 * var3 * 8192 / 1100;
          var4 = 1;
          var5 = 0;
          if (param1 == 1) {
            var5 = 1;
          }
          if (param1 == 3) {
            var4 = -1;
          }
          if (param1 == 4) {
            var4 = 1;
            var5 = 1;
          }
          if (param1 == 5) {
            var5 = 1;
            var4 = -1;
          }
          if (param1 == 6) {
            var5 = -1;
            var4 = 1;
          }
          if (param1 == 7 ||
            param1 == 8) {
            var5 = -1;
            var4 = -1;
          }
          if (11 == param1) {
            var4 = -1;
          }
          if (12 == param1) {
            var4 = -1;
            var5 = -1;
          }
          if (param1 == 13) {
            var4 = 1;
            var5 = -1;
          }
          if (param1 == 14) {
            var4 = -1;
            var5 = 1;
          }
          if (param1 == 15) {
            var4 = 1;
            var5 = 1;
          }
          AccountFeedbackAndFrameHistory.field_e = ValidationStatusWidget.buildFixedPointRotationMatrix(var2 * var4, false, var5 * var2);
          return;
        }
        if (var3 < 105) {
          var2 = (-40960 + var3 * 16384) / 220;
          var4Lifetime1 = 1;
          var5Lifetime1 = 0;
          if (param1 == 1) {
            var5Lifetime1 = 1;
          }
          if (param1 == 3) {
            var4Lifetime1 = -1;
          }
          if (param1 == 4) {
            var4Lifetime1 = 1;
            var5Lifetime1 = 1;
          }
          if (param1 == 5) {
            var5Lifetime1 = 1;
            var4Lifetime1 = -1;
          }
          if (param1 == 6) {
            var5Lifetime1 = -1;
            var4Lifetime1 = 1;
          }
          if (param1 == 7 ||
            param1 == 8) {
            var5Lifetime1 = -1;
            var4Lifetime1 = -1;
          }
        } else {
          if (var3 < 120) {
            var3 = 120 - var3;
            var2 = -(8192 * (var3 * var3) / 3300) + 8192;
          }
          var4Lifetime1 = 1;
          var5Lifetime1 = 0;
          if (param1 == 1) {
            var5Lifetime1 = 1;
          }
          if (param1 == 3) {
            var4Lifetime1 = -1;
          }
          if (param1 == 4) {
            var4Lifetime1 = 1;
            var5Lifetime1 = 1;
          }
          if (param1 == 5) {
            var5Lifetime1 = 1;
            var4Lifetime1 = -1;
          }
          if (param1 == 6) {
            var5Lifetime1 = -1;
            var4Lifetime1 = 1;
          }
          if (param1 == 7) {
            var5Lifetime1 = -1;
            var4Lifetime1 = -1;
          } else {
            if (param1 == 8) {
              var5Lifetime1 = -1;
              var4Lifetime1 = -1;
            }
          }
        }
        if (11 == param1) {
          var4Lifetime1 = -1;
        }
        if (12 == param1) {
          var4Lifetime1 = -1;
          var5Lifetime1 = -1;
        }
        if (param1 == 13) {
          var4Lifetime1 = 1;
          var5Lifetime1 = -1;
        }
        if (param1 == 14) {
          var4Lifetime1 = -1;
          var5Lifetime1 = 1;
        }
        if (param1 == 15) {
          var4Lifetime1 = 1;
          var5Lifetime1 = 1;
        }
        AccountFeedbackAndFrameHistory.field_e = ValidationStatusWidget.buildFixedPointRotationMatrix(var2 * var4Lifetime1, false, var5Lifetime1 * var2);
    }

    static {
    }
}
