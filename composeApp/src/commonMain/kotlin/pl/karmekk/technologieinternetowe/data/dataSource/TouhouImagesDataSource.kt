package pl.karmekk.technologieinternetowe.data.dataSource

import org.jetbrains.compose.resources.DrawableResource
import technologieinternetowe.composeapp.generated.resources.*

// TODO remove this
object TouhouImagesDataSource {
    val all: Map<String, DrawableResource> = mapOf(
//        "banshiryuu" to Res.drawable.banshiryuu,
//        "banshiryuu_cover" to Res.drawable.banshiryuu_cover,
//        "kioh_gyoku" to Res.drawable.kioh_gyoku,
//        "samidare" to Res.drawable.samidare,
//        "shuusou_gyoku" to Res.drawable.shuusou_gyoku,
//        "th155front" to Res.drawable.th155front,
//        "th01cover" to Res.drawable.th01cover,
//        "th02cover" to Res.drawable.th02cover,
//        "th03cover" to Res.drawable.th03cover,
//        "th04cover" to Res.drawable.th04cover,
//        "th05cover" to Res.drawable.th05cover,
//        "th06cover" to Res.drawable.th06cover,
//        "th075cover" to Res.drawable.th075cover,
//        "th07cover" to Res.drawable.th07cover,
//        "th08cover" to Res.drawable.th08cover,
//        "th09cover" to Res.drawable.th09cover,
//        "th105" to Res.drawable.th105,
//        "th10cover" to Res.drawable.th10cover,
//        "th11_cover" to Res.drawable.th11_cover,
//        "th123" to Res.drawable.th123,
//        "th125cover" to Res.drawable.th125cover,
//        "th128cover" to Res.drawable.th128cover,
//        "th12cover" to Res.drawable.th12cover,
//        "th135_cover" to Res.drawable.th135_cover,
//        "th13cover" to Res.drawable.th13cover,
//        "th143cover" to Res.drawable.th143cover,
//        "th145front" to Res.drawable.th145front,
//        "th14cover" to Res.drawable.th14cover,
//        "th15front" to Res.drawable.th15front,
//        "th165cover" to Res.drawable.th165cover,
//        "th16front" to Res.drawable.th16front,
//        "th175_cover" to Res.drawable.th175_cover,
//        "th17cover" to Res.drawable.th17cover,
//        "th185cover" to Res.drawable.th185cover,
//        "th18cover" to Res.drawable.th18cover,
//        "th19cover" to Res.drawable.th19cover,
//        "touhou9_5" to Res.drawable.touhou9_5,
//        "ubcover" to Res.drawable.ubcover
    )

    fun get(name: String?): DrawableResource {
        val normalized = name?.lowercase()
            ?.replace(" ", "_")
            ?.replace(".jpg", "")
            ?.replace(".png", "")

        return all[normalized] ?: Res.drawable.compose_multiplatform // Default
    }
}