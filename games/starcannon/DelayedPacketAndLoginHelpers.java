/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedPacketAndLoginHelpers {
    static String field_a;

    final static boolean pollIncomingGamePacket(int[] param0, byte param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedIncomingPacket var4_ref_q = null;
        int var4 = 0;
        DelayedIncomingPacket var5 = null;
        int var7 = 0;
        var7 = StarCannon.field_A;
        try {
          if (IncomingChatAndAccountDialog.field_a != BossMusicAndConnectionState.field_c) {
            return false;
          }
          var2_long = ClientClockAndFramePresentation.correctedCurrentTimeMillis(param1 + 198);
          if (MenuScreen.field_h != 0 &&
            0 > CachedArchiveSource.field_C) {
            var4_ref_q = (DelayedIncomingPacket) (ProxyAuthenticationRequiredException.field_e.beginForward(-3905));
            if (var4_ref_q != null &&
              var2_long > var4_ref_q.field_g) {
              var4_ref_q.unlink(4);
              SpriteBackedWidgetStyle.field_g = var4_ref_q.field_k.length;
              RichTextLayout.field_p.position = 0;
              for (var5_int = 0; var5_int < SpriteBackedWidgetStyle.field_g; var5_int++) {
                RichTextLayout.field_p.payload[var5_int] = var4_ref_q.field_k[var5_int];
              }
              GameTitleAndFullscreenText.field_i = LoginCredentials.field_a;
              LoginCredentials.field_a = SecondaryNodeDeque.field_d;
              SecondaryNodeDeque.field_d = SocketArchiveNetworkClient.field_t;
              SocketArchiveNetworkClient.field_t = var4_ref_q.field_f;
              return true;
            }
          }
          if (param1 != -99) {
            field_a = (String) null;
          }
          while (true) {
            if (CachedArchiveSource.field_C < 0) {
              RichTextLayout.field_p.position = 0;
              if (!NetworkGameClient.pollIncomingPacketBytes(125, 1)) {
                return false;
              }
              CachedArchiveSource.field_C = RichTextLayout.field_p.readCipheredByte(255);
              RichTextLayout.field_p.position = 0;
              SpriteBackedWidgetStyle.field_g = param0[CachedArchiveSource.field_C];
            }
            if (!Bzip2State.pollLengthPrefixedPacket(false)) {
              return false;
            }
            if (MenuScreen.field_h == 0) {
              GameTitleAndFullscreenText.field_i = LoginCredentials.field_a;
              LoginCredentials.field_a = SecondaryNodeDeque.field_d;
              SecondaryNodeDeque.field_d = SocketArchiveNetworkClient.field_t;
              SocketArchiveNetworkClient.field_t = CachedArchiveSource.field_C;
              CachedArchiveSource.field_C = -1;
              return true;
            }
            var4 = MenuScreen.field_h;
            if (DialogFrameAndLogoTiming.field_b != 0.0) {
              var4 = (int)((double)var4 + AgeValidator.field_l.nextGaussian() * DialogFrameAndLogoTiming.field_b);
              if (0 > var4) {
                var4 = 0;
              }
            }
            var5 = new DelayedIncomingPacket(var2_long + (long)var4, CachedArchiveSource.field_C, new byte[SpriteBackedWidgetStyle.field_g]);
            for (var6 = 0; var6 < SpriteBackedWidgetStyle.field_g; var6++) {
              var5.field_k[var6] = RichTextLayout.field_p.payload[var6];
            }
            ProxyAuthenticationRequiredException.field_e.addLast(80, var5);
            CachedArchiveSource.field_C = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_40_0 = var2;
          stackIn_40_1 = new StringBuilder().append("ll.C(");
          if (param0 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(',').append(param1).append(')').toString());
        }
    }

    final static java.applet.Applet getActiveApplet(int param0) {
        if (SolidSpriteFactoryAndAppletState.field_f != null) {
          return SolidSpriteFactoryAndAppletState.field_f;
        }
        if (param0 < 67) {
          DelayedPacketAndLoginHelpers.getActiveApplet(8);
        }
        return (java.applet.Applet) ((Object) AppletWindowAndBenefitsState.field_b);
    }

    final static LoginCredentials createLoginCredentialsFromText(boolean param0, byte param1, String param2, String param3) {
        long var4_long = 0L;
        RuntimeException var4 = null;
        Object var6 = null;
        CharSequence var7 = null;
        LoginCredentials stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_long = 0L;
          if (param1 != -49) {
            field_a = (String) null;
          }
          var6 = null;
          if (-1 == param2.indexOf('@')) {
            var7 = (CharSequence) ((Object) param2);
            var4_long = ArchiveRequest.encodeBase37AccountName(var7, (byte) -83);
          } else {
            var6 = param2;
          }
          stackIn_6_0 = ArchiveRequest.createLoginCredentials(param3, -66, var4_long, (String) (var6), param0);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("ll.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -1) {
          field_a = (String) null;
        }
    }

    static {
        field_a = "Name is available";
    }
}
