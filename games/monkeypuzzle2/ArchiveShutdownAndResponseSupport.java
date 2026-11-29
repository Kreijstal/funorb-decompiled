/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ArchiveShutdownAndResponseSupport {
    static char[] field_a;
    static int field_e;
    static String field_d;
    static int[] field_h;
    static String field_b;
    static int field_c;
    static int field_g;
    static DisplayNameSelectionPanel field_f;

    final static void closeArchiveAndCacheServices(int param0) {
        try {
          int var1_int = 0;
          IOException iOException = null;
          int var3 = 0;
          Throwable decompiledCaughtException = null;
          RuntimeException var1 = null;
          IOException var2 = null;
          var3 = MonkeyPuzzle2.field_F ? 1 : 0;
          try {
            if (TrackerMusicModule.field_n != null) {
              TrackerMusicModule.field_n.close((byte) 7);
            }
            if (null != EmailQueryAndPieceConnectionSupport.field_c) {
              EmailQueryAndPieceConnectionSupport.field_c.shutdown(true);
            }
            if (null != HighscoreAndArchiveState.field_f) {
              try {
                HighscoreAndArchiveState.field_f.close(true);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (param0 != 0) {
              ArchiveShutdownAndResponseSupport.clearStaticReferences(40);
            }
            if (null != TextHotspotBounds.field_o) {
              for (var1_int = 0; TextHotspotBounds.field_o.length > var1_int; var1_int++) {
                if (TextHotspotBounds.field_o[var1_int] != null) {
                  try {
                    TextHotspotBounds.field_o[var1_int].close(true);
                  } catch (java.io.IOException decompiledCaughtParameter1) {
                    decompiledCaughtException = decompiledCaughtParameter1;
                    var2 = (IOException) (Object) decompiledCaughtException;
                  }
                }
              }
              return;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "sc.A(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void handleBytePayloadResponse(boolean param0) {
        int var2 = 0;
        BytePayloadReadRequest var3_ref_uh = null;
        int var3 = 0;
        int var4_int = 0;
        BytePayloadRequest var4 = null;
        Object var5 = null;
        int var6 = 0;
        GamePacketBuffer var9 = null;
        byte[] var13 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param0) {
            field_b = (String) null;
          }
          var9 = MonkeyPuzzle2.field_D;
          var2 = var9.readUnsignedByte((byte) 114);
          if (var2 != 0) {
            if (1 == var2) {
              var3 = var9.readInt(126);
              var4 = (BytePayloadRequest) (DisplayNameSelectionPanel.field_C.beginBackward((byte) -117));
              while (var4 != null) {
                if (var3 != var4.field_e) {
                  var4 = (BytePayloadRequest) (DisplayNameSelectionPanel.field_C.nextBackward((byte) 63));
                  continue;
                }
                break;
              }
              if (var4 != null) {
                var4.unlink(-19822);
                return;
              }
              PacketBuffer.closeGameSocket(-1);
              return;
            }
            GameMenuPage.reportClientError("A1: " + IndexedSpriteState.formatIncomingPacketDiagnostic((byte) -21), (byte) 126, (Throwable) null);
            PacketBuffer.closeGameSocket(-1);
          } else {
            var3_ref_uh = (BytePayloadReadRequest) (ButtonWidget.field_v.beginBackward((byte) -117));
            if (var3_ref_uh == null) {
              PacketBuffer.closeGameSocket(-1);
              return;
            }
            var4_int = var9.readUnsignedByte((byte) 114);
            if (var4_int != 0) {
              var13 = new byte[var4_int];
              var9.readBytes(var13, var4_int, -122, 0);
            } else {
              var5 = null;
            }
            var9.position = var9.position + 4;
            if (!var9.verifyCrc32(-24685)) {
              PacketBuffer.closeGameSocket(-1);
              return;
            }
            var3_ref_uh.unlink(-19822);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "sc.B(" + param0 + ')');
        }
    }

    final static int[] createPitchYawTransform(int param0, int param1, int param2) {
        int var3 = RichTextLayout.sampleFixedPointSine((byte) 79, param2);
        int var5 = 37 % ((-85 - param0) / 36);
        int var4 = FullscreenFocusCanvas.sampleFixedPointCosine((byte) 71, param2);
        int var6 = RichTextLayout.sampleFixedPointSine((byte) 79, param1);
        int var7 = FullscreenFocusCanvas.sampleFixedPointCosine((byte) 71, param1);
        int var8 = (int)((long)var3 * (long)var6 >> 16);
        int var9 = (int)((long)var7 * (long)var3 >> 16);
        int var10 = (int)((long)var6 * (long)var4 >> 16);
        int var11 = (int)((long)var7 * (long)var4 >> 16);
        return new int[]{0, 0, 0, var7, 0, var6, var8, var4, -var9, -var10, var3, var11};
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_f = null;
        field_h = null;
        field_a = null;
        field_d = null;
        if (param0 != -21718) {
          byte[] var2 = (byte[]) null;
          ArchiveShutdownAndResponseSupport.decodeCp1252String((byte[]) null, -77, 2, 45);
        }
    }

    final static String decodeCp1252String(byte[] param0, int param1, int param2, int param3) {
        int var7 = 0;
        int incrementValue$1 = 0;
        char[] var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        char[] var11 = null;
        char[] var12 = null;
        String stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var5 = -95 % ((param2 - 0) / 52);
          var12 = new char[param1];
          var11 = var12;
          var4 = var11;
          var6 = 0;
          for (var7 = 0; var7 < param1; var7++) {
            var8 = param0[param3 + var7] & 255;
            if (var8 != 0) {
              if (var8 >= 128 &&
                var8 < 160) {
                var9 = RichTextLayout.field_n[-128 + var8];
                if (var9 == 0) {
                  var9 = 63;
                }
                var8 = var9;
              }
              incrementValue$1 = var6;
              var6++;
              var4[incrementValue$1] = (char)var8;
            }
          }
          stackIn_14_0 = new String(var12, 0, var6);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_17_0 = var4_ref;
          stackIn_17_1 = new StringBuilder().append("sc.D(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_d = "Level Complete: <%0> pts";
        field_a = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
        field_b = "This game has been updated! Please reload this page.";
        field_e = 0;
        field_h = new int[300];
        field_c = 0;
    }
}
