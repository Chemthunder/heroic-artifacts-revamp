package net.the_hero_robot.arcane_kings.impl.util;

import net.minecraft.util.StringIdentifiable;

/**
 * @author AcoYT
 */
public enum KingType implements StringIdentifiable {
    NONE("none"),
    EVOCATION("evocation"), // Hero
    DIVINATION("divination"), // TJ
    NECROMANCY("necromancy"), // VBinnie
    ENCHANTMENT("enchantment"), // Aco
    CONJURATION("conjuration"); // Chem

    public static final EnumCodec<KingType> CODEC = StringIdentifiable.createCodec(KingType::values);

    private final String name;

    KingType(String name) {
        this.name = name;
    }

    public String asString() {
        return name;
    }
}
