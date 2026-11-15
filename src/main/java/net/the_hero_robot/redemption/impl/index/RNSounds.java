package net.the_hero_robot.redemption.impl.index;

import net.acoyt.acornlib.api.registrants.SoundEventRegistrant;
import net.minecraft.sound.SoundEvent;
import net.the_hero_robot.redemption.impl.Redemption;

/**
 * @author AcoYT
 * @author Chemthunder
 */
public interface RNSounds {
    SoundEventRegistrant SOUNDS = new SoundEventRegistrant(Redemption.MOD_ID);

    SoundEvent HUNTERS_GLASS_BLACKOUT = SOUNDS.register("item.hunters_glass.blackout");
    SoundEvent KATANA_UNSHEATHE = SOUNDS.register("item.katana.unsheathe");
    SoundEvent KATANA_SHEATHE = SOUNDS.register("item.katana.sheathe");

    SoundEvent EVENT_BECOME_JUDGE = SOUNDS.register("event.become_judge");
    SoundEvent EVENT_JUDGE_DEATH = SOUNDS.register("event.judge_death");
    SoundEvent EVENT_PING = SOUNDS.register("event.ping");
    SoundEvent EVENT_SONAR_PING = SOUNDS.register("event.sonar_ping");

    SoundEvent EVENT_ENABLE_DEFENSE = SOUNDS.register("event.enable_defense");
    SoundEvent EVENT_HIT_DEFENSE = SOUNDS.register("event.hit_defense");

    static void init() {}
}
