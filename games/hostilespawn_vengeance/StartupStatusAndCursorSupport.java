/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupStatusAndCursorSupport {
    final static boolean supportsCustomCursor(byte param0) {
        if (param0 >= -91) {
          StartupStatusAndCursorSupport.supportsCustomCursor((byte) 35);
          return VolumeRampingMidiPcmStream.field_eb != null ? true : false;
        }
        return VolumeRampingMidiPcmStream.field_eb != null ? true : false;
    }

    final static String getStartupStatusMessage(int param0) {
        if (param0 <= 29) {
          return (String) null;
        }
        if (!(AxisScrollbar.field_Kb >= 2)) {
          return MouseWheelInput.field_b;
        }
        if (GameCanvas.field_d != null) {
          if (GameCanvas.field_d.ensureIndexLoaded(-15879)) {
            return StartupCanvasAndEntityShadows.field_b;
          }
          return LogoMeshMaterial.field_j;
        }
        if (!ModalDialogUiState.field_c.ensureIndexLoaded(-15879)) {
          return PendingServerRequest.field_h;
        }
        if (!ModalDialogUiState.field_c.tryLoadGroupByName(-8088, "commonui")) {
          return WeightedCacheEntry.field_r + " - " + ModalDialogUiState.field_c.getGroupLoadPercentByName(123, "commonui") + "%";
        }
        if (!RichTextLayout.field_m.ensureIndexLoaded(-15879)) {
          return MenuWidgetNode.field_r;
        }
        if (!RichTextLayout.field_m.tryLoadGroupByName(-8088, "commonui")) {
          return FrameTimer.field_a + " - " + RichTextLayout.field_m.getGroupLoadPercentByName(119, "commonui") + "%";
        }
        if (!AccountValidationError.field_b.ensureIndexLoaded(-15879)) {
          return ProgressMessageDialog.field_qb;
        }
        if (!AccountValidationError.field_b.tryLoadAllGroups(0)) {
          return PositionalAmbientSoundLoop.field_j + " - " + AccountValidationError.field_b.getArchiveLoadPercent(0) + "%";
        }
        return FullscreenNoticeType.field_h;
    }

    static {
    }
}
