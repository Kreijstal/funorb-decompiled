/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MouseWheelInput {
    static Model[] field_c;
    static int[] field_a;
    static Sprite field_b;
    static int field_d;

    abstract int pollRotation(int param0);

    final static void setMembershipLogoSprite(Sprite param0, boolean param1) {
        try {
          ScaledVectorShape.field_b = param0;
          if (param1) {
            field_a = (int[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "vc.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean rankingRowPrecedes(boolean param0, int param1, int param2, int param3) {
        int var4;
        int var5;
        int var4Lifetime1;
        int var5Lifetime1;
        if (!param0) {
          if (ClientPresentationSupport.field_a[param1] > ClientPresentationSupport.field_a[param3]) {
            return true;
          }
          if (ClientPresentationSupport.field_a[param1] < ClientPresentationSupport.field_a[param3]) {
            return false;
          }
          if (AccountNameAvailabilityValidator.field_o[param3] < AccountNameAvailabilityValidator.field_o[param1]) {
            return true;
          }
          if (AccountNameAvailabilityValidator.field_o[param1] < AccountNameAvailabilityValidator.field_o[param3]) {
            return false;
          }
          var4 = NameSuggestionsPanel.field_F[param3] + MenuScreenState.field_d[param3] + NormalMapTextureOperation.field_y[param3];
          var5 = NormalMapTextureOperation.field_y[param1] + MenuScreenState.field_d[param1] + NameSuggestionsPanel.field_F[param1];
          if (var5 > var4) {
            return true;
          }
          if (var4 > var5) {
            return false;
          }
          if (param2 == 0) {
            return !(param3 >= param1);
          }
          field_b = (Sprite) null;
          return !(param3 >= param1);
        }
        if (AccountNameAvailabilityValidator.field_o[param1] > AccountNameAvailabilityValidator.field_o[param3]) {
          return true;
        }
        if (AccountNameAvailabilityValidator.field_o[param3] > AccountNameAvailabilityValidator.field_o[param1]) {
          return false;
        }
        if (ClientPresentationSupport.field_a[param1] > ClientPresentationSupport.field_a[param3]) {
          return true;
        }
        if (ClientPresentationSupport.field_a[param1] < ClientPresentationSupport.field_a[param3]) {
          return false;
        }
        var4Lifetime1 = NameSuggestionsPanel.field_F[param3] + MenuScreenState.field_d[param3] + NormalMapTextureOperation.field_y[param3];
        var5Lifetime1 = NormalMapTextureOperation.field_y[param1] + MenuScreenState.field_d[param1] + NameSuggestionsPanel.field_F[param1];
        if (var5Lifetime1 > var4Lifetime1) {
          return true;
        }
        if (var4Lifetime1 > var5Lifetime1) {
          return false;
        }
        if (param2 == 0) {
          return !(param3 >= param1);
        }
        field_b = (Sprite) null;
        if (param3 >= param1) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 0) {
          return;
        }
        field_c = null;
    }

    final static QuickChatParameterKind[] getQuickChatParameterKinds(int param0) {
        if (param0 == 0) {
          return new QuickChatParameterKind[]{SocketJs5Transport.field_t, NanoFrameTimer.field_k, LevelFileLoadState.field_a, Js5Transport.field_p, MembershipTextResources.field_b, ActiveSampleStreamNode.field_k, ValidatedTextField.field_L, DiskArchiveRequest.field_z, AccountIdentifierState.field_d, LevelCompletionUpdate.field_r, HighscoreRetrySupport.field_a, AccountFlowState.field_a, AppletContextSupport.field_a, ShapeRasterState.field_f};
        }
        field_d = -64;
        return new QuickChatParameterKind[]{SocketJs5Transport.field_t, NanoFrameTimer.field_k, LevelFileLoadState.field_a, Js5Transport.field_p, MembershipTextResources.field_b, ActiveSampleStreamNode.field_k, ValidatedTextField.field_L, DiskArchiveRequest.field_z, AccountIdentifierState.field_d, LevelCompletionUpdate.field_r, HighscoreRetrySupport.field_a, AccountFlowState.field_a, AppletContextSupport.field_a, ShapeRasterState.field_f};
    }

    abstract void attach(byte param0, java.awt.Component param1);

    abstract void detach(int param0, java.awt.Component param1);

    static {
        field_d = 0;
    }
}
