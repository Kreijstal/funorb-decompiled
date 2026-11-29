/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    static int field_j;
    DualLinkNode field_f;
    DualLinkNode field_g;
    long field_h;
    static String field_i;

    final static void resetAccountDialogs(int param0) {
        AccountModalState.field_d.closeAllDialogs(7920);
        if (AccountDialogAndAgeSupport.field_c == null) {
          AccountDialogAndAgeSupport.field_c = new ProgressDialog(AccountModalState.field_d, AccountModalState.field_a);
        }
        if (param0 == -1) {
          AccountModalState.field_d.showDialog((byte) 74, (UiWidget) (AccountDialogAndAgeSupport.field_c));
          return;
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_i = null;
        int var1 = 107 % ((param0 - 8) / 51);
    }

    final void unlinkSecondary(int param0) {
        if (this.field_g == null) {
          return;
        }
        this.field_g.field_f = this.field_f;
        this.field_f.field_g = this.field_g;
        this.field_f = null;
        if (param0 == -1) {
          this.field_g = null;
          return;
        }
        String[] var3 = (String[]) null;
        DualLinkNode.readMembershipOfferParameters(5, (byte) -99, (java.applet.Applet) null, (String[]) null, 44, -56);
        this.field_g = null;
    }

    final static void selectMenuPageWithReturnTarget(int param0, int param1, boolean param2, int param3) {
        RichTextWidget.field_O = 0;
        ValidationStatusWidget.field_S = param3;
        ProxyAuthenticationRequiredException.field_e = param0;
        if (!ConfirmedEmailAvailabilityValidator.isMenuPageSelected((byte) 112, ValidationStatusWidget.field_S)) {
          if (param1 != 2) {
            field_j = -61;
            return;
          }
          return;
        }
        int var4 = 0;
        if (ValidationStatusWidget.field_S == 7) {
          var4 = -1;
        }
        GameMenuState.field_cb[ValidationStatusWidget.field_S].initializeMenuSelection((byte) -108, var4, param2);
        if (ValidationStatusWidget.field_S != 7) {
          if (param1 != 2) {
            field_j = -61;
            return;
          }
          return;
        }
        ThreeSliceButtonPainter.initializeMembershipButtonSelection(0, param2);
        if (param1 == 2) {
          return;
        }
        field_j = -61;
    }

    final static void readMembershipOfferParameters(int param0, byte param1, java.applet.Applet param2, String[] param3, int param4, int param5) {
        int var8 = 0;
        String var6 = null;
        int var9 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        var9 = OrbDefence.field_D ? 1 : 0;
        try {
          AccountNameAndContactState.field_c = param2.getParameter("overxgames");
          if (AccountNameAndContactState.field_c == null) {
            AccountNameAndContactState.field_c = "0";
          }
          NodeHashTableIterator.field_a = param2.getParameter("overxachievements");
          if (NodeHashTableIterator.field_a == null) {
            NodeHashTableIterator.field_a = "0";
          }
          var6 = param2.getParameter("currency");
          if (var6 == null) {
            MenuSelectionInput.field_j = 2;
          } else {
            if (!SpriteGeometry.isDecimalInteger(10, (CharSequence) ((Object) var6))) {
              MenuSelectionInput.field_j = 2;
            } else {
              MenuSelectionInput.field_j = GameSocketAndNoticeTextSupport.parseDecimalInt(103, (CharSequence) ((Object) var6));
            }
          }
          ArchiveIndex.field_t = param0;
          var7 = -51 / ((param1 - 18) / 56);
          NodeHashTableIterator.field_d = param5;
          LoginPasswordSupport.field_a = param4;
          SecondaryNodeDeque.field_e = new RgbSprite[param3.length];
          for (var8 = 0; param3.length > var8; var8++) {
            SecondaryNodeDeque.field_e[var8] = new RgbSprite(317, 34);
          }
          ActiveCanvasSupport.field_c = param3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_18_0 = var6_ref;
          stackIn_18_1 = new StringBuilder().append("o.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    protected DualLinkNode() {
    }

    static {
        field_i = "CRC mismatch - unable to get a valid download. Please check any firewall/antivirus/filtering software.";
    }
}
