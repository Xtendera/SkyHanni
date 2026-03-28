package at.hannibal2.skyhanni.features.garden.farming

import at.hannibal2.skyhanni.api.event.HandleEvent
import at.hannibal2.skyhanni.config.ConfigUpdaterMigrator
import at.hannibal2.skyhanni.events.ConfigLoadEvent
import at.hannibal2.skyhanni.features.garden.GardenApi
import at.hannibal2.skyhanni.skyhannimodule.SkyHanniModule
import at.hannibal2.skyhanni.utils.ConditionalUtils
import at.hannibal2.skyhanni.utils.KeyboardManager
import at.hannibal2.skyhanni.utils.KeyboardManager.isKeyClicked
import at.hannibal2.skyhanni.utils.KeyboardManager.isKeyHeld
import at.hannibal2.skyhanni.utils.SimpleTimeMark
import io.github.notenoughupdates.moulconfig.observer.Property
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.inventory.SignEditScreen
import org.lwjgl.glfw.GLFW
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
import kotlin.time.Duration.Companion.milliseconds

@SkyHanniModule
object GardenCustomKeybinds {

    private val config get() = GardenApi.config.keyBind
    private val mcSettings get() = Minecraft.getInstance().options

    private var map: Map<KeyMapping, List<Int>> = emptyMap()
    private var allBoundKeys: Set<Int> = emptySet()
    private var lastWindowOpenTime = SimpleTimeMark.farPast()

    @JvmStatic
    fun isKeyDown(keyBinding: KeyMapping, cir: CallbackInfoReturnable<Boolean>) {
        if (!isActive()) return
        val overrides = map[keyBinding] ?: run {
            if (keyBinding.key.value in allBoundKeys) {
                cir.returnValue = false
            }
            return
        }

        cir.returnValue = overrides.any { it.isKeyHeld() }
    }

    @JvmStatic
    fun isKeyPressed(keyBinding: KeyMapping, cir: CallbackInfoReturnable<Boolean>) {
        if (!isActive()) return
        val overrides = map[keyBinding] ?: run {
            if (keyBinding.key.value in allBoundKeys) {
                cir.returnValue = false
            }
            return
        }
        cir.returnValue = overrides.any { it.isKeyClicked() }
    }

    @HandleEvent
    fun onTick() {
        if (!isEnabled()) return
        val screen = Minecraft.getInstance().screen ?: return
        if (screen !is SignEditScreen) return
        lastWindowOpenTime = SimpleTimeMark.now()
    }

    @HandleEvent(ConfigLoadEvent::class)
    fun onConfigLoad() {
        with(config) {
            ConditionalUtils.onToggle(
                attack, useItem, left, right, forward, back, jump, sneak,
                extraKeys.attackAlt1, extraKeys.attackAlt2,
                extraKeys.useItemAlt1, extraKeys.useItemAlt2,
                extraKeys.leftAlt1, extraKeys.leftAlt2,
                extraKeys.rightAlt1, extraKeys.rightAlt2,
                extraKeys.forwardAlt1, extraKeys.forwardAlt2,
                extraKeys.backAlt1, extraKeys.backAlt2,
                extraKeys.jumpAlt1, extraKeys.jumpAlt2,
                extraKeys.sneakAlt1, extraKeys.sneakAlt2,
            ) {
                update()
            }
            update()
        }
    }

    private fun update() {
        with(config) {
            with(mcSettings) {
                map = buildMap {
                    fun add(keyBinding: KeyMapping, vararg properties: Property<Int>) {
                        put(keyBinding, properties.map { it.get() })
                    }
                    add(keyAttack, attack, extraKeys.attackAlt1, extraKeys.attackAlt2)
                    add(keyUse, useItem, extraKeys.useItemAlt1, extraKeys.useItemAlt2)
                    add(keyLeft, left, extraKeys.leftAlt1, extraKeys.leftAlt2)
                    add(keyRight, right, extraKeys.rightAlt1, extraKeys.rightAlt2)
                    add(keyUp, forward, extraKeys.forwardAlt1, extraKeys.forwardAlt2)
                    add(keyDown, back, extraKeys.backAlt1, extraKeys.backAlt2)
                    add(keyJump, jump, extraKeys.jumpAlt1, extraKeys.jumpAlt2)
                    add(keyShift, sneak, extraKeys.sneakAlt1, extraKeys.sneakAlt2)
                }
                allBoundKeys = map.values.flatten().filter { it != GLFW.GLFW_KEY_UNKNOWN }.toSet()
            }
        }
        KeyMapping.releaseAll()
    }

    private fun isEnabled(): Boolean =
        GardenApi.inGarden() &&
            config.enabled &&
            !(GardenApi.onUnfarmablePlot && config.excludeBarn)

    private fun isActive(): Boolean =
        isEnabled() &&
            GardenApi.toolInHand != null &&
            !hasGuiOpen() &&
            lastWindowOpenTime.passedSince() > 300.milliseconds

    private fun hasGuiOpen() = Minecraft.getInstance().screen != null

    @JvmStatic
    fun disableAll() {
        with(config) {
            attack.set(GLFW.GLFW_KEY_UNKNOWN)
            useItem.set(GLFW.GLFW_KEY_UNKNOWN)
            left.set(GLFW.GLFW_KEY_UNKNOWN)
            right.set(GLFW.GLFW_KEY_UNKNOWN)
            forward.set(GLFW.GLFW_KEY_UNKNOWN)
            back.set(GLFW.GLFW_KEY_UNKNOWN)
            jump.set(GLFW.GLFW_KEY_UNKNOWN)
            sneak.set(GLFW.GLFW_KEY_UNKNOWN)
            with(extraKeys) {
                attackAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                attackAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                useItemAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                useItemAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                leftAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                leftAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                rightAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                rightAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                forwardAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                forwardAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                backAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                backAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                jumpAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                jumpAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                sneakAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                sneakAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
            }
        }
    }

    @JvmStatic
    fun defaultAll() {
        with(config) {
            attack.set(KeyboardManager.LEFT_MOUSE)
            useItem.set(KeyboardManager.RIGHT_MOUSE)
            left.set(GLFW.GLFW_KEY_A)
            right.set(GLFW.GLFW_KEY_D)
            forward.set(GLFW.GLFW_KEY_W)
            back.set(GLFW.GLFW_KEY_S)
            jump.set(GLFW.GLFW_KEY_SPACE)
            sneak.set(GLFW.GLFW_KEY_LEFT_SHIFT)
            with(extraKeys) {
                attackAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                attackAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                useItemAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                useItemAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                leftAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                leftAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                rightAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                rightAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                forwardAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                forwardAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                backAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                backAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                jumpAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                jumpAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
                sneakAlt1.set(GLFW.GLFW_KEY_UNKNOWN)
                sneakAlt2.set(GLFW.GLFW_KEY_UNKNOWN)
            }
        }
    }

    @HandleEvent
    fun onConfigFix(event: ConfigUpdaterMigrator.ConfigFixEvent) {
        event.move(3, "garden.keyBindEnabled", "garden.keyBind.enabled")
        event.move(3, "garden.keyBindAttack", "garden.keyBind.attack")
        event.move(3, "garden.keyBindUseItem", "garden.keyBind.useItem")
        event.move(3, "garden.keyBindLeft", "garden.keyBind.left")
        event.move(3, "garden.keyBindRight", "garden.keyBind.right")
        event.move(3, "garden.keyBindForward", "garden.keyBind.forward")
        event.move(3, "garden.keyBindBack", "garden.keyBind.back")
        event.move(3, "garden.keyBindJump", "garden.keyBind.jump")
        event.move(3, "garden.keyBindSneak", "garden.keyBind.sneak")
    }
}
