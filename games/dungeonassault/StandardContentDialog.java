/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static String field_Cb;
    static int[] field_Bb;
    static int[] field_Db;

    final void replaceContent(int param0, UiWidget param1) {
        try {
          super.replaceContent(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "jk.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void initializeDungeonRoomAnimations(byte param0) {
        DungeonTileState[] var5 = null;
        int var2 = 0;
        DungeonTileState var3 = null;
        int var4 = DungeonAssault.field_K;
        try {
          if (param0 != 59) {
            field_Db = (int[]) null;
          }
          var5 = DungeonProfileState.field_d.field_L;
          DungeonTileState[] var1 = var5;
          for (var2 = 0; var2 < var5.length; var2++) {
            var3 = var5[var2];
            var3.field_c = new SpriteAnimationPlayer(var3.field_h.field_d);
          }
          PackedBitSet.field_c = null;
          LinearSliderRenderer.field_e = null;
          if (!DungeonViewSettings.field_Lb) {
            AccountNameAvailabilityValidator.prepareIsometricDungeonBackdrop(108);
            IntHashTable.prepareIsometricDungeonShadow(8);
          } else {
            RaidRankingsQueue.prepareSquareDungeonBackdrop(-107);
            MusicPatchEnvelope.prepareOrthographicDungeonShadow(param0 ^ -98);
          }
          LogoMeshDecoder.refreshDungeonRoomSprites(16);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "jk.M(" + param0 + ')');
        }
    }

    final static String substituteIndexedPlaceholders(String[] args, String param1, int param2) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        int stackIn_18_0 = 0;
        String stackIn_27_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        StringBuilder var6 = null;
        int var7 = 0;
        String var7_ref_String = null;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var5Lifetime1;
        int var8Lifetime1;
        var11 = DungeonAssault.field_K;
        try {
          var3_int = param1.length();
          if (param2 != 30496) {
            StandardContentDialog.formatGameDateAndTime(21, -86);
          }
          var4 = var3_int;
          var5 = 0;
          while (true) {
            var6_int = param1.indexOf("<%", var5);
            if (var6_int >= 0) {
              for (var5 = var6_int + 2; var3_int > var5; var5++) {
                if (EmailFormatValidator.isAsciiDigit(57, param1.charAt(var5))) {
                  continue;
                }
                break;
              }
              var7_ref_String = param1.substring(2 + var6_int, var5);
              if (!ResizableModalDialog.isSignedDecimalInteger((CharSequence) ((Object) var7_ref_String), param2 - 30486)) {
                continue;
              }
              if (var3_int <= var5) {
                continue;
              }
              if (param1.charAt(var5) != 62) {
                continue;
              }
              var5++;
              var8 = AccountNameResponses.parseSignedDecimalInt((byte) 113, (CharSequence) ((Object) var7_ref_String));
              var4 = var4 + (args[var8].length() - var5 + var6_int);
              continue;
            }
            break;
          }
          var6 = new StringBuilder(var4);
          var7 = 0;
          var5Lifetime1 = 0;
          while (true) {
            var8Lifetime1 = param1.indexOf("<%", var5Lifetime1);
            if (var8Lifetime1 < 0) {
              discarded$2 = var6.append(param1.substring(var7));
              stackIn_27_0 = var6.toString();
              return stackIn_27_0;
            }
            stackIn_18_0 = var8Lifetime1 + 2;
            for (var5Lifetime1 = stackIn_18_0; var5Lifetime1 < var3_int; var5Lifetime1++) {
              if (EmailFormatValidator.isAsciiDigit(57, param1.charAt(var5Lifetime1))) {
                continue;
              }
              break;
            }
            var9 = param1.substring(var8Lifetime1 + 2, var5Lifetime1);
            if (!ResizableModalDialog.isSignedDecimalInteger((CharSequence) ((Object) var9), param2 - 30486)) {
              continue;
            }
            if (var5Lifetime1 >= var3_int) {
              continue;
            }
            if (param1.charAt(var5Lifetime1) != 62) {
              continue;
            }
            var5Lifetime1++;
            var10 = AccountNameResponses.parseSignedDecimalInt((byte) 118, (CharSequence) ((Object) var9));
            discarded$0 = var6.append(param1.substring(var7, var8Lifetime1));
            var7 = var5Lifetime1;
            discarded$1 = var6.append(args[var10]);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_30_0 = var3;
          stackIn_30_1 = new StringBuilder().append("jk.O(");
          if (args == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param1 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_Bb = null;
        field_Cb = null;
        if (param0 != -18554) {
          return;
        }
        field_Db = null;
    }

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    final static String formatGameDateAndTime(int param0, int param1) {
        if (param0 <= 110) {
          return (String) null;
        }
        return TextTemplateBinding.formatGameTimestamp((byte) -122, 1, 1, param1);
    }

    static {
        field_Cb = "Priest";
        field_Db = new int[128];
    }
}
