/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InterfaceTextAndLoadingSupport {
    static RgbSprite field_a;
    static int field_b;

    final static void compactMeshDepthBucketIndices(int param0) {
        RuntimeException runtimeException = null;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Confined.field_J ? 1 : 0;
        try {
          var1_int = DequeCursor.field_e[0];
          var2 = 1;
          while (DequeCursor.field_e.length > var2) {
            var3 = DequeCursor.field_e[var2];
            ArrayBlockSupport.copyIntRange(DisplayMode.field_i, var2 << 4, DisplayMode.field_i, var1_int, var3);
            var1_int = var1_int + var3;
            var2++;
            if (var4 != 0) {
              return;
            }
          }
          if (param0 >= -47) {
            InterfaceTextAndLoadingSupport.clearSharedInterfaceSprite(-38);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "wb.D(" + param0 + ')');
        }
    }

    final static void writeLoginPacket(int param0, LoginCredentials param1, boolean param2, int param3, boolean param4) {
        RuntimeException stackIn_35_0 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          HighscoreGroup.field_c[0] = AgeValidator.field_h.nextInt();
          HighscoreGroup.field_c[1] = AgeValidator.field_h.nextInt();
          HighscoreGroup.field_c[2] = (int)(HudAndOverlayLayoutResources.field_b >> 32);
          ByteStorage.field_c.position = 0;
          HighscoreGroup.field_c[3] = (int)HudAndOverlayLayoutResources.field_b;
          ByteStorage.field_c.writeInt(-87, HighscoreGroup.field_c[0]);
          ByteStorage.field_c.writeInt(param3 - 25556, HighscoreGroup.field_c[1]);
          ByteStorage.field_c.writeInt(param3 ^ -25403, HighscoreGroup.field_c[2]);
          ByteStorage.field_c.writeInt(param3 ^ -25373, HighscoreGroup.field_c[3]);
          FrameTimer.appendCachedClientSeed(ByteStorage.field_c, param3 - 25420);
          ByteStorage.field_c.writeShort(param0, 8);
          param1.writeCredentials(ByteStorage.field_c, (byte) 108);
          CursorNodeHashTable.field_a.position = 0;
          if (!param2) {
            CursorNodeHashTable.field_a.writeByte(112, 16);
          }
          if (param2 ||
            Confined.field_J) {
            CursorNodeHashTable.field_a.writeByte(105, 18);
          }
          CursorNodeHashTable.field_a.position = CursorNodeHashTable.field_a.position + 2;
          var5_int = CursorNodeHashTable.field_a.position;
          CursorNodeHashTable.field_a.writeInt(param3 - 25571, ChargeCannonProjectile.field_db);
          CursorNodeHashTable.field_a.writeLong(RankingAndClientResources.field_a, (byte) 104);
          var6 = 0;
          if (ArchiveLoadingStateAndAssets.field_d) {
            var6 = var6 | 1;
          }
          if (RichTextWidget.field_W) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (WeightedObjectCache.field_e != null) {
            var6 = var6 | 16;
          }
          CursorNodeHashTable.field_a.writeByte(124, var6);
          var7 = ProjectedSpriteSupport.readSavedAppletSettings(EmailLoginCredentials.getActiveApplet(false), 59);
          if (null == var7) {
            var7 = "";
          }
          CursorNodeHashTable.field_a.writeString(var7, 121);
          if (WeightedObjectCache.field_e != null) {
            CursorNodeHashTable.field_a.writePrefixedString(WeightedObjectCache.field_e, (byte) 113);
          }
          ArchiveNetworkClient.writeEncryptedCredentialPayload(ByteStorage.field_c, UnderlinedLinkRenderer.field_a, CursorNodeHashTable.field_a, param3 ^ param3, AchievementUnlockEvent.field_r);
          CursorNodeHashTable.field_a.backpatchShortLength(CursorNodeHashTable.field_a.position - var5_int, -20);
          PacketAndAccountNameSupport.flushOutgoingPackets(-1, 105);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_35_0 = var5;
          stackIn_35_1 = new StringBuilder().append("wb.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearSharedInterfaceSprite(int param0) {
        try {
          field_a = null;
          if (param0 != -8854) {
            InterfaceTextAndLoadingSupport.loadSharedInterfaceText(117, (ResourceArchive) null);
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "wb.C(" + param0 + ')');
        }
    }

    final static void loadSharedInterfaceText(int param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2619_0;
            StringBuilder stackIn_2619_1;
            String stackIn_2620_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            int param0;
            ResourceArchive param1;
            boolean finished;
            ClientTextLoader(int initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2619_0 = null;
                this.stackIn_2619_1 = null;
                this.stackIn_2620_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                MouseInput.field_a = param1;
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loginm3", (byte) 31);
                if (var2 != null) {
                  HomingProjectile.field_S = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loginm2", (byte) 127);
                if (var2 != null) {
                  ExplosionEffect.field_G = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loginm1", (byte) 84);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("idlemessage20min", (byte) 124);
                if (null != var2) {
                  EmailLoginCredentials.field_g = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("error_js5crc", (byte) 50);
                if (null != var2) {
                  FrameTimer.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("error_js5io", (byte) 37);
                if (var2 != null) {
                  ViewportSizingController.field_q = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("error_js5connect_full", (byte) 22);
                if (null != var2) {
                  PacketAndLoadingSupport.field_a = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("error_js5connect", (byte) 76);
                if (null != var2) {
                  ArchiveLoadingStateAndAssets.field_e = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_gameupdated", (byte) 117);
                if (null != var2) {
                  AccountTextValue.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_unable", (byte) 57);
                if (null != var2) {
                  StrongCacheEntry.field_y = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_ineligible", (byte) 98);
                if (null != var2) {
                  ClientException.field_a = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("usernameprompt", (byte) 58);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("passwordprompt", (byte) 52);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("andagainprompt", (byte) 86);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ticketing_read", (byte) 60);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ticketing_ignore", (byte) 109);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ticketing_oneunread", (byte) 17);
                if (null != var2) {
                  PacketAndLoadingSupport.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ticketing_xunread", (byte) 90);
                if (var2 != null) {
                  GameCanvas.field_g = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ticketing_gotowebsite", (byte) 21);
                if (null != var2) {
                  ScaledSpriteFrameFactory.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ticketing_waitingformessages", (byte) 17);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_on", (byte) 67);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_friends", (byte) 67);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_off", (byte) 58);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_lobby", (byte) 27);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_public", (byte) 56);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_ignore", (byte) 21);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_tips", (byte) 125);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_game", (byte) 36);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_private", (byte) 18);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_entered_game", (byte) 101);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_joined_your_game", (byte) 57);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_entered_other_game", (byte) 68);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_left_lobby", (byte) 97);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_lost_con", (byte) 113);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_cannot_join_full", (byte) 20);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_cannot_join_inprogress", (byte) 37);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_declined_invite", (byte) 49);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_withdrew_request", (byte) 72);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_removed", (byte) 120);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_x_dropped_out", (byte) 100);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_entered_other_game", (byte) 33);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_game_is_full", (byte) 95);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_game_has_started", (byte) 22);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_you_declined_invite", (byte) 74);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_invite_withdrawn", (byte) 119);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_request_declined", (byte) 37);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_request_withdrawn", (byte) 55);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_all_players_have_left", (byte) 63);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_lobby_name", (byte) 90);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_lobby_rating", (byte) 54);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_lobby_friend_add", (byte) 62);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_lobby_friend_rm", (byte) 78);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_lobby_name_add", (byte) 87);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_lobby_name_rm", (byte) 126);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_lobby_location", (byte) 26);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gamelist_all_games", (byte) 104);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gamelist_status", (byte) 51);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gamelist_owner", (byte) 64);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gamelist_players", (byte) 30);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gamelist_avg_rating", (byte) 125);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gamelist_options", (byte) 96);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gamelist_elapsed_time", (byte) 97);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_play_rated", (byte) 36);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_create_unrated", (byte) 51);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_options", (byte) 106);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_options_whocanjoin", (byte) 82);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_options_players", (byte) 85);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_options_dontmind", (byte) 26);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_options_allow_spectate", (byte) 106);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_options_ratedgametype", (byte) 99);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("yes", (byte) 84);
                if (null != var2) {
                  RememberedLoginMethod.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("no", (byte) 87);
                if (null != var2) {
                  NineSliceAndAchievementSupport.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_invite_players", (byte) 80);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("close", (byte) 21);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("add_x_to_friends", (byte) 58);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("add_x_to_ignore", (byte) 44);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rm_x_from_friends", (byte) 51);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rm_x_from_ignore", (byte) 119);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("send_pm_to_x", (byte) 29);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("send_qc_to_x", (byte) 105);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("send_pm", (byte) 63);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("invite_accept_xs_game", (byte) 25);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("invite_decline_xs_game", (byte) 104);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("join_xs_game", (byte) 66);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("join_request_xs_game", (byte) 119);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("join_withdraw_request_xs_game", (byte) 44);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gameopt_kick_x_from_this_game", (byte) 61);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gameopt_withdraw_invite_to_x", (byte) 65);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gameopt_accept_x_into_game", (byte) 53);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gameopt_reject_x_from_game", (byte) 67);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_gameopt_invite_x_to_game", (byte) 63);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("report_x_for_abuse", (byte) 105);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unable_to_send_message_password_a", (byte) 23);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unable_to_send_message_password_b", (byte) 41);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_lobby_show_all", (byte) 34);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_lobby_friends_only", (byte) 96);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_lobby_friends", (byte) 105);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_lobby_hide", (byte) 43);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_game_show_all", (byte) 56);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_game_friends_only", (byte) 94);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_game_friends", (byte) 113);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_game_hide", (byte) 126);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_pm_show_all", (byte) 53);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_pm_friends_only", (byte) 77);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_pm_friends", (byte) 125);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mu_chat_invisible_and_silent_mode", (byte) 119);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("you_have_been_removed_from_xs_game", (byte) 121);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("your_rating_is_x", (byte) 33);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("you_are_on_x_server", (byte) 94);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rated_game", (byte) 124);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unrated_game", (byte) 81);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rated_game_tips", (byte) 73);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("searching_for_opponent_singular", (byte) 99);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("searching_for_opponents_plural", (byte) 50);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("find_opponent_singular", (byte) 70);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("find_opponents_plural", (byte) 20);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rated_game_tips_setup_singular", (byte) 111);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rated_game_tips_setup_plural", (byte) 41);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waiting_to_start_hint", (byte) 49);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("your_game", (byte) 59);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("game_full", (byte) 60);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("join_requests_one", (byte) 32);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("join_requests_many", (byte) 75);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("xs_game", (byte) 72);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waiting_for_x_to_start_game", (byte) 69);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("game_options_changed", (byte) 79);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("players_x_of_y", (byte) 26);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("message_lobby", (byte) 77);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_lobby", (byte) 62);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("message_game", (byte) 102);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("message_team", (byte) 102);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_game", (byte) 105);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("kick", (byte) 51);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("inviting_x", (byte) 30);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("x_wants_to_join", (byte) 55);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("accept", (byte) 94);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reject", (byte) 62);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("invite", (byte) 18);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("status_concluded", (byte) 33);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("status_spectate", (byte) 33);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("status_playing", (byte) 80);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("status_join", (byte) 20);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("status_private", (byte) 54);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("status_full", (byte) 47);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("players_in_game", (byte) 120);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("you_are_invited_to_xs_game", (byte) 23);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("asking_to_join_xs_game", (byte) 107);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("who_can_join", (byte) 20);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("you_can_join", (byte) 114);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("you_can_ask_to_join", (byte) 31);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("you_cannot_join_in_progress", (byte) 82);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("you_can_spectate", (byte) 65);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("you_can_not_spectate", (byte) 29);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("spectate_xs_game", (byte) 45);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hide_players_in_xs_game", (byte) 59);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("show_players_in_xs_game", (byte) 69);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("connecting_to_friend_server_twoline", (byte) 98);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading", (byte) 112);
                if (null != var2) {
                  ClientException.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("offline", (byte) 107);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("multiconst_invite_only", (byte) 44);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("multiconst_clan", (byte) 114);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("multiconst_friends", (byte) 46);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("multiconst_similar_rating", (byte) 87);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("multiconst_open", (byte) 101);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("no_options_available", (byte) 116);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reportabuse", (byte) 78);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("presstabtochat", (byte) 94);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pressf10toquickchat", (byte) 42);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("dob_chatdisabled", (byte) 115);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("dob_enterforchat", (byte) 74);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("tab_hidechattemporarily", (byte) 51);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("esc_cancelprivatemessage", (byte) 59);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("esc_cancelthisline", (byte) 23);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("privatequickchat_from_x", (byte) 40);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("privatequickchat_to_x", (byte) 59);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("privatechat_blankarea_explanation", (byte) 75);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("publicchat_unavailable_ratedgame", (byte) 81);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("privatechat_friend_offline", (byte) 92);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("privatechat_friend_notlisted", (byte) 69);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("chatviewscrolledup", (byte) 78);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("thisisrunescapeclan", (byte) 101);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("thisisrunescapeclan_notowner", (byte) 35);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("runescapeclan", (byte) 85);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rated_membersonly", (byte) 93);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_membersonly", (byte) 74);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_1moreratedgame", (byte) 95);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_moreratedgames", (byte) 29);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_needrating", (byte) 64);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_unratedonly", (byte) 60);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_notunlocked", (byte) 46);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_cannotbecombined1", (byte) 103);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_cannotbecombined2", (byte) 113);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_playernotmember", (byte) 88);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_younotmember", (byte) 114);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_playerneedsrating", (byte) 48);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_youneedrating", (byte) 124);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_playerneedsratedgames", (byte) 125);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_youneedratedgames", (byte) 54);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_playerneeds1ratedgame", (byte) 37);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_youneed1ratedgame", (byte) 87);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_playerhasntunlocked", (byte) 33);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_youhaventunlocked", (byte) 73);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_trychanging1", (byte) 115);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_trychanging2", (byte) 53);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_needchanging1", (byte) 125);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_needchanging2", (byte) 54);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_mightchange", (byte) 22);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_playersdontqualify", (byte) 26);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_playersdontqualify_selectgametab", (byte) 102);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_unselectedoptions", (byte) 86);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_pleaseselectoption1", (byte) 83);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_pleaseselectoption2", (byte) 123);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_badnumplayers", (byte) 62);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_inviteplayers_or_trychanging1", (byte) 31);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_inviteplayers_or_trychanging2", (byte) 47);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_novalidcombos", (byte) 83);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameopt_pleasetrychanging", (byte) 68);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ra_title", (byte) 20);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ra_mutethisplayer", (byte) 62);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ra_suggestmute", (byte) 87);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ra_intro", (byte) 116);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ra_intro_no_name", (byte) 75);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ra_explanation", (byte) 72);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_pillar_0", (byte) 72);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_0_0", (byte) 54);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_0_1", (byte) 57);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_0_2", (byte) 115);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_0_3", (byte) 26);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_0_4", (byte) 111);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_0_5", (byte) 90);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_pillar_1", (byte) 30);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_1_0", (byte) 86);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_1_1", (byte) 35);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_1_2", (byte) 47);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_1_3", (byte) 57);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_1_4", (byte) 93);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_pillar_2", (byte) 111);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_2_0", (byte) 53);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_2_1", (byte) 61);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rule_2_2", (byte) 83);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("createafreeaccount", (byte) 82);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("cancel", (byte) 19);
                if (null != var2) {
                  AwtRasterBuffer.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pleaselogintoplay", (byte) 121);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pleaselogin", (byte) 101);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pleaselogin_member", (byte) 100);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("invaliduserorpass", (byte) 89);
                if (null != var2) {
                  PendingAccountFormState.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pleasetryagain", (byte) 20);
                if (var2 != null) {
                  GameCanvas.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pleasereenterpass", (byte) 105);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("playfreeversion", (byte) 53);
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (null != var2) {
                  ClusterMissileShell.field_hb = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reloadgame", (byte) 74);
                if (null != var2) {
                  FullscreenStatusDialog.field_nb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("toserverlist", (byte) 56);
                if (null != var2) {
                  AccountDiagnosticsAndInterfaceResources.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("tocustomersupport", (byte) 126);
                if (null != var2) {
                  NetworkArchiveRequest.field_y = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("changedisplayname", (byte) 103);
                if (null != var2) {
                  EncodedNameLoginCredentials.field_g = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("returntohomepage", (byte) 47);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("justplay", (byte) 88);
                if (null != var2) {
                  ResizableModalDialog.field_cb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("justplay_excl", (byte) 61);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login", (byte) 27);
                if (null != var2) {
                  IntrusiveNodeHashTableIterator.field_d = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("goback", (byte) 17);
                if (var2 != null) {
                  HighscoresRequest.field_m = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("otheroptions", (byte) 44);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("proceed", (byte) 55);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("connectingtoserver", (byte) 30);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pleasewait", (byte) 19);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("logging_in", (byte) 30);
                if (var2 != null) {
                  ContentTransitionDialog.field_kb = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect", (byte) 93);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("backtoerror", (byte) 109);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pleasecheckinternet", (byte) 126);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("attemptingtoreconnect", (byte) 79);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("connectionlost_reconnecting", (byte) 81);
                if (null != var2) {
                  BossShip.field_jc = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("connectionlost_withreason", (byte) 58);
                if (var2 != null) {
                  KeyboardIdleAndMenuResources.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("passwordverificationrequired", (byte) 45);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("invalidpass", (byte) 113);
                if (var2 != null) {
                  KeyboardInput.field_e = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("retry", (byte) 31);
                if (var2 != null) {
                  ArchiveAndAccountStartup.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("back", (byte) 77);
                if (var2 != null) {
                  GameAppletShell.field_i = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("exitfullscreenmode", (byte) 63);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quittowebsite", (byte) 113);
                if (null != var2) {
                  RememberedLoginMethod.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("connectionrestored", (byte) 78);
                if (null != var2) {
                  CombatAndConnectionResources.field_d = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("warning_ifyouquit", (byte) 75);
                if (null != var2) {
                  BeveledCheckboxRenderer.field_c = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("warning_ifyouquitorleavepage", (byte) 22);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("resubscribe_withoutlosing_fs", (byte) 106);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("resubscribe_withoutlosing", (byte) 90);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("customersupport_withoutlosing_fs", (byte) 104);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("customersupport_withoutlosing", (byte) 20);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("js5help_withoutlosing_fs", (byte) 107);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("js5help_withoutlosing", (byte) 97);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("checkinternet_withoutlosing_fs", (byte) 51);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("checkinternet_withoutlosing", (byte) 127);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_intro", (byte) 45);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_sameaccounttip_unnamed", (byte) 122);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("dateofbirthprompt", (byte) 22);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fetchingcountrylist", (byte) 56);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("countryprompt", (byte) 50);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("countrylisterror", (byte) 73);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("theonlypersonalquestions", (byte) 16);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_submittingdata", (byte) 101);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("check", (byte) 112);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_pleasechooseausername", (byte) 21);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_usernameblurb", (byte) 102);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("checkingavailability", (byte) 80);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("checking", (byte) 91);
                if (null != var2) {
                  AccountConnectionState.field_f = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_namealreadytaken", (byte) 62);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_sameaccounttip_named", (byte) 48);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_nosuggestions", (byte) 116);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alternativelygoback", (byte) 85);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_available", (byte) 22);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_willnowshowtermsandconditions", (byte) 37);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fetchingterms", (byte) 22);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("termserror", (byte) 127);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_iagree", (byte) 54);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_idisagree", (byte) 122);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_pleasescrolldowntoaccept", (byte) 96);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_linkaddress", (byte) 112);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("openinpopupwindow", (byte) 89);
                if (var2 != null) {
                  IntRecordWriteRequest.field_o = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create", (byte) 74);
                if (null != var2) {
                  MeshMaterial.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_pleasechooseapassword", (byte) 45);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_passwordblurb", (byte) 28);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_nevergivepassword", (byte) 22);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("creatingyouraccount", (byte) 127);
                if (null != var2) {
                  EndgameTunnelEffect.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_youmustaccept", (byte) 25);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_passwordsdifferent", (byte) 66);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_success", (byte) 23);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("day", (byte) 121);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("month", (byte) 47);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("year", (byte) 29);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,0", (byte) 26);
                if (null != var2) {
                  HighscoreSubmissionRequest.field_w[0] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,1", (byte) 124);
                if (null != var2) {
                  HighscoreSubmissionRequest.field_w[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,2", (byte) 78);
                if (var2 != null) {
                  HighscoreSubmissionRequest.field_w[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,3", (byte) 71);
                if (var2 != null) {
                  HighscoreSubmissionRequest.field_w[3] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,4", (byte) 20);
                if (null != var2) {
                  HighscoreSubmissionRequest.field_w[4] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,5", (byte) 49);
                if (var2 != null) {
                  HighscoreSubmissionRequest.field_w[5] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,6", (byte) 107);
                if (null != var2) {
                  HighscoreSubmissionRequest.field_w[6] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,7", (byte) 104);
                if (var2 != null) {
                  HighscoreSubmissionRequest.field_w[7] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,8", (byte) 49);
                if (var2 != null) {
                  HighscoreSubmissionRequest.field_w[8] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,9", (byte) 34);
                if (var2 != null) {
                  HighscoreSubmissionRequest.field_w[9] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,10", (byte) 68);
                if (null != var2) {
                  HighscoreSubmissionRequest.field_w[10] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("monthnames,11", (byte) 81);
                if (var2 != null) {
                  HighscoreSubmissionRequest.field_w[11] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_welcome", (byte) 59);
                if (null != var2) {
                  CollisionAndPreferenceSupport.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_u13_welcome", (byte) 25);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_createanaccount", (byte) 87);
                if (var2 != null) {
                  AccountConnectionPhase.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_username", (byte) 127);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_displayname", (byte) 37);
                if (null != var2) {
                  SliderRenderer.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_password", (byte) 35);
                if (null != var2) {
                  TextLayout.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_password_confirm", (byte) 85);
                if (var2 != null) {
                  CipherPacketBuffer.field_t = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_email", (byte) 118);
                if (var2 != null) {
                  VertexNormalAccumulator.field_d = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_email_confirm", (byte) 82);
                if (null != var2) {
                  UiWidget.field_A = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_age", (byte) 118);
                if (var2 != null) {
                  MenuSelectionInput.field_j = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_u13_email", (byte) 71);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_u13_email_confirm", (byte) 23);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_dob", (byte) 25);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_country", (byte) 51);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alternatives_header", (byte) 108);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alternatives_select", (byte) 82);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_suggestions", (byte) 75);
                if (var2 != null) {
                  TextAndHitTestSupport.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_more_suggestions", (byte) 38);
                if (var2 != null) {
                  WidgetStyleProperties.field_A = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_select_alternative", (byte) 82);
                if (var2 != null) {
                  NameSuggestionsPanel.field_O = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_optin_news", (byte) 93);
                if (null != var2) {
                  WeightedObjectCache.field_j = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_agreeterms", (byte) 46);
                if (var2 != null) {
                  AccountDiagnosticsAndInterfaceResources.field_e = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_u13terms", (byte) 94);
                if (var2 != null) {
                  ArchiveSourceManager.field_g = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_username_email", (byte) 71);
                if (var2 != null) {
                  AccountNameDecodingSupport.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_username", (byte) 24);
                if (null != var2) {
                  BeamSoundSource.field_D = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_email", (byte) 21);
                if (null != var2) {
                  GameSession.field_p = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_username_tooltip", (byte) 109);
                if (null != var2) {
                  NumericTextAndOverlayState.field_a = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_password_tooltip", (byte) 63);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_login_tooltip", (byte) 120);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_create_tooltip", (byte) 78);
                if (null != var2) {
                  WidgetStyleProperties.field_eb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_justplay_tooltip", (byte) 107);
                if (var2 != null) {
                  DialogFrameAndTextSupport.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_back_tooltip", (byte) 71);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_no_displayname", (byte) 123);
                if (var2 != null) {
                  Confined.field_G = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_username_tooltip", (byte) 37);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_username_hint", (byte) 50);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_displayname_tooltip", (byte) 52);
                if (null != var2) {
                  DebouncedFieldValidator.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_displayname_hint", (byte) 97);
                if (null != var2) {
                  EmailValidationError.field_d = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_password_tooltip", (byte) 75);
                if (var2 != null) {
                  ModalDialog.field_O = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_password_hint", (byte) 101);
                if (null != var2) {
                  ProgressDialog.field_hb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_password_confirm_tooltip", (byte) 82);
                if (var2 != null) {
                  DualLinkNode.field_m = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_email_tooltip", (byte) 21);
                if (null != var2) {
                  AccountMessagesAndResultFactory.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_email_confirm_tooltip", (byte) 90);
                if (var2 != null) {
                  EntityMotionSnapshot.field_g = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_age_tooltip", (byte) 33);
                if (null != var2) {
                  StartupLogoMesh.field_D = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_optin_news_tooltip", (byte) 52);
                if (var2 != null) {
                  HomingProjectile.field_U = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_u13_email_tooltip", (byte) 65);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_u13_email_confirm_tooltip", (byte) 72);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_dob_tooltip", (byte) 106);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_country_tooltip", (byte) 54);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_optin_tooltip", (byte) 107);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_continue", (byte) 67);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_username_unavailable", (byte) 109);
                if (null != var2) {
                  HuffmanDecoder.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_username_available", (byte) 91);
                if (null != var2) {
                  ConcussionMissile.field_fb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_namelength", (byte) 52);
                if (var2 != null) {
                  StandardContentDialog.field_wb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_namechars", (byte) 122);
                if (var2 != null) {
                  DialogMessagePane.field_R = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_nameleadingspace", (byte) 91);
                if (null != var2) {
                  ScaledSpriteFrameFactory.field_c = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_doublespace", (byte) 101);
                if (null != var2) {
                  UnderlinedLinkRenderer.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_passchars", (byte) 73);
                if (null != var2) {
                  ModalDialog.field_T = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_passrepeated", (byte) 67);
                if (null != var2) {
                  AlternateNameLoginCredentials.field_m = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_passlength", (byte) 66);
                if (var2 != null) {
                  EnemyEnergyBolt.field_bb = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_passcontainsname", (byte) 74);
                if (null != var2) {
                  ContactEntry.field_pb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_passcontainsemail", (byte) 82);
                if (null != var2) {
                  ArchiveNameHashAndStartupState.field_f = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_passcontainsname_partial", (byte) 106);
                if (null != var2) {
                  ValidatedTextField.field_eb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_checkname", (byte) 39);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_invalidemail", (byte) 107);
                if (null != var2) {
                  PendingAccountFormState.field_c = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_email_unavailable", (byte) 102);
                if (var2 != null) {
                  GameAppletShell.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_invaliddate", (byte) 67);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_invalidage", (byte) 85);
                if (var2 != null) {
                  ProgressPromptAndTextSupport.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_yearrange", (byte) 124);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_alert_mismatch", (byte) 102);
                if (var2 != null) {
                  IntrusiveDeque.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_passwordvalid", (byte) 103);
                if (var2 != null) {
                  LoginPacketMethod.field_f = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_emailvalid", (byte) 24);
                if (null != var2) {
                  LoginPacketMethod.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("create_account_success", (byte) 22);
                if (var2 != null) {
                  ProgressMarkerRequest.field_r = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("invalid_name", (byte) 52);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("cannot_add_yourself", (byte) 107);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unable_to_add_friend", (byte) 20);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unable_to_add_ignore", (byte) 50);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unable_to_delete_friend", (byte) 79);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unable_to_delete_ignore", (byte) 34);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("friendlistfull", (byte) 51);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("friendlistdupe", (byte) 17);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("friendnotfound", (byte) 49);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ignorelistfull", (byte) 73);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ignorelistdupe", (byte) 115);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ignorenotfound", (byte) 121);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("removeignorefirst", (byte) 89);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("removefriendfirst", (byte) 23);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("enterfriend_add", (byte) 82);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("enterfriend_del", (byte) 113);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("enterignore_add", (byte) 120);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("enterignore_del", (byte) 120);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("text_removed_from_game", (byte) 121);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("text_lobby_pleaselogin_free", (byte) 70);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("opengl", (byte) 118);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("sse", (byte) 32);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("purejava", (byte) 106);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_graphics", (byte) 42);
                if (var2 != null) {
                  FieldValidationStatus.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_models", (byte) 97);
                if (null != var2) {
                  EndgameTunnelEffect.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_fonts", (byte) 122);
                if (null != var2) {
                  SecondaryNodeHashTable.field_a = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_soundeffects", (byte) 48);
                if (null != var2) {
                  TextLineMetrics.field_g = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_music", (byte) 89);
                if (var2 != null) {
                  ClusterMine.field_cb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_instruments", (byte) 72);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_levels", (byte) 94);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_extradata", (byte) 42);
                if (null != var2) {
                  DialogFrameAndTextSupport.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_languages", (byte) 85);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_textures", (byte) 84);
                if (var2 != null) {
                  PrimaryNodeDeque.field_g = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("waitingfor_animations", (byte) 125);
                if (var2 != null) {
                  ArchiveLoadingStateAndAssets.field_f = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_graphics", (byte) 22);
                if (null != var2) {
                  ByteArrayPoolSupport.field_a = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_models", (byte) 102);
                if (null != var2) {
                  NameSuggestionsPanel.field_P = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_fonts", (byte) 24);
                if (null != var2) {
                  ByteStorage.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_soundeffects", (byte) 47);
                if (var2 != null) {
                  BasicMine.field_U = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_music", (byte) 121);
                if (var2 != null) {
                  ResizableModalDialog.field_bb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_instruments", (byte) 39);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_levels", (byte) 87);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_extradata", (byte) 91);
                if (null != var2) {
                  GameMenuOption.field_c = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_languages", (byte) 23);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_textures", (byte) 109);
                if (var2 != null) {
                  TrackerModule.field_x = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("loading_animations", (byte) 59);
                if (null != var2) {
                  DualLinkNode.field_n = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unpacking_graphics", (byte) 101);
                if (var2 != null) {
                  GrowableIntArray.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unpacking_models", (byte) 112);
                if (null != var2) {
                  SkeletalAnimationRig.field_o = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unpacking_soundeffects", (byte) 38);
                if (var2 != null) {
                  GameMenuDialog.field_r = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unpacking_music", (byte) 126);
                if (null != var2) {
                  StatefulWidgetStyle.field_u = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unpacking_levels", (byte) 47);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unpacking_languages", (byte) 67);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unpacking_animations", (byte) 116);
                if (var2 != null) {
                  AnimationLoadingAndConnectionState.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unpacking_toolkit", (byte) 69);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("instructions", (byte) 18);
                if (null != var2) {
                  AlternateNameLoginCredentials.field_k = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("tutorial", (byte) 52);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("playtutorial", (byte) 94);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("sound_colon", (byte) 26);
                if (null != var2) {
                  AwtRasterBuffer.field_h = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("music_colon", (byte) 81);
                if (null != var2) {
                  ArchiveNameHashAndStartupState.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fullscreen", (byte) 39);
                if (null != var2) {
                  TextHotspotBounds.field_v = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("screensize", (byte) 28);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("highscores", (byte) 72);
                if (null != var2) {
                  DialWidgetRenderer.field_n = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rankings", (byte) 89);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("achievements", (byte) 78);
                if (null != var2) {
                  AccountNameAndChatSupport.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("achievementsthisgame", (byte) 42);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("achievementsthissession", (byte) 21);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("watchintroduction", (byte) 115);
                if (null != var2) {
                  FaceNormal.field_e = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quit", (byte) 67);
                if (null != var2) {
                  LoginPanel.field_Q = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("login_createaccount", (byte) 58);
                if (null != var2) {
                  ValidationStatusIcon.field_Q = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("tohighscores", (byte) 115);
                if (null != var2) {
                  AnimationArchiveAndDialogResources.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("returntomainmenu", (byte) 127);
                if (null != var2) {
                  ArchiveTimeoutAndEffectSupport.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("returntopausemenu", (byte) 79);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_i = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("returntooptionsmenu_notpaused", (byte) 30);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mainmenu", (byte) 38);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pausemenu", (byte) 99);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("optionsmenu_notpaused", (byte) 57);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("menu", (byte) 65);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("selectlevel", (byte) 78);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("nextlevel", (byte) 83);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("startgame", (byte) 26);
                if (var2 != null) {
                  AccountNameAndFrameSupport.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("newgame", (byte) 113);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("resumegame", (byte) 63);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("resumetutorial", (byte) 36);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("skip", (byte) 34);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("skiptutorial", (byte) 124);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("skipending", (byte) 113);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("restartlevel", (byte) 99);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("endtest", (byte) 85);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("endgame", (byte) 16);
                if (null != var2) {
                  GameSession.field_e = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("endtutorial", (byte) 74);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ok", (byte) 94);
                if (null != var2) {
                  TextEncodingAndHelpArt.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("on", (byte) 84);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("off", (byte) 127);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("previous", (byte) 27);
                if (null != var2) {
                  RaisedMenuButtonResources.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("prev", (byte) 123);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("next", (byte) 80);
                if (null != var2) {
                  RichTextWidget.field_U = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_colon", (byte) 110);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hotseatmultiplayer", (byte) 51);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("entermultiplayerlobby", (byte) 44);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("singleplayergame", (byte) 109);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("returntogame", (byte) 84);
                if (null != var2) {
                  NetworkArchiveRequest.field_C = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("endgameresign", (byte) 34);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("offerdraw", (byte) 108);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("canceldraw", (byte) 18);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("acceptdraw", (byte) 22);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("resign", (byte) 124);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("returntolobby", (byte) 98);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("cont", (byte) 22);
                if (var2 != null) {
                  NuclearMissile.field_fb = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("continue_spectating", (byte) 113);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("messages", (byte) 92);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_fastest", (byte) 99);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_medium", (byte) 90);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_best", (byte) 44);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_directx", (byte) 46);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_opengl", (byte) 121);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_java", (byte) 21);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_quality_high", (byte) 118);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_quality_low", (byte) 70);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_mode", (byte) 20);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_quality", (byte) 100);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mode", (byte) 76);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quality", (byte) 26);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("keys", (byte) 127);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("objective", (byte) 115);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("currentobjective", (byte) 113);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pressescforpausemenu", (byte) 125);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pressescforpausemenuortoskiptutorial", (byte) 25);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pressescforoptionsmenu_doesntpause", (byte) 71);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pressescforoptionsmenu_doesntpause_short", (byte) 99);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("powerups", (byte) 71);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("latestlevel_suffix", (byte) 116);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unreachedlevel_name", (byte) 78);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unreachedlevel_cannotplayreason", (byte) 83);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unreachedlevel_cannotplayreason_shorter", (byte) 99);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unreachedworld_cannotplayreason", (byte) 39);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("memberslevel_name", (byte) 48);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("memberslevel_cannotplayreason", (byte) 80);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("membersworld_cannotplayreason", (byte) 27);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unreachedlevel_createtip", (byte) 63);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unreachedlevel_createtip_line1", (byte) 87);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unreachedlevel_createtip_line2", (byte) 75);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("unreachedlevel_logintip", (byte) 80);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("memberslevel_logintip", (byte) 40);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("displayname_none", (byte) 21);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("levelxofy1", (byte) 69);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("levelxofy2", (byte) 103);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("levelxofy", (byte) 55);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ingame_level", (byte) 16);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mouseoveranicon", (byte) 57);
                if (null != var2) {
                  InteractiveWidget.field_J = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("notyetachieved", (byte) 105);
                if (var2 != null) {
                  AchievementUnlockEvent.field_m = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("achieved", (byte) 53);
                if (null != var2) {
                  UiWidget.field_r = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("orbpoints", (byte) 49);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("orbcoins", (byte) 72);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("orbpoints_colon", (byte) 42);
                if (null != var2) {
                  AccountNameAndChatSupport.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("orbcoins_colon", (byte) 21);
                if (null != var2) {
                  FullscreenStatusDialog.field_ib = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("achieved_colon_description", (byte) 89);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("secretachievement", (byte) 67);
                if (var2 != null) {
                  SocketConnector.field_e = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("no_highscores", (byte) 52);
                if (null != var2) {
                  BitMathAndGameText.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_name", (byte) 70);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_level", (byte) 22);
                if (var2 != null) {
                  ArchiveProvider.field_d = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_fromlevel", (byte) 50);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_tolevel", (byte) 46);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_score", (byte) 96);
                if (var2 != null) {
                  QuickChatParameterType.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_end", (byte) 125);
                if (var2 != null) {
                  UiTheme.field_q = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("ingame_score", (byte) 26);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("score_colon", (byte) 66);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_leavegame", (byte) 28);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_offerrematch", (byte) 43);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_offerrematch_unrated", (byte) 100);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_acceptrematch", (byte) 66);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_acceptrematch_unrated", (byte) 107);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_cancelrematch", (byte) 99);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_cancelrematch_unrated", (byte) 76);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_rematchnewgame", (byte) 58);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_rematchnewgame_unrated", (byte) 76);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_wantstodraw", (byte) 51);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_offersrematch", (byte) 70);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_offersrematch_unrated", (byte) 22);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_youofferrematch", (byte) 51);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_youofferrematch_unrated", (byte) 20);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_youofferdraw", (byte) 45);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_youresigned", (byte) 108);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_youresigned_rematch", (byte) 77);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_hasresignedandleft", (byte) 81);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_hasresigned_rematch", (byte) 89);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_hasresigned", (byte) 79);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_hasleft", (byte) 100);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_haswon", (byte) 70);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_youhavewon", (byte) 116);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_gamedrawn", (byte) 108);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_timeremaining", (byte) 41);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_x_turn", (byte) 94);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_yourturn", (byte) 56);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("gameover", (byte) 82);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_hidechat", (byte) 77);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_showchat_nounread", (byte) 65);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_showchat_unread1", (byte) 79);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mp_showchat_unread2", (byte) 80);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("click_to_quickchat", (byte) 116);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("autorespond", (byte) 83);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_help", (byte) 110);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_help_title", (byte) 118);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_help,0", (byte) 47);
                if (null != var2) {
                  HighscoreGroup.field_d[0] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_help,1", (byte) 109);
                if (var2 != null) {
                  HighscoreGroup.field_d[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_help,2", (byte) 62);
                if (null != var2) {
                  HighscoreGroup.field_d[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_help,3", (byte) 43);
                if (null != var2) {
                  HighscoreGroup.field_d[3] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_help,4", (byte) 39);
                if (var2 != null) {
                  HighscoreGroup.field_d[4] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_help,5", (byte) 111);
                if (null != var2) {
                  HighscoreGroup.field_d[5] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_keys,0", (byte) 22);
                if (var2 != null) {
                  CanvasRasterBufferFactory.field_c[0] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_keys,1", (byte) 29);
                if (null != var2) {
                  CanvasRasterBufferFactory.field_c[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_keys,2", (byte) 49);
                if (var2 != null) {
                  CanvasRasterBufferFactory.field_c[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_keys,3", (byte) 93);
                if (var2 != null) {
                  CanvasRasterBufferFactory.field_c[3] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_keys,4", (byte) 38);
                if (var2 != null) {
                  CanvasRasterBufferFactory.field_c[4] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("quickchat_shortcut_keys,5", (byte) 53);
                if (var2 != null) {
                  CanvasRasterBufferFactory.field_c[5] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("keychar_the_character_under_questionmark", (byte) 62);
                if (var2 != null) {
                  ReflectionCheckRequest.decodeCp1252Byte(false, var2[0]);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_noratings", (byte) 56);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_rating", (byte) 117);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_played", (byte) 49);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_won", (byte) 57);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_lost", (byte) 67);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_drawn", (byte) 114);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("benefits_fullscreen", (byte) 66);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("benefits_noadverts", (byte) 98);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("benefits_price", (byte) 21);
                if (param0 != 6) {
                  finished = true; return;
                }
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("members_expansion_benefits,0", (byte) 64);
                if (null != var2) {
                  NineSliceAndAchievementSupport.field_g[0] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("members_expansion_benefits,1", (byte) 108);
                if (var2 != null) {
                  NineSliceAndAchievementSupport.field_g[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("members_expansion_benefits,2", (byte) 113);
                if (var2 != null) {
                  NineSliceAndAchievementSupport.field_g[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("members_expansion_price_top", (byte) 34);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("members_expansion_price_bottom", (byte) 106);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_lost_seq,0", (byte) 63);
                if (null != var2) {
                  ExpandingPulseProjectile.field_db[0] = EmailValidationError.decodeCp1252Bytes(BitMathAndGameText.bitwiseXor(param0, 6), var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_lost_seq,1", (byte) 120);
                if (var2 != null) {
                  ExpandingPulseProjectile.field_db[1] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_lost_seq,2", (byte) 76);
                if (var2 != null) {
                  ExpandingPulseProjectile.field_db[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_lost_seq,3", (byte) 49);
                if (var2 != null) {
                  ExpandingPulseProjectile.field_db[3] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_lost", (byte) 89);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_restored", (byte) 58);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_please_check", (byte) 96);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_wait", (byte) 116);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_retry", (byte) 102);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_resume", (byte) 73);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_or", (byte) 108);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_exitfs", (byte) 77);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_exitfs_quit", (byte) 94);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_quit", (byte) 122);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_check_fs", (byte) 126);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("reconnect_check_nonfs", (byte) 62);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_accept_beforeaccept", (byte) 89);
                if (var2 != null) {
                  StartupAndHudText.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_button_accept", (byte) 32);
                if (var2 != null) {
                  AccountServiceResult.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_accept_afteraccept", (byte) 123);
                if (null != var2) {
                  LightningArc.field_mb = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_button_cancel", (byte) 76);
                if (var2 != null) {
                  PcmOutputWorker.field_i = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_accept_aftercancel", (byte) 27);
                if (var2 != null) {
                  LoginCredentials.field_c = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_accept_countdown_sing", (byte) 85);
                if (null != var2) {
                  IndexedSpriteState.field_j = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_accept_countdown_pl", (byte) 96);
                if (null != var2) {
                  AudioAndDisplayResourceSupport.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_nonmember", (byte) 119);
                if (var2 != null) {
                  AccountNameDecodingSupport.field_c = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_button_close", (byte) 27);
                if (null != var2) {
                  DropTargetWidgetContainer.field_J = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_button_members", (byte) 112);
                if (var2 != null) {
                  DialogFrameAndTextSupport.field_e = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_unavailable", (byte) 33);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_n = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_unavailable_try_signed_applet", (byte) 79);
                if (null != var2) {
                  IntrusiveNodeHashTable.field_d = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_focus", (byte) 27);
                if (var2 != null) {
                  ProgressSubmissionRequest.field_s = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_focus_or_resolution", (byte) 126);
                if (null != var2) {
                  AccountCreationResultPanel.field_Cb = EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_timeout", (byte) 17);
                if (var2 != null) {
                  StageDirector.field_A = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("fs_button_tryagain", (byte) 24);
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_ui_fs_countdown", (byte) 88);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mb_caption_title", (byte) 49);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mb_including_gamename", (byte) 16);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mb_full_access_1", (byte) 74);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mb_full_access_2", (byte) 60);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mb_achievement_count_1", (byte) 62);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mb_achievement_count_2", (byte) 28);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mb_exclusive_1", (byte) 25);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mb_exclusive_2", (byte) 94);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("me_extra_benefits", (byte) 19);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_friend_tip", (byte) 27);
                if (var2 != null) {
                  SkeletalAnimationFrameSet.field_s = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_friend_tip_multi", (byte) 25);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_mode_name,0", (byte) 106);
                if (var2 != null) {
                  DialogFrameAndHudResources.field_e[0] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_mode_name,1", (byte) 36);
                if (var2 != null) {
                  DialogFrameAndHudResources.field_e[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("hs_mode_name,2", (byte) 78);
                if (var2 != null) {
                  DialogFrameAndHudResources.field_e[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_mode_name,0", (byte) 50);
                if (var2 != null) {
                  AccountReconnectAndClientResources.field_c[0] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_mode_name,1", (byte) 81);
                if (var2 != null) {
                  AccountReconnectAndClientResources.field_c[1] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_mode_long_name,0", (byte) 61);
                if (var2 != null) {
                  ClientTimeAndListSupport.field_a[0] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("rating_mode_long_name,1", (byte) 18);
                if (var2 != null) {
                  ClientTimeAndListSupport.field_a[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_config_fixed_size", (byte) 44);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_config_resizable", (byte) 125);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_config_fullscreen", (byte) 74);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_config_done", (byte) 97);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_config_apply", (byte) 40);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_config_title", (byte) 125);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_config_instruction", (byte) 62);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("graphics_config_need_memory", (byte) 63);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("pleasewait_dotdotdot", (byte) 52);
                if (var2 != null) {
                  LightningArc.field_W = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("serviceunavailable", (byte) 93);
                if (null != var2) {
                  ParticleCloud.field_H = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("createtouse", (byte) 49);
                if (null != var2) {
                  IncomingChatMessage.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("achievementsoffline", (byte) 69);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(param0 ^ 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("warning", (byte) 41);
                if (var2 != null) {
                  EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("DEFAULT_PLAYER_NAME", (byte) 106);
                if (null != var2) {
                  AchievementUnlockEvent.field_o = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin1", (byte) 17);
                if (null != var2) {
                  AccountMessagesAndResultFactory.field_b = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin2,1", (byte) 93);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_k[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin2,2", (byte) 27);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_k[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin2,3", (byte) 24);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_k[3] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin2,4", (byte) 63);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_k[4] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin2,5", (byte) 29);
                if (var2 != null) {
                  ConfirmedEmailAvailabilityValidator.field_k[5] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin2,6", (byte) 68);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_k[6] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin2,7", (byte) 82);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_k[7] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin3,1", (byte) 95);
                if (null != var2) {
                  CachedTextureProvider.field_h[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin3,2", (byte) 85);
                if (var2 != null) {
                  CachedTextureProvider.field_h[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin3,3", (byte) 50);
                if (null != var2) {
                  CachedTextureProvider.field_h[3] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin3,4", (byte) 30);
                if (null != var2) {
                  CachedTextureProvider.field_h[4] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin3,5", (byte) 104);
                if (var2 != null) {
                  CachedTextureProvider.field_h[5] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin3,6", (byte) 52);
                if (null != var2) {
                  CachedTextureProvider.field_h[6] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin3,7", (byte) 28);
                if (var2 != null) {
                  CachedTextureProvider.field_h[7] = EmailValidationError.decodeCp1252Bytes(BitMathAndGameText.bitwiseXor(param0, 6), var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("discard", (byte) 96);
                if (var2 != null) {
                  InputAndContactSupport.field_a = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin4,1", (byte) 71);
                if (var2 != null) {
                  WeightedObjectCache.field_d[1] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin4,2", (byte) 30);
                if (null != var2) {
                  WeightedObjectCache.field_d[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin4,3", (byte) 22);
                if (var2 != null) {
                  WeightedObjectCache.field_d[3] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin4,4", (byte) 53);
                if (null != var2) {
                  WeightedObjectCache.field_d[4] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin4,5", (byte) 29);
                if (null != var2) {
                  WeightedObjectCache.field_d[5] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin4,6", (byte) 114);
                if (null != var2) {
                  WeightedObjectCache.field_d[6] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin4,7", (byte) 66);
                if (null != var2) {
                  WeightedObjectCache.field_d[7] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin_notloggedin", (byte) 28);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin_alternate,1", (byte) 124);
                if (null != var2) {
                  SkeletalAnimationRig.field_p[1] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin_alternate,2", (byte) 39);
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  SkeletalAnimationRig.field_p[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin_alternate,3", (byte) 118);
                if (null != var2) {
                  SkeletalAnimationRig.field_p[3] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin_alternate,4", (byte) 33);
                if (var2 != null) {
                  SkeletalAnimationRig.field_p[4] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin_alternate,5", (byte) 82);
                if (null != var2) {
                  SkeletalAnimationRig.field_p[5] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin_alternate,6", (byte) 126);
                if (null != var2) {
                  SkeletalAnimationRig.field_p[6] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("mustlogin_alternate,7", (byte) 76);
                if (null != var2) {
                  SkeletalAnimationRig.field_p[7] = EmailValidationError.decodeCp1252Bytes(BitMathAndGameText.bitwiseXor(param0, 6), var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,0", (byte) 82);
                if (var2 != null) {
                  StrongCacheEntry.field_w[0] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,1", (byte) 39);
                if (var2 != null) {
                  StrongCacheEntry.field_w[1] = EmailValidationError.decodeCp1252Bytes(param0 - 6, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,2", (byte) 68);
                if (var2 != null) {
                  StrongCacheEntry.field_w[2] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,3", (byte) 74);
                if (null != var2) {
                  StrongCacheEntry.field_w[3] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,4", (byte) 39);
                if (var2 != null) {
                  StrongCacheEntry.field_w[4] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,5", (byte) 124);
                if (var2 != null) {
                  StrongCacheEntry.field_w[5] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,6", (byte) 63);
                if (null != var2) {
                  StrongCacheEntry.field_w[6] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,7", (byte) 97);
                if (var2 != null) {
                  StrongCacheEntry.field_w[7] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,8", (byte) 28);
                if (null != var2) {
                  StrongCacheEntry.field_w[8] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,9", (byte) 74);
                if (var2 != null) {
                  StrongCacheEntry.field_w[9] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,10", (byte) 116);
                if (var2 != null) {
                  StrongCacheEntry.field_w[10] = EmailValidationError.decodeCp1252Bytes(BitMathAndGameText.bitwiseXor(param0, 6), var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,11", (byte) 41);
                if (null != var2) {
                  StrongCacheEntry.field_w[11] = EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("subscription_cost_monthly,12", (byte) 86);
                if (null != var2) {
                  StrongCacheEntry.field_w[12] = EmailValidationError.decodeCp1252Bytes(BitMathAndGameText.bitwiseXor(param0, 6), var2);
                }
                var2 = HighscoreGroup.readLocalizedMenuTextBytes("sentence_separator", (byte) 126);
                if (null != var2) {
                  EmailValidationError.decodeCp1252Bytes(0, var2);
                }
                MouseInput.field_a = null;
            }
            void run() {
                var3 = Confined.field_J ? 1 : 0;
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                  loadLoginPromptsAndSubscriptionText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2619_0 = (RuntimeException) (var2_ref);
                  stackIn_2619_1 = new StringBuilder().append("wb.E(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2620_2 = "null";
                  } else {
                    stackIn_2620_2 = "{...}";
                  }
                  throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_2619_0), ((StringBuilder) (Object) stackIn_2619_1).append(stackIn_2620_2).append(')').toString());
                }
                if (var3 != 0) {
                  var4 = GameAppletShell.field_k;
                  var4++;
                  GameAppletShell.field_k = var4;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final static void drawLoadingProgressToCanvas(java.awt.Canvas param0, int param1) {
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (IntrusiveNode.field_e == 11) {
            ProjectedBeam.runAccountConnectionCleanupHook((byte) -61);
          }
          AlternateNameLoginCredentials.showLoadingProgressDialog(AccountDiagnosticsAndInterfaceResources.field_b, AlternateNameLoginCredentials.field_o, ProxySocketConnector.field_h, -117);
          CanvasAndOverlaySupport.drawRasterToCanvas(0, param1, param0, -51);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("wb.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
