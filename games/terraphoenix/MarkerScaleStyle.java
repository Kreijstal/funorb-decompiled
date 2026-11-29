/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkerScaleStyle implements WidgetActionListener {
    private int field_e;
    private int field_i;
    private int field_j;
    private int field_f;
    private int field_h;
    static String[] field_b;
    static String field_a;
    private int field_c;
    static String field_d;
    private BitmapFont field_g;

    public final void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        int var10 = 0;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        MarkerScaleWidget var12 = null;
        var11 = Terraphoenix.field_V;
        try {
          if (param1 instanceof MarkerScaleWidget) {
            stackIn_4_0 = (UiWidget) (param1);
          } else {
            stackIn_4_0 = null;
          }
          var12 = (MarkerScaleWidget) (stackIn_4_0);
          if (var12 == null) {
          }
          SoftwareRasterizer.fillRectangle(param2 + param1.x, param1.y + param0, param1.width, param1.height, this.field_c);
          var7 = -(2 * var12.field_M) + param1.width;
          var8 = var12.field_M + param2 + param1.x;
          var9 = var12.field_K + (param0 + param1.y);
          SoftwareRasterizer.drawLine(var8, var9, var8 + var7, var9, this.field_j);
          if (param3 != -24381) {
            MarkerScaleStyle.clearStaticReferences(false);
          }
          for (var10 = -1 + var12.getMarkerCount(1); var10 >= 0; var10--) {
            SoftwareRasterizer.fillCircle(var8 + var12.getMarkerPosition(var10, 0) * var7 / var12.getScaleMaximum(0), var9, this.field_e, this.field_h);
          }
          if (null == this.field_g) {
            return;
          }
          this.field_g.drawCentred(var12.text, var8 + var7 / 2, var12.field_K + (var9 + this.field_g.field_w), this.field_i, this.field_f);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("sk.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_a = null;
        field_d = null;
        if (!param0) {
          field_a = (String) null;
        }
    }

    MarkerScaleStyle(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_c = param4;
          this.field_f = param2;
          this.field_j = param3;
          this.field_h = param6;
          this.field_i = param1;
          this.field_e = param5;
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "sk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_b = new String[]{"human_falling_over", "male_injury", "affirmative", "cbnoise", "code_red", "hold_positions", "hostile_down", "i_repeat", "man_down", "mayday", "movin_in", "moving_out", "out_of_range", "phoenix", "female_injury", "female1_affirmative", "female1_hold_positions", "female1_hostile_down", "female1_man_down", "female1_mayday", "female1_movin_in", "female1_roger_that", "blip", "grid_sound", "next_button", "prev_button", "research_equip_screen_open", "research_equip_screen_close", "rollover_category", "rollover_item", "select_category", "select_mission_circle", "select_mission_circle2", "select", "de_select", "battle_armour_defend", "combat_armour_defend", "combat_jacket_defend", "shield_module_defend", "shielded_armour_defend", "impact_soft_surface", "ricochet_hard_surface", "ricochet_hard_surface2", "fusion_cannon_load", "fusion_cannon_fire", "fusion_gun_load", "fusion_gun_fire", "fusion_launcher_load", "fusion_launcher_fire", "fusion_launcher_explode", "fusion_pistol_load", "fusion_pistol_fire", "fusion_rifle_load", "fusion_rifle_fire", "lazer_cannon_load", "lazer_cannon_fire", "lazer_carbine_load", "lazer_carbine_fire", "pulse_carbine_load", "pulse_carbine_fire", "pulse_gun_load", "pulse_gun_fire", "pulse_pistol_load", "pulse_pistol_fire", "pulse_grenade_throw", "pulse_grenade_explode", "auto_machine_load", "auto_machine_fire", "sub_machine_load", "sub_machine_fire", "auto_rifle_load", "auto_rifle_fire", "pistol_load", "pistol_fire", "shotgun_load", "shotgun_fire", "grenade_load", "grenade_throw", "grenade_explode", "rocket_launcher_load", "rocket_launcher_fire", "rocket_launcher_explode", "alien_injured", "alien_gibbed", "alien_sliding", "alien_steps", "alien_door_open", "door_open", "footstep", "ufo_power_up", "ufo_take_off", "pulse_grenade_bubble_n_hiss"};
        field_a = "FAILURE";
        field_d = "Sound: ";
    }
}
