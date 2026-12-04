/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    static IntrusiveDeque field_a;
    private long field_b;
    static String field_f;
    static QuickChatParameterType field_d;
    static DungeonTooltip field_e;
    static String field_g;
    static RgbSprite field_c;

    public final String getValidationMessage(boolean param0) {
        if (this.hasMissingInput(96)) {
          return null;
        }
        if (!param0) {
          this.field_b = 122L;
          if ((350L + this.field_b) <= DungeonAssetInitialization.correctedCurrentTimeMillis(-2456)) {
            return this.evaluateValidationMessage(63);
          }
          return null;
        }
        if ((350L + this.field_b) <= DungeonAssetInitialization.correctedCurrentTimeMillis(-2456)) {
          return this.evaluateValidationMessage(63);
        }
        return null;
    }

    final static void resetMembershipChoiceMenu(int param0, boolean param1) {
        ArchiveLoadStep.field_c = 0;
        if (param0 >= 82) {
          DisplayNameAvailabilityCheck.field_f = 0;
          WeightedCacheEntry.field_x = MenuFrameState.field_g;
          DecodedSpriteMetrics.field_e = 0;
          DungeonSoundEffectPlayback.field_i = new MenuSelectionInput(2);
          DungeonSoundEffectPlayback.field_i.initializeSelection(false, param1, -1, DungeonBuilderInterfaceSupport.findMembershipButtonAt(RaiderSelectionWidget.field_S, SpriteAnimation.field_h, 1));
          return;
        }
        field_d = (QuickChatParameterType) null;
        DisplayNameAvailabilityCheck.field_f = 0;
        WeightedCacheEntry.field_x = MenuFrameState.field_g;
        DecodedSpriteMetrics.field_e = 0;
        DungeonSoundEffectPlayback.field_i = new MenuSelectionInput(2);
        DungeonSoundEffectPlayback.field_i.initializeSelection(false, param1, -1, DungeonBuilderInterfaceSupport.findMembershipButtonAt(RaiderSelectionWidget.field_S, SpriteAnimation.field_h, 1));
    }

    public final FieldValidationState getValidationStatus(byte param0) {
        if (this.hasMissingInput(-51)) {
          return BufferedRandomAccessFile.field_g;
        }
        if (!((350L + this.field_b) <= DungeonAssetInitialization.correctedCurrentTimeMillis(-2456))) {
          return DecodedSpritePixelBuffers.field_s;
        }
        if (param0 <= -91) {
          return this.evaluateValidationStatus(false);
        }
        DebouncedFieldValidator.getActiveApplet(false);
        return this.evaluateValidationStatus(false);
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 == -1) {
          field_g = null;
          field_d = null;
          field_f = null;
          field_c = null;
          field_e = null;
          return;
        }
        field_a = (IntrusiveDeque) null;
        field_g = null;
        field_d = null;
        field_f = null;
        field_c = null;
        field_e = null;
    }

    public final void recordInputChange(int param0) {
        this.field_b = DungeonAssetInitialization.correctedCurrentTimeMillis(-2456);
        if (param0 != 2899) {
          DebouncedFieldValidator.clearStaticReferences(6);
        }
    }

    final static void increaseSoundEffectVolumeStep(byte param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (param0 < 34) {
          field_c = (RgbSprite) null;
          if (SoundEffectVolumeSettings.field_d >= 224) {
            OverheadDungeonViewport.setGlobalSoundEffectVolume(-93, 256);
            return;
          }
          var1 = SoundEffectVolumeSettings.field_d % 32;
          OverheadDungeonViewport.setGlobalSoundEffectVolume(-105, -var1 + (32 + SoundEffectVolumeSettings.field_d));
          return;
        }
        if (SoundEffectVolumeSettings.field_d >= 224) {
          OverheadDungeonViewport.setGlobalSoundEffectVolume(-93, 256);
          return;
        }
        var1Lifetime1 = SoundEffectVolumeSettings.field_d % 32;
        OverheadDungeonViewport.setGlobalSoundEffectVolume(-105, -var1Lifetime1 + (32 + SoundEffectVolumeSettings.field_d));
    }

    abstract String evaluateValidationMessage(int param0);

    final static java.applet.Applet getActiveApplet(boolean param0) {
        if (!param0) {
          return (java.applet.Applet) null;
        }
        if (null != HostedAppletResources.field_b) {
          return HostedAppletResources.field_b;
        }
        return (java.applet.Applet) ((Object) RememberedLoginMethod.field_c);
    }

    abstract FieldValidationState evaluateValidationStatus(boolean param0);

    static {
        field_a = new IntrusiveDeque();
        field_f = "Unfortunately we are unable to create an account for you at this time.";
        field_g = "OK";
        field_d = new QuickChatParameterType(4, 1, 1, 1);
    }
}
