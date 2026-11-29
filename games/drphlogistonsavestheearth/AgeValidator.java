/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AgeValidator extends TextFieldValidator {
    static boolean[] field_p;
    static IntrusiveDeque field_t;
    static int[] field_s;
    static String field_r;
    static IndexedSprite[] field_q;

    final String getValidationMessage(byte param0, String param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        Object stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.getValidationStatus(8192, param1) == LoginCredentials.field_b) {
            stackIn_2_0 = ContentTransitionDialog.field_kb;
            return stackIn_2_0;
          }
          if (param0 > 47) {
            return null;
          }
          field_t = (IntrusiveDeque) null;
          stackIn_6_0 = null;
          return (String) (stackIn_6_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("g.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static boolean containsPointInRectangle(int param0, byte param1, int param2, int param3, int param4, int param5, int param6) {
        boolean stackIn_8_0 = false;
        if (param1 > -32) {
          field_t = (IntrusiveDeque) null;
        }
        stackIn_8_0 = (param4 <= param6) && (param0 + param4 > param6) && (param5 >= param3) && (param3 + param2 > param5);
        return stackIn_8_0;
    }

    final static void updateTooltipState(String param0, int param1) {
        int stackIn_18_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (ClientException.field_c == -1 &&
            Bzip2State.field_B == -1) {
            Bzip2State.field_B = ClientPreferencesSupport.field_g;
            ClientException.field_c = ParticleTrail.field_c;
          }
          boolean decompiledFrameRemainder0 = true;
          EmailLoginCredentials.field_l = EmailLoginCredentials.field_l + 1;
          if (param0 != null) {
            decompiledFrameRemainder0 = !(param0.equals(TextButtonPainter.field_C));
          } else {
            decompiledFrameRemainder0 = (TextButtonPainter.field_C == null);
          }
          if (decompiledFrameRemainder0) {
            if (!TextLayout.field_c) {
              if (EmailLoginCredentials.field_l >= BufferedSocket.field_c) {
                stackIn_18_0 = (AchievementSubmission.field_j + BufferedSocket.field_c > EmailLoginCredentials.field_l) ? 1 : 0;
              } else {
                stackIn_18_0 = 0;
              }
            } else {
              stackIn_18_0 = 0;
            }
            boolean decompiledFrameRemainder1 = true;
            var2_int = stackIn_18_0;
            if (param0 != null) {
              if (TextLayout.field_c) {
                EmailLoginCredentials.field_l = BufferedSocket.field_c;
                decompiledFrameRemainder1 = false;
              }
              else {
                if (var2_int != 0) {
                  EmailLoginCredentials.field_l = BufferedSocket.field_c;
                  decompiledFrameRemainder1 = false;
                }
              }
            }
            if (decompiledFrameRemainder1) {
              EmailLoginCredentials.field_l = 0;
            }
            GuestSessionSupport.field_e = ClientException.field_c;
            DraggableWidgetContainer.field_Q = Bzip2State.field_B;
            if (param0 != null) {
              TextLayout.field_c = false;
            } else {
              if (var2_int != 0) {
                TextLayout.field_c = true;
              }
            }
          }
          TextButtonPainter.field_C = param0;
          if (param1 != 0) {
            return;
          }
          if (!TextLayout.field_c &&
            EmailLoginCredentials.field_l < BufferedSocket.field_c &&
            ArchiveSourceManager.field_o) {
            GuestSessionSupport.field_e = ClientException.field_c;
            DraggableWidgetContainer.field_Q = Bzip2State.field_B;
            EmailLoginCredentials.field_l = 0;
          }
          ClientException.field_c = -1;
          if (TextLayout.field_c &&
            EmailLoginCredentials.field_l == DialogTransitionPhase.field_d) {
            EmailLoginCredentials.field_l = 0;
            TextLayout.field_c = false;
          }
          Bzip2State.field_B = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("g.E(");
          if (param0 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean hasUniformCharacters(byte param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var2_int = param1.charAt(0);
          for (var3 = 1; var3 < param1.length(); var3++) {
            if (param1.charAt(var3) != var2_int) {
              return false;
            }
          }
          if (param0 > 94) {
            return true;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("g.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final TextValidationStatus getValidationStatus(int param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        CharSequence var4 = null;
        CharSequence var5 = null;
        TextValidationStatus stackIn_2_0 = null;
        TextValidationStatus stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = (CharSequence) ((Object) param1);
          if (!ContentTransitionDialog.isDecimalInteger(var4, param0 - 640)) {
            stackIn_2_0 = LoginCredentials.field_b;
            return stackIn_2_0;
          }
          if (param0 != 8192) {
            field_s = (int[]) null;
          }
          var5 = (CharSequence) ((Object) param1);
          var3_int = ActCompletionArtwork.parseDecimalInteger(10, var5);
          if (var3_int > 0 &&
            var3_int <= 130) {
            return ArchiveContainerDecoder.field_e;
          }
          stackIn_9_0 = LoginCredentials.field_b;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("g.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          AgeValidator.containsPointInRectangle(-14, (byte) -108, 98, -109, -122, -119, -13);
        }
        field_p = null;
        field_q = null;
        field_s = null;
        field_r = null;
        field_t = null;
    }

    AgeValidator(EditableTextField param0) {
        super(param0);
    }

    static {
        field_p = new boolean[64];
        field_s = new int[]{64, 64, 64, 64, 64, 64, 64, 64, 64, 64, 64, 64, 128, 64, 64, 64, 64, 64, 64, 16, 10, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 64, 64, 64, 64, 0, 128, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 64, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16, 10, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16};
        field_t = new IntrusiveDeque();
    }
}
