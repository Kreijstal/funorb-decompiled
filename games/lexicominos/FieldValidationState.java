/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FieldValidationState {
    static int field_f;
    static int field_b;
    static NineSliceFrame field_d;
    static String field_a;
    static boolean field_e;
    static int field_g;
    static String field_c;

    final static void showAccountLoginResult(int param0, byte param1, String param2) {
        int var4 = 0;
        try {
          AccountRequestValue.field_d = false;
          SectorCacheStore.field_g = false;
          int var3_int = 38 / ((-9 - param1) / 61);
          if (null != AccountDialogState.field_a &&
            AccountDialogState.field_a.field_D) {
            var4 = 1;
            if (param0 != 8) {
            } else {
              param0 = 2;
              if (DualLinkNode.field_k) {
                param2 = Base37LoginCredentials.field_j;
              } else {
                param2 = DropTargetWidgetContainer.field_C;
              }
              PackedWordDictionary.field_b.setAccountAndClearPassword(3, AwtRasterBuffer.field_d);
            }
            if (param0 == 10) {
              var4 = 0;
              SocketArchiveNetworkClient.showEmailLoginForm(-94);
            }
            if (var4 != 0) {
              if (SectorCacheStore.field_g) {
                param2 = MouseInputHandler.substituteIndexedPlaceholders(new String[]{param2}, Lexicominos.field_F, false);
              }
              if (StatefulSpriteWidgetStyle.field_w) {
                param2 = GradientPanelPainter.field_u;
              }
              AccountDialogState.field_a.showResult(-109, param0, param2);
            }
            if (param0 != 256) {
              if (param0 == 10) {
                return;
              }
              if (DualLinkNode.field_k) {
                return;
              }
              PackedWordDictionary.field_b.clearCredentials((byte) -100);
            }
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "sc.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setInterfaceThemeColors(int param0, int param1, int param2, int param3) {
        MatchingFieldValidator.field_n = param1;
        if (param0 >= -32) {
          return;
        }
        SecondaryNodeDequeIterator.field_c = param2;
        BoundedRandomAccessFile.field_b = param3;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        int var1 = -110 / ((-24 - param0) / 45);
        field_d = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_a = "Confirm Password: ";
        field_f = 0;
        field_e = false;
    }
}
