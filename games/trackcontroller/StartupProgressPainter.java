/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupProgressPainter {
    static int field_a;
    static Archive field_b;

    final static void drawStartupProgressBar(boolean param0, int param1, java.awt.Color param2, String param3, byte param4) {
        Exception exception = null;
        Exception var5 = null;
        RuntimeException var5_ref = null;
        int var7 = 0;
        int var8 = 0;
        java.awt.Graphics var9 = null;
        java.awt.Graphics var10 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var9 = QuickChatPhraseCache.field_f.getGraphics();
            if (SpriteBackedButtonRenderer.field_s == null) {
              SpriteBackedButtonRenderer.field_s = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param4 > -43) {
              return;
            }
            if (param0) {
              var9.setColor(java.awt.Color.black);
              var9.fillRect(0, 0, AccountCreationResultPanel.field_pb, AccountCreationAndLoadingSupport.field_b);
            }
            if (param2 == null) {
              param2 = new java.awt.Color(140, 17, 17);
            }
            try {
              if (WeightedObjectCache.field_i == null) {
                WeightedObjectCache.field_i = QuickChatPhraseCache.field_f.createImage(304, 34);
              }
              var10 = WeightedObjectCache.field_i.getGraphics();
              var10.setColor(param2);
              var10.drawRect(0, 0, 303, 33);
              var10.fillRect(2, 2, 3 * param1, 30);
              var10.setColor(java.awt.Color.black);
              var10.drawRect(1, 1, 301, 31);
              var10.fillRect(2 + 3 * param1, 2, -(3 * param1) + 300, 30);
              var10.setFont(SpriteBackedButtonRenderer.field_s);
              var10.setColor(java.awt.Color.white);
              var10.drawString(param3, (304 - param3.length() * 6) / 2, 22);
              var9.drawImage(WeightedObjectCache.field_i, AccountCreationResultPanel.field_pb / 2 - 152, AccountCreationAndLoadingSupport.field_b / 2 - 18, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              exception = (Exception) (Object) decompiledCaughtException;
              var7 = -152 + AccountCreationResultPanel.field_pb / 2;
              var8 = AccountCreationAndLoadingSupport.field_b / 2 - 18;
              var9.setColor(param2);
              var9.drawRect(var7, var8, 303, 33);
              var9.fillRect(var7 + 2, var8 + 2, param1 * 3, 30);
              var9.setColor(java.awt.Color.black);
              var9.drawRect(var7 + 1, var8 + 1, 301, 31);
              var9.fillRect(var7 + 2 + param1 * 3, 2 + var8, -(3 * param1) + 300, 30);
              var9.setFont(SpriteBackedButtonRenderer.field_s);
              var9.setColor(java.awt.Color.white);
              var9.drawString(param3, var7 + (304 - param3.length() * 6) / 2, 22 + var8);
            }
            if (null == InterfaceFontAndSpriteResources.field_c) {
              return;
            }
            var9.setFont(SpriteBackedButtonRenderer.field_s);
            var9.setColor(java.awt.Color.white);
            var9.drawString(InterfaceFontAndSpriteResources.field_c, AccountCreationResultPanel.field_pb / 2 - 6 * InterfaceFontAndSpriteResources.field_c.length() / 2, AccountCreationAndLoadingSupport.field_b / 2 - 26);
            return;
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (Exception) (Object) decompiledCaughtException;
            QuickChatPhraseCache.field_f.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_21_0 = var5_ref;
          stackIn_21_1 = new StringBuilder().append("fb.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void detachMouseListeners(int param0, java.awt.Component param1) {
        try {
          param1.removeMouseListener(ConfirmedEmailAvailabilityValidator.mouseHandler);
          param1.removeMouseMotionListener(ConfirmedEmailAvailabilityValidator.mouseHandler);
          param1.removeFocusListener(ConfirmedEmailAvailabilityValidator.mouseHandler);
          if (param0 >= -99) {
            StartupProgressPainter.resetStaticState(-114);
          }
          ContentTransitionDialog.liveMouseButton = 0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "fb.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void resetStaticState(int param0) {
        if (param0 != 30580) {
          field_a = -63;
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
    }
}
