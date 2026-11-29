/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailAvailabilityRequest {
    private boolean field_a;
    static int[] field_c;
    private boolean field_b;
    static boolean field_g;
    static Boolean field_h;
    private String field_e;
    static String[] field_f;
    static GridPoint field_d;

    final String getEmailAddress(byte param0) {
        if (param0 != -34) {
          return (String) null;
        }
        return this.field_e;
    }

    final boolean isEmailAvailable(int param0) {
        if (param0 != 17539) {
          field_g = true;
          return this.field_a;
        }
        return this.field_a;
    }

    public static void clearStaticReferences(int param0) {
        field_h = null;
        if (param0 < -64) {
          field_c = null;
          field_d = null;
          field_f = null;
          return;
        }
        field_d = (GridPoint) null;
        field_c = null;
        field_d = null;
        field_f = null;
    }

    final boolean isComplete(byte param0) {
        if (param0 > -13) {
          this.getEmailAddress((byte) 47);
          return this.field_b;
        }
        return this.field_b;
    }

    final void complete(int param0, boolean param1) {
        this.field_a = param1 ? true : false;
        if (param0 == 25957) {
          this.field_b = true;
          return;
        }
        field_d = (GridPoint) null;
        this.field_b = true;
    }

    final static boolean usesPlanetMissionSoundtrack(byte param0) {
        if (param0 != 30) {
          EmailAvailabilityRequest.usesPlanetMissionSoundtrack((byte) -32);
          if (FieldValidationStatus.field_c != 0) {
            if (1 != FieldValidationStatus.field_c) {
              return false;
            }
            if (MissionSelectionAndResourceAccess.field_c == 8) {
              return true;
            }
            return false;
          }
          if (MissionSelectionAndResourceAccess.field_c == 3) {
            return true;
          }
          if (1 != FieldValidationStatus.field_c) {
            return false;
          }
          if (MissionSelectionAndResourceAccess.field_c == 8) {
            return true;
          }
          return false;
        }
        if (FieldValidationStatus.field_c == 0) {
          if (MissionSelectionAndResourceAccess.field_c == 3) {
            return true;
          }
          if (1 != FieldValidationStatus.field_c) {
            return false;
          }
          if (MissionSelectionAndResourceAccess.field_c == 8) {
            return true;
          }
          return false;
        }
        if (1 != FieldValidationStatus.field_c) {
          return false;
        }
        if (MissionSelectionAndResourceAccess.field_c == 8) {
          return true;
        }
        return false;
    }

    final static String getVisibleTooltipText(byte param0) {
        int var1 = 0;
        int var1Lifetime1;
        int var1Lifetime2;
        if (GameMenuController.field_k) {
          var1 = -97 / ((param0 - 1) / 40);
          return null;
        }
        if (HostileRevenantMissionScript.field_l < DualLinkDeque.field_e) {
          var1Lifetime1 = -97 / ((param0 - 1) / 40);
          return null;
        }
        if (PositionalAmbientSoundLoop.field_u + DualLinkDeque.field_e <= HostileRevenantMissionScript.field_l) {
          var1Lifetime2 = -97 / ((param0 - 1) / 40);
          return null;
        }
        return ClientAwtAndPacketSupport.field_d;
    }

    EmailAvailabilityRequest(String param0) {
        this.field_a = false;
        this.field_b = false;
        try {
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ii.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = new int[8192];
        field_g = false;
        field_f = new String[]{"Name", "Rank", "Level", "Score"};
        field_d = new GridPoint();
    }
}
