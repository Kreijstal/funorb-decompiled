/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResourceArchive {
    static int[] field_j;
    boolean field_k;
    private Object[] field_m;
    int field_f;
    static RgbSprite field_c;
    private ArchiveProvider field_i;
    private ArchiveIndex field_d;
    private Object[][] field_e;
    static String field_h;
    static LoginPanel field_b;
    static PlatformTaskDispatcher field_g;
    static int field_a;
    static PcmSample[] field_l;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_g = null;
        if (param0 != 73) {
          ResourceArchive.initializeChessWidgets(102);
        }
        field_l = null;
        field_j = null;
        field_h = null;
        field_c = null;
    }

    final static void dismissMessageDialog(int param0) {
        if (param0 != 5) {
          field_c = (RgbSprite) null;
        }
        FullscreenAndMenuSupport.field_a = false;
    }

    private final synchronized boolean validateGroupId(int param0, int param1) {
        if (param0 != 0) {
          ((byte[]) (this.field_m[8]))[0] = ((byte[]) (((Object[]) (this.field_m[5]))[10]))[18];
        }
        if (!this.ensureIndexLoaded((byte) 127)) {
          return false;
        }
        if (param1 >= 0 &&
          this.field_d.field_o.length > param1 &&
          this.field_d.field_o[param1] != 0) {
          return true;
        }
        if (!HighscoreAndSpriteSupport.field_j) {
          return false;
        }
        throw new IllegalArgumentException(Integer.toString(param1));
    }

    final int getGroupCapacity(boolean param0) {
        if (param0) {
          field_b = (LoginPanel) null;
        }
        if (!this.ensureIndexLoaded((byte) 126)) {
          return -1;
        }
        return this.field_d.field_o.length;
    }

    final synchronized byte[] getFileByName(String param0, int param1, String param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_2_0 = null;
        byte[] stackIn_5_0 = null;
        byte[] stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded((byte) 119)) {
            stackIn_2_0 = null;
            return (byte[]) (stackIn_2_0);
          }
          if (param1 != 30045) {
            stackIn_5_0 = (byte[]) null;
            return stackIn_5_0;
          }
          param0 = param0.toLowerCase();
          param2 = param2.toLowerCase();
          var6 = (CharSequence) ((Object) param0);
          var4_int = this.field_d.field_e.findIndex(ClientDisplaySupport.hashCp1252Text((byte) -75, var6), (byte) 17);
          if (!this.validateGroupId(0, var4_int)) {
            return null;
          }
          var7 = (CharSequence) ((Object) param2);
          var5 = this.field_d.field_j[var4_int].findIndex(ClientDisplaySupport.hashCp1252Text((byte) -106, var7), (byte) 17);
          stackIn_10_0 = this.getFile(var4_int, var5, 5847);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("um.F(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final synchronized int getArchiveLoadPercent(byte param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var4Lifetime1;
        var5 = Chess.field_G;
        if (!this.ensureIndexLoaded((byte) 122)) {
          return 0;
        }
        var2 = 0;
        if (param0 > -53) {
          this.tryLoadFile((byte) -102, ((int[]) (this.field_m[4]))[2], ((int[]) (((Object[]) (((Object[]) (this.field_m[3]))[13]))[0]))[13]);
        }
        var3 = 0;
        for (var4 = 0; this.field_m.length > var4; var4++) {
          if (0 < this.field_d.field_l[var4]) {
            var3 = var3 + this.getGroupLoadPercent(var4, -91);
            var2 += 100;
          }
        }
        if (var2 == 0) {
          return 100;
        }
        var4Lifetime1 = 100 * var3 / var2;
        return var4Lifetime1;
    }

    private final synchronized byte[] getFileWithKeys(boolean param0, int[] param1, int param2, int param3) {
        Object stackIn_11_0 = null;
        Object stackIn_25_0 = null;
        Object stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var5 = null;
        byte[] var7 = null;
        try {
          if (!this.validateFileId(param3, param2, 0)) {
            return null;
          }
          if (!param0) {
            this.getFile(-73, 12, ((int[]) (this.field_m[23]))[2]);
          }
          var5 = null;
          if ((this.field_e[param3] == null ||
            null == this.field_e[param3][param2]) && !this.unpackGroupFiles(param1, 123, param2, param3)) {
            this.loadPackedGroup(param3, 11076);
            if (!this.unpackGroupFiles(param1, -41, param2, param3)) {
              stackIn_11_0 = null;
              return (byte[]) (stackIn_11_0);
            }
          }
          if (this.field_e[param3] == null) {
            throw new RuntimeException("");
          }
          if (this.field_e[param3][param2] != null) {
            var7 = ChessMenuAndNotationSupport.extractBytes(false, false, this.field_e[param3][param2]);
            var5 = var7;
            if (var7 == null) {
              throw new RuntimeException("");
            }
          }
          if (var5 != null) {
            if (this.field_f != 1) {
              if (this.field_f == 2) {
                this.field_e[param3] = null;
              }
            } else {
              this.field_e[param3][param2] = null;
              if (1 == this.field_d.field_o[param3]) {
                this.field_e[param3] = null;
              }
            }
          }
          stackIn_25_0 = var5;
          return (byte[]) (stackIn_25_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_28_0 = var5;
          stackIn_28_1 = new StringBuilder().append("um.R(").append(param0).append(',');
          if (param1 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) (stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean tryLoadGroupByName(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        CharSequence var4 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded((byte) 127)) {
            return false;
          }
          if (param1 != 100) {
            return true;
          }
          param0 = param0.toLowerCase();
          var4 = (CharSequence) ((Object) param0);
          var3_int = this.field_d.field_e.findIndex(ClientDisplaySupport.hashCp1252Text((byte) -110, var4), (byte) 17);
          stackIn_7_0 = this.tryLoadGroup(var3_int, (byte) -72);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("um.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final synchronized boolean tryLoadFile(byte param0, int param1, int param2) {
        if (!this.validateFileId(param1, param2, 0)) {
          return false;
        }
        int var4 = 124 % ((14 - param0) / 54);
        if (null != this.field_e[param1] &&
          this.field_e[param1][param2] != null) {
          return true;
        }
        if (null != this.field_m[param1]) {
          return true;
        }
        this.loadPackedGroup(param1, 11076);
        if (null != this.field_m[param1]) {
          return true;
        }
        return false;
    }

    final synchronized int getGroupLoadPercent(int param0, int param1) {
        if (param1 > -27) {
          return 121;
        }
        if (!this.validateGroupId(0, param0)) {
          return 0;
        }
        if (this.field_m[param0] != null) {
          return 100;
        }
        return this.field_i.getGroupRequestProgressPercent(110, param0);
    }

    final boolean hasGroupName(int param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        CharSequence var4 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded((byte) 124)) {
            return false;
          }
          if (param0 != 4) {
            return false;
          }
          param1 = param1.toLowerCase();
          var4 = (CharSequence) ((Object) param1);
          var3_int = this.field_d.field_e.findIndex(ClientDisplaySupport.hashCp1252Text((byte) -100, var4), (byte) 17);
          if (var3_int >= 0) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("um.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final synchronized boolean tryLoadGroup(int param0, byte param1) {
        if (!this.validateGroupId(0, param0)) {
          return false;
        }
        if (null != this.field_m[param0]) {
          return true;
        }
        this.loadPackedGroup(param0, 11076);
        if (this.field_m[param0] != null) {
          return true;
        }
        if (param1 != -72) {
          ((byte[]) (this.field_m[1]))[3] = ((byte[]) (((Object[]) (this.field_m[20]))[2]))[19];
          return false;
        }
        return false;
    }

    final byte[] getFile(int param0, int param1, int param2) {
        if (param2 != 5847) {
          field_l = (PcmSample[]) (this.field_m[2]);
        }
        return this.getFileWithKeys(true, (int[]) null, param1, param0);
    }

    private final synchronized boolean unpackGroupFiles(int[] param0, int param1, int param2, int param3) {
        Object[] array$0 = null;
        int var9_int = 0;
        int var21 = 0;
        byte[] array$1 = null;
        RuntimeException stackIn_35_0 = null;
        StringBuilder stackIn_35_1 = null;
        boolean stackIn_36_2 = false;
        RuntimeException stackIn_106_0 = null;
        StringBuilder stackIn_106_1 = null;
        String stackIn_107_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int[] var6 = null;
        Object[] var7 = null;
        int var8 = 0;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        RuntimeException var12_ref_RuntimeException = null;
        int var12 = 0;
        int var13 = 0;
        int var15 = 0;
        int[] var15_ref_int__ = null;
        int var16 = 0;
        byte[][] var16_ref_byte____ = null;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var22 = 0;
        int var23 = 0;
        byte[] var24 = null;
        int[] var25 = null;
        byte[] var26 = null;
        PacketBuffer var27 = null;
        byte[] var28 = null;
        PacketBuffer var30 = null;
        int[] var31 = null;
        byte[][] var32 = null;
        PacketBuffer var33 = null;
        int[] var35 = null;
        byte[] var36 = null;
        byte[] var37 = null;
        int[] var39 = null;
        byte[][] var40 = null;
        byte[] var44 = null;
        byte[] var45 = null;
        int var15Lifetime1;
        var23 = Chess.field_G;
        try {
          if (!this.validateGroupId(0, param3)) {
            return false;
          }
          if (this.field_m[param3] == null) {
            return false;
          }
          var5_int = this.field_d.field_l[param3];
          var35 = this.field_d.field_h[param3];
          var25 = var35;
          var6 = var25;
          if (this.field_e[param3] == null) {
            array$0 = new Object[this.field_d.field_o[param3]];
            this.field_e[param3] = array$0;
          }
          var7 = this.field_e[param3];
          var8 = 1;
          for (var9_int = 0; var9_int < var5_int; var9_int++) {
            if (null != var6) {
              var10 = var35[var9_int];
            } else {
              var10 = var9_int;
            }
            if (null != var7[var10]) {
              continue;
            }
            var8 = 0;
            break;
          }
          if (var8 != 0) {
            return true;
          }
          boolean decompiledFrameRemainder0 = true;
          if (null != param0 && (0 != param0[0] ||
            0 != param0[1] ||
            param0[2] != 0 ||
            param0[3] != 0)) {
            var36 = ChessMenuAndNotationSupport.extractBytes(true, false, this.field_m[param3]);
            var26 = var36;
            var9 = var26;
            var27 = new PacketBuffer(var36);
            var27.decryptXteaRange(5, param0, (byte) -67, var27.data.length);
            decompiledFrameRemainder0 = false;
          }
          else {
            var9 = ChessMenuAndNotationSupport.extractBytes(false, false, this.field_m[param3]);
          }
          var11 = -12 / ((49 - param1) / 41);
          try {
            var37 = QuickChatPhraseDefinition.decompressArchiveContainer(var9, -21);
            var28 = var37;
            var24 = var28;
            var44 = var24;
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var12_ref_RuntimeException = decompiledCaughtException;
            stackIn_35_0 = var12_ref_RuntimeException;
            stackIn_35_1 = new StringBuilder();
            stackIn_36_2 = (param0 != null);
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(" ").append(param3).append(" ").append(var9.length).append(" ").append(IsaacCipher.computeCrc32Prefix(var9, 21106, var9.length)).append(" ").append(IsaacCipher.computeCrc32Prefix(var9, 21106, var9.length - 2)).append(" ").append(this.field_d.field_p[param3]).append(" ").append(this.field_d.field_c).toString());
          }
          if (this.field_k) {
            this.field_m[param3] = null;
          }
          if (var5_int > 1) {
            if (2 == this.field_f) {
              var12 = var37.length;
              var12--;
              var13 = 255 & var24[var12];
              var12 = var12 - 4 * var5_int * var13;
              var33 = new PacketBuffer(var44);
              var15 = 0;
              var33.position = var12;
              var16 = 0;
              for (var17 = 0; var17 < var13; var17++) {
                var18 = 0;
                for (var19 = 0; var5_int > var19; var19++) {
                  var18 = var18 + var33.readInt((byte) -105);
                  if (var6 == null) {
                    var20 = var19;
                  } else {
                    var20 = var35[var19];
                  }
                  if (var20 == param2) {
                    var15 = var15 + var18;
                    var16 = var20;
                  }
                }
              }
              if (var15 == 0) {
                return true;
              }
              var45 = new byte[var15];
              var33.position = var12;
              var15Lifetime1 = 0;
              var18 = 0;
              for (var19 = 0; var13 > var19; var19++) {
                var20 = 0;
                for (var21 = 0; var21 < var5_int; var21++) {
                  var20 = var20 + var33.readInt((byte) -94);
                  if (var6 == null) {
                    var22 = var21;
                  } else {
                    var22 = var35[var21];
                  }
                  if (var22 == param2) {
                    ArrayBlockSupport.copyByteRange(var44, var18, var45, var15Lifetime1, var20);
                    var15Lifetime1 = var15Lifetime1 + var20;
                  }
                  var18 = var18 + var20;
                }
              }
              var7[var16] = var45;
            } else {
              var12 = var37.length;
              var12--;
              var13 = 255 & var24[var12];
              var12 = var12 - var5_int * (var13 * 4);
              var30 = new PacketBuffer(var44);
              var39 = new int[var5_int];
              var31 = var39;
              var15_ref_int__ = var31;
              var30.position = var12;
              for (var16 = 0; var13 > var16; var16++) {
                var17 = 0;
                for (var18 = 0; var5_int > var18; var18++) {
                  var17 = var17 + var30.readInt((byte) -119);
                  var15_ref_int__[var18] = var15_ref_int__[var18] + var17;
                }
              }
              var40 = new byte[var5_int][];
              var32 = var40;
              var16_ref_byte____ = var32;
              for (var17 = 0; var17 < var5_int; var17++) {
                array$1 = new byte[var39[var17]];
                var16_ref_byte____[var17] = array$1;
                var39[var17] = 0;
              }
              var30.position = var12;
              var17 = 0;
              for (var18 = 0; var13 > var18; var18++) {
                var19 = 0;
                for (var20 = 0; var5_int > var20; var20++) {
                  var19 = var19 + var30.readInt((byte) -127);
                  ArrayBlockSupport.copyByteRange(var44, var17, var40[var20], var39[var20], var19);
                  var15_ref_int__[var20] = var15_ref_int__[var20] + var19;
                  var17 = var17 + var19;
                }
              }
              for (var18 = 0; var5_int > var18; var18++) {
                if (var6 != null) {
                  var19 = var35[var18];
                } else {
                  var19 = var18;
                }
                if (this.field_f == 0) {
                  var7[var19] = TextFieldValidator.storeBytes(25633, var40[var18], false);
                } else {
                  var7[var19] = var40[var18];
                }
              }
            }
          } else {
            if (var6 == null) {
              var12 = 0;
            } else {
              var12 = var35[0];
            }
            if (this.field_f != 0) {
              var7[var12] = var37;
              return true;
            }
            var7[var12] = TextFieldValidator.storeBytes(25633, var44, false);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5 = decompiledCaughtException;
          stackIn_106_0 = var5;
          stackIn_106_1 = new StringBuilder().append("um.E(");
          if (param0 == null) {
            stackIn_107_2 = "null";
          } else {
            stackIn_107_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_106_0), ((StringBuilder) (Object) stackIn_106_1).append(stackIn_107_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final int getFileCapacity(byte param0, int param1) {
        if (!this.validateGroupId(0, param1)) {
          return 0;
        }
        if (param0 >= -49) {
          this.field_d = (ArchiveIndex) null;
        }
        return this.field_d.field_o[param1];
    }

    private final synchronized boolean validateFileId(int param0, int param1, int param2) {
        if (!this.ensureIndexLoaded((byte) 127)) {
          return false;
        }
        if (param0 < param2 ||
          param1 < 0 ||
          this.field_d.field_o.length <= param0 ||
          param1 >= this.field_d.field_o[param0]) {
          if (HighscoreAndSpriteSupport.field_j) {
            throw new IllegalArgumentException(param0 + " " + param1);
          }
          return false;
        }
        return true;
    }

    final int getFileIdByName(String param0, int param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        CharSequence var5 = null;
        int stackIn_3_0 = 0;
        int stackIn_9_0 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.validateGroupId(0, param2)) {
            stackIn_3_0 = -1;
            return stackIn_3_0;
          }
          if (param1 != 7) {
            this.field_m = (Object[]) (this.field_m[1]);
          }
          param0 = param0.toLowerCase();
          var5 = (CharSequence) ((Object) param0);
          var4_int = this.field_d.field_j[param2].findIndex(ClientDisplaySupport.hashCp1252Text((byte) -77, var5), (byte) 17);
          if (this.validateFileId(param2, var4_int, 0)) {
            return var4_int;
          }
          stackIn_9_0 = -1;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("um.H(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void initializeChessWidgets(int param0) {
        ChessReplayButton[] stackIn_9_0;
        int stackIn_9_1;
        ChessReplayButton stackIn_9_2;
        ChessReplayButton stackIn_9_3;
        int stackIn_9_4;
        int stackIn_9_5;
        IndexedSprite stackIn_9_6;
        IndexedSprite stackIn_9_7;
        Object stackIn_9_8;
        ChessReplayButton stackIn_10_2 = null;
        ChessReplayButton stackIn_10_3 = null;
        boolean stackIn_10_9 = false;
        ChessReplayButton stackIn_14_2;
        ChessReplayButton stackIn_14_3;
        boolean stackIn_14_10;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        ChessReplayButton stackIn_10_2Lifetime1;
        ChessReplayButton stackIn_10_3Lifetime1;
        int var1_intLifetime1;
        var2 = Chess.field_G;
        try {
          if (null == MusicPatchNode.field_w) {
            MusicPatchNode.field_w = new ChessBoardRenderer();
          }
          MusicPatchPcmStream.field_q = new HorizontalSpriteSlider(100, 100, 150, ContentTransitionDialog.field_bb[0], ChatColorAndFrameSupport.field_c, ContentTransitionDialog.field_bb[1], QuickChatPhraseDefinition.field_t, (RgbSprite) null);
          QuickChatParameterType.field_b = new HorizontalSpriteSlider(100, 100, 150, ContentTransitionDialog.field_bb[0], ChatColorAndFrameSupport.field_c, ContentTransitionDialog.field_bb[1], QuickChatPhraseDefinition.field_t, (RgbSprite) null);
          MusicPatchPcmStream.field_q.field_y = 80;
          QuickChatParameterType.field_b.field_y = 80;
          if (param0 != 640) {
            field_g = (PlatformTaskDispatcher) null;
          }
          for (var1_int = 0; var1_int < 5; var1_int++) {
            stackIn_9_0 = ScrollableLobbyPane.field_Ib;
            stackIn_9_1 = var1_int;
            stackIn_9_2 = null;
            stackIn_9_3 = null;
            stackIn_9_4 = 24 * var1_int + ChessMatchStatsSubmission.field_k[3];
            stackIn_9_5 = ChessMatchStatsSubmission.field_m[3] - 28;
            stackIn_9_6 = MouseWheelInput.field_c[var1_int];
            stackIn_9_7 = MouseWheelInput.field_c[5 + var1_int];
            stackIn_9_8 = null;
            if (var1_int != 2) {
              stackIn_10_2 = null;
              stackIn_10_3 = null;
              stackIn_10_9 = false;
            } else {
              stackIn_10_2 = null;
              stackIn_10_3 = null;
              stackIn_10_9 = true;
            }
            stackIn_10_2Lifetime1 = null;
            stackIn_10_3Lifetime1 = null;
            if (var1_int != 3 &&
              var1_int != 1) {
              stackIn_14_2 = null;
              stackIn_14_3 = null;
              stackIn_14_10 = false;
            } else {
              stackIn_14_2 = null;
              stackIn_14_3 = null;
              stackIn_14_10 = true;
            }
            stackIn_9_0[stackIn_9_1] = new ChessReplayButton(stackIn_9_4, stackIn_9_5, stackIn_9_6, stackIn_9_7, (IndexedSprite) (stackIn_9_8), stackIn_10_9, stackIn_14_10);
          }
          var1_intLifetime1 = WeightedLruCache.field_j.field_t + (WeightedLruCache.field_j.field_H + 4);
          ChessMatchStatsSubmission.field_m[7] = WeightedLruCache.field_j.field_C + (200 + WeightedLruCache.field_j.field_t) + var1_intLifetime1;
          ChessMatchStatsSubmission.field_y[7] = 30 + 2 * var1_intLifetime1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "um.I(" + param0 + ')');
        }
    }

    private final synchronized void loadPackedGroup(int param0, int param1) {
        if (param1 != 11076) {
          this.field_m = (Object[]) (this.field_m[5]);
        }
        if (!this.field_k) {
          this.field_m[param0] = TextFieldValidator.storeBytes(LoginCredentials.bitwiseXor(param1, 20325), this.field_i.takeGroupData(param0, 1), false);
        } else {
          this.field_m[param0] = this.field_i.takeGroupData(param0, 1);
        }
    }

    final synchronized byte[] getFlatFile(byte param0, int param1) {
        if (!this.ensureIndexLoaded((byte) 125)) {
          return null;
        }
        if (this.field_d.field_o.length == 1) {
          return this.getFile(0, param1, param0 + 5921);
        }
        if (!this.validateGroupId(0, param1)) {
          return null;
        }
        if (this.field_d.field_o[param1] == 1) {
          return this.getFile(param1, 0, 5847);
        }
        if (param0 != -74) {
          ((long[]) (((Object[]) (this.field_m[2]))[1]))[0] = -41L;
        }
        throw new RuntimeException();
    }

    final synchronized boolean ensureIndexLoaded(byte param0) {
        if (param0 < 117) {
          this.field_e = (Object[][]) null;
        }
        if (null == this.field_d) {
          this.field_d = this.field_i.loadIndex(104);
          if (this.field_d == null) {
            return false;
          }
          this.field_m = new Object[this.field_d.field_g];
          this.field_e = new Object[this.field_d.field_g][];
        }
        return true;
    }

    final boolean tryLoadFileByName(String param0, String param1, byte param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded((byte) 120)) {
            return false;
          }
          param0 = param0.toLowerCase();
          if (param2 != -78) {
            this.getFileIdByName((String) (this.field_m[0]), ((int[]) (this.field_m[0]))[1], ((int[]) (this.field_m[10]))[1]);
          }
          param1 = param1.toLowerCase();
          var6 = (CharSequence) ((Object) param0);
          var4_int = this.field_d.field_e.findIndex(ClientDisplaySupport.hashCp1252Text((byte) -109, var6), (byte) 17);
          if (!this.validateGroupId(0, var4_int)) {
            return false;
          }
          var7 = (CharSequence) ((Object) param1);
          var5 = this.field_d.field_j[var4_int].findIndex(ClientDisplaySupport.hashCp1252Text((byte) -112, var7), (byte) 17);
          stackIn_9_0 = this.tryLoadFile((byte) -80, var4_int, var5);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("um.V(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    final int getGroupIdByName(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        CharSequence var4 = null;
        int stackIn_2_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded((byte) 124)) {
            stackIn_2_0 = -1;
            return stackIn_2_0;
          }
          param0 = param0.toLowerCase();
          var4 = (CharSequence) ((Object) param0);
          var3_int = this.field_d.field_e.findIndex(ClientDisplaySupport.hashCp1252Text((byte) -124, var4), (byte) 17);
          if (this.validateGroupId(param1, var3_int)) {
            return var3_int;
          }
          stackIn_6_0 = -1;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("um.P(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final synchronized boolean tryLoadAllGroups(byte param0) {
        int var3 = 0;
        int var2;
        int var4;
        int var5;
        var5 = Chess.field_G;
        if (!this.ensureIndexLoaded((byte) 119)) {
          return false;
        }
        if (param0 != -40) {
          return true;
        }
        var2 = 1;
        for (var3 = 0; var3 < this.field_d.field_q.length; var3++) {
          var4 = this.field_d.field_q[var3];
          if (this.field_m[var4] == null) {
            this.loadPackedGroup(var4, 11076);
            if (this.field_m[var4] == null) {
              var2 = 0;
            }
          }
        }
        return var2 != 0;
    }

    final int getGroupLoadPercentByName(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        CharSequence var4 = null;
        int stackIn_3_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.ensureIndexLoaded((byte) 125)) {
            stackIn_3_0 = 0;
            return stackIn_3_0;
          }
          param0 = param0.toLowerCase();
          if (param1 != 0) {
            this.tryLoadGroup(-40, ((byte[]) (((Object[]) (this.field_m[9]))[4]))[14]);
          }
          var4 = (CharSequence) ((Object) param0);
          var3_int = this.field_d.field_e.findIndex(ClientDisplaySupport.hashCp1252Text((byte) -94, var4), (byte) 17);
          stackIn_7_0 = this.getGroupLoadPercent(var3_int, param1 - 47);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("um.L(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    ResourceArchive(ArchiveProvider param0, boolean param1, int param2) {
        this.field_d = null;
        try {
          if (param2 < 0 ||
            param2 > 2) {
            throw new IllegalArgumentException("");
          }
          this.field_i = param0;
          this.field_f = param2;
          this.field_k = param1 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "um.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_c = new RgbSprite(640, 480);
        field_h = "No players";
        field_a = 0;
        field_l = new PcmSample[13];
    }
}
