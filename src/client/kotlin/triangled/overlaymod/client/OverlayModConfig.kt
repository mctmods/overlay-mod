package triangled.overlaymod.client

import org.polyfrost.compose.render.PolyColor
import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.annotations.Color
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown
import org.polyfrost.oneconfig.api.config.v1.annotations.MasterToggle
import org.polyfrost.oneconfig.api.config.v1.annotations.Number
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch
import triangled.overlaymod.client.utils.TextAlignment

// @JvmField keeps these as static fields: OneConfig reads them reflectively and the Java mixins
// read them directly.
object OverlayModConfig :
  Config("overlay-mod.json", "/assets/overlay-mod/icon.png", "Overlay Mod", Config.Category.HUD) {
  @JvmField @MasterToggle var enabled = true

  @JvmField
  @Switch(
    title = "Durability Text",
    description = "Show the remaining durability over the item's durability bar",
    category = "Durability",
    subcategory = "Visibility",
  )
  var durabilityShowText = true

  @JvmField
  @Switch(
    title = "Durability Bar",
    description = "Show the item's vanilla durability bar",
    category = "Durability",
    subcategory = "Visibility",
  )
  var durabilityShowBar = true

  @JvmField
  @Switch(
    title = "Show At Full Durability",
    description = "Keep showing the durability on undamaged items",
    category = "Durability",
    subcategory = "Visibility",
  )
  var durabilityShowAtFull = false

  @JvmField
  @Switch(
    title = "Show As Percentage",
    description = "Show remaining durability as a percentage instead of a count",
    category = "Durability",
    subcategory = "Format",
  )
  var durabilityAsPercentage = false

  @JvmField
  @Switch(
    title = "Use Subscript",
    description = "Draw the durability using subscript digits",
    category = "Durability",
    subcategory = "Format",
  )
  var durabilityUseSubscript = true

  @JvmField
  @Slider(
    title = "Normal Digit Limit",
    description = "Digits shown before switching to scientific notation",
    min = 1f,
    max = 10f,
    step = 1f,
    category = "Durability",
    subcategory = "Format",
  )
  var durabilityNormalDigitLimit = 4

  @JvmField
  @Slider(
    title = "Subscript Digit Limit",
    description = "Digits shown before switching to scientific notation, in subscript",
    min = 1f,
    max = 10f,
    step = 1f,
    category = "Durability",
    subcategory = "Format",
  )
  var durabilitySubscriptDigitLimit = 5

  @JvmField
  @Switch(
    title = "Text Shadow",
    description = "Draw the durability text with the vanilla drop shadow",
    category = "Durability",
    subcategory = "Style",
  )
  var durabilityShadow = true

  @JvmField
  @Switch(
    title = "Use Custom Color",
    description = "Use the colour below instead of the bar's own colour",
    category = "Durability",
    subcategory = "Style",
  )
  var durabilityUseCustomColor = false

  @JvmField
  @Color(
    title = "Color",
    description = "Colour of the durability text when a custom colour is in use",
    category = "Durability",
    subcategory = "Style",
  )
  var durabilityColor: PolyColor? = PolyColor(0xFFFFFFFF.toInt(), false, 1f)

  @JvmField
  @Dropdown(
    title = "Alignment",
    description = "Where the durability text sits over the bar",
    category = "Durability",
    subcategory = "Position",
  )
  var durabilityAlignment = TextAlignment.RIGHT

  @JvmField
  @Number(
    title = "X Offset",
    description = "Horizontal nudge, in scaled pixels",
    min = -32f,
    max = 32f,
    category = "Durability",
    subcategory = "Position",
  )
  var durabilityXOffset = 0f

  @JvmField
  @Number(
    title = "Y Offset",
    description = "Vertical nudge, in scaled pixels",
    min = -32f,
    max = 32f,
    category = "Durability",
    subcategory = "Position",
  )
  var durabilityYOffset = 0f

  @JvmField
  @Number(
    title = "Subscript Y Offset",
    description = "Extra vertical nudge applied only to subscript text",
    min = -32f,
    max = 32f,
    category = "Durability",
    subcategory = "Position",
  )
  var durabilitySubscriptYOffset = 0f

  @JvmField
  @Number(
    title = "Exponent Y Offset",
    description = "Vertical nudge for the exponent marker in scientific notation",
    min = -32f,
    max = 32f,
    category = "Durability",
    subcategory = "Position",
  )
  var durabilityExponentYOffset = 0f
}
