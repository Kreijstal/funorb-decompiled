/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class PackedWordDictionary {
    static int[] field_d;
    private byte[][] field_i;
    private byte[][] field_e;
    static String field_a;
    static LoginPanel field_b;
    private byte[][] field_h;
    static IntrusiveDeque field_f;
    int field_g;
    String[][] field_c;

    final void decodePackedWordTables(PacketBuffer param0, byte param1) {
        byte[] array$2 = null;
        byte[] array$1 = null;
        byte[] array$0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        byte[] var4 = null;
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var3_intLifetime1;
        int var3_intLifetime2;
        int var4_intLifetime1;
        int var5Lifetime1;
        var6 = Lexicominos.field_L ? 1 : 0;
        try {
          this.field_e = new byte[param0.readVarInt((byte) -122)][];
          for (var3_int = 0; var3_int < this.field_e.length; var3_int++) {
            var4_int = (byte)param0.readUnsignedByte(true);
            var5 = param0.readInt((byte) 19);
            array$2 = new byte[var5 + 1];
            this.field_e[var3_int] = array$2;
            this.field_e[var3_int][0] = (byte)var4_int;
            ArrayBlockSupport.copyByteRange(param0.payload, param0.position, this.field_e[var3_int], 1, var5);
            param0.position = param0.position + var5;
          }
          this.field_i = new byte[param0.readVarInt((byte) -104)][];
          if (param1 < 26) {
            this.field_g = 72;
          }
          for (var3_intLifetime1 = 0; this.field_i.length > var3_intLifetime1; var3_intLifetime1++) {
            var4_intLifetime1 = (byte)param0.readUnsignedByte(true);
            var5Lifetime1 = param0.readInt((byte) 19);
            array$1 = new byte[1 + var5Lifetime1];
            this.field_i[var3_intLifetime1] = array$1;
            this.field_i[var3_intLifetime1][0] = (byte)var4_intLifetime1;
            ArrayBlockSupport.copyByteRange(param0.payload, param0.position, this.field_i[var3_intLifetime1], 1, var5Lifetime1);
            param0.position = param0.position + var5Lifetime1;
          }
          for (var3_intLifetime2 = 0; this.field_h.length > var3_intLifetime2; var3_intLifetime2++) {
            array$0 = new byte[param0.readInt((byte) 19)];
            this.field_h[var3_intLifetime2] = array$0;
            var4 = array$0;
            param0.readBytes(96, var4.length, 0, var4);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("eb.F(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final static String getVisibleTooltip(byte param0) {
        if (param0 <= 72) {
          PackedWordDictionary.buildFirstDecodedRgbSprite((byte) -10);
        }
        if (FullscreenExitController.field_b) {
          return null;
        }
        if (RankingRequestQueue.field_b > CachedArchiveSource.field_m) {
          return null;
        }
        if (!(DefaultTextWidgetRenderer.field_j + RankingRequestQueue.field_b <= CachedArchiveSource.field_m)) {
          return PendingHighScoreSubmission.field_p;
        }
        return null;
    }

    private final boolean isDictionaryTerminal(int param0, byte[][] param1, byte param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = -18 % ((51 - param2) / 49);
          stackIn_3_0 = (param1[param0][0] == -1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("eb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final static RgbSprite buildFirstDecodedRgbSprite(byte param0) {
        int var4_int = 0;
        int var6 = Lexicominos.field_L ? 1 : 0;
        int var1 = IntegerDequeNode.field_m[0] * PendingLookupQuery.field_h[0];
        byte[] var2 = BufferedRandomAccessFile.field_f[0];
        int[] var3 = new int[var1];
        int var5 = -59 % ((param0 + 55) / 54);
        for (var4_int = 0; var4_int < var1; var4_int++) {
          var3[var4_int] = DualLinkDeque.field_b[BrowserNavigationSupport.bitwiseAnd(255, (int) var2[var4_int])];
        }
        RgbSprite var4 = new RgbSprite(ProgressMessageDialog.field_fb, TileLetterRenderer.field_b, SingleChildWidgetContainer.field_x[0], StartupLogoRenderer.field_c[0], PendingLookupQuery.field_h[0], IntegerDequeNode.field_m[0], var3);
        GzipDecompressor.clearSpriteDecodingBuffers(12428);
        return var4;
    }

    private final int findDictionaryTransition(byte[][] param0, int param1, int param2, byte param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_5_0 = 0;
        int stackIn_12_0 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var8 = Lexicominos.field_L ? 1 : 0;
        try {
          if (1 == param2 &&
            param0.length == 1) {
            stackIn_5_0 = 0;
            return stackIn_5_0;
          }
          LocalizedStartupState.field_a.payload = param0[param2];
          LocalizedStartupState.field_a.position = param1;
          var5_int = 255 & param3;
          var6 = -1;
          var7 = -1;
          while (var6 < var5_int) {
            var7 = LocalizedStartupState.field_a.readVarInt((byte) -109);
            if (var7 != 0) {
              var6++;
              continue;
            }
            var6 = var6 + (1 + LocalizedStartupState.field_a.readVarInt((byte) -93));
          }
          stackIn_12_0 = var7;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("eb.D(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void generatePieceLetters(char[] param0, Random param1, boolean param2, int param3) {
        boolean discarded$1 = false;
        int var8 = 0;
        int stackIn_8_0 = 0;
        byte[][] stackIn_11_0 = null;
        byte[][] stackIn_12_0 = null;
        byte[][] stackIn_13_0 = null;
        int stackIn_13_1 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_19_2 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_22_2 = null;
        int statePc = 0;
        Throwable caughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        byte[] var7 = null;
        scanLoop1: while (true) {
            switch (statePc) {
                case 0: {
                    var8 = Lexicominos.field_L ? 1 : 0;
                    statePc = 1;
                    continue scanLoop1;
                }
                case 1: {
                    try {
                        if (param3 == 256) {
                            statePc = 3;
                            continue scanLoop1;
                        } else {
                            /* Inlined CFG state: 2. */
                            {
                                discarded$1 = this.isDictionaryTerminal(20, (byte[][]) null, (byte) -51);
                                statePc = 3;
                                continue scanLoop1;
                            }
                        }
                    } catch (Throwable stateCaught_1) {
                        statePc = ((Object) stateCaught_1 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw PackedWordDictionary.<RuntimeException>throwUnchecked(stateCaught_1);
                        }
                        caughtException = stateCaught_1;
                        continue scanLoop1;
                    }
                }
                case 3: {
                    try {
                        if (param0.length == 0) {
                            statePc = 5;
                            continue scanLoop1;
                        } else {
                            /* Inlined CFG state: 4. */
                            {
                                statePc = 6;
                                continue scanLoop1;
                            }
                        }
                    } catch (Throwable stateCaught_3) {
                        statePc = ((Object) stateCaught_3 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw PackedWordDictionary.<RuntimeException>throwUnchecked(stateCaught_3);
                        }
                        caughtException = stateCaught_3;
                        continue scanLoop1;
                    }
                }
                case 5: {
                    return;
                }
                case 6: {
                    stackIn_8_0 = 256;
                    statePc = 8;
                    continue scanLoop1;
                }
                case 7: {
                    try {
                        stackIn_8_0 = 256;
                        statePc = 8;
                        continue scanLoop1;
                    } catch (Throwable stateCaught_7) {
                        statePc = ((Object) stateCaught_7 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw PackedWordDictionary.<RuntimeException>throwUnchecked(stateCaught_7);
                        }
                        caughtException = stateCaught_7;
                        continue scanLoop1;
                    }
                }
                case 8: {
                    try {
                        var5_int = stackIn_8_0;
                        var6 = 0;
                        statePc = 9;
                        continue scanLoop1;
                    } catch (Throwable stateCaught_8) {
                        statePc = ((Object) stateCaught_8 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw PackedWordDictionary.<RuntimeException>throwUnchecked(stateCaught_8);
                        }
                        caughtException = stateCaught_8;
                        continue scanLoop1;
                    }
                }
                case 9: {
                    try {
                        if (param0.length <= var6) {
                            /* Inlined CFG state: 14. */
                            {
                                if (!this.passesGeneratedLetterFilter(param0, 28)) {
                                    statePc = 7;
                                } else {
                                    statePc = 23;
                                }
                                continue scanLoop1;
                            }
                        } else {
                            /* Inlined CFG state: 10. */
                            {
                                stackIn_12_0 = this.field_h;
                                stackIn_11_0 = stackIn_12_0;
                                if (!param2) {
                                    /* Inlined CFG state: 12. */
                                    {
                                        stackIn_13_0 = stackIn_12_0;
                                        stackIn_13_1 = var5_int;
                                        statePc = 13;
                                        continue scanLoop1;
                                    }
                                } else {
                                    /* Inlined CFG state: 11. */
                                    {
                                        stackIn_13_0 = stackIn_11_0;
                                        stackIn_13_1 = 256;
                                        statePc = 13;
                                        continue scanLoop1;
                                    }
                                }
                            }
                        }
                    } catch (Throwable stateCaught_9) {
                        statePc = ((Object) stateCaught_9 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw PackedWordDictionary.<RuntimeException>throwUnchecked(stateCaught_9);
                        }
                        caughtException = stateCaught_9;
                        continue scanLoop1;
                    }
                }
                case 13: {
                    try {
                        var7 = stackIn_13_0[stackIn_13_1];
                        var5_int = 255 & var7[WeightedCacheEntry.nextIntBelowBound(param3 + 14561, param1, var7.length)];
                        param0[var6] = IntHashTable.decodeCp1252Byte((byte)var5_int, (byte) 26);
                        var6++;
                        statePc = 9;
                        continue scanLoop1;
                    } catch (Throwable stateCaught_13) {
                        statePc = ((Object) stateCaught_13 instanceof RuntimeException ? 16 : -1);
                        if (statePc == -1) {
                            throw PackedWordDictionary.<RuntimeException>throwUnchecked(stateCaught_13);
                        }
                        caughtException = stateCaught_13;
                        continue scanLoop1;
                    }
                }
                case 16: {
                    var5 = (RuntimeException) ((Object) caughtException);
                    stackIn_18_0 = (RuntimeException) (var5);
                    stackIn_17_0 = stackIn_18_0;
                    stackIn_18_1 = new StringBuilder().append("eb.G(");
                    stackIn_17_1 = stackIn_18_1;
                    if (param0 == null) {
                        statePc = 18;
                    } else {
                        statePc = 17;
                    }
                    continue scanLoop1;
                }
                case 17: {
                    stackIn_19_0 = stackIn_17_0;
                    stackIn_19_1 = stackIn_17_1;
                    stackIn_19_2 = "{...}";
                    statePc = 19;
                    continue scanLoop1;
                }
                case 18: {
                    stackIn_19_0 = stackIn_18_0;
                    stackIn_19_1 = stackIn_18_1;
                    stackIn_19_2 = "null";
                    statePc = 19;
                    continue scanLoop1;
                }
                case 19: {
                    stackIn_21_0 = stackIn_19_0;
                    stackIn_20_0 = stackIn_21_0;
                    stackIn_21_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_19_2).append(',');
                    stackIn_20_1 = stackIn_21_1;
                    if (param1 == null) {
                        /* Inlined CFG state: 21. */
                        {
                            stackIn_22_0 = stackIn_21_0;
                            stackIn_22_1 = stackIn_21_1;
                            stackIn_22_2 = "null";
                            statePc = 22;
                            continue scanLoop1;
                        }
                    } else {
                        /* Inlined CFG state: 20. */
                        {
                            stackIn_22_0 = stackIn_20_0;
                            stackIn_22_1 = stackIn_20_1;
                            stackIn_22_2 = "{...}";
                            statePc = 22;
                            continue scanLoop1;
                        }
                    }
                }
                case 22: {
                    throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_22_2).append(',').append(param2).append(',').append(param3).append(')').toString());
                }
                case 23: {
                    return;
                }
                default: throw new IllegalStateException("invalid CFG state " + statePc);
            }
        }
    }

    final static void drawLetterTile(int param0, WordBoardDictionary param1, int param2, RgbSprite param3, char param4, int param5, int param6) {
        try {
          PendingControlRequest.drawTileWithCenteredLetter(param1.field_f, param3, param2, param5, (byte) -72, param1.field_b, param6, param4);
          if (param0 <= 3) {
            RgbSprite var8 = (RgbSprite) null;
            PackedWordDictionary.drawLetterTile(121, (WordBoardDictionary) null, 17, (RgbSprite) null, 'ﾍ', 59, 10);
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "eb.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public static void clearDictionarySupportReferences(byte param0) {
        if (param0 != -100) {
          RgbSprite var2 = (RgbSprite) null;
          PackedWordDictionary.drawLetterTile(-23, (WordBoardDictionary) null, -39, (RgbSprite) null, 'ﾡ', 117, 22);
        }
        field_a = null;
        field_f = null;
        field_b = null;
        field_d = null;
    }

    private final boolean passesGeneratedLetterFilter(char[] param0, int param1) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var3_intLifetime1;
        int var3_intLifetime2;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = Lexicominos.field_L ? 1 : 0;
        try {
          for (var3_int = 0; var3_int < -2 + param0.length; var3_int++) {
            var4 = 1;
            for (var5 = var3_int; param0.length > var5; var5++) {
              var4 = this.findDictionaryTransition(this.field_i, 1, var4, Cp1252Encoder.encodeCp1252Character(true, param0[var5]));
              if (var4 != 0) {
                if (!this.isDictionaryTerminal(var4, this.field_i, (byte) -61)) {
                  continue;
                }
                return false;
              }
              break;
            }
          }
          for (var3_intLifetime1 = -1 + param0.length; var3_intLifetime1 >= 2; var3_intLifetime1--) {
            var4Lifetime1 = 1;
            for (var5Lifetime1 = var3_intLifetime1; var5Lifetime1 >= 0; var5Lifetime1--) {
              var4Lifetime1 = this.findDictionaryTransition(this.field_i, 1, var4Lifetime1, Cp1252Encoder.encodeCp1252Character(true, param0[var5Lifetime1]));
              if (var4Lifetime1 != 0) {
                if (this.isDictionaryTerminal(var4Lifetime1, this.field_i, (byte) -35)) {
                  return false;
                }
                continue;
              }
              break;
            }
          }
          var3_intLifetime2 = -16 % ((-46 - param1) / 46);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_26_0 = var3;
          stackIn_26_1 = new StringBuilder().append("eb.I(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    final int findWordLengthAtOffset(char[] param0, byte param1, int param2) {
        int var6 = 0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7Lifetime1;
        var8 = Lexicominos.field_L ? 1 : 0;
        try {
          var4_int = 0;
          var5 = 1;
          for (var6 = param2; var6 < param0.length; var6++) {
            var7 = 0;
            if (param0[var6] != 0) {
              var7 = Cp1252Encoder.encodeCp1252Character(true, param0[var6]);
            }
            var5 = this.findDictionaryTransition(this.field_e, 1, var5, (byte) var7);
            if (var5 != 0) {
              if (this.isDictionaryTerminal(var5, this.field_e, (byte) -113)) {
                var4_int = 1 + (-param2 + var6);
              }
              continue;
            }
            break;
          }
          var7Lifetime1 = 25 % ((60 - param1) / 44);
          stackIn_13_0 = var4_int;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_16_0 = var4;
          stackIn_16_1 = new StringBuilder().append("eb.K(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    PackedWordDictionary(int param0, int param1) {
        this.field_h = new byte[257][];
        this.field_c = new String[param1][2];
        this.field_g = param0;
    }

    final static int getStartupProgressLabelWidth(byte param0) {
        if (param0 != -6) {
          return 81;
        }
        return ByteArrayPoolSupport.field_b;
    }

    static {
        field_a = "OF";
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
