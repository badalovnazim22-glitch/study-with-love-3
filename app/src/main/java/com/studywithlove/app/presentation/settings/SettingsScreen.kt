package com.studywithlove.app.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import com.studywithlove.app.design.StudyGlassCard
import com.studywithlove.app.design.StudyPremiumDark
import com.studywithlove.app.design.StudyLoveColors
import com.studywithlove.app.design.StudyWithLoveTheme
import com.studywithlove.app.presentation.settings.viewmodel.SettingsViewModel
import java.util.function.Consumer

private data class ThemeOption(val key: String, val title: String, val colors: List<Color>)
private val themes = listOf(
    ThemeOption("lavender","Лавандовая",listOf(Color(0xFFB6A4EF),Color(0xFF7561BC))),
    ThemeOption("lilac","Сиреневая",listOf(Color(0xFFD4B7F4),Color(0xFF9873C9))),
    ThemeOption("mint","Мятная",listOf(Color(0xFFB5E4D0),Color(0xFF5FA88D))),
    ThemeOption("night","Тёмная",listOf(Color(0xFF55516E),Color(0xFF242235))),
    ThemeOption("white","Белая",listOf(Color.White,Color(0xFFDDE7F4))),
    ThemeOption("sky","Небесная",listOf(Color(0xFFB9E4FF),Color(0xFF6EAEDC))),
    ThemeOption("pink","Розовая",listOf(Color(0xFFFFC9DA),Color(0xFFDE82A5))),
    ThemeOption("brown","Кофейная",listOf(Color(0xFFD8B99D),Color(0xFF8D6B55))),
    ThemeOption("gold","Золотая",listOf(Color(0xFFF3D78B),Color(0xFFB88A35))),
    ThemeOption("luxury","Люкс",listOf(Color(0xFFE8D6B8),Color(0xFF92734B))),
    ThemeOption("peach","Персиковая",listOf(Color(0xFFFFD2B8),Color(0xFFE99578))),
    ThemeOption("red","Красная",listOf(Color(0xFFFFB6B6),Color(0xFFBE555D))),
    ThemeOption("lv","LV",listOf(Color(0xFFD9C29A),Color(0xFF7E6240))),
    ThemeOption("system","Как в системе",listOf(Color(0xFFB9C7D8),Color(0xFF7D879B)))
)

@Composable
fun SettingsScreen(viewModel: SettingsViewModel, onBack: () -> Unit, onThemeChanged: (String) -> Unit, onAction: (String) -> Unit) {
    val state by viewModel.uiState.collectAsState()
    val dark = when (state.selectedTheme) { "night" -> true; "system" -> isSystemInDarkTheme(); else -> false }
    val ink = if (dark) StudyPremiumDark.TextPrimary else Color(0xFF303047)
    val muted = if (dark) StudyPremiumDark.TextSecondary else Color(0xFF77758D)
    StudyWithLoveTheme(darkTheme = dark) {
        val hazeState = remember { HazeState() }
        Box(Modifier.fillMaxSize()) {
            // Capture the decorative background separately from the foreground cards.
            Box(Modifier.matchParentSize().hazeSource(hazeState)) {
                Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(if(dark) StudyPremiumDark.Background else Color.White,if(dark) StudyPremiumDark.BackgroundElevated else Color.White,if(dark) StudyPremiumDark.Background else Color.White))))
                Box(Modifier.align(Alignment.TopEnd).offset(x=92.dp,y=88.dp).size(230.dp).background(Brush.radialGradient(listOf(if(dark) StudyPremiumDark.Glow.copy(alpha = 0.13f) else Color(0x22B8D8FF),Color.Transparent)),CircleShape))
                Box(Modifier.align(Alignment.BottomStart).offset(x=(-96).dp,y=(-42).dp).size(260.dp).background(Brush.radialGradient(listOf(if(dark) StudyPremiumDark.AccentBlue.copy(alpha = 0.09f) else Color(0x1CD2BFFF),Color.Transparent)),CircleShape))
            }
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal=17.dp, vertical=16.dp), verticalArrangement=Arrangement.spacedBy(13.dp)) {
                Row(verticalAlignment=Alignment.CenterVertically) {
                    Surface(onClick=onBack, shape=RoundedCornerShape(15.dp), color=if(dark) StudyPremiumDark.SurfaceElevated else Color.White.copy(alpha=.72f)) { Text("‹",Modifier.padding(horizontal=17.dp, vertical=5.dp),fontSize=29.sp,color=ink) }
                    Spacer(Modifier.width(13.dp))
                    Column { Text("Настройки",fontSize=26.sp,fontWeight=FontWeight.Bold,color=ink); Text("Управление Study with Love",fontSize=12.sp,color=muted) }
                }

                SectionCard("ПРОФИЛЬ", "Имя и обращение", dark, hazeState) {
                    var name by remember(state.strings["display_name"]) { mutableStateOf(state.strings["display_name"].orEmpty()) }
                    OutlinedTextField(value=name,onValueChange={name=it},modifier=Modifier.fillMaxWidth(),singleLine=true,label={Text("Как к тебе обращаться")},colors=studyTextFieldColors(dark),textStyle=LocalTextStyle.current.copy(color=ink))
                    ActionButton("Сохранить имя") { viewModel.setString("display_name",name.trim()) }
                    ChoiceRow("Форма обращения",listOf("Девушка","Парень"),if(state.strings["profile_gender"]=="male") 1 else 0,ink) { viewModel.setString("profile_gender",if(it==1) "male" else "female") }
                    ChoiceRow("Обращение",listOf("На ты","На вы"),if(state.strings["address_style"]=="formal") 1 else 0,ink) { viewModel.setString("address_style",if(it==1) "formal" else "you") }
                    val avatars = listOf("🌸","🐰","🦋","🐱","🌷","⭐")
                    ChoiceRow("Аватар профиля",avatars,avatars.indexOf(state.strings["onboarding_avatar"]).coerceAtLeast(0),ink) { viewModel.setString("onboarding_avatar",avatars[it]) }
                    ChoiceRow("Язык приложения",listOf("Русский","English","Azərbaycanca"),listOf("ru","en","az").indexOf(state.selectedLanguage).coerceAtLeast(0),ink) { viewModel.selectLanguage(listOf("ru","en","az")[it]) }
                    PreferenceSwitch("Показывать талисман и эмодзи",state.booleans["mascot_enabled"] ?: true,ink) { viewModel.setBoolean("mascot_enabled",it) }
                }

                SectionCard("ВНЕШНИЙ ВИД","Тема, шрифт и поведение интерфейса",dark,hazeState) {
                    Text("ТЕМА ПРИЛОЖЕНИЯ",fontSize=11.sp,fontWeight=FontWeight.Bold,color=muted)
                    themes.chunked(2).forEach { pair ->
                        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                            pair.forEach { option ->
                                val selected=state.selectedTheme==option.key
                                Row(Modifier.weight(1f).clip(RoundedCornerShape(14.dp)).background(
                                    when {
                                        dark && selected -> StudyPremiumDark.Accent.copy(alpha = 0.17f)
                                        dark -> StudyPremiumDark.Surface
                                        selected -> Color.White.copy(alpha = 0.82f)
                                        else -> Color.White.copy(alpha = 0.42f)
                                    }
                                ).border(
                                    if(selected) 2.dp else 1.dp,
                                    when {
                                        dark && selected -> StudyPremiumDark.Accent.copy(alpha = 0.78f)
                                        dark -> StudyPremiumDark.Border
                                        selected -> StudyLoveColors.DeepLavender
                                        else -> Color.White.copy(alpha = 0.7f)
                                    },
                                    RoundedCornerShape(14.dp)
                                ).clickable { viewModel.selectTheme(option.key); onThemeChanged(option.key) }.padding(9.dp),verticalAlignment=Alignment.CenterVertically) {
                                    Box(Modifier.size(25.dp).clip(RoundedCornerShape(8.dp)).background(Brush.linearGradient(option.colors)))
                                    Spacer(Modifier.width(7.dp))
                                    Text(option.title,fontSize=11.sp,color=ink,fontWeight=if(selected) FontWeight.Bold else FontWeight.Medium)
                                    if(selected) Text(" ✓",fontSize=11.sp,color=StudyLoveColors.DeepLavender)
                                }
                            }
                            if(pair.size==1) Spacer(Modifier.weight(1f))
                        }
                    }
                    Text("ШРИФТ ПРИЛОЖЕНИЯ",fontSize=11.sp,fontWeight=FontWeight.Bold,color=muted)
                    ChoiceRow("Гарнитура",listOf("Современный","Округлый","С засечками","Моноширинный","Узкий","Средний"),listOf("sans","rounded","serif","mono","condensed","medium").indexOf(state.strings["app_font"]).coerceAtLeast(0),ink) { viewModel.setString("app_font",listOf("sans","rounded","serif","mono","condensed","medium")[it]) }
                    PreferenceSwitch("Меньше анимации",state.booleans["reduce_motion"] ?: false,ink) { viewModel.setBoolean("reduce_motion",it) }
                    PreferenceSwitch("Автоматическая тёмная тема по расписанию",state.booleans["scheduled_dark_enabled"] ?: false,ink) { viewModel.setBoolean("scheduled_dark_enabled",it) }
                    PreferenceSwitch("Системная тема",state.selectedTheme=="system",ink) { if(it){viewModel.selectTheme("system");onThemeChanged("system")} }
                    ActionButton("Выбрать фото фона") { onAction("choose_background") }
                    ActionButton("Убрать фото фона") { onAction("clear_background") }
                }

                SectionCard("ОБУЧЕНИЕ И ЦЕЛИ","Учебные параметры",dark,hazeState) {
                    NumberPreference("Недельная цель, минут",state.integers["weekly_goal_minutes"] ?: 300,30..10080,ink,dark) { viewModel.setInteger("weekly_goal_minutes",it) }
                    PreferenceSwitch("Показывать правильный ответ сразу",state.booleans["show_correct_immediately"] ?: true,ink) { viewModel.setBoolean("show_correct_immediately",it) }
                    PreferenceSwitch("Защита серии: один пропущенный день в неделю",state.booleans["streak_protection_enabled"] ?: false,ink) { viewModel.setBoolean("streak_protection_enabled",it) }
                    ChoiceRow("Интервал повторения ошибок",listOf("1 день","3 дня","7 дней","14 дней"),listOf(1,3,7,14).indexOf(state.integers["weakness_review_interval_days"] ?: 1).coerceAtLeast(0),ink) { viewModel.setInteger("weakness_review_interval_days",listOf(1,3,7,14)[it]) }
                }

                SectionCard("НАПОМИНАНИЯ","Расписание и уведомления",dark,hazeState) {
                    PreferenceSwitch("Включить напоминания о занятиях",state.booleans["notifications_enabled"] ?: true,ink) { viewModel.setBoolean("notifications_enabled",it);onAction("reminders_changed") }
                    PreferenceSwitch("Тихие часы",state.booleans["quiet_hours_enabled"] ?: false,ink) { viewModel.setBoolean("quiet_hours_enabled",it);onAction("reminders_changed") }
                    PreferenceSwitch("Недельный отчёт",state.booleans["weekly_report_enabled"] ?: true,ink) { viewModel.setBoolean("weekly_report_enabled",it);onAction("weekly_report_changed") }
                    PreferenceSwitch("Напоминания о письмах себе",state.booleans["future_letters_enabled"] ?: true,ink) { viewModel.setBoolean("future_letters_enabled",it);onAction("future_letters_changed") }
                    PreferenceSwitch("Вечернее напоминание об отдыхе",state.booleans["evening_rest_enabled"] ?: false,ink) { viewModel.setBoolean("evening_rest_enabled",it);onAction("reminders_changed") }
                    ChoiceRow("Повтор напоминания",listOf("Не повторять","5 минут","10 минут","15 минут","30 минут"),listOf(0,5,10,15,30).indexOf(state.integers["reminder_repeat_minutes"] ?: 0).coerceAtLeast(0),ink) { viewModel.setInteger("reminder_repeat_minutes",listOf(0,5,10,15,30)[it]);onAction("reminders_changed") }
                    ActionButton("Настроить дни и время") { onAction("reminder_schedule") }
                }

                SectionCard("ЗВУК И ОТКЛИК","Поведение сигналов",dark,hazeState) {
                    listOf("haptics_enabled" to "Вибрация при действиях","topic_sound_enabled" to "Звук завершения темы","timer_sound_enabled" to "Звук окончания Pomodoro","correct_answer_sound_enabled" to "Звук правильного ответа","timer_notification_enabled" to "Уведомление об окончании таймера","ambience_autostart" to "Автовключение атмосферы","do_not_disturb" to "Не отвлекать").forEach { (key,label) ->
                        PreferenceSwitch(label,state.booleans[key] ?: false,ink) { viewModel.setBoolean(key,it); if(key=="do_not_disturb") onAction("reminders_changed") }
                    }
                    Text("ГРОМКОСТЬ СИГНАЛОВ · ${state.integers["completion_sound_volume"] ?: 55}%",fontSize=11.sp,fontWeight=FontWeight.Bold,color=muted)
                    Slider(value=(state.integers["completion_sound_volume"] ?: 55).toFloat(),onValueChange={viewModel.setInteger("completion_sound_volume",it.toInt())},valueRange=0f..100f)
                }

                SectionCard("ДАННЫЕ И БЕЗОПАСНОСТЬ","Резервные копии",dark,hazeState) {
                    Text("Создай копию учебных данных и настроек, чтобы перенести их на другое устройство.",fontSize=13.sp,color=muted)
                    ActionButton("Экспортировать резервную копию") { onAction("backup_export") }
                    ActionButton("Экспорт дневника · TXT") { onAction("diary_txt") }
                    ActionButton("Экспорт дневника · PDF") { onAction("diary_pdf") }
                }

                SectionCard("О ПРИЛОЖЕНИИ","Версия и обновления",dark,hazeState) {
                    Text("Проверка обновлений и информация о версии приложения.",fontSize=13.sp,color=muted)
                    ActionButton("Открыть проверку обновлений") { onAction("about_updates") }
                }
                Text("Изменения сохраняются в общих настройках приложения.",fontSize=11.sp,color=muted,modifier=Modifier.padding(horizontal=4.dp))
                Spacer(Modifier.height(18.dp))
            }
        }
    }
}

@Composable private fun SectionCard(title:String,subtitle:String,dark:Boolean,hazeState:HazeState,content:@Composable ColumnScope.()->Unit) {
    StudyGlassCard(Modifier.fillMaxWidth(), darkTheme = dark, hazeState = hazeState, enableHaze = true) { Column(verticalArrangement=Arrangement.spacedBy(11.dp)) {
        Text(title,fontSize=12.sp,fontWeight=FontWeight.Bold,color=if(dark) StudyPremiumDark.Accent else StudyLoveColors.DeepLavender)
        Text(subtitle,fontSize=13.sp,color=if(dark) StudyPremiumDark.TextSecondary else StudyLoveColors.MutedInk)
        content()
    } }
}
@Composable private fun PreferenceSwitch(label:String,checked:Boolean,ink:Color,onChange:(Boolean)->Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical=2.dp),verticalAlignment=Alignment.CenterVertically) {
        Text(label,Modifier.weight(1f),fontSize=14.sp,color=ink)
        Switch(checked=checked,onCheckedChange=onChange,colors=SwitchDefaults.colors(checkedThumbColor=Color.White,checkedTrackColor=StudyPremiumDark.Accent,checkedBorderColor=StudyPremiumDark.Accent,uncheckedThumbColor=Color(0xFFAAA4BD),uncheckedTrackColor=if (MaterialTheme.colorScheme.background.luminance() < 0.5f) StudyPremiumDark.SurfaceElevated else Color.Transparent,uncheckedBorderColor=if (MaterialTheme.colorScheme.background.luminance() < 0.5f) StudyPremiumDark.Border else Color.Transparent))
    }
}
@Composable private fun ActionButton(label:String,onClick:()->Unit) {
    Surface(onClick=onClick,modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(13.dp),color=if (MaterialTheme.colorScheme.background.luminance() < 0.5f) StudyPremiumDark.Accent.copy(alpha=.16f) else StudyLoveColors.Lavender.copy(alpha=.13f)) {
        Text(label,Modifier.padding(horizontal=13.dp,vertical=13.dp),fontSize=13.sp,fontWeight=FontWeight.SemiBold,color=if (MaterialTheme.colorScheme.background.luminance() < 0.5f) StudyPremiumDark.Accent else StudyLoveColors.DeepLavender)
    }
}
@Composable private fun ChoiceRow(title:String,options:List<String>,selected:Int,ink:Color,onSelected:(Int)->Unit) {
    Column(verticalArrangement=Arrangement.spacedBy(6.dp)) {
        Text(title,fontSize=12.sp,color=ink,fontWeight=FontWeight.Medium)
        Row(horizontalArrangement=Arrangement.spacedBy(5.dp)) { options.forEachIndexed { index,label ->
            val active=index==selected
            val dark = MaterialTheme.colorScheme.background.luminance() < 0.5f
            Box(Modifier.weight(1f).clip(RoundedCornerShape(11.dp)).background(
                when {
                    active && dark -> StudyPremiumDark.Accent.copy(alpha = 0.20f)
                    active -> StudyLoveColors.Lavender.copy(alpha = 0.27f)
                    dark -> StudyPremiumDark.SurfaceElevated
                    else -> Color.White.copy(alpha = 0.34f)
                }
            ).border(1.dp,when {
                active && dark -> StudyPremiumDark.Accent.copy(alpha = 0.55f)
                active -> StudyLoveColors.DeepLavender.copy(alpha = 0.5f)
                dark -> StudyPremiumDark.Border
                else -> Color.White.copy(alpha = 0.55f)
            },RoundedCornerShape(11.dp)).clickable { onSelected(index) }.padding(horizontal=3.dp,vertical=10.dp),contentAlignment=Alignment.Center) {
                Text(label,fontSize=10.sp,color=ink,fontWeight=if(active) FontWeight.Bold else FontWeight.Normal)
            }
        } }
    }
}
@Composable
private fun studyTextFieldColors(dark:Boolean) = OutlinedTextFieldDefaults.colors(
    focusedTextColor = if(dark) Color(0xFFF5F1FF) else StudyLoveColors.Ink,
    unfocusedTextColor = if(dark) Color(0xFFF5F1FF) else StudyLoveColors.Ink,
    focusedContainerColor = Color.Transparent,
    unfocusedContainerColor = Color.Transparent,
    focusedBorderColor = if(dark) Color(0xFFC2B4FF) else StudyLoveColors.DeepLavender,
    unfocusedBorderColor = if(dark) Color(0x55D8D0EF) else Color(0x668A83A0),
    focusedLabelColor = if(dark) Color(0xFFC2B4FF) else StudyLoveColors.DeepLavender,
    unfocusedLabelColor = if(dark) Color(0xFFBDB5D0) else StudyLoveColors.MutedInk,
    cursorColor = if(dark) Color(0xFFC2B4FF) else StudyLoveColors.DeepLavender
)

@Composable private fun NumberPreference(title:String,value:Int,range:IntRange,ink:Color,dark:Boolean,onChange:(Int)->Unit) {
    var text by remember(value) { mutableStateOf(value.toString()) }
    Column(verticalArrangement=Arrangement.spacedBy(5.dp)) {
        Text(title,fontSize=13.sp,color=ink)
        OutlinedTextField(value=text,onValueChange={text=it.filter(Char::isDigit).take(5)},modifier=Modifier.fillMaxWidth(),singleLine=true,colors=studyTextFieldColors(dark),textStyle=LocalTextStyle.current.copy(color=ink))
        ActionButton("Сохранить значение") { text.toIntOrNull()?.takeIf { it in range }?.let(onChange) }
    }
}

/** Java bridge for hosting this Compose screen inside the existing Activity. */
fun ComposeView.setSettingsContent(viewModel:SettingsViewModel,onBack:Runnable,onThemeChanged:Consumer<String>,onAction:Consumer<String>) {
    setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
    setContent { SettingsScreen(viewModel,{onBack.run()},{onThemeChanged.accept(it)},{onAction.accept(it)}) }
}
