/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SaveChangesDialog extends DungeonModalDialog {
    private String field_r;
    static RgbSprite field_x;
    static RaiderTypeImageButton[] field_y;
    private MultiStateSpriteButton field_o;
    static String field_v;
    private MultiStateSpriteButton field_s;
    static String field_p;
    static VolumeAdjustedMusicTrack field_w;
    boolean field_u;
    static RgbSprite field_n;
    private String field_t;
    static String field_m;
    static String field_q;

    final void processDialogPointerInput(boolean param0) {
        boolean stackIn_7_1 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          super.processDialogPointerInput(param0);
          if (DefaultTextWidgetRenderer.field_s != null) {
            stackIn_7_1 = (DefaultTextWidgetRenderer.field_s == this.field_o);
            this.field_u = stackIn_7_1;
            this.field_d = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "lf.A(" + param0 + ')');
        }
    }

    public static void clearSocialListStatics(int param0) {
        try {
          field_w = null;
          int var1_int = 36 / ((-82 - param0) / 35);
          field_v = null;
          field_p = null;
          field_q = null;
          field_y = null;
          field_m = null;
          field_n = null;
          field_x = null;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "lf.C(" + param0 + ')');
        }
    }

    SaveChangesDialog(String param0, String param1) {
        this(param0, param1, 300);
    }

    final void drawDialog(int param0) {
        int var3 = 0;
        int var4 = 0;
        try {
          int var2_int = -31 / ((param0 - 41) / 63);
          super.drawDialog(-91);
          var3 = this.field_k + (this.field_a >> 1);
          var4 = this.field_j + 10;
          IntrusiveNode.field_c.drawCentred(this.field_t, var3, IntrusiveNode.field_c.field_H + var4, 16777215, -1);
          var4 = var4 + IntrusiveNode.field_c.field_H;
          ChatMessage.field_b.drawParagraph(this.field_r, 20 + this.field_k, var4, this.field_a - 40, -(ClientSocialListSupport.field_i.field_v * 2) + (-24 - var4) + (this.field_i + this.field_j), 16777215, -1, 1, 1, ChatMessage.field_b.field_H);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "lf.F(" + param0 + ')');
        }
    }

    private SaveChangesDialog(String param0, String param1, int param2) {
        RuntimeException runtimeException = null;
        int var4_int = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_t = param0;
          this.field_r = param1;
          var4_int = 88 - (-(2 * ClientSocialListSupport.field_i.field_v) - MenuTextAndBackdropSupport.countWrappedTextLines(this.field_r, -1, new int[]{300}, ChatMessage.field_b) * ChatMessage.field_b.field_H);
          this.centerDialogInGameArea(param2, 0, var4_int);
          this.field_d = false;
          this.field_o = ValidationStatusWidget.createLabeledMenuButton(this.field_k + (-ClientSocialListSupport.field_i.field_y + this.field_a >> 1), this.field_i + (this.field_j - 24 - ClientSocialListSupport.field_i.field_v * 2), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -81, ClientSoundAndTextSupport.field_e);
          this.field_s = ValidationStatusWidget.createLabeledMenuButton(this.field_k + (-ClientSocialListSupport.field_i.field_y + this.field_a >> 1), -16 + this.field_j - (-this.field_i + ClientSocialListSupport.field_i.field_v), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -111, SocketConnector.field_d);
          this.field_f.addFirst(this.field_o, false);
          this.field_f.addFirst(this.field_s, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("lf.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void handleContactListUpdate(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_11_0 = 0;
        boolean stackIn_57_0 = false;
        int stackIn_67_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_56_0;
        CipherPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3_int = 0;
        Object var3 = null;
        String var4_ref_String = null;
        int var4 = 0;
        SocialContactNode var5 = null;
        String var5_ref = null;
        String var6 = null;
        SocialContactNode var6_ref = null;
        String var7 = null;
        SocialContactNode var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = DungeonAssault.field_K;
        try {
          var1 = IntHashTable.field_c;
          var2 = var1.readUnsignedByte(true);
          if (var2 == 0) {
            if (null == ClientWidgetTheme.field_p) {
              ClientWidgetTheme.field_p = new DualLinkHashTable(128);
              ClientShutdownSupport.field_e = 0;
            }
            stackIn_11_0 = (var1.readUnsignedByte(true) != 1) ? 0 : 1;
            var3_int = stackIn_11_0;
            var4_ref_String = var1.readString(-119);
            if (var3_int != 0) {
              var1.readString(-103);
            }
            var5 = ScreenWipeTransition.findSocialContactByName(var4_ref_String, 49);
            var6 = var1.readString(-99);
            var7 = ClientSocialListSupport.normalizeDisplayName((byte) 59, (CharSequence) ((Object) var4_ref_String));
            if (var7 == null) {
              var7 = var4_ref_String;
            }
            if (var5 == null) {
              var5 = ScreenWipeTransition.findSocialContactByName(var6, 116);
              if (var5 != null) {
                ClientWidgetTheme.field_p.put(var5, (long)var7.hashCode(), -106);
              }
            }
            if (var5 == null) {
              var5 = new SocialContactNode();
              ClientWidgetTheme.field_p.put(var5, (long)var7.hashCode(), param0 ^ -59);
              fieldTemp$0 = ClientShutdownSupport.field_e;
              ClientShutdownSupport.field_e = ClientShutdownSupport.field_e + 1;
              var5.field_Ib = fieldTemp$0;
              TextTemplateVariables.field_b.addFirst(var5, false);
            }
            var5.field_Hb = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (param0 != 123) {
              SaveChangesDialog.handleContactListUpdate((byte) 37);
            }
            if (var2 == 2) {
              if (SocialListConnectionState.field_d == 1) {
                SocialListConnectionState.field_d = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (SocialListConnectionState.field_d == 2) {
                SocialListConnectionState.field_d = 1;
              }
              return;
            }
            if (4 != var2) {
              LogoMeshMaterial.reportClientError((Throwable) null, 1, "F1: " + ResizableModalDialog.formatGamePacketDiagnostics(param0 + 69));
              AsyncUrlDownload.closeGameSocket(param0 ^ -61);
              return;
            }
            SocialListConnectionState.field_d = 1;
            var3 = var1.readString(param0 - 247);
            DungeonProfileState.field_b = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(true);
            FullscreenNoticeType.applyPackedSocialSettings((byte) -112, var4);
            return;
          }
          if (RaidPartySelectionDialog.field_v == null) {
            RaidPartySelectionDialog.field_v = new DualLinkHashTable(128);
            DungeonSoundEffectPlayback.field_m = 0;
          }
          var3Lifetime1 = var1.readString(-127);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(param0 - 230);
          var5_ref = var1.readString(-117);
          var6_ref = DualLinkNode.findFriendByName(var4_ref_StringLifetime1, (byte) -47);
          if (null == var6_ref) {
            var6_ref = DualLinkNode.findFriendByName(var5_ref, (byte) -47);
            if (null != var6_ref) {
              RaidPartySelectionDialog.field_v.put(var6_ref, (long)ClientSocialListSupport.normalizeDisplayName((byte) 59, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), -86);
            }
          }
          if (null == var6_ref) {
            var6_ref = new SocialContactNode();
            RaidPartySelectionDialog.field_v.put(var6_ref, (long)ClientSocialListSupport.normalizeDisplayName((byte) 59, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), param0 ^ -69);
            fieldTemp$1 = DungeonSoundEffectPlayback.field_m;
            DungeonSoundEffectPlayback.field_m = DungeonSoundEffectPlayback.field_m + 1;
            var6_ref.field_Ib = fieldTemp$1;
            ClientSocialListSupport.field_f.addFirst(var6_ref, false);
          }
          if (var3Lifetime1 != null) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6_ref.field_Nb = (String) (var3Lifetime1);
          var6_ref.field_Hb = var4_ref_StringLifetime1;
          var6_ref.unlink(false);
          var7_ref = (SocialContactNode) (ClientSocialListSupport.field_f.beginBackward(-24172));
          scanLoop1: while (true) {
            if (var7_ref != null) {
              stackOut_56_0 = WeightedLruCache.sortsAfterSocialContact(var6_ref, param0 + 77, var7_ref);
              stackIn_67_0 = stackOut_56_0 ? 1 : 0;
              stackIn_57_0 = stackOut_56_0;
              if (var8 != 0) {
                break scanLoop1;
              }
              if (stackIn_57_0) {
                var7_ref = (SocialContactNode) (ClientSocialListSupport.field_f.nextBackward(param0 - 119));
                continue;
              }
            }
            if (var7_ref == null) {
              ClientSocialListSupport.field_f.addFirst(var6_ref, false);
              if (var8 == 0) {
                return;
              }
            }
            stackIn_67_0 = 55;
            break;
          }
          IntrusiveListLinking.insertAdjacentNodeWithIntGuard(stackIn_67_0, var7_ref, var6_ref);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1_ref), "lf.D(" + param0 + ')');
        }
    }

    static {
        field_v = "Ogre Thug";
        field_p = "Berserker";
        field_q = "Please send me news and updates (I can unsubscribe at any time)";
        field_m = "This guardian is lethal.";
    }
}
