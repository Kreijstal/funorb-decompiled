/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    static String field_N;
    private int field_R;
    private FieldValidator field_O;
    private RgbSprite field_Q;
    private String field_P;

    final static void openAppletRelativePage(java.applet.Applet param0, String param1, int param2) {
        try {
          java.net.URL var3 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            try {
              var3 = new java.net.URL(param0.getCodeBase(), param1);
              var3 = DisplayNameSelectionPanel.a(param0, var3, -1);
              IntrusiveDeque.a(param0, -25573, var3.toString(), true);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = (Exception) (Object) decompiledCaughtException;
              var3_ref.printStackTrace();
            }
            if (param2 >= -5) {
              ValidationStatusWidget.clearStaticReferences((byte) -124);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var3_ref2;
            stackIn_8_1 = new StringBuilder().append("pa.D(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        try {
          this.field_R = this.field_R + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "pa.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static int a(String param0, AccountRequestText param1, AccountRequestText param2, int param3, int param4, int param5, boolean param6) {
        int var12 = 0;
        int stackIn_5_0 = 0;
        PacketBuffer stackIn_10_0 = null;
        int stackIn_10_1 = 0;
        String stackIn_11_2 = null;
        PacketBuffer stackIn_13_0 = null;
        int stackIn_13_1 = 0;
        String stackIn_14_2 = null;
        int stackIn_34_0 = 0;
        int stackIn_43_0 = 0;
        int stackIn_52_0 = 0;
        int stackIn_60_0 = 0;
        int stackIn_64_0 = 0;
        RuntimeException stackIn_67_0 = null;
        StringBuilder stackIn_67_1 = null;
        String stackIn_68_2 = null;
        StringBuilder stackIn_70_1 = null;
        String stackIn_71_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var13 = 0;
        String var14 = null;
        CharSequence var15 = null;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = Main.field_T;
        try {
          var14 = param1.getText(0);
          var8 = param2.getText(0);
          if (null == GameConnectionState.field_j &&
            !DisplayMode.a(100, false)) {
            stackIn_5_0 = -1;
            return stackIn_5_0;
          }
          if (ByteArrayStore.field_a == ra.field_b) {
            ni.field_f = null;
            NetworkArchiveRequest.field_r.position = 0;
            if (param0 != null) {
              var9 = 0;
              gh.field_h.position = 0;
              if (param6) {
                var9 = var9 | 1;
              }
              gh.field_h.writeInt(-246, WeightedObjectCache.field_a.nextInt());
              gh.field_h.writeInt(-246, WeightedObjectCache.field_a.nextInt());
              gh.field_h.writePrefixedString(744825352, var14);
              gh.field_h.writePrefixedString(744825352, var8);
              var15 = (CharSequence) ((Object) param0);
              gh.field_h.writePrefixedString(744825352, sh.a(var15, (byte) -128));
              gh.field_h.writeShort(param3, 26040);
              gh.field_h.writeByte(param5 ^ -9455, param4);
              gh.field_h.writeByte(-9469, var9);
              NetworkArchiveRequest.field_r.writeByte(-9469, 18);
              NetworkArchiveRequest.field_r.position = NetworkArchiveRequest.field_r.position + 2;
              var10 = NetworkArchiveRequest.field_r.position;
              var11_ref_String = bi.readSavedAppletSettings((byte) -27, PasswordValidator.g(-119));
              if (var11_ref_String == null) {
                var11_ref_String = "";
              }
              NetworkArchiveRequest.field_r.writeString(var11_ref_String, 19235);
              lf.a(wd.field_c, NetworkArchiveRequest.field_r, id.field_c, (byte) -75, gh.field_h);
              NetworkArchiveRequest.field_r.backpatchShortLength(NetworkArchiveRequest.field_r.position - var10, -27308);
            } else {
              gh.field_h.position = 0;
              gh.field_h.writeInt(-246, WeightedObjectCache.field_a.nextInt());
              gh.field_h.writeInt(param5 - 264, WeightedObjectCache.field_a.nextInt());
              stackIn_10_0 = gh.field_h;
              stackIn_10_1 = 744825352;
              if (!param1.shouldSubmitText(true)) {
                stackIn_11_2 = "";
              } else {
                stackIn_11_2 = var14;
              }
              ((PacketBuffer) (Object) stackIn_10_0).writePrefixedString(stackIn_10_1, stackIn_11_2);
              stackIn_13_0 = gh.field_h;
              stackIn_13_1 = 744825352;
              if (param2.shouldSubmitText(true)) {
                stackIn_14_2 = var8;
              } else {
                stackIn_14_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_13_0).writePrefixedString(stackIn_13_1, stackIn_14_2);
              NetworkArchiveRequest.field_r.writeByte(-9469, 16);
              NetworkArchiveRequest.field_r.position = NetworkArchiveRequest.field_r.position + 1;
              var9 = NetworkArchiveRequest.field_r.position;
              lf.a(wd.field_c, NetworkArchiveRequest.field_r, id.field_c, (byte) -75, gh.field_h);
              NetworkArchiveRequest.field_r.backpatchByteLength(NetworkArchiveRequest.field_r.position - var9, 8049);
            }
            LoginCredentialType.a((byte) -97, -1);
            ra.field_b = kg.field_c;
          }
          if (kg.field_c == ra.field_b &&
            OutlinedTextWidgetRenderer.a(1, (byte) 122)) {
            var9Lifetime1 = EmailFormatValidator.field_j.readUnsignedByte(72);
            EmailFormatValidator.field_j.position = 0;
            if (var9Lifetime1 >= 100 &&
              105 >= var9Lifetime1) {
              ll.field_f = new String[var9Lifetime1 - 100];
              ra.field_b = ContentTransitionDialog.field_eb;
            } else {
              if (var9Lifetime1 == 248) {
                wf.setAppletStartupMarker((byte) -83, PasswordValidator.g(-126));
                e.field_a = ResourceArchive.field_i;
                GameConnectionCleanup.closeGameConnection((byte) -127);
                UiWidget.field_w = false;
                stackIn_34_0 = var9Lifetime1;
                return stackIn_34_0;
              }
              if (var9Lifetime1 != 99) {
                ra.field_b = kb.field_a;
                IncomingPacketState.field_a = -1;
                WeightedCacheEntry.field_l = var9Lifetime1;
              } else {
                OutlinedTextWidgetRenderer.a(ia.b(param5 - 23), (byte) 119);
                ni.field_f = new Boolean(FlatCheckboxRenderer.readBooleanByte(-2, EmailFormatValidator.field_j));
                EmailFormatValidator.field_j.position = 0;
              }
            }
          }
          if (ContentTransitionDialog.field_eb == ra.field_b) {
            var9Lifetime2 = 2;
            if (OutlinedTextWidgetRenderer.a(var9Lifetime2, (byte) 120)) {
              var10Lifetime1 = EmailFormatValidator.field_j.readUnsignedShort((byte) 72);
              EmailFormatValidator.field_j.position = 0;
              if (OutlinedTextWidgetRenderer.a(var10Lifetime1, (byte) 124)) {
                var11 = ll.field_f.length;
                for (var12 = 0; var12 < var11; var12++) {
                  ll.field_f[var12] = EmailFormatValidator.field_j.readPrefixedString(-74);
                }
                GameConnectionCleanup.closeGameConnection((byte) -125);
                UiWidget.field_w = false;
                stackIn_43_0 = 100 + var11;
                return stackIn_43_0;
              }
            }
          }
          if (kb.field_a == ra.field_b &&
            ValidationStatusIcon.readVariablePacketLength(false)) {
            if (255 != WeightedCacheEntry.field_l) {
              e.field_a = EmailFormatValidator.field_j.readString(false);
            } else {
              var9_ref_String = EmailFormatValidator.field_j.readNullableString((byte) 29);
              if (var9_ref_String != null) {
                UiWidget.writeAppletSettingsCookie(PasswordValidator.g(param5 - 146), 0, var9_ref_String);
              }
            }
            GameConnectionCleanup.closeGameConnection((byte) -128);
            UiWidget.field_w = false;
            stackIn_52_0 = WeightedCacheEntry.field_l;
            return stackIn_52_0;
          }
          if (GameConnectionState.field_j == null) {
            if (UiWidget.field_w) {
              if (we.a((byte) 79) > 30000L) {
                e.field_a = ImageProducerRasterBuffer.field_k;
              } else {
                e.field_a = e.field_f;
              }
              UiWidget.field_w = false;
              stackIn_60_0 = 249;
              return stackIn_60_0;
            }
            var9Lifetime3 = MouseInputHandler.field_e;
            MouseInputHandler.field_e = AccountNameAvailabilityValidator.field_l;
            AccountNameAvailabilityValidator.field_l = var9Lifetime3;
            UiWidget.field_w = true;
          }
          if (param5 != 18) {
            field_N = (String) null;
          }
          stackIn_64_0 = -1;
          return stackIn_64_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_67_0 = var7;
          stackIn_67_1 = new StringBuilder().append("pa.F(");
          if (param0 == null) {
            stackIn_68_2 = "null";
          } else {
            stackIn_68_2 = "{...}";
          }
          stackIn_70_1 = ((StringBuilder) (Object) stackIn_67_1).append(stackIn_68_2).append(',');
          if (param1 == null) {
            stackIn_71_2 = "null";
          } else {
            stackIn_71_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(',');
          if (param2 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_67_0), ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static CoverageBitmapFont createBitmapFontFromDecodedGlyphs(byte[] param0, int param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return (CoverageBitmapFont) (stackIn_2_0);
          }
          if (param1 != -1) {
            field_N = (String) null;
          }
          var2 = new CoverageBitmapFont(param0, kb.field_c, FullscreenNoticeType.field_b, NetworkArchiveRequest.field_q, hb.field_a, ImageProducerRasterBuffer.field_i, EmailFormatValidator.field_k);
          rh.clearDecodedSpriteData(-41);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("pa.I(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, dj.getDefaultLabelRenderer(31959));
        try {
          this.field_O = param0;
          this.field_P = param1;
          this.setBounds(param5, param3, param4, param2, true);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "pa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final String getTooltipText(byte param0) {
        if (param0 == -79) {
          return null;
        }
        return (String) null;
    }

    final boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > 71) {
            return false;
          }
          this.field_O = (FieldValidator) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("pa.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void i(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        BitPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var9 = null;
        int[] var10 = null;
        BitPacketBuffer var11 = null;
        int[] var12 = null;
        rc var13 = null;
        rc var14 = null;
        AchievementSubmission var15 = null;
        int[] var16 = null;
        var8 = Main.field_T;
        try {
          var11 = EmailFormatValidator.field_j;
          var2 = var11.readUnsignedByte(param0 ^ -121);
          if (var2 == param0) {
            var10 = eg.a(-60);
            var16 = var10;
            var12 = var16;
            var3 = var12;
            var9 = var10;
            var4 = var9;
            var5 = var11;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte(-124);
            for (var7 = 0; var7 < var6; var7++) {
              var9[var7] = ((PacketBuffer) ((Object) var5)).readInt((byte) 127);
            }
            var13 = (rc) (HuffmanDecoder.field_b.beginForward((byte) 74));
            if (var13 == null) {
              GameConnectionCleanup.closeGameConnection((byte) -127);
              return;
            }
            var13.field_p = var3;
            var13.field_j = true;
            var13.field_h = var16[0];
            var13.unlink(87);
            return;
          }
          if (var2 == 1) {
            var15 = (AchievementSubmission) (IntrusiveNodeHashTable.field_c.beginForward((byte) 74));
            if (var15 == null) {
              GameConnectionCleanup.closeGameConnection((byte) -128);
              return;
            }
            var15.unlink(param0 ^ 121);
          } else {
            if (var2 != 2) {
              DebouncedFieldValidator.a((Throwable) null, (byte) 70, "A1: " + TooltipStyle.formatIncomingPacketDiagnostics((byte) 92));
              GameConnectionCleanup.closeGameConnection((byte) -128);
            } else {
              var14 = (rc) (HuffmanDecoder.field_b.beginForward((byte) 74));
              if (var14 == null) {
                GameConnectionCleanup.closeGameConnection((byte) -126);
                return;
              }
              var14.field_p = eg.a(85);
              var14.field_h = var14.field_p[0];
              var14.field_j = true;
              var14.unlink(118);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "pa.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -47) {
          return;
        }
        field_N = null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        String var5;
        sg var6;
        TextWidgetRenderer var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        UiWidget var14;
        RgbSprite var15;
        RgbSprite var16;
        RgbSprite var17;
        sg var6Lifetime1;
        var13 = Main.field_T;
        var6 = this.field_O.getValidationStatus(true);
        if (var6 != MarkerSliderRenderer.field_b &&
          var6 != SocketArchiveNetworkClient.field_n) {
          var5 = this.field_O.getValidationMessage(param2 ^ -26767);
          if (var5 == null) {
            var5 = this.field_P;
          }
        } else {
          var5 = AlphaWidgetContainer.field_C;
        }
        if (!var5.equals(this.field_r)) {
          this.field_r = var5;
          this.rebuildHotspotBounds((byte) 5);
        }
        super.drawWidget(param0, param1, param2 ^ 0, param3);
        var6Lifetime1 = this.field_O.getValidationStatus(true);
        var8 = (TextWidgetRenderer) ((Object) this.field_v);
        var9 = this.field_o + param0;
        var10 = var8.getTextOriginY((UiWidget) (this), -1815612287, param1) + (var8.getTextLayout((byte) 92, (UiWidget) (this)).getLayoutHeight(0) >> 1);
        if (param2 != -1) {
          var14 = (UiWidget) null;
          this.takeFocus(-10, (UiWidget) null);
        }
        if (MarkerSliderRenderer.field_b != var6Lifetime1 &&
          SocketArchiveNetworkClient.field_n != var6Lifetime1) {
          if (ArchiveProvider.field_b == var6Lifetime1) {
            var16 = gh.field_n[2];
            var16.drawAdditive(var9, -(var16.field_o >> 1) + var10, 256);
          } else if (ii.field_e == var6Lifetime1) {
            var15 = gh.field_n[1];
            var15.drawAdditive(var9, -(var15.field_o >> 1) + var10, 256);
          }
        } else {
          var17 = gh.field_n[0];
          var11 = var17.field_l << 1;
          var12 = var17.field_k << 1;
          if (this.field_Q != null &&
            var11 <= this.field_Q.field_p &&
            var12 <= this.field_Q.field_o) {
            LeaderboardDataRequest.pushSpriteRasterTarget(-60, this.field_Q);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_Q = new RgbSprite(var11, var12);
            LeaderboardDataRequest.pushSpriteRasterTarget(-33, this.field_Q);
          }
          var17.drawRotatedAbout(112, 144, var17.field_l << 4, var17.field_k << 4, -this.field_R << 10, 4096);
          gg.popRasterState(14756);
          this.field_Q.drawAdditive(var9 - (var17.field_l >> 1), var10 - var17.field_k, 256);
        }
    }

    static {
        field_N = "Unfortunately you are not eligible to create an account.";
    }
}
