/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ImageProducerRasterBuffer extends AwtRasterBuffer implements java.awt.image.ImageProducer, java.awt.image.ImageObserver {
    private java.awt.image.ImageConsumer field_l;
    static int field_h;
    static AccountCreationPhaseAndText field_i;
    private java.awt.image.ColorModel field_j;
    static String field_k;
    static String field_m;

    final void drawImage(int param0, int param1, java.awt.Graphics param2, int param3) {
        try {
          this.publishPixelsToConsumer(true);
          if (param3 != 19291) {
            java.awt.image.ImageConsumer var6 = (java.awt.image.ImageConsumer) null;
            this.requestTopDownLeftRightResend((java.awt.image.ImageConsumer) null);
          }
          param2.drawImage(this.field_c, param0, param1, (java.awt.image.ImageObserver) (this));
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mg.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void appendChatHistory(byte param0, ChatRecordAndNameSuggestionText param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        ChatRecordAndNameSuggestionText var6 = null;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = StarCannon.field_A;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            ByteStorage.field_b[var2_int] = 0;
          }
          if (param0 < 34) {
            var6 = (ChatRecordAndNameSuggestionText) null;
            ImageProducerRasterBuffer.appendChatHistory((byte) 71, (ChatRecordAndNameSuggestionText) null);
          }
          for (var2_intLifetime1 = 0; var2_intLifetime1 < EmailValidationAndDialogState.field_b; var2_intLifetime1++) {
            if (param1.field_q == ProgressDialog.field_bb[var2_intLifetime1].field_q) {
              dupTemp$3 = ProgressDialog.field_bb[var2_intLifetime1].getChatRetentionGroup(-128);
              ByteStorage.field_b[dupTemp$3] = ByteStorage.field_b[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param1.getChatRetentionGroup(-126);
          ByteStorage.field_b[dupTemp$0] = ByteStorage.field_b[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; var3 < EmailValidationAndDialogState.field_b; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (param1.field_q == ProgressDialog.field_bb[var3].field_q) {
              var4 = ProgressDialog.field_bb[var3].getChatRetentionGroup(-126);
              if (SocketArchiveNetworkClient.field_q < ByteStorage.field_b[var4]) {
                ByteStorage.field_b[var4] = ByteStorage.field_b[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              ProgressDialog.field_bb[incrementValue$2] = ProgressDialog.field_bb[var3];
            }
          }
          EmailValidationAndDialogState.field_b = var2_intLifetime2;
          fieldTemp$1 = EmailValidationAndDialogState.field_b;
          EmailValidationAndDialogState.field_b = EmailValidationAndDialogState.field_b + 1;
          ProgressDialog.field_bb[fieldTemp$1] = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("mg.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    public final synchronized void removeConsumer(java.awt.image.ImageConsumer param0) {
        try {
          if (param0 == this.field_l) {
            this.field_l = null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mg.removeConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void requestTopDownLeftRightResend(java.awt.image.ImageConsumer param0) {
    }

    private final synchronized void publishPixelsToConsumer(boolean param0) {
        if (null == this.field_l) {
          return;
        }
        this.field_l.setPixels(0, 0, this.field_d, this.field_b, this.field_j, this.field_g, 0, this.field_d);
        if (!param0) {
          return;
        }
        this.field_l.imageComplete(2);
    }

    public final synchronized boolean isConsumer(java.awt.image.ImageConsumer param0) {
        return param0 == this.field_l;
    }

    public final boolean imageUpdate(java.awt.Image param0, int param1, int param2, int param3, int param4, int param5) {
        RuntimeException var7 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_4_0 = var7;
          stackIn_4_1 = new StringBuilder().append("mg.imageUpdate(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static void writeRankingRequestPacket(boolean param0, SolidSpriteFactoryAndAppletState param1, int param2) {
        BitPacketBuffer var3 = null;
        try {
          if (!param0) {
            field_k = (String) null;
          }
          var3 = PlayfieldEffect.field_b;
          var3.writeCipheredByte((byte) 25, param2);
          var3.writeByte(param1.field_i, -50);
          var3.writeByte(param1.field_h, -123);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mg.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public final void startProduction(java.awt.image.ImageConsumer param0) {
        try {
          this.addConsumer(param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mg.startProduction(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static int computeCrc32Prefix(int param0, byte[] param1, byte param2) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 <= -64) {
            stackIn_4_0 = PendingAchievementStatusRequest.computeCrc32(0, param0, (byte) 93, param1);
            return stackIn_4_0;
          }
          stackIn_2_0 = -2;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("mg.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    ImageProducerRasterBuffer() {
    }

    final static int pollAccountDialogInputResult(byte param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_22_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          ArchiveProvider.field_b.processPointerInput((byte) -117, true, SecondaryNodeDequeIterator.field_h, AlternateUsernameLoginCredentials.field_j);
          ArchiveProvider.field_b.advanceDialogs(-10597);
          while (LabeledWidgetContainer.pollKeyEvent((byte) 107)) {
            ArchiveProvider.field_b.processKeyInput(MeshVertexData.field_B, -119, StarCannon.field_E);
          }
          if (AccountNameNormalization.field_a != -1) {
            var1_int = AccountNameNormalization.field_a;
            GraphicsAndResumeMenuLabels.setAccountDialogResult(-1, param0 + 78);
            stackIn_6_0 = var1_int;
            return stackIn_6_0;
          }
          if (LoginCredentialType.field_c) {
            stackIn_9_0 = 3;
            return stackIn_9_0;
          }
          if (param0 != -78) {
            field_i = (AccountCreationPhaseAndText) null;
          }
          if (AlphaWidgetContainer.field_x == MenuScreen.field_a) {
            stackIn_14_0 = 1;
            return stackIn_14_0;
          }
          if (!LoadingTextAndDialogState.field_a.hasValidationResponse(false)) {
            stackIn_18_0 = 1;
            return stackIn_18_0;
          }
          if (DualLinkNode.field_k != MenuScreen.field_a) {
            return -1;
          }
          stackIn_22_0 = 2;
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "mg.C(" + param0 + ')');
        }
    }

    final void initialize(int param0, int param1, java.awt.Component param2, int param3) {
        this.field_b = param3;
        this.field_g = new int[param1 * param3 + 1];
        this.field_d = param1;
        this.field_j = (java.awt.image.ColorModel) ((Object) new java.awt.image.DirectColorModel(32, 16711680, 65280, 255));
        this.field_c = param2.createImage((java.awt.image.ImageProducer) (this));
        this.publishPixelsToConsumer(true);
        param2.prepareImage(this.field_c, (java.awt.image.ImageObserver) (this));
        this.publishPixelsToConsumer(true);
        param2.prepareImage(this.field_c, (java.awt.image.ImageObserver) (this));
        this.publishPixelsToConsumer(true);
        param2.prepareImage(this.field_c, (java.awt.image.ImageObserver) (this));
        if (param0 != -9623) {
          return;
        }
        try {
          this.setAsRasterTarget(-122);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mg.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_i = null;
        field_m = null;
        if (param0 != 0) {
          field_k = (String) null;
        }
    }

    public final synchronized void addConsumer(java.awt.image.ImageConsumer param0) {
        try {
          this.field_l = param0;
          param0.setDimensions(this.field_d, this.field_b);
          param0.setProperties((Hashtable) null);
          param0.setColorModel(this.field_j);
          param0.setHints(14);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mg.addConsumer(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = "LANCE LASER - Switches the Nova Ray to use the tight beam of the lance laser.";
        field_i = new AccountCreationPhaseAndText();
        field_m = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
    }
}
