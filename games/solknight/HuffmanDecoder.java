/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HuffmanDecoder {
    private int[] field_a;

    final static String getStartupLoadingStatusText(int param0) {
        if (RichTextWidget.field_R < 2) {
          return TextLayout.field_b;
        }
        if (param0 > -98) {
          return (String) null;
        }
        if (DefaultTextWidgetRenderer.field_c != null) {
          if (!DefaultTextWidgetRenderer.field_c.ensureIndexLoaded((byte) -121)) {
            return AppletFocusAndLocalizedStatus.field_a;
          }
          return InsetInputFieldRenderer.field_r;
        }
        if (!MusicPatchPcmStream.field_o.ensureIndexLoaded((byte) -121)) {
          return IsaacRandom.field_e;
        }
        if (!MusicPatchPcmStream.field_o.tryLoadGroupByName(2, "commonui")) {
          return AlternateUsernameLoginCredentials.field_i + " - " + MusicPatchPcmStream.field_o.getGroupLoadPercentByName(-1, "commonui") + "%";
        }
        if (!DelegatingCanvas.field_c.ensureIndexLoaded((byte) -121)) {
          return MenuPainterAndFontLoadingState.field_d;
        }
        if (!DelegatingCanvas.field_c.tryLoadGroupByName(2, "commonui")) {
          return ValidatedTextField.field_bb + " - " + DelegatingCanvas.field_c.getGroupLoadPercentByName(-1, "commonui") + "%";
        }
        if (!AccountCreationResultPanel.field_ub.ensureIndexLoaded((byte) -121)) {
          return LoginFieldRenderer.field_t;
        }
        if (!AccountCreationResultPanel.field_ub.tryLoadAllGroups(true)) {
          return TextHotspotBounds.field_j + " - " + AccountCreationResultPanel.field_ub.getArchiveLoadPercent((byte) -66) + "%";
        }
        return AccountFeedbackAndFrameHistory.field_g;
    }

    final int decodeHuffmanBytes(int param0, int param1, int param2, byte[] param3, int param4, byte[] param5) {
        int dupTemp$0 = 0;
        int incrementValue$1 = 0;
        int dupTemp$2 = 0;
        int incrementValue$3 = 0;
        int dupTemp$4 = 0;
        int incrementValue$5 = 0;
        int dupTemp$6 = 0;
        int incrementValue$7 = 0;
        int dupTemp$8 = 0;
        int incrementValue$9 = 0;
        int dupTemp$10 = 0;
        int incrementValue$11 = 0;
        int dupTemp$12 = 0;
        int incrementValue$13 = 0;
        int dupTemp$14 = 0;
        int incrementValue$15 = 0;
        int stackIn_3_0 = 0;
        int stackIn_62_0 = 0;
        RuntimeException stackIn_65_0 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        StringBuilder stackIn_68_1 = null;
        String stackIn_69_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        byte[] var12 = null;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        int var10Lifetime4;
        int var10Lifetime5;
        int var10Lifetime6;
        int var10Lifetime7;
        var11 = SolKnight.field_L ? 1 : 0;
        try {
          if (0 == param4) {
            stackIn_3_0 = 0;
            return stackIn_3_0;
          }
          var7_int = 0;
          if (param2 != 4) {
            var12 = (byte[]) null;
            this.decodeHuffmanBytes(71, -42, -78, (byte[]) null, -81, (byte[]) null);
          }
          param4 = param4 + param0;
          var8 = param1;
          scanLoop1: while (true) {
            var9 = param5[var8];
            if (var9 >= 0) {
              var7_int++;
            } else {
              var7_int = this.field_a[var7_int];
            }
            dupTemp$0 = this.field_a[var7_int];
            var10 = dupTemp$0;
            if (dupTemp$0 < 0) {
              incrementValue$1 = param0;
              param0++;
              param3[incrementValue$1] = (byte)(~var10);
              if (param4 <= param0) {
                break scanLoop1;
              }
              var7_int = 0;
            }
            if (0 == (64 & var9)) {
              var7_int++;
            } else {
              var7_int = this.field_a[var7_int];
            }
            dupTemp$2 = this.field_a[var7_int];
            var10Lifetime1 = dupTemp$2;
            if (dupTemp$2 < 0) {
              incrementValue$3 = param0;
              param0++;
              param3[incrementValue$3] = (byte)(~var10Lifetime1);
              if (param4 <= param0) {
                break scanLoop1;
              }
              var7_int = 0;
            }
            if ((var9 & 32) != 0) {
              var7_int = this.field_a[var7_int];
            } else {
              var7_int++;
            }
            dupTemp$4 = this.field_a[var7_int];
            var10Lifetime2 = dupTemp$4;
            if (dupTemp$4 < 0) {
              incrementValue$5 = param0;
              param0++;
              param3[incrementValue$5] = (byte)(~var10Lifetime2);
              if (param4 <= param0) {
                break scanLoop1;
              }
              var7_int = 0;
            }
            if ((var9 & 16) != 0) {
              var7_int = this.field_a[var7_int];
            } else {
              var7_int++;
            }
            dupTemp$6 = this.field_a[var7_int];
            var10Lifetime3 = dupTemp$6;
            if (dupTemp$6 < 0) {
              incrementValue$7 = param0;
              param0++;
              param3[incrementValue$7] = (byte)(~var10Lifetime3);
              if (param0 >= param4) {
                break scanLoop1;
              }
              var7_int = 0;
            }
            if ((8 & var9) != 0) {
              var7_int = this.field_a[var7_int];
            } else {
              var7_int++;
            }
            dupTemp$8 = this.field_a[var7_int];
            var10Lifetime4 = dupTemp$8;
            if (dupTemp$8 < 0) {
              incrementValue$9 = param0;
              param0++;
              param3[incrementValue$9] = (byte)(~var10Lifetime4);
              if (param0 >= param4) {
                break scanLoop1;
              }
              var7_int = 0;
            }
            if ((var9 & 4) == 0) {
              var7_int++;
            } else {
              var7_int = this.field_a[var7_int];
            }
            dupTemp$10 = this.field_a[var7_int];
            var10Lifetime5 = dupTemp$10;
            if (dupTemp$10 < 0) {
              incrementValue$11 = param0;
              param0++;
              param3[incrementValue$11] = (byte)(~var10Lifetime5);
              if (param0 >= param4) {
                return var8 - (-1 + param1);
              }
              var7_int = 0;
            }
            if ((2 & var9) != 0) {
              var7_int = this.field_a[var7_int];
            } else {
              var7_int++;
            }
            dupTemp$12 = this.field_a[var7_int];
            var10Lifetime6 = dupTemp$12;
            if (dupTemp$12 < 0) {
              incrementValue$13 = param0;
              param0++;
              param3[incrementValue$13] = (byte)(~var10Lifetime6);
              if (param4 <= param0) {
                break scanLoop1;
              }
              var7_int = 0;
            }
            if (0 == (var9 & 1)) {
              var7_int++;
            } else {
              var7_int = this.field_a[var7_int];
            }
            dupTemp$14 = this.field_a[var7_int];
            var10Lifetime7 = dupTemp$14;
            if (dupTemp$14 < 0) {
              incrementValue$15 = param0;
              param0++;
              param3[incrementValue$15] = (byte)(~var10Lifetime7);
              if (param4 <= param0) {
                break scanLoop1;
              }
              var7_int = 0;
            }
            var8++;
            continue;

          }
          stackIn_62_0 = var8 - (-1 + param1);
          return stackIn_62_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_65_0 = var7;
          stackIn_65_1 = new StringBuilder().append("mc.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          stackIn_68_1 = ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_69_2 = "null";
          } else {
            stackIn_69_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_65_0), ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(')').toString());
        }
    }

    final static ContactListEntry findContactInSecondaryListByName(String param0, byte param1) {
        String var2 = null;
        ContactListEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        ContactListEntry stackIn_3_0 = null;
        Object stackIn_10_0 = null;
        Object stackIn_13_0 = null;
        ContactListEntry stackIn_19_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = SolKnight.field_L ? 1 : 0;
        try {
          if (param1 != 105) {
            stackIn_3_0 = (ContactListEntry) null;
            return stackIn_3_0;
          }
          if (null == ContactLookupAndLoadingProgress.field_a) {
            return null;
          }
          if (param0 == null) {
            return null;
          }
          if (param0.length() == 0) {
            stackIn_10_0 = null;
            return (ContactListEntry) (stackIn_10_0);
          }
          var6 = (CharSequence) ((Object) param0);
          var2 = FullscreenFocusCanvas.normalizeAccountName(var6, -2);
          if (var2 == null) {
            stackIn_13_0 = null;
            return (ContactListEntry) (stackIn_13_0);
          }
          var3 = (ContactListEntry) (ContactLookupAndLoadingProgress.field_a.findFirstByKey((long)var2.hashCode(), true));
          while (true) {
            if (var3 == null) {
              return null;
            }
            var7 = (CharSequence) ((Object) var3.field_ib);
            var4 = FullscreenFocusCanvas.normalizeAccountName(var7, param1 ^ -105);
            if (!var4.equals(var2)) {
              var3 = (ContactListEntry) (ContactLookupAndLoadingProgress.field_a.nextNodeWithMatchingKey((byte) -9));
              continue;
            }
            break;
          }
          stackIn_19_0 = var3;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_24_0 = var2_ref;
          stackIn_24_1 = new StringBuilder().append("mc.A(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    private HuffmanDecoder() throws Throwable {
        throw new Error();
    }

    static {
    }
}
