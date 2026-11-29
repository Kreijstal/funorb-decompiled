/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingProgressQuery extends IntrusiveNode {
    static String field_k;
    static String field_n;
    static int[] field_o;
    static String[] field_l;
    static LobbyWidget field_m;
    static String[] field_j;
    int field_p;
    int[] field_q;

    public static void clearStaticReferences(byte param0) {
        field_j = null;
        if (param0 > -115) {
          field_l = (String[]) null;
        }
        field_n = null;
        field_k = null;
        field_l = null;
        field_m = null;
        field_o = null;
    }

    final static void readAndQueueReflectionCheckRequest(int param0, boolean param1, PacketBuffer param2, PlatformTaskDispatcher param3) {
        try {
          int var5 = 0;
          int var11_int = 0;
          int var12_int = 0;
          byte[] array$0 = null;
          String dupTemp$1 = null;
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
          byte[][] var21 = null;
          int var13Lifetime1;
          var14 = Chess.field_G;
          try {
            var18 = new ReflectionCheckRequest();
            var18.field_l = param2.readUnsignedByte(-82);
            var18.field_t = param2.readInt((byte) -102);
            var18.field_v = new int[var18.field_l];
            if (!param1) {
              field_n = (String) null;
            }
            var18.field_w = new PlatformTask[var18.field_l];
            var18.field_r = new byte[var18.field_l][][];
            var18.field_u = new PlatformTask[var18.field_l];
            var18.field_q = new int[var18.field_l];
            var18.field_o = new int[var18.field_l];
            for (var5 = 0; var18.field_l > var5; var5++) {
              try {
                var6_int = param2.readUnsignedByte(-101);
                if (var6_int != 0 &&
                  var6_int != 1 &&
                  var6_int != 2) {
                  if (var6_int == 3 ||
                    var6_int == 4) {
                    var20 = param2.readString(0);
                    var8 = param2.readString(0);
                    var9 = param2.readUnsignedByte(-107);
                    var10 = new String[var9];
                    for (var11_int = 0; var9 > var11_int; var11_int++) {
                      var10[var11_int] = param2.readString(0);
                    }
                    var21 = new byte[var9][];
                    var19 = var21;
                    var11 = var19;
                    if (var6_int == 3) {
                      for (var12_int = 0; var12_int < var9; var12_int++) {
                        var13 = param2.readInt((byte) -108);
                        array$0 = new byte[var13];
                        var11[var12_int] = array$0;
                        param2.readBytes(var13, (byte) 121, var21[var12_int], 0);
                      }
                    }
                    var18.field_q[var5] = var6_int;
                    var12 = new Class[var9];
                    var17 = 0;
                    var13Lifetime1 = var17;
                    while (var17 < var9) {
                      var12[var17] = IntrusiveNodeHashTable.resolveTypeDescriptor(0, var10[var17]);
                      var17++;
                    }
                    var18.field_u[var5] = param3.requestDeclaredMethod(8, var8, var12, IntrusiveNodeHashTable.resolveTypeDescriptor(0, var20));
                    var18.field_r[var5] = var21;
                  }
                } else {
                  var16 = param2.readString(0);
                  dupTemp$1 = param2.readString(0);
                  var15 = dupTemp$1;
                  var8 = dupTemp$1;
                  var9 = 0;
                  if (var6_int == 1) {
                    var9 = param2.readInt((byte) -94);
                  }
                  var18.field_q[var5] = var6_int;
                  var18.field_v[var5] = var9;
                  var18.field_w[var5] = param3.requestDeclaredField(var15, IntrusiveNodeHashTable.resolveTypeDescriptor(0, var16), (byte) 73);
                }
              } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                var18.field_o[var5] = -1;
              } catch (java.lang.SecurityException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var6_ref = (SecurityException) (Object) decompiledCaughtException;
                var18.field_o[var5] = -2;
              } catch (java.lang.NullPointerException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var6_ref2 = (NullPointerException) (Object) decompiledCaughtException;
                var18.field_o[var5] = -3;
              } catch (java.lang.Exception decompiledCaughtParameter3) {
                decompiledCaughtException = decompiledCaughtParameter3;
                var6_ref3 = (Exception) (Object) decompiledCaughtException;
                var18.field_o[var5] = -4;
              } catch (java.lang.Throwable decompiledCaughtParameter4) {
                decompiledCaughtException = decompiledCaughtParameter4;
                var6_ref4 = decompiledCaughtException;
                var18.field_o[var5] = -5;
              }
            }
            AwtRasterBuffer.field_c.addFirst((IntrusiveNode) (var18), (byte) 92);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter5) {
            decompiledCaughtException = decompiledCaughtParameter5;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_38_0 = var4;
            stackIn_38_1 = new StringBuilder().append("pa.B(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_39_2 = "null";
            } else {
              stackIn_39_2 = "{...}";
            }
            stackIn_41_1 = ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',');
            if (param3 == null) {
              stackIn_42_2 = "null";
            } else {
              stackIn_42_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private PendingProgressQuery() throws Throwable {
        throw new Error();
    }

    static {
        field_l = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
        field_o = new int[8192];
        field_j = new String[]{"<br><br>Pawns have the most complex rules:<br><br>* Pawns are the only pieces that capture in a different way than they move; they can capture enemy pieces on either square diagonally in front of them, but cannot move there if those squares are empty;<br><br>* A pawn can move forward if, and only if, that square is empty, but cannot capture pieces directly ahead;<br><br>* The first time it moves, it can move forward two squares if <u>both</u> squares in front of the pawn are empty;<br><br>* If a pawn moves forward two squares, the opponent's pawns can, on the next turn only, take it as if it had only moved forward one square. This is known as 'en passant';<br><br>* If a pawn moves all the way to the last rank it can be converted into a queen, rook, bishop or knight. This is called 'promotion'", "<br><br>The rook moves any number of squares either horizontally or vertically, but cannot jump over other pieces en route;<br><br>The rook is also involved in the king's special 'castling' move. For more information on castling, read the rules for the king.", "<br><br>The knight moves two spaces vertically and one horizontally, or vice versa;<br><br>The knight is the <u>only</u> piece that can jump over occupied squares. It can do this regardless of the colour of the pieces occupying those squares;<br><br>The colour of the square it occupies alternates after each move.", "<br><br>The bishop moves any number of squares diagonally, but cannot jump over other pieces en route;<br><br>The bishop will remain on the same colour of square throughout the game.", "<br><br>The queen moves any number of squares horizontally, vertically or diagonally, but cannot jump over other pieces en route;<br><br>Due to its movement abilities the queen is the most powerful piece on the board.", "<br><br>The king can move one square horizontally, vertically or diagonally, or can, once per game, perform a special move called 'castling';<br><br>To perform this move, select the king, not the rook. The rook will move automatically, after you've moved the king;<br><br>Castling consists of moving the king two squares towards a rook <u>and</u> moving the rook to the square the king moved through, but is only allowed when all the following conditions are true:<br><br>* Neither piece can have been previously moved;<br>* There must not be any pieces between the king and the rook;<br>* The king must not be in check, nor move through check;<br>* The rook cannot be a promoted pawn. For more information on promotion, read the rules for the pawn."};
        field_k = "Updates will sent to the email address you've given";
        field_n = "Game options changed (<%0>)";
    }
}
