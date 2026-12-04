/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EquipmentRequirementAndFriendIndexState extends LobbySpectateAndArchiveState {
    static DualLinkNodeHashTable field_m;
    static Sprite field_l;
    static String field_n;

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        if (param0 >= -100) {
          EquipmentRequirementAndFriendIndexState.clearStaticReferences((byte) 105);
          field_m = null;
          field_l = null;
          return;
        }
        field_m = null;
        field_l = null;
    }

    final static int findMembershipButtonAt(int param0, int param1, boolean param2) {
        if (null == BacteriumHorizontalSlideAnimation.field_o) {
          return -1;
        }
        if (CreatureArtworkAndCatalogState.field_o > param1) {
          if (param2) {
            field_n = (String) null;
            if (SnowEvent.field_u > param1) {
              return -1;
            }
            if (param1 >= BacteriumHorizontalSlideAnimation.field_o.field_q + SnowEvent.field_u) {
              return -1;
            }
            if (param0 < AgeValidator.field_h) {
              return -1;
            }
            if (AgeValidator.field_h + BacteriumHorizontalSlideAnimation.field_o.field_p <= param0) {
              return -1;
            }
            return 1;
          }
          if (SnowEvent.field_u <= param1 &&
            param1 < BacteriumHorizontalSlideAnimation.field_o.field_q + SnowEvent.field_u &&
            param0 >= AgeValidator.field_h &&
            AgeValidator.field_h + BacteriumHorizontalSlideAnimation.field_o.field_p > param0) {
            return 1;
          }
          return -1;
        }
        if (BacteriumHorizontalSlideAnimation.field_o.field_q + CreatureArtworkAndCatalogState.field_o <= param1) {
          if (param2) {
            field_n = (String) null;
            if (SnowEvent.field_u <= param1 &&
              param1 < BacteriumHorizontalSlideAnimation.field_o.field_q + SnowEvent.field_u &&
              param0 >= AgeValidator.field_h &&
              AgeValidator.field_h + BacteriumHorizontalSlideAnimation.field_o.field_p > param0) {
              return 1;
            }
            return -1;
          }
          if (SnowEvent.field_u <= param1 &&
            param1 < BacteriumHorizontalSlideAnimation.field_o.field_q + SnowEvent.field_u &&
            param0 >= AgeValidator.field_h &&
            AgeValidator.field_h + BacteriumHorizontalSlideAnimation.field_o.field_p > param0) {
            return 1;
          }
          return -1;
        }
        if (WaveformOperator.field_l <= param0 &&
          WaveformOperator.field_l + BacteriumHorizontalSlideAnimation.field_o.field_p > param0) {
          return 0;
        }
        if (param2) {
          field_n = (String) null;
          if (SnowEvent.field_u <= param1 &&
            param1 < BacteriumHorizontalSlideAnimation.field_o.field_q + SnowEvent.field_u &&
            param0 >= AgeValidator.field_h &&
            AgeValidator.field_h + BacteriumHorizontalSlideAnimation.field_o.field_p > param0) {
            return 1;
          }
          return -1;
        }
        if (SnowEvent.field_u <= param1 &&
          param1 < BacteriumHorizontalSlideAnimation.field_o.field_q + SnowEvent.field_u &&
          param0 >= AgeValidator.field_h &&
          AgeValidator.field_h + BacteriumHorizontalSlideAnimation.field_o.field_p > param0) {
          return 1;
        }
        return -1;
    }

    static {
        field_n = "You must have at least one move and one attack action equipped to continue.";
    }
}
