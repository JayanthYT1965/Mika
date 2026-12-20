package com.wangzan101.mika.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import com.wangzan101.mika.settings.ThemeAccent

/**
 * 界面用到的全部颜色。页面一律从 [MikaTheme.colors] 取,不写死色值。
 * 实色只用在强调(主按钮、选中、开关、用户消息)和状态(成功、需要你、出错);图标块一律中性。
 */
@Immutable
class MikaColors(
    /** 页面背景。 */
    val bg: Color,
    /** 卡片、分组。 */
    val surface: Color,
    /** 浅填充:次按钮、分段控件底、代码块底。 */
    val fill: Color,
    /** 文字三级:正文、次要、辅助。 */
    val ink: Color,
    val ink2: Color,
    val ink3: Color,
    /** 正文与辅助之间:比正文淡一点点的字(插话收成小字后用它)。 */
    val inkSoft: Color,
    /** 分隔线。 */
    val hair: Color,
    /** 卡片描边。 */
    val edge: Color,
    val accent: Color,
    val accentSoft: Color,
    /** 强调色上的文字和图标。 */
    val onAccent: Color,
    val ok: Color,
    val okSoft: Color,
    /** 「需要你」:[warn] 用于文字,[warnSolid] 用于圆点、描边。 */
    val warn: Color,
    val warnSolid: Color,
    val warnSoft: Color,
    val bad: Color,
    val badSoft: Color,
    /** 图标块的底。 */
    val neutralSoft: Color,
    /** Mika 回答的底:比页面背景深一点点的灰,和用户的蓝色气泡区分开。 */
    val answer: Color,
    /** 灰色胶囊、关着的开关。 */
    val greySoft: Color,
    /** 悬浮玻璃(输入栏、浮在内容上的按钮)的底和描边。 */
    val glass: Color,
    val glassEdge: Color,
    /** 卡片阴影;深色下卡片只靠描边,为透明。 */
    val cardShadow: Color,
    /** 悬浮元素的阴影。 */
    val floatShadow: Color,
    /** 开关的圆钮。 */
    val thumb: Color,
    /**
     * 图表里分类的颜色(例如每家服务商一种),按固定的先后取;超出的归到 [seriesOther]。
     * 只给图形上色,文字一律用 ink 三级。
     */
    val series: List<Color>,
    val seriesOther: Color,
    /** 图表的网格线。 */
    val grid: Color,
    val isDark: Boolean,
) {
    /** 换一种强调色,其余不变;淡底的透明度和原来一样(浅色 10%、深色 16%)。 */
    fun withAccent(accent: Color, onAccent: Color) = MikaColors(
        bg = bg, surface = surface, fill = fill, ink = ink, ink2 = ink2, ink3 = ink3, inkSoft = inkSoft, hair = hair, edge = edge,
        accent = accent, accentSoft = accent.copy(alpha = if (isDark) 0x29 / 255f else 0x1A / 255f), onAccent = onAccent,
        ok = ok, okSoft = okSoft, warn = warn, warnSolid = warnSolid, warnSoft = warnSoft, bad = bad, badSoft = badSoft,
        neutralSoft = neutralSoft, answer = answer, greySoft = greySoft, glass = glass, glassEdge = glassEdge,
        cardShadow = cardShadow, floatShadow = floatShadow, thumb = thumb, series = series, seriesOther = seriesOther,
        grid = grid, isDark = isDark,
    )

    /**
     * 聊天页用的颜色:浅色下页面是纯白,Mika 的回答是浅灰实色气泡,用户气泡是实色淡强调色;
     * 深色下回答是比页面亮一级的实色。实色不叠透明黑,避免发灰发脏。
     */
    fun forChat(): MikaColors {
        val page = if (isDark) bg else Color(0xFFFFF8F0)
        return MikaColors(
            bg = page, surface = surface, fill = fill, ink = ink, ink2 = ink2, ink3 = ink3, inkSoft = inkSoft, hair = hair, edge = edge,
            accent = accent, accentSoft = accentSoft, onAccent = onAccent,
            ok = ok, okSoft = okSoft, warn = warn, warnSolid = warnSolid, warnSoft = warnSoft, bad = bad, badSoft = badSoft,
            neutralSoft = neutralSoft, answer = if (isDark) Color(0xFF2B241E) else Color(0xFFFFFFFF), greySoft = greySoft,
            glass = if (isDark) glass else Color(0xF5FFF8F0), glassEdge = glassEdge,
            cardShadow = cardShadow, floatShadow = floatShadow, thumb = thumb, series = series, seriesOther = seriesOther,
            grid = grid, isDark = isDark,
        )
    }

    /**
     * NORA plain list pages (Settings, etc.): sunny warm cream background with crisp white 24dp cards.
     */
    fun forPlainList(): MikaColors = MikaColors(
        bg = if (isDark) Color(0xFF1A1512) else Color(0xFFFFF8F0),
        surface = if (isDark) Color(0xFF28211C) else Color(0xFFFFFFFF),
        fill = fill, ink = ink, ink2 = ink2, ink3 = ink3, inkSoft = inkSoft, hair = hair,
        edge = if (isDark) Color(0x18FFFFFF) else Color(0xFFEDE0D0),
        accent = accent, accentSoft = accentSoft, onAccent = onAccent,
        ok = ok, okSoft = okSoft, warn = warn, warnSolid = warnSolid, warnSoft = warnSoft, bad = bad, badSoft = badSoft,
        neutralSoft = neutralSoft, answer = answer, greySoft = greySoft, glass = glass, glassEdge = glassEdge,
        cardShadow = Color.Transparent, floatShadow = floatShadow, thumb = thumb, series = series, seriesOther = seriesOther,
        grid = grid, isDark = isDark,
    )

    /** 用户气泡的底:淡强调色压成实色。 */
    val userBubble: Color
        get() = accent.copy(alpha = if (isDark) 0.24f else 0.09f).compositeOver(if (isDark) bg else surface)
}

val LightColors = MikaColors(
    bg = Color(0xFFFFF8F0),
    surface = Color(0xFFFFFFFF),
    fill = Color(0xFFFFF1E1),
    ink = Color(0xFF2D2621),
    ink2 = Color(0xFF7A6E65),
    ink3 = Color(0xFFA99B90),
    inkSoft = Color(0xFF5A4E46),
    hair = Color(0xFFF1E4D5),
    edge = Color(0xFFEDE0D0),
    accent = Color(0xFFFFB703),
    accentSoft = Color(0xFFFFDFC4),
    onAccent = Color(0xFF2D2621),
    ok = Color(0xFF52B788),
    okSoft = Color(0xFFE6F6EE),
    warn = Color(0xFFD96452),
    warnSolid = Color(0xFFFF7F6B),
    warnSoft = Color(0xFFFFECE8),
    bad = Color(0xFFE5483D),
    badSoft = Color(0xFFFFEAE8),
    neutralSoft = Color(0xFFFFF2E6),
    answer = Color(0xFFFFF2E6),
    greySoft = Color(0xFFEFE3D6),
    glass = Color(0xE8FFFFFF),
    glassEdge = Color(0xFFFFDFC4),
    cardShadow = Color(0xFF8C6B4A),
    floatShadow = Color(0xFF5C3E20),
    thumb = Color(0xFFFFFFFF),
    series = listOf(Color(0xFFFFB703), Color(0xFFFF7F6B), Color(0xFF4ECDC4)),
    seriesOther = Color(0xFFC4B6A9),
    grid = Color(0xFFF1E4D5),
    isDark = false,
)

val DarkColors = MikaColors(
    bg = Color(0xFF1A1512),
    surface = Color(0xFF261F1B),
    fill = Color(0x18FFFFFF),
    ink = Color(0xFFFFF4E6),
    ink2 = Color(0xFFC4B4A6),
    ink3 = Color(0xFF8C7D70),
    inkSoft = Color(0xFFE5D7CA),
    hair = Color(0x1AFFFFFF),
    edge = Color(0x1AFFFFFF),
    accent = Color(0xFFFFD166),
    accentSoft = Color(0x2EFFB703),
    onAccent = Color(0xFF2D2621),
    ok = Color(0xFF52B788),
    okSoft = Color(0x2452B788),
    warn = Color(0xFFFF9E8A),
    warnSolid = Color(0xFFFF7F6B),
    warnSoft = Color(0x29FF7F6B),
    bad = Color(0xFFFF6961),
    badSoft = Color(0x24FF6961),
    neutralSoft = Color(0x18FFFFFF),
    answer = Color(0xFF2E2620),
    greySoft = Color(0x388C7D70),
    glass = Color(0xCC261F1B),
    glassEdge = Color(0x1AFFFFFF),
    cardShadow = Color.Transparent,
    floatShadow = Color(0xFF000000),
    thumb = Color(0xFFFFFFFF),
    series = listOf(Color(0xFFFFD166), Color(0xFFFF7F6B), Color(0xFF4ECDC4)),
    seriesOther = Color(0xFF6B5F55),
    grid = Color(0x14FFFFFF),
    isDark = true,
)

/** 按深浅色和强调色取整套颜色。蓝色就是 [LightColors] / [DarkColors] 本身;别的颜色只换强调色那三项。 */
fun palette(dark: Boolean, accent: ThemeAccent): MikaColors {
    val base = if (dark) DarkColors else LightColors
    if (accent == ThemeAccent.Blue) return base
    val (color, on) = accentTone(accent, dark)
    return base.withAccent(color, on)
}

/**
 * 强调色在浅色 / 深色下的取值,和它上面的文字、图标色。
 * 文字的对比度不低于默认蓝色,和页面背景的对比度不低于 3:1(见 `AccentPaletteTest`)。
 */
fun accentTone(accent: ThemeAccent, dark: Boolean): Pair<Color, Color> = when (accent) {
    ThemeAccent.Blue -> (if (dark) DarkColors else LightColors).let { it.accent to it.onAccent }
    ThemeAccent.Indigo -> Color(if (dark) 0xFF7D7AFF else 0xFF5856D6) to Color.White
    ThemeAccent.Purple -> Color(if (dark) 0xFFBF5AF2 else 0xFF9B3FD9) to Color.White
    ThemeAccent.Pink -> Color(if (dark) 0xFFFF4F80 else 0xFFE0306A) to Color.White
    ThemeAccent.Teal -> Color(if (dark) 0xFF1E9E97 else 0xFF0A8F8A) to Color.White
    // 深色下的石墨是浅灰,上面配深色字
    ThemeAccent.Graphite -> if (dark) Color(0xFFE5E5EA) to Color(0xFF1C1C1E) else Color(0xFF3A3A3C) to Color.White
}

/** 没有包在 [MikaTheme] 里时(比如界面测试)按浅色。 */
val LocalMikaColors = staticCompositionLocalOf { LightColors }
