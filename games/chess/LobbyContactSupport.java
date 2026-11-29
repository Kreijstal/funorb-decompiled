/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyContactSupport {
    static SoftwareModelMesh[] field_c;
    static String field_d;
    static String field_a;
    static String field_b;

    final static boolean isAllowedPlayerNameCharacter(int param0, char param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (Character.isISOControl(param1)) {
            return false;
          }
          if (AccountAndClientServiceSupport.isAsciiLetterOrDigit(0, param1)) {
            return true;
          }
          if (param1 != 45 &&
            param1 != 160 &&
            param1 != 32 &&
            param1 != 95) {
            var2_int = -76 % ((75 - param0) / 40);
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "am.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static String readHuffmanCompressedText(PacketBuffer param0, int param1, byte param2) {
        int var3_int = 0;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        String var5 = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var3_int = param0.readUnsignedSmart(111);
            if (param1 < var3_int) {
              var3_int = param1;
            }
            var4 = new byte[var3_int];
            param0.position = param0.position + AccountAndMenuSupport.field_c.decompress((byte) 115, param0.data, var3_int, param0.position, 0, var4);
            var5 = TextDecodingAndLobbyAssets.decodeCp1252String(var4, 0, -161, var3_int);
            if (param2 >= 54) {
              stackIn_8_0 = var5;
              return stackIn_8_0;
            }
            stackIn_6_0 = (String) null;
            return stackIn_6_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            stackIn_10_0 = "Cabbage";
            return stackIn_10_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("am.D(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean isActivePrivateChatRecipient(boolean param0, String param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!SingleChildWidgetContainer.field_L) {
            return false;
          }
          if (param0) {
            field_b = (String) null;
          }
          if (ChatAndSpriteState.field_g == 2 &&
            PasswordLoginCredentials.field_f != null &&
            PasswordLoginCredentials.field_f.equals(DualLinkDeque.normalizeDisplayName((CharSequence) ((Object) param1), -2))) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("am.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final static int positiveRemainder(int param0, int param1, byte param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 >= 0) {
            stackIn_2_0 = -114;
            return stackIn_2_0;
          }
          var3_int = -1 + param1 & param0 >> 31;
          stackIn_4_0 = var3_int + ((param0 >>> 31) + param0) % param1;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var3), "am.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearContactSupportResources(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_d = null;
          field_a = null;
          field_c = null;
          if (param0 < 2) {
            field_c = (SoftwareModelMesh[]) null;
          }
          field_b = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "am.F(" + param0 + ')');
        }
    }

    final static String getCachedAccountIdentifier(byte param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var1_int = -65 % ((8 - param0) / 34);
          if (LobbyWidget.field_J != null) {
            stackIn_4_0 = LobbyWidget.field_J;
            return stackIn_4_0;
          }
          stackIn_2_0 = "";
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "am.C(" + param0 + ')');
        }
    }

    final static void readContactRosterUpdate(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3_int = 0;
        Object var3 = null;
        String var4_ref_String = null;
        int var4 = 0;
        String var5 = null;
        ContactListRow var6 = null;
        String var7 = null;
        ContactListRow var7_ref = null;
        String var8 = null;
        int var9 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        String var5Lifetime1;
        ContactListRow var6Lifetime1;
        var9 = Chess.field_G;
        try {
          var1 = GameConnectionStage.field_h;
          var2 = var1.readUnsignedByte(param0 ^ -22);
          if (param0 != 115) {
            field_a = (String) null;
          }
          if (var2 == 0) {
            if (null == LobbyPlayerRow.field_Ib) {
              LobbyPlayerRow.field_Ib = new SecondaryNodeHashTable(128);
              TextFieldFrameRenderer.field_v = 0;
            }
            stackIn_14_0 = (var1.readUnsignedByte(param0 ^ -40) != 1) ? 0 : 1;
            var3_int = stackIn_14_0;
            var4_ref_String = var1.readString(0);
            if (var3_int != 0) {
              var5 = var1.readString(0);
            }
            if (var3_int == 0 ||
              var9 != 0) {
              var5 = var4_ref_String;
            }
            var6 = PendingLobbyRequest.findIgnoredContactByName(param0 ^ -15069, var4_ref_String);
            var7 = var1.readString(0);
            var8 = DualLinkDeque.normalizeDisplayName((CharSequence) ((Object) var4_ref_String), param0 ^ -115);
            if (var8 == null) {
              var8 = var4_ref_String;
            }
            if (var6 == null) {
              var6 = PendingLobbyRequest.findIgnoredContactByName(-15024, var7);
              if (var6 != null) {
                LobbyPlayerRow.field_Ib.put(true, var6, (long)var8.hashCode());
              }
            }
            if (null == var6) {
              var6 = new ContactListRow();
              LobbyPlayerRow.field_Ib.put(true, var6, (long)var8.hashCode());
              fieldTemp$0 = TextFieldFrameRenderer.field_v;
              TextFieldFrameRenderer.field_v = TextFieldFrameRenderer.field_v + 1;
              var6.field_Ib = fieldTemp$0;
              AudioAndLogoMaterialSupport.field_e.addFirst((IntrusiveNode) (var6), (byte) 127);
            }
            var6.field_Ob = var7;
            var6.field_Kb = var5;
            var6.field_Fb = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              if (LobbyChatMessage.field_g == 1) {
                LobbyChatMessage.field_g = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (LobbyChatMessage.field_g == 2) {
                LobbyChatMessage.field_g = 1;
              }
              return;
            }
            if (var2 != 4) {
              ClientErrorAndIgnoreListSupport.reportClientError((Throwable) null, (byte) -77, "F1: " + DisplayMode.formatIncomingPacketDiagnostic((byte) -128));
              ImageProducerRasterBuffer.closeLobbySocket(65280);
              return;
            }
            LobbyChatMessage.field_g = 1;
            var3 = var1.readString(0);
            ByteStorage.field_a = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(-82);
            AccountNameCheck.unpackChatVisibilityPreferences(2, var4);
            return;
          }
          if (DateInputWidget.field_M == null) {
            DateInputWidget.field_M = new SecondaryNodeHashTable(128);
            HorizontalSpriteSlider.field_w = 0;
          }
          var3Lifetime1 = var1.readString(0);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(param0 ^ 115);
          var5Lifetime1 = var1.readString(param0 - 115);
          var6Lifetime1 = ProxySocketConnector.findFriendByName(-1, var4_ref_StringLifetime1);
          if (null == var6Lifetime1) {
            var6Lifetime1 = ProxySocketConnector.findFriendByName(-1, var5Lifetime1);
            if (null != var6Lifetime1) {
              DateInputWidget.field_M.put(true, var6Lifetime1, (long)DualLinkDeque.normalizeDisplayName((CharSequence) ((Object) var4_ref_StringLifetime1), -2).hashCode());
            }
          }
          if (null == var6Lifetime1) {
            var6Lifetime1 = new ContactListRow();
            DateInputWidget.field_M.put(true, var6Lifetime1, (long)DualLinkDeque.normalizeDisplayName((CharSequence) ((Object) var4_ref_StringLifetime1), -2).hashCode());
            fieldTemp$1 = HorizontalSpriteSlider.field_w;
            HorizontalSpriteSlider.field_w = HorizontalSpriteSlider.field_w + 1;
            var6Lifetime1.field_Ib = fieldTemp$1;
            ContactRosterAndTextSupport.field_e.addFirst((IntrusiveNode) (var6Lifetime1), (byte) 126);
          }
          if (null != var3Lifetime1) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6Lifetime1.field_Lb = (String) (var3Lifetime1);
          var6Lifetime1.field_Fb = var4_ref_StringLifetime1;
          var6Lifetime1.field_Ob = var5Lifetime1;
          var6Lifetime1.unlink(-2193);
          var7_ref = (ContactListRow) (ContactRosterAndTextSupport.field_e.beginBackward(-18110));
          while (var7_ref != null) {
            if (LobbyScrollbar.contactSortsAfter((byte) -15, var6Lifetime1, var7_ref)) {
              var7_ref = (ContactListRow) (ContactRosterAndTextSupport.field_e.nextBackward((byte) -105));
              if (var9 == 0) {
                continue;
              }
            }
            break;
          }
          if (null == var7_ref) {
            ContactRosterAndTextSupport.field_e.addFirst((IntrusiveNode) (var6Lifetime1), (byte) -102);
            if (var9 == 0) {
              return;
            }
          }
          LobbyCheckbox.insertNodeBefore(var6Lifetime1, var7_ref, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1_ref), "am.G(" + param0 + ')');
        }
    }

    static {
        field_a = "Names cannot start or end with space or underscore";
        field_b = "Kick <%0> from this game";
    }
}
