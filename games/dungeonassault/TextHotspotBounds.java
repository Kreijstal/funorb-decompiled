/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextHotspotBounds extends IntrusiveNode {
    int field_k;
    int field_r;
    static int[] field_s;
    static int[] field_n;
    static int field_j;
    static java.applet.Applet field_q;
    TextHotspotBounds field_o;
    int field_l;
    static int field_m;
    int field_p;
    int field_i;

    final static PcmSample findSoundSampleByName(String param0, int param1) {
        RuntimeException var2 = null;
        String var3 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_7_0 = null;
        Object stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (DualLinkNode.field_r.hasFileName(param0, "", (byte) -82)) {
            stackIn_3_0 = ProxySocketConnector.field_k.getMusicSampleByName(param0, (byte) 126, "");
            return stackIn_3_0;
          }
          if (GuestPlayConfirmationForm.field_W.hasFileName(param0, "", (byte) -82)) {
            stackIn_7_0 = ProxySocketConnector.field_k.getSoundEffectByName(param0, "", param1 + 47712);
            return stackIn_7_0;
          }
          if (param1 == -10396) {
            return null;
          }
          var3 = (String) null;
          TextHotspotBounds.findSoundSampleByName((String) null, 40);
          stackIn_11_0 = null;
          return (PcmSample) (stackIn_11_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("ci.A(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawGameOverlayChoices(byte param0) {
        int var3 = 0;
        int stackIn_19_0 = 0;
        int stackIn_22_0 = 0;
        String stackIn_27_0 = null;
        String stackIn_34_0 = null;
        SpriteFrameSkin stackIn_46_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        SpriteFrameSkin var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = DungeonAssault.field_K;
        try {
          if (param0 != -119) {
            return;
          }
          var1_int = ClientSocialListSupport.field_c;
          var2 = 0;
          if (AccountNameAvailabilityValidator.field_t == 2) {
            var3_long = -GameAppletShell.field_d + DungeonAssetInitialization.correctedCurrentTimeMillis(-2456);
            var2 = (int)((-var3_long + 10999L) / 1000L);
            if (var2 < 0) {
              var2 = 0;
            }
          }
          for (var3 = 0; var3 < DungeonRaidScreen.field_A.length; var3++) {
            var4 = ClientOverlayActionSupport.field_c[var3];
            if (var4 < 0) {
              var5 = MembershipBenefitsResources.field_a;
            } else {
              if (DungeonLocalizationResources.field_g.field_b == var4) {
                var5 = AgeValidator.field_p;
              } else {
                var5 = LogoMeshMaterial.field_c;
              }
            }
            var6 = DungeonRaidScreen.field_A[var3];
            if (2 == AccountNameAvailabilityValidator.field_t &&
              var2 == 1) {
              if (DungeonFrameDrawing.field_a.length < RaidActionResult.field_g.length) {
                stackIn_19_0 = RaidActionResult.field_g.length;
              } else {
                stackIn_19_0 = DungeonFrameDrawing.field_a.length;
              }
              var7 = stackIn_19_0;
              if (LoginRequestType.field_b.length <= RoomConstructionOptionWidget.field_Q.length) {
                stackIn_22_0 = RoomConstructionOptionWidget.field_Q.length;
              } else {
                stackIn_22_0 = LoginRequestType.field_b.length;
              }
              var8 = stackIn_22_0;
              if (6 <= var3 &&
                6 + var7 > var3) {
                if (-var7 + DungeonFrameDrawing.field_a.length + (var3 - 6) < 0) {
                  stackIn_27_0 = "";
                } else {
                  stackIn_27_0 = DungeonFrameDrawing.field_a[-var7 + (-6 + var3 + DungeonFrameDrawing.field_a.length)];
                }
                var6 = stackIn_27_0;
              }
              if (var3 >= var7 + 7 &&
                var8 + var7 + 7 > var3) {
                if (-7 + var3 - var7 >= RoomConstructionOptionWidget.field_Q.length) {
                  stackIn_34_0 = "";
                } else {
                  stackIn_34_0 = RoomConstructionOptionWidget.field_Q[-var7 + (-7 + var3)];
                }
                var6 = stackIn_34_0;
              }
            }
            if (var4 == -2) {
              var6 = Integer.toString(var2);
            }
            var7Lifetime1 = KeyboardInput.measureMenuTextWidth(!(var4 < 0), var6, -30633);
            var8Lifetime1 = -(var7Lifetime1 >> 1) + PasswordValidator.field_r;
            if (var4 >= 0) {
              if (DungeonLocalizationResources.field_g.field_b == var4) {
                stackIn_46_0 = MembershipBenefitsResources.field_d;
              } else {
                stackIn_46_0 = DungeonImageButton.field_G;
              }
              var9 = stackIn_46_0;
              var1_int = var1_int + field_j;
              if (var9 != null) {
                var9.drawFrame(var1_int, (RaiderDefinition.field_q << 1) + HighscorePlayerNameRecord.field_g, (InsetIconLabelRenderer.field_t << 1) + var7Lifetime1, 112, var8Lifetime1 - InsetIconLabelRenderer.field_t);
              }
              var1_int = var1_int + RaiderDefinition.field_q;
            }
            if (var4 < 0) {
              OverlayActionState.field_c.drawString(var6, var8Lifetime1, RaidRankingsQueue.field_g + var1_int, var5, -1);
              var1_int = var1_int + MasteryOrbTheme.field_a;
            } else {
              SavedRasterState.field_x.drawString(var6, var8Lifetime1, SavedRasterState.field_n + var1_int, var5, -1);
              var1_int = var1_int + (field_j + RaiderDefinition.field_q + HighscorePlayerNameRecord.field_g);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "ci.D(" + param0 + ')');
        }
    }

    final static long encodeBase37AccountName(CharSequence param0, int param1) {
        long stackIn_22_0 = 0L;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = DungeonAssault.field_K;
        try {
          var2_long = 0L;
          var4 = param0.length();
          var5 = 0;
          if (param1 != 2) {
            TextHotspotBounds.resetStaticState(-61);
          }
          while (var4 > var5) {
            var2_long = var2_long * 37L;
            var6 = param0.charAt(var5);
            if (65 <= var6 &&
              var6 <= 90) {
              var2_long = var2_long + (long)(-65 + (var6 + 1));
            } else if (var6 >= 97 &&
              122 >= var6) {
              var2_long = var2_long + (long)(-97 + (1 + var6));
            } else {
              if (var6 >= 48 &&
                var6 <= 57) {
                var2_long = var2_long + (long)(var6 - 21);
              }
            }
            if (177917621779460413L > var2_long) {
              var5++;
              continue;
            }
            break;
          }
          while (var2_long % 37L == 0L) {
            if (var2_long != 0L) {
              var2_long = var2_long / 37L;
              continue;
            }
            break;
          }
          stackIn_22_0 = var2_long;
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("ci.B(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_n = null;
        field_s = null;
        field_q = null;
        if (param0 <= 5) {
          field_j = -10;
        }
    }

    TextHotspotBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_k = param1;
        this.field_r = param0;
        this.field_l = param2;
        this.field_p = param4;
        this.field_i = param3;
    }

    static {
        field_s = new int[]{2, 3, 4, 5, 6, 7, 8, 9, 10};
    }
}
