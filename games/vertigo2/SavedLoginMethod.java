/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedLoginMethod {
    private String field_a;
    static String field_b;
    static volatile boolean field_f;
    static String field_e;
    static byte[][] field_c;
    static String field_d;

    final static Sprite createFirstDecodedRgbSprite(byte param0) {
        int var5_int = 0;
        int var6 = Vertigo2.field_L ? 1 : 0;
        int var1 = 110 / ((param0 - 43) / 32);
        int var2 = SpriteWidthsAndLobbySetup.field_c[0] * CampaignScoreSubmission.field_w[0];
        byte[] var3 = SlopeMagnitudeTextureFilter.field_y[0];
        int[] var4 = new int[var2];
        for (var5_int = 0; var5_int < var2; var5_int++) {
          var4[var5_int] = ChatHistoryAndClientUi.field_c[PlayerContextMenu.bitwiseAnd(255, (int) var3[var5_int])];
        }
        Sprite var5 = new Sprite(BirthDateChatEnableForm.field_M, DisplayNameSuggestionSupport.field_c, LobbyLayoutAndPacketState.field_a[0], SpriteOffsetsAndLobbyNotice.field_a[0], SpriteWidthsAndLobbySetup.field_c[0], CampaignScoreSubmission.field_w[0], var4);
        FixedCapacityNodeCache.clearDecodedSpriteScratch((byte) 17);
        return var5;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        field_e = null;
        int var1 = 61 / ((param0 - 81) / 32);
        field_c = (byte[][]) null;
    }

    final void rememberLoginMethod(java.applet.Applet param0, byte param1) {
        try {
          int var3_int = 121 / ((-13 - param1) / 47);
          MusicPatchEnvelope.writeAppletCookie(-11, 31536000L, param0, this.field_a, "jagex-last-login-method");
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ej.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    SavedLoginMethod(String param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ej.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean matchesLoginMethod(int param0, String param1) {
        RuntimeException var3 = null;
        String var4 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 31588) {
            var4 = (String) null;
            this.matchesLoginMethod(-78, (String) null);
          }
          stackIn_3_0 = this.field_a.equals(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ej.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static String formatProgressCount(byte param0, int param1, int param2) {
        if (param0 <= 101) {
          field_b = (String) null;
        }
        return Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(param1), Integer.toString(param2)}, ConstantMonochromeTextureFilter.field_z, -116);
    }

    static {
        field_b = "No highscores";
        field_f = false;
        field_e = "Rating";
        field_d = "Rated game";
    }
}
