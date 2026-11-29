/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MouseWheelInput {
    static String field_e;
    static volatile int field_c;
    static LoginCredentials field_a;
    static BufferedSocket field_d;
    static char[] field_f;
    static String field_b;

    abstract void detach(java.awt.Component param0, int param1);

    final static boolean pollIncomingGamePacket(int[] param0, int param1) {
        int var5_int = 0;
        int var6 = 0;
        int stackIn_21_0 = 0;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        NameSuggestionAndMenuLayoutState var4_ref_sa = null;
        int var4 = 0;
        NameSuggestionAndMenuLayoutState var5 = null;
        int var7 = 0;
        var7 = SolKnight.field_L ? 1 : 0;
        try {
          if (InheritableWidgetStyle.field_Y != AccountRequestState.field_e) {
            return false;
          }
          if (param1 != 122) {
            return false;
          }
          var2_long = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
          if (0 != MouseAndDialogRasterState.field_i &&
            IntHashTable.field_a < 0) {
            var4_ref_sa = (NameSuggestionAndMenuLayoutState) (SecondaryNodeDequeIterator.field_h.beginBackward((byte) 51));
            if (var4_ref_sa != null &&
              var2_long > var4_ref_sa.field_h) {
              var4_ref_sa.unlink(10);
              AlphaWidgetContainer.field_O = var4_ref_sa.field_k.length;
              AlphaWidgetContainer.field_N.position = 0;
              for (var5_int = 0; var5_int < AlphaWidgetContainer.field_O; var5_int++) {
                AlphaWidgetContainer.field_N.payload[var5_int] = var4_ref_sa.field_k[var5_int];
              }
              FullscreenStatusDialog.field_U = MouseInputHandler.field_b;
              MouseInputHandler.field_b = FullscreenFocusCanvas.field_e;
              FullscreenFocusCanvas.field_e = ComboAndFullscreenStatusState.field_h;
              ComboAndFullscreenStatusState.field_h = var4_ref_sa.field_j;
              return true;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("lf.E(");
          if (param0 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param1).append(')').toString());
        }
        stackIn_21_0 = IntHashTable.field_a;
        try {
          while (true) {
            if (stackIn_21_0 < 0) {
              AlphaWidgetContainer.field_N.position = 0;
              if (!SpriteBackedWidgetStyle.fillIncomingPacketBuffer(114, 1)) {
                return false;
              }
              IntHashTable.field_a = AlphaWidgetContainer.field_N.readCipheredByte(27310);
              AlphaWidgetContainer.field_N.position = 0;
              AlphaWidgetContainer.field_O = param0[IntHashTable.field_a];
            }
            if (!IntrusiveNodeHashTable.readIncomingPacketLength((byte) 127)) {
              return false;
            }
            if (MouseAndDialogRasterState.field_i == 0) {
              FullscreenStatusDialog.field_U = MouseInputHandler.field_b;
              MouseInputHandler.field_b = FullscreenFocusCanvas.field_e;
              FullscreenFocusCanvas.field_e = ComboAndFullscreenStatusState.field_h;
              ComboAndFullscreenStatusState.field_h = IntHashTable.field_a;
              IntHashTable.field_a = -1;
              return true;
            }
            var4 = MouseAndDialogRasterState.field_i;
            if (BufferedCacheFile.field_n != 0.0) {
              var4 = (int)((double)var4 + AppletInputAndLoginRandomState.field_i.nextGaussian() * BufferedCacheFile.field_n);
              if (0 > var4) {
                var4 = 0;
              }
            }
            var5 = new NameSuggestionAndMenuLayoutState(var2_long + (long)var4, IntHashTable.field_a, new byte[AlphaWidgetContainer.field_O]);
            for (var6 = 0; var6 < AlphaWidgetContainer.field_O; var6++) {
              var5.field_k[var6] = AlphaWidgetContainer.field_N.payload[var6];
            }
            SecondaryNodeDequeIterator.field_h.addFirst(var5, -7044);
            IntHashTable.field_a = -1;
            stackIn_21_0 = IntHashTable.field_a;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("lf.E(");
          if (param0 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearInputAndConnectionReferences(int param0) {
        if (param0 != 18609) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          MouseWheelInput.readRememberedLoginMethod((byte) -36, (java.applet.Applet) null);
        }
        field_a = null;
        field_f = null;
        field_e = null;
        field_b = null;
        field_d = null;
    }

    abstract int pollRotation(int param0);

    abstract void attach(java.awt.Component param0, boolean param1);

    final static LoginRetryAndKeyboardState readRememberedLoginMethod(byte param0, java.applet.Applet param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        LoginRetryAndKeyboardState[] var4 = null;
        int var5 = 0;
        LoginRetryAndKeyboardState var6 = null;
        int var7 = 0;
        LoginRetryAndKeyboardState stackIn_4_0 = null;
        LoginRetryAndKeyboardState stackIn_9_0 = null;
        LoginRetryAndKeyboardState stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = SolKnight.field_L ? 1 : 0;
        try {
          var2_int = -56 % ((param0 - 51) / 35);
          var3 = AsyncUrlDownload.getCookieValue("jagex-last-login-method", param1, -32574);
          if (var3 == null) {
            stackIn_4_0 = SolKnight.field_D;
            return stackIn_4_0;
          }
          var4 = AgeValidator.listClientParameterTypes((byte) -30);
          var5 = 0;
          while (true) {
            if (var5 >= var4.length) {
              stackIn_12_0 = SolKnight.field_D;
              return stackIn_12_0;
            }
            var6 = var4[var5];
            if (!var6.matchesLoginMethod(-126, var3)) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_9_0 = var6;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("lf.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
        field_c = 0;
        field_a = null;
        field_f = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
        field_b = "Not yet achieved";
    }
}
