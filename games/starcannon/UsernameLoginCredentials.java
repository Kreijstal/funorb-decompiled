/*
 * Decompiled by CFR-JS 0.4.0.
 */
class UsernameLoginCredentials extends LoginCredentials {
    private String field_e;
    private long field_g;
    static int field_i;
    static AccountCreationPhaseAndText field_f;
    static int[] field_h;

    final static boolean readBooleanBit(int param0, BitPacketBuffer param1) {
        RuntimeException var2 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -2) {
            UsernameLoginCredentials.clearSessionMenuState((byte) -112);
          }
          stackIn_5_0 = (1 == param1.readBits(8, 1));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("od.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static BinaryBitmapFont loadBitmapFontByName(String param0, ResourceArchive param1, String param2, int param3, ResourceArchive param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        BinaryBitmapFont stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -1) {
            field_h = (int[]) null;
          }
          var5_int = param1.getGroupIdByName(param0, false);
          var6 = param1.getFileIdByName(param2, true, var5_int);
          stackIn_3_0 = RegistrationAgreementPane.loadBitmapFontById(var5_int, param1, var6, (byte) -124, param4);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("od.M(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final void writeCredentials(byte param0, PacketBuffer param1) {
        try {
          if (param0 != 69) {
            this.field_e = (String) null;
          }
          param1.writeLong(true, this.field_g);
          param1.writeBase38String((byte) -86, this.field_e);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "od.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 69) {
          return;
        }
        field_f = null;
        field_h = null;
    }

    final static void transitionToMenu(int param0, int param1, boolean param2) {
        int stackIn_14_0 = 0;
        int stackIn_29_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_59_0 = 0;
        if (param0 <= -97) {
          MeshProjectionAndWidgetDefaults.field_c = 0;
          ValidationStatusWidget.field_L = param1;
          if (StarCannon.field_z != -1) {
            if (StarCannon.field_z == 7) {
              DirectByteStorage.resetMembershipSlideshow(0, param2);
            }
            if (param1 >= 0) {
              IndexedSpriteLoadingAndMenuGraphics.field_a[ValidationStatusWidget.field_L].initializeMenuSelection(param2, 0);
            }
            if (param1 != 1) {
              return;
            }
            stackIn_59_0 = (AccountMenuAndOfferState.field_d > 0) ? 0 : 7;
            ProgressDialog.field_cb = stackIn_59_0;
          } else {
            MeshProjectionAndWidgetDefaults.field_c = 25;
            if (StarCannon.field_z == 7) {
              DirectByteStorage.resetMembershipSlideshow(0, param2);
            }
            if (param1 >= 0) {
              IndexedSpriteLoadingAndMenuGraphics.field_a[ValidationStatusWidget.field_L].initializeMenuSelection(param2, 0);
            }
            if (param1 != 1) {
              return;
            }
            stackIn_45_0 = (AccountMenuAndOfferState.field_d > 0) ? 0 : 7;
            ProgressDialog.field_cb = stackIn_45_0;
          }
        } else {
          field_i = -12;
          MeshProjectionAndWidgetDefaults.field_c = 0;
          ValidationStatusWidget.field_L = param1;
          if (StarCannon.field_z != -1) {
            if (StarCannon.field_z == 7) {
              DirectByteStorage.resetMembershipSlideshow(0, param2);
            }
            if (param1 >= 0) {
              IndexedSpriteLoadingAndMenuGraphics.field_a[ValidationStatusWidget.field_L].initializeMenuSelection(param2, 0);
            }
            if (param1 != 1) {
              return;
            }
            stackIn_14_0 = (AccountMenuAndOfferState.field_d > 0) ? 0 : 7;
            ProgressDialog.field_cb = stackIn_14_0;
          } else {
            MeshProjectionAndWidgetDefaults.field_c = 25;
            if (StarCannon.field_z == 7) {
              DirectByteStorage.resetMembershipSlideshow(0, param2);
            }
            if (param1 >= 0) {
              IndexedSpriteLoadingAndMenuGraphics.field_a[ValidationStatusWidget.field_L].initializeMenuSelection(param2, 0);
            }
            if (param1 != 1) {
              return;
            }
            stackIn_29_0 = (AccountMenuAndOfferState.field_d > 0) ? 0 : 7;
            ProgressDialog.field_cb = stackIn_29_0;
          }
        }
        if (7 != ProgressDialog.field_cb) {
          return;
        }
        DirectByteStorage.resetMembershipSlideshow(0, true);
    }

    final static void clearSessionMenuState(byte param0) {
        ChatRecordAndNameSuggestionText.field_c = null;
        RichTextLayout.field_n = null;
        BaseMenuWidgetStyle.field_q = null;
        StartupAndTriangleRenderingSupport.field_c = false;
        ArchiveFactoryAndPlayerNameState.field_b = null;
        if (param0 != 104) {
          UsernameLoginCredentials.transitionToMenu(-82, 126, false);
        }
    }

    UsernameLoginCredentials(long param0, String param1) {
        try {
          this.field_e = param1;
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "od.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    LoginCredentialType getCredentialType(byte param0) {
        if (param0 != 1) {
          return (LoginCredentialType) null;
        }
        return ScoreAndInputEventState.field_b;
    }

    static {
        field_f = new AccountCreationPhaseAndText();
    }
}
