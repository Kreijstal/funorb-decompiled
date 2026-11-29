/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    static int field_o;
    static String[] field_p;
    static SpriteStateButton field_n;
    static boolean field_l;
    static long field_m;

    public static void clearEmailValidatorSupportReferences(int param0) {
        if (param0 != -19374) {
          ResourceArchive var2 = (ResourceArchive) null;
          EmailFormatValidator.decodeSpriteSheetFromArchive(-38, -11, (ResourceArchive) null, (byte) -109);
        }
        field_p = null;
        field_n = null;
    }

    final static void initializeLoginLobbyTabs(byte param0) {
        int var1 = -45 % ((param0 + 50) / 58);
        PendingProgressSubmission.field_q = new LobbyWidget(0L, (LobbyWidget) null);
        if (AccountSessionState.field_c) {
          PendingProgressSubmission.field_q.addChildWidget((byte) 127, SoundCache.field_h);
        }
        PendingProgressSubmission.field_q.addChildWidget((byte) 124, ArrayWidgetContainer.field_G);
        LoginPanel.field_W = new LobbyTabLayout(DirectByteStorage.field_c, PendingProgressSubmission.field_q);
        ByteArrayPoolSupport.field_d = new LobbyWidget(0L, (LobbyWidget) null);
        ByteArrayPoolSupport.field_d.addChildWidget((byte) 124, LoginPanel.field_W.field_a);
        ByteArrayPoolSupport.field_d.addChildWidget((byte) 123, LobbyTableRow.field_cc);
        DialogMessagePane.layoutLoginInterface((byte) -128);
    }

    final static byte[] copyBytes(int param0, byte[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        ResourceArchive var4 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param1.length;
          var3 = new byte[var2_int];
          if (param0 >= -12) {
            var4 = (ResourceArchive) null;
            EmailFormatValidator.decodeSpriteSheetFromArchive(93, 27, (ResourceArchive) null, (byte) 6);
          }
          ArrayBlockSupport.copyByteRange(param1, 0, var3, 0, var2_int);
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("tj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final String getValidationMessage(String param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_4_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -9316) {
            field_o = 22;
          }
          if (this.getValidationStatus((byte) -121, param0) != AsyncUrlDownload.field_b) {
            stackIn_6_0 = LobbyAndLogoSupport.field_c;
            return stackIn_6_0;
          }
          stackIn_4_0 = LobbyMenuAndPiecePreviewResources.field_c;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("tj.D(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean canDrawClientSurface(int param0) {
        if (param0 < 53) {
          int[] var2 = (int[]) null;
          EmailFormatValidator.pollIncomingGamePacket((byte) -38, (int[]) null);
        }
        return null == StripedProgressWidget.field_R ? TextFieldFrameRenderer.field_x : true;
    }

    final static boolean decodeSpriteSheetFromArchive(int param0, int param1, ResourceArchive param2, byte param3) {
        byte[] var4 = null;
        RuntimeException var4_ref = null;
        int[] var5 = null;
        byte[] var6 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 83) {
            var5 = (int[]) null;
            EmailFormatValidator.pollIncomingGamePacket((byte) -103, (int[]) null);
          }
          var6 = param2.getFile(param0, param1, param3 + 5764);
          var4 = var6;
          if (var6 == null) {
            return false;
          }
          SpriteDecodeAndDisplaySupport.decodeIndexedSpriteSheet(122, var6);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_10_0 = var4_ref;
          stackIn_10_1 = new StringBuilder().append("tj.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean pollIncomingGamePacket(byte param0, int[] param1) {
        int var5_int = 0;
        int var6 = 0;
        int stackIn_20_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedGamePacket var4_ref_tf = null;
        int var4 = 0;
        DelayedGamePacket var5 = null;
        int var7 = 0;
        var7 = Chess.field_G;
        try {
          if (NodeHashTableIterator.field_e != ConnectionStageAndAccountUiSupport.field_f) {
            return false;
          }
          if (param0 != 103) {
            return true;
          }
          var2_long = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
          if (0 != FaceNormal.field_d &&
            0 > CachedArchiveSource.field_p) {
            var4_ref_tf = (DelayedGamePacket) (SingleChildWidgetContainer.field_I.beginBackward(-18110));
            if (var4_ref_tf != null &&
              var4_ref_tf.field_m < var2_long) {
              var4_ref_tf.unlink(-2193);
              StandardContentDialog.field_sb = var4_ref_tf.field_j.length;
              GameConnectionStage.field_h.position = 0;
              for (var5_int = 0; var5_int < StandardContentDialog.field_sb; var5_int++) {
                GameConnectionStage.field_h.data[var5_int] = var4_ref_tf.field_j[var5_int];
              }
              AlphaWidgetContainer.field_T = TextFieldFrameRenderer.field_u;
              TextFieldFrameRenderer.field_u = PendingLobbyRequest.field_o;
              PendingLobbyRequest.field_o = HorizontalSpriteSlider.field_B;
              HorizontalSpriteSlider.field_B = var4_ref_tf.field_n;
              return true;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("tj.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(')').toString());
        }
        stackIn_20_0 = CachedArchiveSource.field_p;
        try {
          while (true) {
            if (stackIn_20_0 < 0) {
              GameConnectionStage.field_h.position = 0;
              if (!GameConnectionStage.readIncomingBytes(param0 - 222, 1)) {
                return false;
              }
              CachedArchiveSource.field_p = GameConnectionStage.field_h.readCipheredByte(param0 ^ -31);
              GameConnectionStage.field_h.position = 0;
              StandardContentDialog.field_sb = param1[CachedArchiveSource.field_p];
            }
            if (!AccountReplyFraming.pollLengthPrefixedAccountReply(false)) {
              return false;
            }
            if (FaceNormal.field_d == 0) {
              AlphaWidgetContainer.field_T = TextFieldFrameRenderer.field_u;
              TextFieldFrameRenderer.field_u = PendingLobbyRequest.field_o;
              PendingLobbyRequest.field_o = HorizontalSpriteSlider.field_B;
              HorizontalSpriteSlider.field_B = CachedArchiveSource.field_p;
              CachedArchiveSource.field_p = -1;
              return true;
            }
            var4 = FaceNormal.field_d;
            if (0.0 != MouseInputHandler.field_b) {
              var4 = (int)((double)var4 + EncodedNameLoginCredentials.field_d.nextGaussian() * MouseInputHandler.field_b);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedGamePacket((long)var4 + var2_long, CachedArchiveSource.field_p, new byte[StandardContentDialog.field_sb]);
            for (var6 = 0; var6 < StandardContentDialog.field_sb; var6++) {
              var5.field_j[var6] = GameConnectionStage.field_h.data[var6];
            }
            SingleChildWidgetContainer.field_I.addFirst((IntrusiveNode) (var5), (byte) -122);
            CachedArchiveSource.field_p = -1;
            stackIn_20_0 = CachedArchiveSource.field_p;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("tj.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(')').toString());
        }
    }

    final FieldValidationResult getValidationStatus(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        FieldValidationResult stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_3_0 = (null != ProxySocketConnector.validateEmailAddress(param1, 19525)) ? 0 : 1;
          var3_int = stackIn_3_0;
          var4 = 63 / ((param0 + 49) / 62);
          if (var3_int != 0) {
            return ProxyAuthenticationRequiredException.field_a;
          }
          stackIn_6_0 = AsyncUrlDownload.field_b;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("tj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    static {
        field_l = true;
    }
}
