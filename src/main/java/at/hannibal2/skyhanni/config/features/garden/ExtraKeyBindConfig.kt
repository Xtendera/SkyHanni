package at.hannibal2.skyhanni.config.features.garden

import com.google.gson.annotations.Expose
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorKeybind
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption
import io.github.notenoughupdates.moulconfig.observer.Property
import org.lwjgl.glfw.GLFW

class ExtraKeyBindConfig {
    @Expose
    @ConfigOption(name = "Attack (Alt 1)", desc = "Additional key that also triggers attack.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val attackAlt1: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Attack (Alt 2)", desc = "Additional key that also triggers attack.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val attackAlt2: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Use Item (Alt 1)", desc = "Additional key that also triggers use item.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val useItemAlt1: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Use Item (Alt 2)", desc = "Additional key that also triggers use item.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val useItemAlt2: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Move Left (Alt 1)", desc = "Additional key that also triggers move left.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val leftAlt1: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Move Left (Alt 2)", desc = "Additional key that also triggers move left.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val leftAlt2: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Move Right (Alt 1)", desc = "Additional key that also triggers move right.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val rightAlt1: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Move Right (Alt 2)", desc = "Additional key that also triggers move right.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val rightAlt2: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Move Forward (Alt 1)", desc = "Additional key that also triggers move forward.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val forwardAlt1: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Move Forward (Alt 2)", desc = "Additional key that also triggers move forward.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val forwardAlt2: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Move Back (Alt 1)", desc = "Additional key that also triggers move back.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val backAlt1: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Move Back (Alt 2)", desc = "Additional key that also triggers move back.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val backAlt2: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Jump (Alt 1)", desc = "Additional key that also triggers jump.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val jumpAlt1: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Jump (Alt 2)", desc = "Additional key that also triggers jump.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val jumpAlt2: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Sneak (Alt 1)", desc = "Additional key that also triggers sneak.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val sneakAlt1: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)

    @Expose
    @ConfigOption(name = "Sneak (Alt 2)", desc = "Additional key that also triggers sneak.")
    @ConfigEditorKeybind(defaultKey = GLFW.GLFW_KEY_UNKNOWN)
    val sneakAlt2: Property<Int> = Property.of(GLFW.GLFW_KEY_UNKNOWN)
}
