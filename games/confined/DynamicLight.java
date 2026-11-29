/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DynamicLight extends IntrusiveNode {
    TunnelEntity field_r;
    boolean field_w;
    static String[] field_s;
    static int field_q;
    double field_u;
    double field_p;
    double field_m;
    double field_t;
    double field_o;
    double field_v;
    double field_n;
    double field_x;

    final static int pollLoginExchange(boolean param0, boolean param1, String param2, int param3, String param4, byte param5) {
        try {
          int stackIn_6_0 = 0;
          int stackIn_34_0 = 0;
          boolean stackIn_45_0 = false;
          boolean stackIn_48_0 = false;
          int stackIn_76_0 = 0;
          int stackIn_82_0 = 0;
          int stackIn_87_0 = 0;
          int stackIn_95_0 = 0;
          int stackIn_98_0 = 0;
          RuntimeException stackIn_101_0 = null;
          StringBuilder stackIn_101_1 = null;
          String stackIn_102_2 = null;
          StringBuilder stackIn_104_1 = null;
          String stackIn_105_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          String var10 = null;
          CharSequence var11 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = Confined.field_J ? 1 : 0;
          try {
            if (param5 > -68) {
              field_s = (String[]) null;
            }
            if (null == ParticleCloud.field_G &&
              !ShockwaveBlast.pollAccountConnection(param0, (byte) 17)) {
              stackIn_6_0 = -1;
              return stackIn_6_0;
            }
            if (LoginPacketMethod.field_g == AccountConnectionState.field_d) {
              if (param0) {
                var10 = (String) null;
                PacketBuffer.field_o = LoginFactoryAndRuntimeSupport.createLoginCredentials(-26547, DequeCursor.field_d, false, (String) null, param2);
              } else {
                PacketBuffer.field_o = ModalDialogHost.createLoginCredentialsFromText(12831, param4, param2, false);
              }
              CursorNodeHashTable.field_a.position = 0;
              CursorNodeHashTable.field_a.writeByte(93, 14);
              CursorNodeHashTable.field_a.writeByte(90, PacketBuffer.field_o.getLoginMethod((byte) -42).field_c);
              PacketAndAccountNameSupport.flushOutgoingPackets(-1, 111);
              AccountConnectionState.field_d = ModalDialog.field_U;
            }
            if (AccountConnectionState.field_d == ModalDialog.field_U &&
              ProgressDialog.pollIncomingBytes(1, (byte) 118)) {
              var6_int = QuickChatParameterType.field_c.readUnsignedByte(32);
              if (var6_int == 0) {
                AccountConnectionState.field_d = PacketAndAccountNameSupport.field_a;
              } else {
                AccountConnectionState.field_d = DequeWidgetContainer.field_J;
                Confined.field_F = var6_int;
                EncodedNameLoginCredentials.field_i = -1;
              }
              QuickChatParameterType.field_c.position = 0;
            }
            if (AccountConnectionState.field_d == PacketAndAccountNameSupport.field_a &&
              ProgressDialog.pollIncomingBytes(8, (byte) -120)) {
              HudAndOverlayLayoutResources.field_b = QuickChatParameterType.field_c.readLong((byte) -68);
              QuickChatParameterType.field_c.position = 0;
              InterfaceTextAndLoadingSupport.writeLoginPacket(param3, PacketBuffer.field_o, param0, 25444, param1);
              AccountConnectionState.field_d = ValidationStatusWidget.field_ab;
            }
            boolean decompiledFrameRemainder0 = true;
            if (AccountConnectionState.field_d == ValidationStatusWidget.field_ab &&
              ProgressDialog.pollIncomingBytes(1, (byte) 8)) {
              var6_intLifetime1 = QuickChatParameterType.field_c.readUnsignedByte(32);
              WeightedObjectCache.field_e = null;
              QuickChatParameterType.field_c.position = 0;
              Confined.field_F = var6_intLifetime1;
              if (var6_intLifetime1 != 0 &&
                var6_intLifetime1 != 1) {
                if (var6_intLifetime1 != 8) {
                  AccountConnectionState.field_d = DequeWidgetContainer.field_J;
                  EncodedNameLoginCredentials.field_i = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  ProjectedBeam.closeAccountConnection(109);
                  SkeletalAnimationFrameSet.field_y = false;
                  stackIn_34_0 = var6_intLifetime1;
                  return stackIn_34_0;
                }
              }
              if (decompiledFrameRemainder0) {
                AccountConnectionState.field_d = BoundedRandomAccessFile.field_a;
                EncodedNameLoginCredentials.field_i = -1;
              }
            }
            if (BoundedRandomAccessFile.field_a == AccountConnectionState.field_d &&
              PacketAndLoadingSupport.pollLengthPrefixedAccountPacket(-72)) {
              DequeCursor.field_d = QuickChatParameterType.field_c.readLong((byte) -68);
              QuickChatParameterType.field_c.readUnsignedByte(32);
              QuickChatParameterType.field_c.readUnsignedByte(32);
              SkeletalAnimationFrameSet.field_x = QuickChatParameterType.field_c.readUnsignedShort((byte) 25);
              var6 = QuickChatParameterType.field_c.readNullableString((byte) 102);
              var7 = QuickChatParameterType.field_c.readUnsignedByte(32);
              if (0 != (var7 & 1)) {
                GrowableIntArray.readInstallationIdBytes(1607962024);
              }
              if (!param0) {
                stackIn_45_0 = (0 != (var7 & 8));
                Quaternion.field_i = stackIn_45_0;
                stackIn_48_0 = (0 != (4 & var7));
                EditableTextField.field_W = stackIn_48_0;
                if (!Quaternion.field_i) {
                }
              }
              if (RichTextWidget.field_W) {
                QuickChatParameterType.field_c.readUnsignedByte(32);
                QuickChatParameterType.field_c.readUnsignedByte(32);
                QuickChatParameterType.field_c.readInt((byte) 51);
                AccountNameDecodingSupport.field_b = QuickChatParameterType.field_c.readUnsignedShort((byte) 25);
                ExplosionEffect.field_F = new byte[AccountNameDecodingSupport.field_b];
                for (var8 = 0; var8 < AccountNameDecodingSupport.field_b; var8++) {
                  ExplosionEffect.field_F[var8] = QuickChatParameterType.field_c.readByte(true);
                }
              }
              ConfirmedEmailAvailabilityValidator.field_m = QuickChatParameterType.field_c.readString(true);
              var11 = (CharSequence) ((Object) ConfirmedEmailAvailabilityValidator.field_m);
              ProjectedBeam.field_J = AccountNameAndChatSupport.normalizeAccountName(0, var11);
              field_q = QuickChatParameterType.field_c.readUnsignedByte(32);
              AccountConnectionState.field_d = SecondaryNodeDeque.field_f;
              if (PacketBuffer.field_o.getLoginMethod((byte) -113) != IntrusiveNodeHashTable.field_a) {
                if (PacketBuffer.field_o.getLoginMethod((byte) 126) == DefaultTextWidgetRenderer.field_e) {
                  CachedArchiveSource.field_n.rememberLoginMethod(EmailLoginCredentials.getActiveApplet(false), (byte) 49);
                }
              } else {
                RegistrationAgreementPane.field_T.rememberLoginMethod(EmailLoginCredentials.getActiveApplet(false), (byte) 49);
              }
              SkeletalAnimationFrameSet.field_y = false;
              if (var6 != null) {
                ConfirmedEmailAvailabilityValidator.writeAppletSettingsCookie(var6, EmailLoginCredentials.getActiveApplet(false), -1);
              }
              if (SkeletalAnimationFrameSet.field_x <= 0 &&
                !EditableTextField.field_W) {
                try {
                  JavaScriptBridge.callWithoutArguments(93, "unzap", EmailLoginCredentials.getActiveApplet(false));
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments((byte) 53, "zap", EmailLoginCredentials.getActiveApplet(false), new Object[]{AccountNameDecodingSupport.decodeBase37DisplayName(DequeCursor.field_d, (byte) 62)});
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (SkeletalAnimationFrameSet.field_x > 0) {
                ArchiveLoadingStateAndAssets.field_d = true;
              }
              CursorNodeHashTable.field_a.setCipherSeed(HighscoreGroup.field_c, -55);
              for (var8Lifetime1 = 0; 4 > var8Lifetime1; var8Lifetime1++) {
                HighscoreGroup.field_c[var8Lifetime1] = HighscoreGroup.field_c[var8Lifetime1] + 50;
              }
              QuickChatParameterType.field_c.setCipherSeed(HighscoreGroup.field_c, -121);
              stackIn_76_0 = Confined.field_F;
              return stackIn_76_0;
            }
            if (DequeWidgetContainer.field_J == AccountConnectionState.field_d &&
              PacketAndLoadingSupport.pollLengthPrefixedAccountPacket(-93)) {
              ProjectedBeam.closeAccountConnection(113);
              if (Confined.field_F == 7 &&
                !SkeletalAnimationFrameSet.field_y) {
                SkeletalAnimationFrameSet.field_y = true;
                stackIn_82_0 = -1;
                return stackIn_82_0;
              }
              if (7 == Confined.field_F) {
                Confined.field_F = 3;
              }
              PasswordValidator.field_k = QuickChatParameterType.field_c.readString(true);
              SkeletalAnimationFrameSet.field_y = false;
              stackIn_87_0 = Confined.field_F;
              return stackIn_87_0;
            }
            if (ParticleCloud.field_G == null) {
              if (SkeletalAnimationFrameSet.field_y) {
                if (30000L < LabeledWidgetContainer.getAccountRequestElapsedMillis(124)) {
                  PasswordValidator.field_k = HomingProjectile.field_S;
                } else {
                  PasswordValidator.field_k = ExplosionEffect.field_G;
                }
                SkeletalAnimationFrameSet.field_y = false;
                stackIn_95_0 = 3;
                return stackIn_95_0;
              }
              var6_intLifetime2 = WeightedCacheEntry.field_s;
              WeightedCacheEntry.field_s = OverlayStateSupport.field_b;
              OverlayStateSupport.field_b = var6_intLifetime2;
              SkeletalAnimationFrameSet.field_y = true;
            }
            stackIn_98_0 = -1;
            return stackIn_98_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_101_0 = var6_ref;
            stackIn_101_1 = new StringBuilder().append("oi.B(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_102_2 = "null";
            } else {
              stackIn_102_2 = "{...}";
            }
            stackIn_104_1 = ((StringBuilder) (Object) stackIn_101_1).append(stackIn_102_2).append(',').append(param3).append(',');
            if (param4 == null) {
              stackIn_105_2 = "null";
            } else {
              stackIn_105_2 = "{...}";
            }
            throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_101_0), ((StringBuilder) (Object) stackIn_104_1).append(stackIn_105_2).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_s = null;
        if (param0) {
          DynamicLight.clearStaticReferences(true);
        }
    }

    DynamicLight(TunnelEntity param0) {
        try {
          this.field_r = param0;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "oi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_s = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    }
}
