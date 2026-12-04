/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AircraftDefinition {
    int heatReduction;
    int maximumHitPoints;
    double turnRate;
    static int field_k;
    int fireInterval;
    int aimSpread;
    int collisionRadius;
    double maximumSpeed;
    int gunPattern;
    double minimumSpeed;
    static long field_j;

    final PcmSample getEngineSample(byte obfuscationGuard) {
        if (BufferedRandomAccessFile.playerDefinition == this) {
          return ToggleBoxPainter.aircraftEngineSamples[0];
        }
        if (this == ValidatedTextField.field_N) {
          return ToggleBoxPainter.aircraftEngineSamples[1];
        }
        if (FramedTextFieldPainter.field_p == this) {
          return ToggleBoxPainter.aircraftEngineSamples[2];
        }
        if (this == ModalDialog.field_y) {
          return ToggleBoxPainter.aircraftEngineSamples[3];
        }
        if (MenuLabelAndSoundRandomState.field_g == this) {
          return ToggleBoxPainter.aircraftEngineSamples[4];
        }
        int var2 = -41 % ((obfuscationGuard + 5) / 58);
        if (EmailAvailabilityRequest.field_f == this) {
          return ToggleBoxPainter.aircraftEngineSamples[4];
        }
        if (LegacyOpenGlTexture1D.field_k == this) {
          return ToggleBoxPainter.aircraftEngineSamples[5];
        }
        if (this != OpenGlIndexBuffer.field_u) {
          throw new RuntimeException();
        }
        return ToggleBoxPainter.aircraftEngineSamples[6];
    }

    final static boolean hasAppletStartupMarker(int param0) {
        if (param0 != 0) {
          return false;
        }
        return AppletCookieAndAudioGroupSupport.isAppletStartupMarkerSet(EditableTextField.getActiveApplet(116), 61);
    }

    final RenderSprite[] getSprites(int obfuscationGuard) {
        if (BufferedRandomAccessFile.playerDefinition == this) {
          return HardwareCubeTextureProvider.aircraftSprites[0];
        }
        if (this == ValidatedTextField.field_N) {
          return HardwareCubeTextureProvider.aircraftSprites[1];
        }
        if (this == FramedTextFieldPainter.field_p) {
          return HardwareCubeTextureProvider.aircraftSprites[2];
        }
        if (obfuscationGuard != -32275) {
          this.toString();
          if (ModalDialog.field_y == this) {
            return HardwareCubeTextureProvider.aircraftSprites[3];
          }
          if (this == MenuLabelAndSoundRandomState.field_g) {
            return HardwareCubeTextureProvider.aircraftSprites[4];
          }
          if (EmailAvailabilityRequest.field_f == this) {
            return HardwareCubeTextureProvider.aircraftSprites[7];
          }
          if (LegacyOpenGlTexture1D.field_k == this) {
            return HardwareCubeTextureProvider.aircraftSprites[5];
          }
          if (this == OpenGlIndexBuffer.field_u) {
            return HardwareCubeTextureProvider.aircraftSprites[6];
          }
          throw new RuntimeException();
        }
        if (ModalDialog.field_y == this) {
          return HardwareCubeTextureProvider.aircraftSprites[3];
        }
        if (this == MenuLabelAndSoundRandomState.field_g) {
          return HardwareCubeTextureProvider.aircraftSprites[4];
        }
        if (EmailAvailabilityRequest.field_f == this) {
          return HardwareCubeTextureProvider.aircraftSprites[7];
        }
        if (LegacyOpenGlTexture1D.field_k == this) {
          return HardwareCubeTextureProvider.aircraftSprites[5];
        }
        if (this == OpenGlIndexBuffer.field_u) {
          return HardwareCubeTextureProvider.aircraftSprites[6];
        }
        throw new RuntimeException();
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    AircraftDefinition(double turnRate, int fireInterval, int heatReduction, int aimSpread, int maximumHitPoints, double nominalMinimumSpeed, double nominalMaximumSpeed, int collisionRadius, int gunPattern) {
        this.collisionRadius = collisionRadius;
        this.minimumSpeed = nominalMinimumSpeed / 2.0;
        this.heatReduction = heatReduction;
        this.maximumSpeed = nominalMaximumSpeed / 2.0;
        this.aimSpread = aimSpread;
        this.turnRate = turnRate;
        this.gunPattern = gunPattern;
        this.maximumHitPoints = maximumHitPoints;
        this.fireInterval = fireInterval;
    }

    static {
        field_k = 0;
    }
}
