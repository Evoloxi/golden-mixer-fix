package me.evo.golden_mixer_fix.mixin.dndesires;

import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(targets = { "dev.lopyluna.dndesires.content.blocks.kinetics.golden_mixer.GoldenMixerBE" })
public class GoldenMixerBEMixin {
    @Dynamic
    @ModifyArg(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"
            ),
            index = 0
    )
    private int modifyRandom(int bound) {
        return Math.max(bound, 1);
    }
}
