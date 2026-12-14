package app.pilascat.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_X = Compatibility(
        name = "X",
        packageName = "com.twitter.android",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x000000,
        signatures = setOf(
            "0fd9a0cfb07b65950997b4eaebdc53931392391aa406538a3b04073bc2ce2fe9"
        ),
        targets = listOf(
            AppTarget(
                version = "12.48.1-prod.01",
                minSdk = 32
            ),
            AppTarget(
                version = "12.43.0-prod.01",
                minSdk = 32
            )
        )
    )
}
