/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckPacketReader {
    static long[][] field_a;
    static long[] field_c;
    static int field_f;
    static String field_e;
    static ResourceArchive field_b;
    static volatile boolean field_i;
    static HighscorePlayerNameEntry[] field_h;
    static char[] field_g;
    static boolean field_d;

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        if (!param0) {
          field_e = (String) null;
        }
        field_b = null;
        field_g = null;
        field_h = null;
        field_a = (long[][]) null;
        field_e = null;
    }

    final static void readReflectionCheckRequest(int param0, PacketBuffer param1, PlatformTaskDispatcher param2, int param3) {
        try {
          int var5 = 0;
          int var11_int = 0;
          int var12_int = 0;
          byte[] array$0 = null;
          RuntimeException stackIn_38_0 = null;
          StringBuilder stackIn_38_1 = null;
          String stackIn_39_2 = null;
          StringBuilder stackIn_41_1 = null;
          String stackIn_42_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var4 = null;
          int var6_int = 0;
          ClassNotFoundException var6 = null;
          SecurityException var6_ref = null;
          NullPointerException var6_ref2 = null;
          Exception var6_ref3 = null;
          Throwable var6_ref4 = null;
          String var7 = null;
          String var8 = null;
          int var9 = 0;
          String[] var10 = null;
          byte[][] var11 = null;
          Class[] var12 = null;
          int var13 = 0;
          int var14 = 0;
          String var15 = null;
          String var16 = null;
          int var17 = 0;
          ReflectionCheckRequest var18 = null;
          byte[][] var19 = null;
          String var20 = null;
          String var21 = null;
          byte[][] var22 = null;
          int var13Lifetime1;
          var14 = HostileSpawn.field_I ? 1 : 0;
          try {
            var18 = new ReflectionCheckRequest();
            var18.field_t = param1.readUnsignedByte(32270);
            if (param0 != 29821) {
              return;
            }
            var18.field_h = param1.readInt(param0 - 21626);
            var18.field_n = new int[var18.field_t];
            var18.field_q = new int[var18.field_t];
            var18.field_m = new int[var18.field_t];
            var18.field_o = new byte[var18.field_t][][];
            var18.field_j = new PlatformTask[var18.field_t];
            var18.field_r = new PlatformTask[var18.field_t];
            for (var5 = 0; var5 < var18.field_t; var5++) {
              try {
                var6_int = param1.readUnsignedByte(param0 ^ 2675);
                if (var6_int != 0 &&
                  var6_int != 1 &&
                  var6_int != 2) {
                  if (var6_int == 3 ||
                    4 == var6_int) {
                    var20 = param1.readString(32);
                    var21 = param1.readString(32);
                    var9 = param1.readUnsignedByte(param0 ^ 2675);
                    var10 = new String[var9];
                    for (var11_int = 0; var11_int < var9; var11_int++) {
                      var10[var11_int] = param1.readString(32);
                    }
                    var22 = new byte[var9][];
                    var19 = var22;
                    var11 = var19;
                    if (var6_int == 3) {
                      for (var12_int = 0; var9 > var12_int; var12_int++) {
                        var13 = param1.readInt(8195);
                        array$0 = new byte[var13];
                        var11[var12_int] = array$0;
                        param1.readBytes(var13, 0, var22[var12_int], -18181);
                      }
                    }
                    var18.field_q[var5] = var6_int;
                    var12 = new Class[var9];
                    var17 = 0;
                    var13Lifetime1 = var17;
                    while (var9 > var17) {
                      var12[var17] = FullscreenFocusCanvas.resolveTypeDescriptor(0, var10[var17]);
                      var17++;
                    }
                    var18.field_j[var5] = param2.requestDeclaredMethod(var12, FullscreenFocusCanvas.resolveTypeDescriptor(0, var20), var21, 115);
                    var18.field_o[var5] = var22;
                  }
                } else {
                  var15 = param1.readString(32);
                  var7 = var15;
                  var16 = param1.readString(param0 - 29789);
                  var8 = var16;
                  var9 = 0;
                  if (var6_int == 1) {
                    var9 = param1.readInt(8195);
                  }
                  var18.field_q[var5] = var6_int;
                  var18.field_n[var5] = var9;
                  var18.field_r[var5] = param2.requestDeclaredField((byte) 104, FullscreenFocusCanvas.resolveTypeDescriptor(0, var15), var16);
                }
              } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                var18.field_m[var5] = -1;
              } catch (java.lang.SecurityException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var6_ref = (SecurityException) (Object) decompiledCaughtException;
                var18.field_m[var5] = -2;
              } catch (java.lang.NullPointerException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var6_ref2 = (NullPointerException) (Object) decompiledCaughtException;
                var18.field_m[var5] = -3;
              } catch (java.lang.Exception decompiledCaughtParameter3) {
                decompiledCaughtException = decompiledCaughtParameter3;
                var6_ref3 = (Exception) (Object) decompiledCaughtException;
                var18.field_m[var5] = -4;
              } catch (java.lang.Throwable decompiledCaughtParameter4) {
                decompiledCaughtException = decompiledCaughtParameter4;
                var6_ref4 = decompiledCaughtException;
                var18.field_m[var5] = -5;
              }
            }
            BufferedSocket.field_o.addLast(var18, 92);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter5) {
            decompiledCaughtException = decompiledCaughtParameter5;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_38_0 = var4;
            stackIn_38_1 = new StringBuilder().append("i.A(").append(param0).append(',');
            if (param1 == null) {
              stackIn_39_2 = "null";
            } else {
              stackIn_39_2 = "{...}";
            }
            stackIn_41_1 = ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',');
            if (param2 == null) {
              stackIn_42_2 = "null";
            } else {
              stackIn_42_2 = "{...}";
            }
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        int var1 = 0;
        long var2 = 0L;
        long var4 = 0L;
        long var6 = 0L;
        long var8 = 0L;
        long var10 = 0L;
        long var12 = 0L;
        int var14 = 0;
        field_c = new long[11];
        field_a = new long[8][256];
        int var0 = 0;
        while (256 > var0) {
            var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
            var2 = 0 != (1 & var0) ? (long)(var1 & 255) : (long)(var1 >>> 8);
            var4 = var2 << 1;
            if (!(var4 < 256L)) {
                var4 = var4 ^ 285L;
            }
            var6 = var4 << 1;
            if (256L <= var6) {
                var6 = var6 ^ 285L;
            }
            var8 = var6 ^ var2;
            var10 = var6 << 1;
            if (var10 >= 256L) {
                var10 = var10 ^ 285L;
            }
            var12 = var10 ^ var2;
            field_a[0][var0] = PositionalAmbientSoundLoop.bitwiseOr(var12, PositionalAmbientSoundLoop.bitwiseOr(var4 << 8, PositionalAmbientSoundLoop.bitwiseOr(PositionalAmbientSoundLoop.bitwiseOr(PositionalAmbientSoundLoop.bitwiseOr(PositionalAmbientSoundLoop.bitwiseOr(var6 << 40, PositionalAmbientSoundLoop.bitwiseOr(var2 << 56, var2 << 48)), var2 << 32), var10 << 24), var8 << 16)));
            for (var14 = 1; 8 > var14; var14++) {
                field_a[var14][var0] = PositionalAmbientSoundLoop.bitwiseOr(field_a[var14 - 1][var0] >>> 8, field_a[var14 - 1][var0] << 56);
            }
            var0++;
        }
        field_c[0] = 0L;
        for (var0 = 1; 10 >= var0; var0++) {
            var1 = (-1 + var0) * 8;
            field_c[var0] = PackedByteArrayReader.bitwiseXor(PackedByteArrayReader.bitwiseXor(DualLinkNode.bitwiseAnd(65280L, field_a[6][6 + var1]), PackedByteArrayReader.bitwiseXor(DualLinkNode.bitwiseAnd(16711680L, field_a[5][5 + var1]), PackedByteArrayReader.bitwiseXor(PackedByteArrayReader.bitwiseXor(PackedByteArrayReader.bitwiseXor(PackedByteArrayReader.bitwiseXor(DualLinkNode.bitwiseAnd(-72057594037927936L, field_a[0][var1]), DualLinkNode.bitwiseAnd(field_a[1][1 + var1], 71776119061217280L)), DualLinkNode.bitwiseAnd(280375465082880L, field_a[2][var1 + 2])), DualLinkNode.bitwiseAnd(field_a[3][3 + var1], 1095216660480L)), DualLinkNode.bitwiseAnd(4278190080L, field_a[4][var1 + 4])))), DualLinkNode.bitwiseAnd(field_a[7][7 + var1], 255L));
        }
        field_e = "MISSION FAILED";
        field_i = true;
        field_g = new char[]{(char)91, (char)93, (char)35};
        field_h = new HighscorePlayerNameEntry[255];
        for (var0 = 0; field_h.length > var0; var0++) {
            field_h[var0] = new HighscorePlayerNameEntry();
        }
    }
}
